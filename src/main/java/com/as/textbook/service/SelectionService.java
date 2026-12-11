package com.as.textbook.service;

import com.github.pagehelper.PageInfo;
import com.as.textbook.entity.Selection;

import java.util.List;

/**
 * SelectionService 业务层接口
 * 定义选书征订记录相关的业务方法
 */
public interface SelectionService {

    /**
     * 教师提交选书：校验图书与库存 → 扣减库存 → 生成征订记录（同一事务）
     * @param userId 教师ID
     * @param bookId 图书ID
     * @param num    征订数量
     * @return true=提交成功，false=图书不存在、已下架或库存不足
     */
    boolean submit(Integer userId, Integer bookId, Integer num);

    /**
     * 查询某教师的征订记录
     * @param userId 教师ID
     * @return 征订记录列表（含图书信息）
     */
    List<Selection> findByUserId(Integer userId);

    /**
     * 查询全部征订记录（分页，管理员使用）
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 分页信息
     */
    PageInfo<Selection> findAll(int pageNum, int pageSize);

    /**
     * 教师撤销自己的征订记录：仅"待处理"状态可撤销，撤销后恢复图书库存
     * @param selectionId 记录ID
     * @param userId      当前登录教师ID（防止越权撤销他人记录）
     * @return true=撤销成功，false=记录不存在、非本人或状态不允许
     */
    boolean cancel(Integer selectionId, Integer userId);

    /**
     * 管理员将"待处理"征订标记为"已完成"
     * @param selectionId 记录ID
     * @return true=处理成功，false=记录不存在或状态不允许
     */
    boolean complete(Integer selectionId);

    /**
     * 查询最近的征订记录（仪表盘展示）
     * @param limit 返回条数
     * @return 征订记录列表
     */
    List<Selection> findRecent(int limit);

    /**
     * 统计征订记录总数
     * @return 总数
     */
    int countAll();

    /**
     * 按状态统计征订记录数量
     * @param status 状态（PENDING / DONE / CANCELLED）
     * @return 数量
     */
    int countByStatus(String status);
}
