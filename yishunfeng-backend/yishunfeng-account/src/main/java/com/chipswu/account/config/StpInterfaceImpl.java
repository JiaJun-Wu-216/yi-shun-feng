package com.chipswu.account.config;

import cn.dev33.satoken.stp.StpInterface;
import cn.dev33.satoken.stp.StpUtil;
import com.chipswu.account.constant.UserConstant;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/**
 * 自定义权限加载接口实现类
 */
@Component
public class StpInterfaceImpl implements StpInterface {

    /**
     * 返回一个账号所拥有的权限码集合（目前没用）
     */
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        return new ArrayList<>();
    }

    /**
     * 返回一个账号所拥有的角色标识集合 (权限与角色可分开校验)
     */
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        // 从当前登录用户信息中获取角色
        /*Object userObj = StpUtil.getSessionByLoginId(loginId).get(UserConstant.USER_LOGIN_STATE);
        User user = ObjConversionUtils.convertFromSession(userObj, User.class);
        return Collections.singletonList(user.getUserRole());*/
        return List.of();
    }

}