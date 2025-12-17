package com.refueling.common.constant;

/**
 * 通用常量
 */
public class CommonConstants {

    // 删除状态
    public static final Integer DELETED = 1;
    public static final Integer NOT_DELETED = 0;

    // 启用状态
    public static final Integer ENABLED = 1;
    public static final Integer DISABLED = 0;

    // 默认分页
    public static final Integer DEFAULT_PAGE_NUM = 1;
    public static final Integer DEFAULT_PAGE_SIZE = 10;

    // 日期格式
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    // 角色
    public static final String ROLE_ADMIN = "admin";
    public static final String ROLE_DRIVER = "driver";
    public static final String ROLE_WAREHOUSE = "warehouse";

    // 签名类型
    public static final String SIGN_TYPE_DRIVER = "driver";
    public static final String SIGN_TYPE_WAREHOUSE = "warehouse";

    // 加油单位
    public static final String UNIT_LITER = "L";
    public static final String UNIT_KILOGRAM = "kg";
}