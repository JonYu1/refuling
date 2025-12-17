package com.refueling.common.annotation;

import java.lang.annotation.*;

/**
 * 权限注解
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequiresPermissions {
    
    /**
     * 权限字符串
     */
    String[] value() default {};
    
    /**
     * 逻辑关系：AND（需要所有权限）或 OR（只需要其中一个权限）
     */
    Logical logical() default Logical.AND;
    
    enum Logical {
        AND, OR
    }
}