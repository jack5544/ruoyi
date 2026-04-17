# 若依框架 PostgreSQL 数据库脚本

本目录包含从MySQL转换为PostgreSQL的若依框架数据库脚本。

## 文件说明

### 主要文件
1. **ry_20250522_postgresql.sql** - 主要的系统表和数据(PostgreSQL版本)
2. **quartz_postgresql.sql** - 定时任务表(PostgreSQL版本)
3. **postgresql_补充脚本.sql** - 补充脚本(注释、索引、序列设置)

### 原始MySQL文件
- ry_20250522.sql - 原始MySQL脚本
- quartz.sql - 原始Quartz MySQL脚本

### 转换工具
- convert_enhanced.py - MySQL到PostgreSQL的自动转换脚本

## 主要转换内容

### 1. 数据类型转换
- `bigint(20)` → `BIGINT`
- `int(4)` → `INTEGER`
- `datetime` → `TIMESTAMP`
- `longtext` → `TEXT`
- `longblob` → `BYTEA`
- `blob` → `BYTEA`
- `tinyint(1)` → `SMALLINT`

### 2. 自增主键转换
- `bigint AUTO_INCREMENT` → `BIGSERIAL`
- `int AUTO_INCREMENT` → `SERIAL`

### 3. 函数转换
- `sysdate()` → `CURRENT_TIMESTAMP`
- `now()` → `CURRENT_TIMESTAMP`

### 4. 语法转换
- 移除 `ENGINE=InnoDB`
- 移除 `DEFAULT CHARSET`
- 移除 `AUTO_INCREMENT=100` (改用 ALTER SEQUENCE)
- `COMMENT '注释'` → 使用 `COMMENT ON TABLE/COLUMN` 语句

## 使用方法

### 方法一:按顺序执行(推荐)

```bash
# 1. 连接到PostgreSQL数据库
psql -U postgres -d your_database

# 2. 执行主脚本
\i ry_20250522_postgresql.sql

# 3. 执行Quartz脚本
\i quartz_postgresql.sql

# 4. 执行补充脚本(添加注释和索引)
\i postgresql_补充脚本.sql
```

### 方法二:使用命令行

```bash
# 执行主脚本
psql -U postgres -d your_database -f ry_20250522_postgresql.sql

# 执行Quartz脚本
psql -U postgres -d your_database -f quartz_postgresql.sql

# 执行补充脚本
psql -U postgres -d your_database -f postgresql_补充脚本.sql
```

### 方法三:合并执行

```bash
# 合并所有脚本并执行
cat ry_20250522_postgresql.sql quartz_postgresql.sql postgresql_补充脚本.sql | psql -U postgres -d your_database
```

## 注意事项

1. **数据库版本**: 建议使用PostgreSQL 12或更高版本

2. **字符编码**: 确保数据库使用UTF-8编码
   ```sql
   CREATE DATABASE your_database
   WITH ENCODING 'UTF8'
   LC_COLLATE = 'zh_CN.UTF-8'
   LC_CTYPE = 'zh_CN.UTF-8';
   ```

3. **序列起始值**: 补充脚本中已设置序列起始值,确保与MySQL保持一致

4. **索引**: 主要的索引已在补充脚本中创建

5. **外键约束**: Quartz表中的外键约束已保留

6. **默认值**: 注意PostgreSQL中 `DEFAULT ''` 和 `DEFAULT NULL` 的区别

## 验证转换

执行脚本后,可以运行以下SQL验证:

```sql
-- 检查表数量
SELECT COUNT(*) FROM information_schema.tables
WHERE table_schema = 'public';

-- 检查数据
SELECT COUNT(*) FROM sys_user;
SELECT COUNT(*) FROM sys_menu;
SELECT COUNT(*) FROM sys_role;

-- 检查序列
SELECT * FROM information_schema.sequences
WHERE sequence_schema = 'public';

-- 检查注释
SELECT
    c.table_name,
    pgd.description
FROM pg_catalog.pg_statio_all_tables AS st
INNER JOIN pg_catalog.pg_description pgd ON (pgd.objoid = st.relid)
INNER JOIN information_schema.columns c ON (
    pgd.objsubid = c.ordinal_position AND
    c.table_schema = st.schemaname AND
    c.table_name = st.relname
)
WHERE st.schemaname = 'public'
LIMIT 10;
```

## 已知差异

1. **TINYINT**: MySQL的tinyint(1)在PostgreSQL中转换为SMALLINT
2. **BLOB**: MySQL的blob/longblob在PostgreSQL中转换为BYTEA
3. **自增**: PostgreSQL使用SERIAL/BIGSERIAL代替AUTO_INCREMENT
4. **注释**: PostgreSQL使用单独的COMMENT ON语句而不是inline注释

## 故障排除

### 问题1: 序列值冲突
如果插入数据时出现主键冲突,手动重置序列:
```sql
SELECT setval('sys_user_user_id_seq', (SELECT MAX(user_id) FROM sys_user));
```

### 问题2: 字符编码问题
确保客户端编码正确:
```sql
SET client_encoding = 'UTF8';
```

### 问题3: 时区问题
设置时区:
```sql
SET timezone = 'Asia/Shanghai';
```

## 转换脚本使用

如果需要重新转换或转换其他MySQL脚本:

```bash
python convert_enhanced.py
```

脚本会自动:
1. 转换数据类型
2. 转换AUTO_INCREMENT为SERIAL
3. 转换MySQL函数
4. 提取并生成COMMENT语句
5. 提取并生成索引语句
6. 设置序列起始值

## 技术支持

如有问题,请参考:
- PostgreSQL官方文档: https://www.postgresql.org/docs/
- 若依框架文档: http://doc.ruoyi.vip/

## 更新日志

- 2026-02-20: 初始版本,完成MySQL到PostgreSQL的转换
