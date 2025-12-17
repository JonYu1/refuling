package com.refueling.common.annotation;

import java.lang.annotation.*;

/**
 * 匿名访问注解
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface AnonymousAccess {
}