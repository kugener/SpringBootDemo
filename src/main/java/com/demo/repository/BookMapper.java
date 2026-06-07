package com.demo.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.demo.entity.Book;
import org.apache.ibatis.annotations.Mapper;

/**
 * 🗄️ Mapper 接口 —— 数据访问层
 * 
 * 这就是 MyBatis-Plus 最强大的地方：
 * 继承了 BaseMapper<Book> 之后，自动拥有以下方法，无需写一行 SQL：
 * 
 *   insert(Book)          —— 新增
 *   deleteById(id)        —— 根据ID删除
 *   updateById(Book)      —— 根据ID更新
 *   selectById(id)        —— 根据ID查询
 *   selectList(wrapper)   —— 条件查询列表
 *   selectPage(page, wrapper) —— 分页查询
 * 
 * 如果需要复杂 SQL，可以：
 * 1. 在这里定义方法
 * 2. 在 resources/mapper/BookMapper.xml 中写 SQL
 * 3. 或用 @Select/@Update 等注解直接写在方法上
 * 
 * @Mapper 注解告诉 Spring：这是一个 MyBatis 的 Mapper，帮我管理它。
 */
@Mapper
public interface BookMapper extends BaseMapper<Book> {

    // 所有基础 CRUD 方法都由 BaseMapper 提供了
    // 如果需要自定义查询，在这里添加方法签名即可
    // 例如：
    // List<Book> selectByCategory(@Param("category") String category);
}