package com.refueling.common.exception;

import com.refueling.common.constant.ResultCode;

/**
 * 业务异常
 */
public class BusinessException extends BaseException {


    public BusinessException(Integer code, String message) {
        super(code, message);
    }

    public BusinessException(String message, Integer code, String message1) {
        super(message, code, message1);
    }

    public BusinessException(String message, Throwable cause, Integer code, String message1) {
        super(message, cause, code, message1);
    }

    public BusinessException(Throwable cause, Integer code, String message) {
        super(cause, code, message);
    }

    public BusinessException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace, Integer code, String message1) {
        super(message, cause, enableSuppression, writableStackTrace, code, message1);
    }

    public BusinessException(ResultCode resultCode) {
        super(resultCode.getCode(), resultCode.getMessage());
    }

    public BusinessException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return super.getMessage();
    }


    @Override
    public Integer getCode() {
        return super.getCode();
    }

    @Override
    public void setCode(Integer code) {
        super.setCode(code);
    }

    @Override
    public void setMessage(String message) {
        super.setMessage(message);
    }
}