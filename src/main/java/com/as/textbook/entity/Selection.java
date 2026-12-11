package com.as.textbook.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 选书征订记录实体类
 * 与数据库表 t_selections 对应，体现对象关系映射（ORM）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Selection {

    /** 征订状态常量：待处理 */
    public static final String STATUS_PENDING   = "PENDING";
    /** 征订状态常量：已完成 */
    public static final String STATUS_DONE      = "DONE";
    /** 征订状态常量：已撤销 */
    public static final String STATUS_CANCELLED = "CANCELLED";

    /** 主键，自动增长 */
    private Integer id;

    /** 选书教师ID（关联 t_users.id） */
    private Integer userId;

    /** 图书ID（关联 t_books.id） */
    private Integer bookId;

    /** 征订数量 */
    private Integer num;

    /**
     * 征订状态
     * PENDING   = 待处理
     * DONE      = 已完成
     * CANCELLED = 已撤销
     */
    private String status;

    /** 提交时间 */
    private LocalDateTime createTime;

    /* ======== 以下为关联查询的展示字段（非 t_selections 表列） ======== */

    /** 教师姓名（关联查询） */
    private String teacherName;

    /** 书名（关联查询） */
    private String bookName;

    /** 作者（关联查询） */
    private String author;

    /** 出版社（关联查询） */
    private String press;

    /** 书号 ISBN（关联查询） */
    private String isbn;

    /** 单价（关联查询） */
    private Double price;

    /**
     * 征订金额 = 数量 × 单价
     * @return 金额，单价为空时返回null
     */
    public Double getTotalPrice() {
        if (price == null || num == null) {
            return null;
        }
        return price * num;
    }

    /**
     * 状态中文显示
     */
    public String getStatusText() {
        if (status == null) {
            return "";
        }
        switch (status) {
            case STATUS_PENDING:   return "待处理";
            case STATUS_DONE:      return "已完成";
            case STATUS_CANCELLED: return "已撤销";
            default: return status;
        }
    }

    /**
     * 创建时间格式化显示（供 Thymeleaf 模板调用）
     */
    public String getCreateTimeText() {
        if (createTime == null) {
            return "";
        }
        return createTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }
}
