package com.as.textbook.mapper;

import com.as.textbook.entity.Selection;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * SelectionMapper 数据访问接口
 * 负责 t_selections 表的增删改查操作
 */
@Mapper
public interface SelectionMapper {

    /**
     * 新增征订记录（教师提交选书时调用）
     * @param selection 征订记录对象
     * @return 影响行数
     */
    int insert(Selection selection);

    /**
     * 根据ID查询征订记录
     * @param id 记录ID
     * @return 征订记录对象（含关联的图书信息）
     */
    Selection findById(@Param("id") Integer id);

    /**
     * 查询某教师的全部征订记录（含关联的图书信息）
     * @param userId 教师ID
     * @return 征订记录列表
     */
    List<Selection> findByUserId(@Param("userId") Integer userId);

    /**
     * 查询全部征订记录（含教师姓名与图书信息，供管理员查看）
     * @return 征订记录列表
     */
    List<Selection> findAll();

    /**
     * 更新征订记录状态（撤销 / 完成）
     * @param id     记录ID
     * @param status 新状态
     * @return 影响行数
     */
    int updateStatus(@Param("id") Integer id, @Param("status") String status);

    /**
     * 查询最近提交的征订记录（供仪表盘展示）
     * @param limit 返回条数
     * @return 征订记录列表
     */
    List<Selection> findRecent(@Param("limit") int limit);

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
    int countByStatus(@Param("status") String status);
}
