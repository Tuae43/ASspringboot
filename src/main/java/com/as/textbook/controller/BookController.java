package com.as.textbook.controller;

import com.github.pagehelper.PageInfo;
import com.as.textbook.entity.Book;
import com.as.textbook.entity.User;
import com.as.textbook.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/**
 * 教材科管理员 - 图书管理控制器
 * 实现图书的增删改查、模糊查询、分页显示
 */
@Controller
@RequestMapping("/admin")
public class BookController {

    @Autowired
    private BookService bookService;

    /**
     * 查询全部图书（支持模糊查询 + 分页）
     */
    @GetMapping("/books")
    public String list(@RequestParam(defaultValue = "") String keyword,
                       @RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "5") int pageSize,
                       Model model,
                       HttpSession session) {
        // 权限校验：仅管理员可访问
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null || !"ADMIN".equals(loginUser.getRole())) {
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
        return "admin/book_list";
    }

    /** 跳转添加图书页面 */
    @GetMapping("/books/add")
    public String addPage(Model model) {
        model.addAttribute("book", new Book());
        return "admin/book_add";
    }

    /** 处理添加图书提交 */
    @PostMapping("/books/add")
    public String addBook(@ModelAttribute Book book, Model model) {
        boolean success = bookService.addBook(book);
        if (!success) {
            model.addAttribute("msg", "添加失败：ISBN已存在！");
            model.addAttribute("book", book);
            return "admin/book_add";
        }
        return "redirect:/admin/books";
    }

    /** 跳转编辑图书页面 */
    @GetMapping("/books/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Book book = bookService.findById(id);
        model.addAttribute("book", book);
        return "admin/book_edit";
    }

    /** 处理修改图书提交 */
    @PostMapping("/books/edit")
    public String editBook(@ModelAttribute Book book, Model model) {
        boolean success = bookService.updateBook(book);
        if (!success) {
            model.addAttribute("msg", "修改失败！");
            model.addAttribute("book", book);
            return "admin/book_edit";
        }
        return "redirect:/admin/books";
    }

    /** 删除图书 */
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Integer id) {
        bookService.deleteBook(id);
        return "redirect:/admin/books";
    }
}
