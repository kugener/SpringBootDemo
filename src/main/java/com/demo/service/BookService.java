package com.demo.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.demo.dto.BookDTO;
import com.demo.entity.Book;
import com.demo.repository.BookMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

/**
 * 💼 Service 层 —— 业务逻辑层
 * 
 * 这里是整个系统的核心！所有的业务逻辑都在这里处理。
 * 
 * 什么是业务逻辑？举例：
 * - 新增图书前检查 ISBN 是否已存在
 * - 借书时检查库存是否大于0
 * - 删除图书时可能是"软删除"而不是真删
 * - 价格需要做一些业务计算
 * 
 * 继承 ServiceImpl<BookMapper, Book> 后自动拥有：
 *   save(entity) / updateById(entity) / removeById(id) / list() 等方法
 * 
 * @Service 注解告诉 Spring：这是一个业务服务类，需要被 Spring 管理
 * @Transactional 确保多个数据库操作要么全部成功，要么全部回滚
 */
@Service
public class BookService extends ServiceImpl<BookMapper, Book> {

    /**
     * 分页查询所有图书
     * 
     * @param pageNum  当前页码
     * @param pageSize 每页数量
     * @return 分页结果
     */
    public IPage<Book> findAll(int pageNum, int pageSize) {
        // 创建分页对象
        Page<Book> page = new Page<>(pageNum, pageSize);
        // 按创建时间倒序排列（最新的在前面）
        LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Book::getCreateTime);
        // 执行分页查询
        return this.page(page, wrapper);
    }

    /**
     * 根据分类查询图书
     * 
     * @param category 分类名称
     * @return 该分类下的所有图书
     */
    public IPage<Book> findByCategory(String category, int pageNum, int pageSize) {
        Page<Book> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
        // eq 表示 "等于"
        wrapper.eq(Book::getCategory, category);
        wrapper.orderByDesc(Book::getCreateTime);
        return this.page(page, wrapper);
    }

    /**
     * 根据书名模糊搜索
     * 
     * @param keyword 搜索关键词
     * @return 匹配的图书列表
     */
    public IPage<Book> searchByTitle(String keyword, int pageNum, int pageSize) {
        Page<Book> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
        // like 表示 "模糊匹配" → SQL: WHERE title LIKE '%keyword%'
        wrapper.like(StringUtils.hasText(keyword), Book::getTitle, keyword);
        wrapper.orderByDesc(Book::getCreateTime);
        return this.page(page, wrapper);
    }

    /**
     * 新增图书（带业务校验）
     * 
     * @param dto 前端传来的图书信息
     * @return 新增后的图书实体
     * @throws RuntimeException 如果 ISBN 已存在
     */
    @Transactional  // 事务注解：如果过程中出错，所有操作回滚
    public Book addBook(BookDTO dto) {
        // 业务校验：ISBN 是否已存在
        LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Book::getIsbn, dto.getIsbn());
        if (this.count(wrapper) > 0) {
            throw new RuntimeException("ISBN " + dto.getIsbn() + " 已存在，不能重复添加！");
        }

        // 校验库存不能为负数
        if (dto.getStock() < 0) {
            throw new RuntimeException("库存不能为负数！");
        }

        // DTO → Entity 转换
        Book book = convertToEntity(dto);

        // 保存到数据库
        this.save(book);
        return book;
    }

    /**
     * 更新图书信息
     * 
     * @param id  图书ID
     * @param dto 新的图书信息
     * @return 更新后的图书实体
     */
    @Transactional
    public Book updateBook(Long id, BookDTO dto) {
        // 校验图书是否存在
        Book existing = this.getById(id);
        if (existing == null) {
            throw new RuntimeException("图书不存在，ID: " + id);
        }

        // 如果修改了 ISBN，检查新 ISBN 是否与其他图书冲突
        if (!existing.getIsbn().equals(dto.getIsbn())) {
            LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Book::getIsbn, dto.getIsbn());
            if (this.count(wrapper) > 0) {
                throw new RuntimeException("ISBN " + dto.getIsbn() + " 已被其他图书使用！");
            }
        }

        // DTO → Entity 转换（保留原有 ID）
        Book book = convertToEntity(dto);
        book.setId(id);

        // 更新到数据库
        this.updateById(book);
        return this.getById(id); // 返回最新的数据
    }

    /**
     * 删除图书（逻辑删除）
     * @TableLogic 注解会让 MyBatis-Plus 自动执行 UPDATE deleted=1 而不是 DELETE
     */
    @Transactional
    public void deleteBook(Long id) {
        Book existing = this.getById(id);
        if (existing == null) {
            throw new RuntimeException("图书不存在，ID: " + id);
        }
        // 逻辑删除（将 deleted 字段设为 1）
        this.removeById(id);
    }

    /**
     * DTO → Entity 转换工具方法
     * 实际项目中可以用 MapStruct 等工具自动转换
     */
    private Book convertToEntity(BookDTO dto) {
        return Book.builder()
                .title(dto.getTitle())
                .author(dto.getAuthor())
                .isbn(dto.getIsbn())
                .category(dto.getCategory())
                .price(dto.getPrice())
                .stock(dto.getStock())
                .publishDate(dto.getPublishDate())
                .build();
    }
}