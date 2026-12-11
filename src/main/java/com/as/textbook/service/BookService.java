package com.as.textbook.service;

import com.github.pagehelper.PageInfo;
import com.as.textbook.entity.Book;

import java.util.List;

/**
 * BookService 业务层接口
 * 定义图书相关的业务方法
 */
public interface BookService {

    /**
     * 查询所有图书（含分页）
     * @param pageNum  当前页码（从1开始）
     * @param pageSize 每页显示条数
     * @return 分页图书信息
     */
    PageInfo<Book> findAll(int pageNum, int pageSize);

    /**
     * 模糊查询图书（含分页）
     * 支持按书号、书名、作者名模糊匹配
     * @param keyword  搜索关键词
     * @param pageNum  当前页码
     * @param pageSize 每页显示条数
     * @return 分页图书信息
     */
    PageInfo<Book> findByKeyword(String keyword, int pageNum, int pageSize);

    /**
     * 根据ID查询图书详情
     * @param id 图书ID
     * @return 图书对象
     */
    Book findById(Integer id);

    /**
     * 查询所有在架图书（供教师选书）
     * @return 在架图书列表
     */
    List<Book> findAvailable();

    /**
     * 添加图书
     * @param book 图书对象
     * @return true=添加成功，false=ISBN已存在
     */
    boolean addBook(Book book);

    /**
     * 修改图书信息
     * @param book 图书对象（含ID）
     * @return true=修改成功
     */
    boolean updateBook(Book book);

    /**
     * 删除图书
     * @param id 图书ID
     * @return true=删除成功
     */
    boolean deleteBook(Integer id);

    /**
     * 教师提交选书（扣减库存）
     * @param bookId 图书ID
     * @param num    选书数量
     * @return true=提交成功，false=库存不足
     */
    boolean selectBook(Integer bookId, Integer num);

    /**
     * 统计图书总数
     * @return 图书总数
     */
    int count();
}
