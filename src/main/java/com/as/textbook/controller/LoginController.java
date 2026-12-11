package com.as.textbook.controller;

import com.as.textbook.entity.User;
import com.as.textbook.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;

/**
 * 登录控制器
 */
@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    /** 跳转登录页 */
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    /** 处理登录表单提交 */
    @PostMapping("/doLogin")
    public String doLogin(@RequestParam String name,
                          @RequestParam String password,
                          HttpSession session,
                          Model model) {
        User user = userService.login(name, password);
        if (user == null) {
            model.addAttribute("msg", "用户名或密码错误！");
            return "login";
        }
        session.setAttribute("loginUser", user);
        // 根据角色跳转不同首页：管理员进统计仪表盘，教师进教材列表
        if ("ADMIN".equals(user.getRole())) {
            return "redirect:/admin/dashboard";
        } else {
            return "redirect:/teacher/books";
        }
    }

    /** 退出登录 */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
