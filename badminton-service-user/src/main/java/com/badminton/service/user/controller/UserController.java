package com.badminton.service.user.controller;

import com.badminton.common.core.result.PageResult;
import com.badminton.common.core.result.Result;
import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.service.user.domain.dto.UpdatePasswordDTO;
import com.badminton.service.user.domain.dto.UserLoginDTO;
import com.badminton.service.user.domain.dto.UserUpdateDTO;
import com.badminton.service.user.domain.dto.MyBookingQueryDTO;
import com.badminton.service.user.domain.vo.LoginVO;
import com.badminton.service.user.domain.vo.MyBookingVO;
import com.badminton.service.user.domain.vo.UserProfileVO;
import com.badminton.service.user.entity.User;
import com.badminton.service.user.service.UserAuthService;
import com.badminton.service.user.service.UserProfileService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器 - C端
 */
@Slf4j
@RestController
@RequestMapping("/client/v1/user")
public class UserController {

    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserAuthService userAuthService;
    
    @Autowired
    private UserProfileService userProfileService;

    /**
     * 用户登录
     * 登录接口路径：POST /client/v1/user/login
     */
    @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody UserLoginDTO loginDTO) {
        log.info("用户登录");
        log.info("用户密码：{}", loginDTO.getPassword());
        log.info("用户账户：{}", loginDTO.getPhone());
        LoginVO loginVO = new LoginVO();
        User loginUser = userAuthService.login(loginDTO);
        BeanUtils.copyProperties(loginUser, loginVO);
        // ✅ 生成包含公开用户信息的 Token（不包含手机号等敏感信息）
        String token = jwtUtil.generateTokenWithUserInfo(
                loginUser.getUserKey(),
                loginUser.getNickname(),
                loginUser.getAvatarUrl(),
                loginUser.getBadmintonLevel()
        );
        loginVO.setToken("Bearer " + token);
        return Result.success("登录成功", loginVO);
    }
    
    /**
     * 用户注册
     * 注册接口路径：POST /client/v1/user/register
     */
    @PostMapping("/register")
    public Result<LoginVO> register(@RequestBody UserLoginDTO loginDTO) {
        LoginVO loginVO = userAuthService.register(loginDTO);
        return Result.success("注册成功", loginVO);
    }
    /**
     * 获取用户信息
     * 获取用户信息接口路径：GET /client/v1/user/profile
     */
    @GetMapping("/profile")
    public Result<UserProfileVO> getProfile(@RequestHeader("Authorization") String token) {
        log.info("获取用户信息");
        UserProfileVO profile = userProfileService.getProfile(token);
        return Result.success("获取用户信息成功", profile);
    }
    /**
     * 修改用户信息
     * 修改用户信息接口路径：PUT /client/v1/user/profile
     */
    @PutMapping("/profile")
    public Result<Integer> updateProfile(@RequestHeader("Authorization") String token,@RequestBody UserUpdateDTO userUpdateDTO) {
        log.info("修改用户信息");
        Integer profile = userProfileService.updateProfile(token,userUpdateDTO);
        return Result.success("修改用户信息成功", profile);
    }
    /**
      * 修改密码
      * 修改密码接口路径：PUT /client/v1/user/password
      * @return
      */
    @PutMapping("/password")
    public Result<Integer> updatePassword(@RequestHeader("Authorization") String token,
                                          @RequestBody UpdatePasswordDTO updatePasswordDTO) {
        log.info("修改密码");
        Integer profile = userProfileService.updatePassword(token,updatePasswordDTO);
        return Result.success("修改密码成功", profile);
    }

    /**
     * 我的预约列表
     * 我的预约列表接口路径：GET /client/v1/user/booking/list
     */
    @GetMapping("/booking/list")
    public Result<PageResult<MyBookingVO>> getMyBookingList(@RequestHeader("Authorization") String token,
                                                            @ModelAttribute MyBookingQueryDTO queryDTO) {
        log.info("获取我的预约列表，查询条件：{}", queryDTO);
        PageResult<MyBookingVO> bookingList = userProfileService.getMyBookingList(token, queryDTO);
        return Result.success("操作成功", bookingList);
    }
}
