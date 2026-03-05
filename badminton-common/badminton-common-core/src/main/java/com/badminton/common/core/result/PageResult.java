package com.badminton.common.core.result;


import java.io.Serializable;
import java.util.List;

/**
 * 分页响应结果
 * 匹配接口文档的分页响应格式
 */
public class PageResult<T> implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private List<T> records;
    
    private Long total;
    
    private Integer pageNum;
    
    private Integer pageSize;
    
    // 构造函数
    public PageResult() {}
    
    public PageResult(List<T> records, Long total, Integer pageNum, Integer pageSize) {
        this.records = records;
        this.total = total;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
    }
    
    // Getter和Setter方法
    public List<T> getRecords() {
        return records;
    }
    
    public void setRecords(List<T> records) {
        this.records = records;
    }
    
    public Long getTotal() {
        return total;
    }
    
    public void setTotal(Long total) {
        this.total = total;
    }
    
    public Integer getPageNum() {
        return pageNum;
    }
    
    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }
    
    public Integer getPageSize() {
        return pageSize;
    }
    
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
    
    /**
     * 构建分页结果
     */
    public static <T> PageResult<T> build(List<T> records, Long total, Integer pageNum, Integer pageSize) {
        return new PageResult<T>(records, total, pageNum, pageSize);
    }
    
}
