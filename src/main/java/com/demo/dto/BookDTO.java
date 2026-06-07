package com.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 📨 DTO（Data Transfer Object）—— 数据传输对象
 * 
 * 为什么需要 DTO？
 * 1. 前端只需要部分字段（不暴露 deleted、createTime 等内部字段）
 * 2. 参数校验（@NotNull、@NotBlank 等）
 * 3. 前端和数据库字段名可能不同（前端用驼峰，数据库用下划线）
 * 
 * 核心校验注解：
 * @NotNull   —— 不能为 null（适用于所有类型）
 * @NotBlank  —— 不能为 null 且不能是空字符串（适用于 String）
 * @NotEmpty  —— 不能为 null 且不能为空集合/字符串
 * @Size      —— 字符串长度限制
 * @Min/@Max  —— 数值范围
 * @Pattern   —— 正则匹配
 */
@Data
@Schema(description = "图书信息 DTO")
public class BookDTO {

    @Schema(description = "图书ID（新增时不传，更新时必传）")
    private Long id;

    @NotBlank(message = "书名不能为空")
    @Size(max = 200, message = "书名不能超过200个字符")
    @Schema(description = "书名", example = "Java编程思想")
    private String title;

    @NotBlank(message = "作者不能为空")
    @Size(max = 100, message = "作者名不能超过100个字符")
    @Schema(description = "作者", example = "Bruce Eckel")
    private String author;

    @NotBlank(message = "ISBN不能为空")
    @Pattern(regexp = "^\\d{10}(\\d{3})?$", message = "ISBN格式不正确（10位或13位数字）")
    @Schema(description = "ISBN编号", example = "9787111213826")
    private String isbn;

    @NotBlank(message = "分类不能为空")
    @Schema(description = "图书分类", example = "计算机")
    private String category;

    @NotNull(message = "价格不能为空")
    @DecimalMin(value = "0.01", message = "价格必须大于0")
    @DecimalMax(value = "99999.99", message = "价格不能超过99999.99")
    @Schema(description = "价格", example = "108.00")
    private BigDecimal price;

    @NotNull(message = "库存不能为空")
    @Min(value = 0, message = "库存不能为负数")
    @Max(value = 99999, message = "库存不能超过99999")
    @Schema(description = "库存数量", example = "50")
    private Integer stock;

    @Schema(description = "出版日期", example = "2024-01-15")
    private LocalDate publishDate;
}