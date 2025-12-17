package com.refueling.common.constant;

/**
 * 响应码枚举
 */
public enum ResultCode {

    SUCCESS(200, "操作成功"),

    // 系统错误
    SYSTEM_ERROR(500, "系统异常，请稍后重试"),
    SERVICE_UNAVAILABLE(503, "服务暂时不可用"),

    // 客户端错误
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未授权，请先登录"),
    FORBIDDEN(403, "权限不足"),
    NOT_FOUND(404, "资源不存在"),
    METHOD_NOT_ALLOWED(405, "请求方法不允许"),

    // 业务错误
    USER_NOT_EXIST(10001, "用户不存在"),
    USER_DISABLED(10002, "用户已被禁用"),
    PASSWORD_ERROR(10003, "密码错误"),
    CAPTCHA_ERROR(10004, "验证码错误"),
    TOKEN_EXPIRED(10005, "Token已过期"),
    TOKEN_INVALID(10006, "Token无效"),
    VEHICLE_NOT_EXIST_OR_DISABLED(40401, "车辆不存在或已停用"),
    DRIVER_NOT_EXIST_OR_DISABLED(40402, "司机不存在或已离职"),
    REFUELING_RECORD_NOT_EXIST(40403, "加油记录不存在"),
    // 数据错误
    DATA_NOT_EXIST(20001, "数据不存在"),
    DATA_EXIST(20002, "数据已存在"),
    DATA_VALIDATE_FAILED(20003, "数据验证失败"),

    // 文件错误
    FILE_UPLOAD_FAILED(30001, "文件上传失败"),
    FILE_TOO_LARGE(30002, "文件大小超出限制"),
    FILE_TYPE_ERROR(30003, "文件类型不支持"),

    // 业务逻辑错误
    REFUELING_RECORD_EXIST(40001, "加油记录已存在"),
    VEHICLE_EXIST(40002, "车辆已存在"),
    DRIVER_EXIST(40003, "司机已存在"),
    SIGNATURE_REQUIRED(40004, "请先签字"),

    // 数据库错误
    DATABASE_ERROR(50001, "数据库操作失败");

    private final Integer code;
    private final String message;

    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
