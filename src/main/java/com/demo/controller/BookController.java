package com.demo.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.demo.dto.BookDTO;
import com.demo.entity.Book;
import com.demo.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 📡 Controller 层 —— REST API 控制器
 * 
 * 这是系统的大门！所有前端请求都先到这里。
 * 
 * 核心注解：
 * @RestController  = @Controller + @ResponseBody（方法返回值自动序列化为 JSON）
 * @RequestMapping  —— 统一 URL 前缀
 * @GetMapping       —— 处理 HTTP GET 请求（查询）
 * @PostMapping      —— 处理 HTTP POST 请求（新增）
 * @PutMapping       —— 处理 HTTP PUT 请求（更新）
 * @DeleteMapping    —— 处理 HTTP DELETE 请求（删除）
 * @PathVariable     —— 从 URL 路径中获取参数，如 /books/{id}
 * @RequestParam     —— 从 URL 查询参数中获取，如 ?page=1&size=10
 * @RequestBody      —— 从 HTTP 请求体中获取 JSON 数据
 * @Valid            —— 触发参数校验（DTO 中的 @NotBlank 等注解生效）
 * 
 * RESTful 命名规范：
 * GET    /api/books       —— 查询列表
 * GET    /api/books/{id}  —— 查询单个
 * POST   /api/books       —— 新增
 * PUT    /api/books/{id}  —— 更新
 * DELETE /api/books/{id}  —— 删除
 */
@Tag(name = "图书管理", description = "图书的增删改查接口")
@RestController
@RequestMapping("/api/books")
public class BookController {

    /**
     * @Autowired —— 依赖注入
     * Spring 会自动创建 BookService 的实例并注入到这里
     * 你不需要 new BookService()，Spring 帮你管理对象的生命周期
     * 
     * 这就是 IoC（控制反转）的核心思想：
     * 你不需要自己创建对象，Spring 帮你创建并注入。
     */
    @Autowired
    private BookService bookService;

    /**
     * 查询所有图书（支持分页）
     * URL 示例：GET /api/books?page=1&size=10
     */
    @Operation(summary = "分页查询图书列表")
    @GetMapping
    public Map<String, Object> listBooks(
            @Parameter(description = "页码", example = "1")
            @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "每页数量", example = "10")
            @RequestParam(defaultValue = "10") int size) {

        IPage<Book> result = bookService.findAll(page, size);

        // 封装统一响应格式
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "查询成功");

        response.put("data", result.getRecords());     // 当前页数据
        response.put("total", result.getTotal());       // 总记录数
        response.put("page", result.getCurrent());      // 当前页码
        response.put("pages", result.getPages());       // 总页数
        return response;
    }

    /**
     * 根据 ID 查询单本图书
     * URL 示例：GET /api/books/1
     */
    @Operation(summary = "根据ID查询图书")
    @GetMapping("/{id}")
    public Map<String, Object> getBook(
            @Parameter(description = "图书ID", example = "1")
            @PathVariable Long id) {

        Book book = bookService.getById(id);
        Map<String, Object> response = new HashMap<>();

        if (book == null) {
            response.put("code", 404);
            response.put("message", "图书不存在，ID: " + id);
            return response;
        }

        response.put("code", 200);
        response.put("message", "查询成功");
        response.put("data", book);
        return response;
    }

    /**
     * 按分类查询
     * URL 示例：GET /api/books/category/计算机?page=1&size=10
     */
    @Operation(summary = "按分类查询图书")
    @GetMapping("/category/{category}")
    public Map<String, Object> getByCategory(
            @Parameter(description = "分类名称", example = "计算机")
            @PathVariable String category,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "10") int size) {

        IPage<Book> result = bookService.findByCategory(category, page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "查询成功");
        response.put("data", result.getRecords());
        response.put("total", result.getTotal());
        return response;
    }

    /**
     * 书名模糊搜索
     * URL 示例：GET /api/books/search?keyword=Java
     */
    @Operation(summary = "书名模糊搜索")
    @GetMapping("/search")
    public Map<String, Object> searchBooks(
            @Parameter(description = "搜索关键词", example = "Java")
            @RequestParam String keyword,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "10") int size) {

        IPage<Book> result = bookService.searchByTitle(keyword, page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "查询成功");
        response.put("data", result.getRecords());
        response.put("total", result.getTotal());
        return response;
    }

    /**
     * 新增图书
     * URL 示例：POST /api/books
     * 请求体：{"title":"...","author":"...","isbn":"...","price":108.00,...}
     * 
     * @Valid 注解会触发 DTO 中的校验规则
     * 如果校验失败，Spring 会自动返回 400 错误
     */
    @Operation(summary = "新增图书")
    @PostMapping
    public Map<String, Object> addBook(
            @Parameter(description = "图书信息")
            @Valid @RequestBody BookDTO dto) {

        Book book = bookService.addBook(dto);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "新增成功");
        response.put("data", book);
        return response;
    }

    /**
     * 更新图书
     * URL 示例：PUT /api/books/1
     */
    @Operation(summary = "更新图书信息")
    @PutMapping("/{id}")
    public Map<String, Object> updateBook(
            @Parameter(description = "图书ID") @PathVariable Long id,
            @Parameter(description = "新的图书信息")
            @Valid @RequestBody BookDTO dto) {

        Book book = bookService.updateBook(id, dto);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "更新成功");
        response.put("data", book);
        return response;
    }

    /**
     * 删除图书（逻辑删除）
     * URL 示例：DELETE /api/books/1
     */
    @Operation(summary = "删除图书（逻辑删除）")
    @DeleteMapping("/{id}")
    public Map<String, Object> deleteBook(
            @Parameter(description = "图书ID") @PathVariable Long id) {

        bookService.deleteBook(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "删除成功");
        return response;
    }
}