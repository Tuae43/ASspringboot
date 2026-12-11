package com.as.textbook.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * 图书实体类
 * 与数据库表 t_books 对应，体现对象关系映射（ORM）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    /** 主键，自动增长 */
    private Integer id;

    /** 书名 */
    private String name;

    /** 作者 */
    private String author;

    /** 出版社 */
    private String press;

    /** 书号（ISBN） */
    private String isbn;

    /** 价格 */
    private Double price;

    /** 库存数量 */
    private Integer num;

    /**
     * 图书状态
     * 1 = 在架（可选）
     * 0 = 下架（不可选）
     */
    private Integer status;
}
