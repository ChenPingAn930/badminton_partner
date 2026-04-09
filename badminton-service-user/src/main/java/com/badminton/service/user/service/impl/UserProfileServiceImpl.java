package com.badminton.service.user.service.impl;

import com.badminton.common.core.dto.CourtCourtDTO;
import com.badminton.common.core.dto.CourtDTO;
import com.badminton.common.core.dto.UserDTO;
import com.badminton.common.core.exception.BusinessException;
import com.badminton.common.core.feign.CourtFeignClient;
import com.badminton.common.core.util.CityCodeUtil;
import com.badminton.common.core.util.RegionInfo;
import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.common.security.util.UserQueryUtil;
import com.badminton.service.user.domain.dto.UpdatePasswordDTO;
import com.badminton.service.user.domain.dto.UserUpdateDTO;
import com.badminton.service.user.domain.dto.MyBookingQueryDTO;
import com.badminton.service.user.domain.vo.MyBookingVO;
import com.badminton.service.user.domain.vo.UserProfileVO;
import com.badminton.service.user.entity.User;
import com.badminton.common.database.entity.CourtBooking;
import com.badminton.service.user.mapper.UserMapper;
import com.badminton.common.database.mapper.CourtBookingMapper;
import com.badminton.service.user.service.UserProfileService;
import com.badminton.service.user.util.PasswordUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.badminton.common.core.result.PageResult;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户资料服务实现类
 * 负责用户资料查询、修改等功能
 */
@Service
public class UserProfileServiceImpl implements UserProfileService {

    private static final Logger log = LoggerFactory.getLogger(UserProfileServiceImpl.class);

    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserQueryUtil userQueryUtil;

    @Autowired
    private CityCodeUtil cityCodeUtil;

    @Autowired
    private CourtBookingMapper courtBookingMapper;

    @Autowired
    private CourtFeignClient courtFeignClient;

    /**
     * 获取用户信息
     */
    @Override
    public UserProfileVO getProfile(String token) {
        log.info("获取用户信息");
        
        // ✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        
        // 封装成 VO
        UserProfileVO userProfileVO = new UserProfileVO();
        BeanUtils.copyProperties(user, userProfileVO);
        
        // 手动设置省份字段（因为 User 实体中是 Province 大写，VO 中是 province 小写）
        userProfileVO.setProvince(user.getProvince());
        
        // 设置城市编号
        userProfileVO.setCityCode(user.getCityCode());
        
        return userProfileVO;
    }

    /**
     * 更新用户信息
     */
    @Override
    public Integer updateProfile(String token, UserUpdateDTO userUpdateDTO) {
        log.info("更新用户信息");
        
        // ✅ 从 UserContext 获取用户信息
        UserDTO oldUser = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", oldUser.getUserKey(), oldUser.getId());
        
        User user = new User();
        BeanUtils.copyProperties(oldUser, user);
        BeanUtils.copyProperties(userUpdateDTO, user);
        
        // 设置三级行政单位：如果提供了城市编号，自动解析省市区
        if (userUpdateDTO.getCityCode() != null && !userUpdateDTO.getCityCode().trim().isEmpty()) {
            RegionInfo regionInfo = cityCodeUtil.getRegionByCityCode(userUpdateDTO.getCityCode());
            if (regionInfo != null) {
                user.setProvince(regionInfo.getProvince());
                user.setCity(regionInfo.getCity());
                user.setDistrict(regionInfo.getDistrict());
                log.info("城市编号 {} 解析成功：{} {} {}", 
                        userUpdateDTO.getCityCode(), 
                        regionInfo.getProvince(), 
                        regionInfo.getCity(), 
                        regionInfo.getDistrict());
            } else {
                log.warn("城市编号 {} 无效，无法解析行政区划", userUpdateDTO.getCityCode());
                throw new BusinessException("城市编号无效，请检查后重试");
            }
        } else {
            log.warn("未提供城市编号，跳过行政区划解析");
        }

        // 构建更新条件（根据用户 ID 更新）
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("id", oldUser.getId());
        
        // 更新用户
        int update = userMapper.update(user, wrapper);
        log.info("用户信息更新成功");
        
        return update;
    }

