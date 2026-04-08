package com.badminton.service.court.service;

import com.badminton.common.core.result.PageResult;
import com.badminton.service.court.domain.dto.CourtQueryDTO;
import com.badminton.service.court.domain.vo.CourtBookingVO;
import com.badminton.service.court.domain.vo.CourtVO;

/**
 * 球馆服务接口
 */
public interface CourtService {
    
    /**
     * 获取球馆列表
     * @param courtQueryDTO 查询条件
     * @return 球馆列表分页结果
     */
    PageResult<CourtVO> list(CourtQueryDTO courtQueryDTO);
    
    /**
     * 获取球馆详情
     * @param courtId 球馆 ID
     * @return 球馆详情
     */
    CourtVO detail(Long courtId);

    /**
     * 获取场地列表
     *
     * @param token
     * @param courtId 球馆 ID
     * @param date    日期
     * @return 场地可用时间列表
     */
    CourtBookingVO availability(String token, Long courtId, String date);
}
