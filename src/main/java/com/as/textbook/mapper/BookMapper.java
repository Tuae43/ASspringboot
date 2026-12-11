package com.as.textbook.mapper;

import com.as.textbook.entity.Book;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * BookMapper 数据访问接口
 * 负责 t_books 表的 CRUD 及查询操作
 */
@Mapper
public interface BookMapper {

    /**
     * 查询所有图书
     * @return 图书列表
     */
    List<Book> findAll();

    /**
     * 根据ID查询图书
     * @param id 图书ID
     * @return 图书对象
     */
    Book findById(@Param("id") Integer id);

    /**
     * 根据书号（ISBN）查询图书
     * @param isbn 书号
     * @return 图书对象
     */
    Book findByIsbn(@Param("isbn") String isbn);

    /**
     * 模糊查询：根据书号、书名或作者名搜索图书
     * @param keyword 关键词
     * @return 匹配的图书列表
     */
    List<Book> findByKeyword(@Param("keyword") String keyword);

    /**
     * 查询状态为在架的图书（供教师选书使用）
     * @return 在架图书列表
     */
    List<Book> findAvailable();

    /**
     * 新增图书
     * @param book 图书对象
     * @return 影响行数
     */
    int insert(Book book);

    /**
     * 修改图书信息
     * @param book 图书对象（含ID）
     * @return 影响行数
     */
    int update(Book book);

    /**
     * 根据ID删除图书
     * @param id 图书ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Integer id);

    /**
     * 更新图书库存数量（教师提交选书后调用）
     * @param id  图书ID
     * @param num 扣减数量
     * @return 影响行数
     */
    int updateNum(@Param("id") Integer id, @Param("num") Integer num);

    /**
     * 统计图书总数
     * @return 图书总数
     */
    int count();

    /**
     * 按状态统计图书数量（仪表盘使用）
     * @param status 状态：1=在架，0=下架
     * @return 数量
     */
    int countByStatus(@Param("status") Integer status);

    /**
     * 查询库存偏低的在架图书（仪表盘预警使用）
     * @param threshold 库存预警阈值
     * @param limit      返回条数
     * @return 低库存图书列表
     */
    List<Book> findLowStock(@Param("threshold") Integer threshold, @Param("limit") int limit);

    /**
     * 撤销征订时恢复库存数量
     * @param id  图书ID
     * @param num 恢复数量
     * @return 影响行数
     */
    int restoreNum(@Param("id") Integer id, @Param("num") Integer num);
}
