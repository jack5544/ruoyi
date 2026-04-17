#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""
MySQL to PostgreSQL SQL Converter for RuoYi Framework
将若依框架的MySQL SQL脚本转换为PostgreSQL版本
"""

import re

def convert_mysql_to_postgresql(input_file, output_file):
    """转换MySQL SQL到PostgreSQL SQL"""

    with open(input_file, 'r', encoding='utf-8') as f:
        content = f.read()

    # 1. 转换表删除语句 - 保持不变
    # drop table if exists 在PostgreSQL中也支持

    # 2. 转换CREATE TABLE语句
    # 移除engine=innodb和charset相关
    content = re.sub(r'\s*engine\s*=\s*innodb', '', content, flags=re.IGNORECASE)
    content = re.sub(r'\s*auto_increment\s*=\s*\d+', '', content, flags=re.IGNORECASE)
    content = re.sub(r'\s*default\s+charset\s*=\s*\w+', '', content, flags=re.IGNORECASE)
    content = re.sub(r'\s*character\s+set\s*=\s*\w+', '', content, flags=re.IGNORECASE)
    content = re.sub(r'\s*collate\s*=\s*\w+', '', content, flags=re.IGNORECASE)

    # 3. 转换数据类型
    # bigint(20) -> bigint
    content = re.sub(r'bigint\(\d+\)', 'BIGINT', content, flags=re.IGNORECASE)
    # int(n) -> integer
    content = re.sub(r'\bint\(\d+\)', 'INTEGER', content, flags=re.IGNORECASE)
    # datetime -> timestamp
    content = re.sub(r'\bdatetime\b', 'TIMESTAMP', content, flags=re.IGNORECASE)
    # longtext -> text
    content = re.sub(r'\blongtext\b', 'TEXT', content, flags=re.IGNORECASE)
    # longblob -> bytea
    content = re.sub(r'\blongblob\b', 'BYTEA', content, flags=re.IGNORECASE)
    # blob -> bytea
    content = re.sub(r'\bblob\b', 'BYTEA', content, flags=re.IGNORECASE)
    # tinyint -> smallint
    content = re.sub(r'\btinyint\(\d+\)', 'SMALLINT', content, flags=re.IGNORECASE)
    # smallint(n) -> smallint
    content = re.sub(r'\bsmallint\(\d+\)', 'SMALLINT', content, flags=re.IGNORECASE)

    # 4. 转换AUTO_INCREMENT为SERIAL/BIGSERIAL
    # 这个需要更复杂的处理,因为需要识别主键字段
    # bigint auto_increment -> BIGSERIAL
    content = re.sub(r'(\w+)\s+bigint\s+not\s+null\s+auto_increment',
                     r'\1           BIGSERIAL       PRIMARY KEY',
                     content, flags=re.IGNORECASE)
    # int auto_increment -> SERIAL
    content = re.sub(r'(\w+)\s+integer\s+not\s+null\s+auto_increment',
                     r'\1       SERIAL          PRIMARY KEY',
                     content, flags=re.IGNORECASE)

    # 5. 转换函数
    # sysdate() -> CURRENT_TIMESTAMP
    content = re.sub(r'\bsysdate\(\)', 'CURRENT_TIMESTAMP', content, flags=re.IGNORECASE)
    # now() -> CURRENT_TIMESTAMP
    content = re.sub(r'\bnow\(\)', 'CURRENT_TIMESTAMP', content, flags=re.IGNORECASE)

    # 6. 转换COMMENT语法
    # 提取表注释
    table_comments = re.findall(r'create\s+table\s+(\w+)\s*\([^)]+\)\s*comment\s*=\s*[\'"]([^\'"]+)[\'"]',
                                content, flags=re.IGNORECASE | re.DOTALL)

    # 移除inline comment
    content = re.sub(r'\s*comment\s+[\'"][^\'"]*[\'"]', '', content, flags=re.IGNORECASE)

    # 7. 转换primary key定义
    # 如果已经在字段定义中有PRIMARY KEY,则移除单独的primary key行
    content = re.sub(r',\s*primary\s+key\s*\([^)]+\)', '', content, flags=re.IGNORECASE)

    # 8. 转换key/index定义为CREATE INDEX
    # 暂时移除,稍后单独处理
    content = re.sub(r',\s*key\s+\w+\s*\([^)]+\)', '', content, flags=re.IGNORECASE)
    content = re.sub(r',\s*unique\s*\([^)]+\)', '', content, flags=re.IGNORECASE)

    # 9. 大小写统一
    content = re.sub(r'\bcreate\s+table\b', 'CREATE TABLE', content, flags=re.IGNORECASE)
    content = re.sub(r'\bdrop\s+table\b', 'DROP TABLE', content, flags=re.IGNORECASE)
    content = re.sub(r'\binsert\s+into\b', 'INSERT INTO', content, flags=re.IGNORECASE)
    content = re.sub(r'\bvalues\b', 'VALUES', content, flags=re.IGNORECASE)
    content = re.sub(r'\bdefault\b', 'DEFAULT', content, flags=re.IGNORECASE)
    content = re.sub(r'\bnot\s+null\b', 'NOT NULL', content, flags=re.IGNORECASE)
    content = re.sub(r'\bnull\b', 'NULL', content, flags=re.IGNORECASE)

    # 10. 添加表注释
    comment_sql = "\n\n-- 添加表注释\n"
    for table_name, comment in table_comments:
        comment_sql += f"COMMENT ON TABLE {table_name} IS '{comment}';\n"

    # 11. 添加commit
    if 'commit' not in content.lower():
        content += "\n\nCOMMIT;\n"
    else:
        content = re.sub(r'\bcommit\b', 'COMMIT', content, flags=re.IGNORECASE)

    # 写入输出文件
    with open(output_file, 'w', encoding='utf-8') as f:
        f.write("-- PostgreSQL版本的若依框架数据库脚本\n")
        f.write("-- 从MySQL自动转换而来\n")
        f.write("-- 转换日期: 2026-02-20\n\n")
        f.write(content)
        f.write(comment_sql)

    print(f"转换完成!")
    print(f"输入文件: {input_file}")
    print(f"输出文件: {output_file}")

if __name__ == "__main__":
    # 转换主SQL文件
    convert_mysql_to_postgresql(
        r"F:\财务后台\RuoYi-Vue\sql\ry_20250522.sql",
        r"F:\财务后台\RuoYi-Vue\sql\ry_20250522_postgresql_auto.sql"
    )

    # 转换quartz SQL文件
    convert_mysql_to_postgresql(
        r"F:\财务后台\RuoYi-Vue\sql\quartz.sql",
        r"F:\财务后台\RuoYi-Vue\sql\quartz_postgresql_auto.sql"
    )
