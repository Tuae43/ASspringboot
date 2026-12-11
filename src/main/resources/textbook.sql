-- ============================================================
-- 教材管理系统 数据库初始化脚本
-- 数据库：textbook
-- ============================================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS textbook
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_general_ci;

USE textbook;

-- 先关闭外键检查，保证脚本可重复执行（t_selections 有外键引用 t_users / t_books）
SET FOREIGN_KEY_CHECKS = 0;

-- ============================================================
-- 图书表 t_books
-- ============================================================
DROP TABLE IF EXISTS t_books;
CREATE TABLE t_books (
    id      INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键，自动增长',
    name    VARCHAR(100) NOT NULL COMMENT '书名',
    author  VARCHAR(50)  NOT NULL COMMENT '作者',
    press   VARCHAR(100) NOT NULL COMMENT '出版社',
    isbn    VARCHAR(20)  UNIQUE      COMMENT '书号（ISBN）',
    price   DECIMAL(8,2) NOT NULL    COMMENT '价格',
    num     INT          NOT NULL DEFAULT 0 COMMENT '库存数量',
    status  TINYINT      NOT NULL DEFAULT 1 COMMENT '图书状态：1=在架，0=下架'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书信息表';

-- ============================================================
-- 用户表 t_users
-- ============================================================
DROP TABLE IF EXISTS t_users;
CREATE TABLE t_users (
    id       INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键，自动增长',
    name     VARCHAR(50)  NOT NULL UNIQUE COMMENT '用户名（登录账号）',
    password VARCHAR(100) NOT NULL        COMMENT '密码',
    role     VARCHAR(20)  NOT NULL DEFAULT 'TEACHER' COMMENT '角色：ADMIN=教材科管理员，TEACHER=教师'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户信息表';

-- ============================================================
-- 选书征订记录表 t_selections
-- 记录教师提交的选书征订信息
-- ============================================================
DROP TABLE IF EXISTS t_selections;
CREATE TABLE t_selections (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键，自动增长',
    user_id     INT NOT NULL COMMENT '选书教师ID（关联 t_users.id）',
    book_id     INT NOT NULL COMMENT '图书ID（关联 t_books.id）',
    num         INT NOT NULL COMMENT '征订数量',
    status      VARCHAR(20) NOT NULL DEFAULT 'PENDING' COMMENT '状态：PENDING=待处理，DONE=已完成，CANCELLED=已撤销',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '提交时间',
    CONSTRAINT fk_sel_user FOREIGN KEY (user_id) REFERENCES t_users (id),
    CONSTRAINT fk_sel_book FOREIGN KEY (book_id) REFERENCES t_books (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='选书征订记录表';

-- ============================================================
-- 初始化测试数据
-- ============================================================

-- 初始化图书数据
INSERT INTO t_books (name, author, press, isbn, price, num, status) VALUES
('Java程序设计', '张三', '清华大学出版社', '9787302550821', 49.00, 100, 1),
('Spring Boot实战', '李四', '人民邮电出版社', '9787115477286', 79.00, 50,  1),
('数据结构与算法', '王五', '机械工业出版社', '9787111641247', 69.00, 80,  1),
('MySQL数据库技术', '赵六', '电子工业出版社', '9787121389474', 59.00, 60,  1),
('Web前端开发', '钱七', '高等教育出版社', '9787040521831', 45.00, 30,  1),
('Python基础教程', '孙八', '清华大学出版社', '9787302589010', 55.00, 70,  1),
('计算机网络原理', '周九', '人民邮电出版社', '9787115535399', 62.00, 40,  0);

-- 初始化用户数据（密码均为 123456，实际使用时应加密存储）
INSERT INTO t_users (name, password, role) VALUES
('admin',   '123456', 'ADMIN'),
('teacher1','123456', 'TEACHER'),
('teacher2','123456', 'TEACHER');

-- 初始化征订记录数据（user_id / book_id 需与上方数据对应）
INSERT INTO t_selections (user_id, book_id, num, status, create_time) VALUES
(2, 1, 30, 'DONE',    '2026-09-20 10:30:00'),
(2, 2, 20, 'PENDING', '2026-09-25 14:20:00'),
(3, 3, 25, 'PENDING', '2026-09-28 09:15:00'),
(3, 4, 15, 'CANCELLED', '2026-09-30 16:45:00');
