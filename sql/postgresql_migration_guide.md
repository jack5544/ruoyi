# MySQL转PostgreSQL迁移指南

## 主要SQL语法差异

### 1. 数据类型差异
- `bigint(20)` → `bigint`
- `int(4)` → `integer`
- `varchar(50)` → `varchar(50)` (相同)
- `char(1)` → `char(1)` (相同)
- `datetime` → `timestamp`
- `longtext` → `text`
- `longblob` → `bytea`

### 2. 自增主键
MySQL:
```sql
id bigint(20) NOT NULL AUTO_INCREMENT
```

PostgreSQL:
```sql
id bigserial NOT NULL
-- 或者
id bigint NOT NULL DEFAULT nextval('table_name_id_seq')
```

### 3. 引擎和字符集
MySQL:
```sql
ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表'
```

PostgreSQL:
```sql
-- 不需要指定引擎，注释使用COMMENT ON
COMMENT ON TABLE sys_user IS '用户表';
COMMENT ON COLUMN sys_user.user_id IS '用户ID';
```

### 4. 函数差异
- `sysdate()` → `now()` 或 `current_timestamp`
- `concat()` → `||` 或 `concat()`
- `ifnull(a, b)` → `coalesce(a, b)`
- `find_in_set()` → `= ANY(string_to_array())`

### 5. 字符串比较
- PostgreSQL区分大小写，需要使用 `ILIKE` 代替 `LIKE` 进行不区分大小写的匹配

### 6. 分页
MySQL:
```sql
LIMIT 10 OFFSET 0
```

PostgreSQL (相同):
```sql
LIMIT 10 OFFSET 0
```

## 转换示例

### MySQL建表语句:
```sql
CREATE TABLE sys_user (
  user_id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  user_name varchar(30) NOT NULL COMMENT '用户账号',
  create_time datetime COMMENT '创建时间',
  PRIMARY KEY (user_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='用户信息表';
```

### PostgreSQL建表语句:
```sql
CREATE TABLE sys_user (
  user_id bigserial NOT NULL,
  user_name varchar(30) NOT NULL,
  create_time timestamp,
  PRIMARY KEY (user_id)
);

COMMENT ON TABLE sys_user IS '用户信息表';
COMMENT ON COLUMN sys_user.user_id IS '用户ID';
COMMENT ON COLUMN sys_user.user_name IS '用户账号';
COMMENT ON COLUMN sys_user.create_time IS '创建时间';

-- 设置序列起始值
ALTER SEQUENCE sys_user_user_id_seq RESTART WITH 100;
```

## 推荐工具

1. **手动转换**: 适合小型项目
2. **使用转换工具**:
   - pgLoader (自动迁移工具)
   - MySQL Workbench + PostgreSQL Migration Wizard
3. **在线转换**: SQLines (https://www.sqlines.com/online)

## 注意事项

1. 若依官方提供了Oracle版本，但没有官方PostgreSQL版本
2. 需要检查所有Mapper.xml中的SQL语句
3. 代码生成器需要适配PostgreSQL的元数据查询
4. 建议先在测试环境验证所有功能
