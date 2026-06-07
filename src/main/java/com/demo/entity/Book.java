package com.demo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 📦 实体类 —— 映射数据库的 book 表
 * 
 * 每一行数据库记录，在 Java 中就是一个 Book 对象。
 * 
 * 核心注解说明：
 * @TableName  —— 指定对应哪张数据库表
 * @TableId    —— 标记主键字段
 * @TableField —— 标记普通字段（名字不一致时需要指定）
 * @TableLogic —— 逻辑删除标记（0=未删除, 1=已删除）
 * 
 * Lombok 注解说明：
 * @Data          —— 自动生成 getter/setter/toString/equals/hashCode
 * @Builder       —— 建造者模式，方便创建对象
 * @NoArgsConstructor —— 无参构造器（MyBatis-Plus 需要）
 * @AllArgsConstructor —— 全参构造器
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("book")
public class Book {

    /**
     * 图书ID（主键，自增）
     * IdType.AUTO 表示由数据库自动生成（AUTO_INCREMENT）
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 书名 */
    private String title;

    /** 作者 */
    private String author;

    /** ISBN编号（国际标准书号） */
    private String isbn;

    /** 分类（如：计算机/文学/历史） */
    private String category;

    /** 价格 */
    private BigDecimal price;

    /** 库存数量 */
    private Integer stock;

    /** 出版日期 */
    private LocalDate publishDate;

    /** 逻辑删除标记：0=正常, 1=已删除 */
    @TableLogic
    private Integer deleted;

    /** 创建时间（数据库自动填充） */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 更新时间（数据库自动填充） */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}