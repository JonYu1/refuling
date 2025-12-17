package com.refueling.common.result;

import lombok.Data;

import java.util.List;

/**
 * 分页结果
 */
@Data
public class PageResult<T> {
    
    private Long total;
    private List<T> list;
    
    public PageResult() {}
    
    public PageResult(List<T> list, Long total) {
        this.list = list;
        this.total = total;
    }
    
    public static <T> PageResult<T> of(List<T> list, Long total) {
        return new PageResult<>(list, total);
    }
}