    /**
     * 修改密码
     */
    public Integer updatePassword(String token, UpdatePasswordDTO updatePasswordDTO) {
        log.info("修改密码");
        //1.判断新旧密码是否一致
        if (updatePasswordDTO.getNewPassword().equals(updatePasswordDTO.getOldPassword())) {
            throw new BusinessException("新旧密码不能一致");
        }
        //2.根据 user_key 查询用户
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUserKey, jwtUtil.getUserKeyFromToken(token));
        User user = userMapper.selectOne(wrapper);
        //3.判断旧密码是否正确
        if (!PasswordUtil.matches(updatePasswordDTO.getOldPassword(), user.getPassword())) {
            throw new BusinessException("旧密码错误");
        }
        //4.修改加密后的密码
        user.setPassword(PasswordUtil.encode(updatePasswordDTO.getNewPassword()));
        
        // 构建更新条件（根据用户 ID 更新）
        QueryWrapper<User> wrappers = new QueryWrapper<>();
        wrappers.eq("id", user.getId());
        
        int update = userMapper.update(user, wrappers);
        return update;
    }

    /**
     * 获取我的预约列表
     */
    @Override
    public PageResult<MyBookingVO> getMyBookingList(String token, MyBookingQueryDTO queryDTO) {
        log.info("开始查询我的预约列表，查询条件：{}", queryDTO);
        
        // ✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        
        // 2. 设置默认分页参数
        int pageNum = queryDTO.getPageNum() != null ? queryDTO.getPageNum() : 1;
        int pageSize = queryDTO.getPageSize() != null ? queryDTO.getPageSize() : 10;
        
        // 3. 创建分页对象
        Page<CourtBooking> page = new Page<>(pageNum, pageSize);
        
        // 4. 构建动态查询条件
        LambdaQueryWrapper<CourtBooking> wrapper = new LambdaQueryWrapper<>();
        
        // 4.1 用户 ID 条件：只查询当前用户的预约
        wrapper.eq(CourtBooking::getUserId, user.getId());
        log.info("添加用户 ID 条件：userId = {}", user.getId());
        
        // 4.2 状态条件：如果指定了状态，则按状态筛选
        if (queryDTO.getStatus() != null) {
            wrapper.eq(CourtBooking::getStatus, queryDTO.getStatus());
            log.info("添加状态条件：status = {}", queryDTO.getStatus());
        }
        
        // 5. 设置排序：按创建时间倒序，最新的在前面
        wrapper.orderByDesc(CourtBooking::getCreatedAt);
        
        // 6. 执行分页查询
        Page<CourtBooking> resultPage = courtBookingMapper.selectPage(page, wrapper);
        log.info("我的预约列表查询完成，总记录数：{}, 当前页：{}, 每页大小：{}", 
                resultPage.getTotal(), resultPage.getCurrent(), resultPage.getSize());
        
        // 7. 转换为 VO 列表，并填充球馆和场地信息
        List<MyBookingVO> voList = resultPage.getRecords().stream()
                .map(booking -> {
                    MyBookingVO vo = new MyBookingVO();
                    BeanUtils.copyProperties(booking, vo);
                    
                    // 根据 courtCourtId 查询场地信息和球馆信息（通过 Feign）
                    CourtCourtDTO courtCourtDTO = courtFeignClient.getCourtCourtById(booking.getCourtCourtId());
                    if (courtCourtDTO != null) {
                        // 设置场地编号
                        vo.setCourtNumber(courtCourtDTO.getCourtNumber());
                        
                        // 根据场地中的 courtId 查询球馆信息（通过 Feign）
                        CourtDTO courtDTO = courtFeignClient.getCourtById(courtCourtDTO.getCourtId());
                        if (courtDTO != null) {
                            vo.setCourtName(courtDTO.getName());
                        }
                    }
                    
                    return vo;
                })
                .collect(Collectors.toList());
        
        // 8. 构建分页结果返回
        return PageResult.build(
                voList,
                resultPage.getTotal(),
                (int) resultPage.getCurrent(),
                (int) resultPage.getSize()
        );
    }
}
