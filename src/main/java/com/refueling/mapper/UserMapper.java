package com.refueling.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.refueling.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * 用户Mapper
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    
    @Select("SELECT * FROM users WHERE username = #{username} AND status = 1")
    User selectByUsername(String username);
}