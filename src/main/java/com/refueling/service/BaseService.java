package com.refueling.service;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 基础Service接口
 */
public interface BaseService<T> extends IService<T> {
    
    /**
     * 根据ID获取（检查是否存在）
     */
    T getByIdWithCheck(Long id);
}