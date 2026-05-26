package com.ruoyi.web.controller.newModule;


import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HomeController {


    @Autowired
    private ISysUserService userService;

    @GetMapping("/getUserListTotal")
    public int getUserListTotal () {
        SysUser sysUser = new SysUser();
        List<SysUser> sysUsers = userService.selectUserList(sysUser);
        return sysUsers.size();
    }

}
