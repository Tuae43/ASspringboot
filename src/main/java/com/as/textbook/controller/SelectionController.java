package com.as.textbook.controller;

import com.github.pagehelper.PageInfo;
import com.as.textbook.entity.Selection;
import com.as.textbook.entity.User;
import com.as.textbook.service.SelectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 选书征订记录控制器
 * 教师端：查看/撤销自己的征订记录
 * 管理员端：查看全部征订记录并处理
 */
@Controller
public class SelectionController {

    @Autowired
    private SelectionService selectionService;

    /* ==================== 教师端 ==================== */

    /**
     * 教师查看自己的征订记录
     */
    @GetMapping("/teacher/selections")
    public String mySelections(Model model, HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null || !"TEACHER".equals(loginUser.getRole())) {
            return "redirect:/login";
        }
        List<Selection> selections = selectionService.findByUserId(loginUser.getId());
        model.addAttribute("selections", selections);
        return "teacher/my_selections";
    }

    /**
     * 教师撤销自己的征订记录（恢复库存）
     */
    @GetMapping("/teacher/selections/cancel/{id}")
    public String cancel(@PathVariable Integer id, HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }
        selectionService.cancel(id, loginUser.getId());
        return "redirect:/teacher/selections";
    }

    /* ==================== 管理员端 ==================== */

    /**
     * 管理员查看全部征订记录（分页）
     */
    @GetMapping("/admin/selections")
    public String list(@RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "8") int pageSize,
                       Model model,
                       HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null || !"ADMIN".equals(loginUser.getRole())) {
            return "redirect:/login";
        }
        PageInfo<Selection> pageInfo = selectionService.findAll(pageNum, pageSize);
        model.addAttribute("pageInfo", pageInfo);
        return "admin/selection_list";
    }

    /**
     * 管理员将征订记录标记为已完成
     */
    @GetMapping("/admin/selections/complete/{id}")
    public String complete(@PathVariable Integer id, HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null || !"ADMIN".equals(loginUser.getRole())) {
            return "redirect:/login";
        }
        selectionService.complete(id);
        return "redirect:/admin/selections";
    }
}
