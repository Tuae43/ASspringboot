package com.as.textbook.controller;

import com.github.pagehelper.PageInfo;
import com.as.textbook.entity.Book;
import com.as.textbook.entity.User;
import com.as.textbook.service.BookService;
import com.as.textbook.service.SelectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/**
 * 教师端控制器
 * 教师查看图书列表、模糊搜索、提交选书（生成征订记录）
 */
@Controller
@RequestMapping("/teacher")
public class TeacherBookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private SelectionService selectionService;

    /**
     * 教师查看图书列表（模糊查询 + 分页，只显示在架图书）
     */
    @GetMapping("/books")
    public String list(@RequestParam(defaultValue = "") String keyword,
                       @RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "5") int pageSize,
                       Model model,
                       HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null || !"TEACHER".equals(loginUser.getRole())) {
            return "redirect:/login";
        }

        PageInfo<Book> pageInfo;
        if (keyword == null || keyword.trim().isEmpty()) {
            pageInfo = bookService.findAll(pageNum, pageSize);
        } else {
            pageInfo = bookService.findByKeyword(keyword.trim(), pageNum, pageSize);
        }

        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("keyword", keyword);
        return "teacher/book_list";
    }

    /**
     * 教师提交选书：扣减库存并生成征订记录
     */
    @PostMapping("/books/select")
    public String selectBook(@RequestParam Integer bookId,
                             @RequestParam Integer num,
                             Model model,
                             HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }

        boolean success = selectionService.submit(loginUser.getId(), bookId, num);
        if (!success) {
            model.addAttribute("msg", "选书失败：图书不存在、已下架或库存不足！");
        } else {
            model.addAttribute("msg", "选书成功！可在【我的征订】中查看记录。");
        }

        // 重新加载列表
        PageInfo<Book> pageInfo = bookService.findAll(1, 5);
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("keyword", "");
        return "teacher/book_list";
    }
}
