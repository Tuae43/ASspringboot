package com.as.textbook.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.as.textbook.entity.Book;
import com.as.textbook.mapper.BookMapper;
import com.as.textbook.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * BookService 实现类
 */
@Service
@Transactional
public class BookServiceImpl implements BookService {

    @Autowired
    private BookMapper bookMapper;

    @Override
    @Transactional(readOnly = true)
    public PageInfo<Book> findAll(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Book> list = bookMapper.findAll();
        return new PageInfo<>(list);
    }

    @Override
    @Transactional(readOnly = true)
    public PageInfo<Book> findByKeyword(String keyword, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Book> list = bookMapper.findByKeyword(keyword);
        return new PageInfo<>(list);
    }

    @Override
    @Transactional(readOnly = true)
    public Book findById(Integer id) {
        return bookMapper.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> findAvailable() {
        return bookMapper.findAvailable();
    }

    @Override
    public boolean addBook(Book book) {
        // 检查ISBN是否已存在
        if (book.getIsbn() != null && !book.getIsbn().isEmpty()) {
            Book exist = bookMapper.findByIsbn(book.getIsbn());
            if (exist != null) {
                return false;
            }
        }
        if (book.getStatus() == null) {
            book.setStatus(1); // 默认在架
        }
        return bookMapper.insert(book) > 0;
    }

    @Override
    public boolean updateBook(Book book) {
        return bookMapper.update(book) > 0;
    }

    @Override
    public boolean deleteBook(Integer id) {
        return bookMapper.deleteById(id) > 0;
    }

    @Override
    public boolean selectBook(Integer bookId, Integer num) {
        // 先查库存是否充足
        Book book = bookMapper.findById(bookId);
        if (book == null || book.getNum() < num) {
            return false;
        }
        return bookMapper.updateNum(bookId, num) > 0;
    }

    @Override
    @Transactional(readOnly = true)
    public int count() {
        return bookMapper.count();
    }
}
