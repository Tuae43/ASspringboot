package com.as.textbook.controller;

import com.as.textbook.entity.Book;
import com.as.textbook.entity.Selection;
import com.as.textbook.entity.User;
import com.as.textbook.mapper.BookMapper;
import com.as.textbook.mapper.UserMapper;
import com.as.textbook.service.SelectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 教材科管理员 - 数据统计仪表盘控制器
 * 汇总图书、教师、征订等核心数据
 */
@Controller
public class StatisticsController {

    /** 低库存预警阈值 */
    private static final int LOW_STOCK_THRESHOLD = 20;

    @Autowired
    private BookMapper bookMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private SelectionService selectionService;

    /**
     * 管理员数据统计首页
     */
    @GetMapping("/admin/dashboard")
    public String dashboard(Model model, HttpSession session) {
        // 权限校验：仅管理员可访问
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null || !"ADMIN".equals(loginUser.getRole())) {
            return "redirect:/login";
        }

        // 图书统计
        model.addAttribute("bookCount",     bookMapper.count());
        model.addAttribute("onShelfCount",  bookMapper.countByStatus(1));
        model.addAttribute("offShelfCount", bookMapper.countByStatus(0));

        // 教师统计
        model.addAttribute("teacherCount", userMapper.countByRole("TEACHER"));

        // 征订统计
        model.addAttribute("selectionTotal",    selectionService.countAll());
        model.addAttribute("selectionPending",  selectionService.countByStatus(Selection.STATUS_PENDING));
        model.addAttribute("selectionDone",     selectionService.countByStatus(Selection.STATUS_DONE));
        model.addAttribute("selectionCancelled", selectionService.countByStatus(Selection.STATUS_CANCELLED));

        // 低库存预警图书（在架且库存 ≤ 阈值，按库存升序取前5）
        List<Book> lowStockBooks = bookMapper.findLowStock(LOW_STOCK_THRESHOLD, 5);
        model.addAttribute("lowStockBooks", lowStockBooks);
        model.addAttribute("lowStockThreshold", LOW_STOCK_THRESHOLD);

        // 最近5条征订记录
        List<Selection> recentSelections = selectionService.findRecent(5);
        model.addAttribute("recentSelections", recentSelections);

        return "admin/dashboard";
    }
}
