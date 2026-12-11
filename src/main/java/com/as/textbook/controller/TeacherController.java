package com.as.textbook.controller;

import com.as.textbook.entity.User;
import com.as.textbook.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 教材科管理员 - 教师管理控制器
 * 实现教师账号的增删改查
 */
@Controller
@RequestMapping("/admin")
public class TeacherController {

    @Autowired
    private UserService userService;

    /** 查询所有教师 */
    @GetMapping("/teachers")
    public String list(Model model, HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null || !"ADMIN".equals(loginUser.getRole())) {
            return "redirect:/login";
        }
        List<User> teachers = userService.findAllTeachers();
        model.addAttribute("teachers", teachers);
        return "admin/teacher_list";
    }

    /** 跳转添加教师页面 */
    @GetMapping("/teachers/add")
    public String addPage(Model model) {
        model.addAttribute("teacher", new User());
        return "admin/teacher_add";
    }

    /** 处理添加教师提交 */
    @PostMapping("/teachers/add")
    public String addTeacher(@ModelAttribute User teacher, Model model) {
        teacher.setRole("TEACHER");
        boolean success = userService.addUser(teacher);
        if (!success) {
            model.addAttribute("msg", "添加失败：用户名已存在！");
            model.addAttribute("teacher", teacher);
            return "admin/teacher_add";
        }
        return "redirect:/admin/teachers";
    }

    /** 跳转编辑教师页面 */
    @GetMapping("/teachers/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        User teacher = userService.findById(id);
        model.addAttribute("teacher", teacher);
        return "admin/teacher_edit";
    }

    /** 处理修改教师提交 */
    @PostMapping("/teachers/edit")
    public String editTeacher(@ModelAttribute User teacher, Model model) {
        boolean success = userService.updateUser(teacher);
        if (!success) {
            model.addAttribute("msg", "修改失败！");
            return "admin/teacher_edit";
        }
        return "redirect:/admin/teachers";
    }

    /** 删除教师账号 */
    @GetMapping("/teachers/delete/{id}")
    public String deleteTeacher(@PathVariable Integer id) {
        userService.deleteUser(id);
        return "redirect:/admin/teachers";
    }
}
