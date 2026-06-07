-- ==================== 图书表建表语句 ====================
-- 启动时自动执行，如果表已存在则跳过
CREATE TABLE IF NOT EXISTS book (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '图书ID',
    title        VARCHAR(200)  NOT NULL COMMENT '书名',
    author       VARCHAR(100)  NOT NULL COMMENT '作者',
    isbn         VARCHAR(13)   NOT NULL COMMENT 'ISBN编号',
    category     VARCHAR(50)   NOT NULL COMMENT '分类',
    price        DECIMAL(10,2) NOT NULL COMMENT '价格',
    stock        INT           NOT NULL DEFAULT 0 COMMENT '库存数量',
    publish_date DATE          COMMENT '出版日期',
    deleted      TINYINT       NOT NULL DEFAULT 0 COMMENT '逻辑删除(0=正常,1=已删除)',
    create_time  TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time  TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间'
);

-- 创建索引，加速查询
CREATE INDEX IF NOT EXISTS idx_book_category ON book(category);
CREATE INDEX IF NOT EXISTS idx_book_isbn ON book(isbn);
CREATE INDEX IF NOT EXISTS idx_book_title ON book(title);