package com.as.textbook.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.as.textbook.entity.Book;
import com.as.textbook.entity.Selection;
import com.as.textbook.mapper.BookMapper;
import com.as.textbook.mapper.SelectionMapper;
import com.as.textbook.service.SelectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * SelectionService 实现类
 */
@Service
@Transactional
public class SelectionServiceImpl implements SelectionService {

    @Autowired
    private SelectionMapper selectionMapper;

    @Autowired
    private BookMapper bookMapper;

    @Override
    public boolean submit(Integer userId, Integer bookId, Integer num) {
        // 1. 校验图书是否存在、是否在架、库存是否充足
        Book book = bookMapper.findById(bookId);
        if (book == null || book.getStatus() == null || book.getStatus() != 1) {
            return false;
        }
        if (num == null || num <= 0 || book.getNum() < num) {
            return false;
        }

        // 2. 扣减库存（WHERE num >= #{num} 防止并发超扣）
        int rows = bookMapper.updateNum(bookId, num);
        if (rows <= 0) {
            return false;
        }

        // 3. 生成征订记录（与扣库存处于同一事务，失败一起回滚）
        Selection selection = new Selection();
        selection.setUserId(userId);
        selection.setBookId(bookId);
        selection.setNum(num);
        selection.setStatus(Selection.STATUS_PENDING);
        return selectionMapper.insert(selection) > 0;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Selection> findByUserId(Integer userId) {
        return selectionMapper.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public PageInfo<Selection> findAll(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Selection> list = selectionMapper.findAll();
        return new PageInfo<>(list);
    }

    @Override
    public boolean cancel(Integer selectionId, Integer userId) {
        Selection selection = selectionMapper.findById(selectionId);
        // 校验：记录存在、是本人提交、状态为待处理
        if (selection == null
                || !selection.getUserId().equals(userId)
                || !Selection.STATUS_PENDING.equals(selection.getStatus())) {
            return false;
        }

        // 恢复图书库存
        bookMapper.restoreNum(selection.getBookId(), selection.getNum());

        // 更新记录状态为已撤销
        return selectionMapper.updateStatus(selectionId, Selection.STATUS_CANCELLED) > 0;
    }

    @Override
    public boolean complete(Integer selectionId) {
        Selection selection = selectionMapper.findById(selectionId);
        // 仅"待处理"状态可标记完成
        if (selection == null || !Selection.STATUS_PENDING.equals(selection.getStatus())) {
            return false;
        }
        return selectionMapper.updateStatus(selectionId, Selection.STATUS_DONE) > 0;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Selection> findRecent(int limit) {
        return selectionMapper.findRecent(limit);
    }

    @Override
    @Transactional(readOnly = true)
    public int countAll() {
        return selectionMapper.countAll();
    }

    @Override
    @Transactional(readOnly = true)
    public int countByStatus(String status) {
        return selectionMapper.countByStatus(status);
    }
}
