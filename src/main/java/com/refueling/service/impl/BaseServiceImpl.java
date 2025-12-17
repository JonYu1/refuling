package com.refueling.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.refueling.common.constant.ResultCode;
import com.refueling.common.exception.BusinessException;
import com.refueling.dto.request.RefuelingQueryRequest;
import com.refueling.entity.BaseEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.refueling.service.BaseService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.transaction.annotation.Transactional;

/**
 * 基础Service实现
 */
public abstract class BaseServiceImpl<M extends BaseMapper<T>, T extends BaseEntity> 
        extends ServiceImpl<M, T> implements BaseService<T> {
    
    @Override
    public T getByIdWithCheck(Long id) {
        if (id == null) {
            throw new BusinessException(ResultCode.BAD_REQUEST);
        }
        
        T entity = getById(id);
        if (entity == null) {
            throw new BusinessException(ResultCode.DATA_NOT_EXIST);
        }
        
        return entity;
    }

    @Transactional(readOnly = true)
    public abstract void exportExcel(RefuelingQueryRequest queryRequest, HttpServletResponse response);
}