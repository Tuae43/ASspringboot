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
 * 修改密码控制器
 * 管理员与教师登录后均可修改自己的密码
 */
@Controller
public class PasswordController {

    @Autowired
    private UserService userService;

    /** 跳转修改密码页面 */
    @GetMapping("/password")
    public String passwordPage() {
        return "password";
    }

    /**
     * 处理修改密码提交
     * 校验旧密码 → 两次输入一致 → 更新密码 → 强制重新登录
     */
    @PostMapping("/password")
    public String changePassword(@RequestParam String oldPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 HttpSession session,
                                 Model model) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }

        // 校验两次输入的新密码是否一致
        if (newPassword == null || newPassword.length() < 6) {
            model.addAttribute("msg", "修改失败：新密码长度不能少于6位！");
            return "password";
        }
        if (!newPassword.equals(confirmPassword)) {
            model.addAttribute("msg", "修改失败：两次输入的新密码不一致！");
            return "password";
        }

        // 校验旧密码并更新
        boolean success = userService.changePassword(loginUser.getId(), oldPassword, newPassword);
        if (!success) {
            model.addAttribute("msg", "修改失败：旧密码错误！");
            return "password";
        }

        // 修改成功：销毁会话，强制重新登录
        session.invalidate();
        model.addAttribute("msg", "密码修改成功，请使用新密码重新登录！");
        return "login";
    }
}
