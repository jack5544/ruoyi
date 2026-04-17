#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""
MySQL to PostgreSQL SQL Converter for RuoYi Framework - Enhanced Version
将若依框架的MySQL SQL脚本转换为PostgreSQL版本 - 增强版
"""

import re

def convert_mysql_to_postgresql_enhanced(input_file, output_file):
    """增强版MySQL到PostgreSQL转换"""

    with open(input_file, 'r', encoding='utf-8') as f:
        content = f.read()

    # 保存原始内容用于提取信息
    original_content = content

    # 1. 提取表注释
    table_pattern = r'CREATE\s+TABLE\s+(\w+)\s*\((.*?)\)\s*(?:ENGINE\s*=\s*\w+)?(?:AUTO_INCREMENT\s*=\s*\d+)?(?:DEFAULT\s+CHARSET\s*=\s*\w+)?(?:COMMENT\s*=\s*[\'"]([^\'"]+)[\'"])?'
    tables = re.findall(table_pattern, original_content, flags=re.IGNORECASE | re.DOTALL)

    # 2. 提取字段注释
    field_comment_pattern = r'(\w+)\s+[^,]+?\s+COMMENT\s+[\'"]([^\'"]+)[\'"]'

    # 3. 提取索引定义
    index_pattern = r'KEY\s+(\w+)\s*\(([^)]+)\)'
    unique_pattern = r'UNIQUE\s*\(([^)]+)\)'

    # 4. 提取外键定义
    foreign_key_pattern = r'FOREIGN\s+KEY\s*\(([^)]+)\)\s+REFERENCES\s+(\w+)\s*\(([^)]+)\)'

    # 开始转换
    # 移除MySQL特有语法
    content = re.sub(r'\s*ENGINE\s*=\s*\w+', '', content, flags=re.IGNORECASE)
    content = re.sub(r'\s*AUTO_INCREMENT\s*=\s*\d+', '', content, flags=re.IGNORECASE)
    content = re.sub(r'\s*DEFAULT\s+CHARSET\s*=\s*\w+', '', content, flags=re.IGNORECASE)
    content = re.sub(r'\s*CHARACTER\s+SET\s*=\s*\w+', '', content, flags=re.IGNORECASE)
    content = re.sub(r'\s*COLLATE\s*=\s*\w+', '', content, flags=re.IGNORECASE)

    # 转换数据类型
    content = re.sub(r'BIGINT\(\d+\)', 'BIGINT', content, flags=re.IGNORECASE)
    content = re.sub(r'INT\(\d+\)', 'INTEGER', content, flags=re.IGNORECASE)
    content = re.sub(r'\bDATETIME\b', 'TIMESTAMP', content, flags=re.IGNORECASE)
    content = re.sub(r'\bLONGTEXT\b', 'TEXT', content, flags=re.IGNORECASE)
    content = re.sub(r'\bLONGBLOB\b', 'BYTEA', content, flags=re.IGNORECASE)
    content = re.sub(r'\bBLOB\b', 'BYTEA', content, flags=re.IGNORECASE)
    content = re.sub(r'TINYINT\(\d+\)', 'SMALLINT', content, flags=re.IGNORECASE)
    content = re.sub(r'SMALLINT\(\d+\)', 'SMALLINT', content, flags=re.IGNORECASE)

    # 转换AUTO_INCREMENT
    content = re.sub(r'(\w+)\s+BIGINT\s+NOT\s+NULL\s+AUTO_INCREMENT',
                     r'\1           BIGSERIAL',
                     content, flags=re.IGNORECASE)
    content = re.sub(r'(\w+)\s+INTEGER\s+NOT\s+NULL\s+AUTO_INCREMENT',
                     r'\1       SERIAL',
                     content, flags=re.IGNORECASE)

    # 转换函数
    content = re.sub(r'\bSYSDATE\(\)', 'CURRENT_TIMESTAMP', content, flags=re.IGNORECASE)
    content = re.sub(r'\bNOW\(\)', 'CURRENT_TIMESTAMP', content, flags=re.IGNORECASE)

    # 移除字段注释(稍后用COMMENT ON COLUMN添加)
    content = re.sub(r'\s+COMMENT\s+[\'"][^\'"]*[\'"]', '', content, flags=re.IGNORECASE)

    # 移除表注释(稍后用COMMENT ON TABLE添加)
    content = re.sub(r'\)\s*COMMENT\s*=\s*[\'"][^\'"]+[\'"]', ')', content, flags=re.IGNORECASE)

    # 统一大小写
    content = re.sub(r'\bCREATE\s+TABLE\b', 'CREATE TABLE', content, flags=re.IGNORECASE)
    content = re.sub(r'\bDROP\s+TABLE\b', 'DROP TABLE', content, flags=re.IGNORECASE)
    content = re.sub(r'\bIF\s+EXISTS\b', 'IF EXISTS', content, flags=re.IGNORECASE)
    content = re.sub(r'\bINSERT\s+INTO\b', 'INSERT INTO', content, flags=re.IGNORECASE)
    content = re.sub(r'\bVALUES\b', 'VALUES', content, flags=re.IGNORECASE)
    content = re.sub(r'\bPRIMARY\s+KEY\b', 'PRIMARY KEY', content, flags=re.IGNORECASE)
    content = re.sub(r'\bFOREIGN\s+KEY\b', 'FOREIGN KEY', content, flags=re.IGNORECASE)
    content = re.sub(r'\bREFERENCES\b', 'REFERENCES', content, flags=re.IGNORECASE)

    # 写入输出文件
    with open(output_file, 'w', encoding='utf-8') as f:
        f.write("-- ========================================\n")
        f.write("-- PostgreSQL版本的若依框架数据库脚本\n")
        f.write("-- 从MySQL转换而来\n")
        f.write("-- 转换日期: 2026-02-20\n")
        f.write("-- ========================================\n\n")
        f.write(content)

        # 添加表和字段注释
        f.write("\n\n-- ========================================\n")
        f.write("-- 添加表和字段注释\n")
        f.write("-- ========================================\n\n")

        for table_match in re.finditer(table_pattern, original_content, flags=re.IGNORECASE | re.DOTALL):
            table_name = table_match.group(1)
            table_body = table_match.group(2)
            table_comment = table_match.group(3) if len(table_match.groups()) >= 3 else None

            # 添加表注释
            if table_comment:
                f.write(f"COMMENT ON TABLE {table_name} IS '{table_comment}';\n")

            # 添加字段注释
            for field_match in re.finditer(field_comment_pattern, table_body, flags=re.IGNORECASE):
                field_name = field_match.group(1)
                field_comment = field_match.group(2)
                f.write(f"COMMENT ON COLUMN {table_name}.{field_name} IS '{field_comment}';\n")

            f.write("\n")

        # 添加索引
        f.write("\n-- ========================================\n")
        f.write("-- 添加索引\n")
        f.write("-- ========================================\n\n")

        for table_match in re.finditer(table_pattern, original_content, flags=re.IGNORECASE | re.DOTALL):
            table_name = table_match.group(1)
            table_body = table_match.group(2)

            # 提取索引
            for idx_match in re.finditer(index_pattern, table_body, flags=re.IGNORECASE):
                idx_name = idx_match.group(1)
                idx_columns = idx_match.group(2).strip()
                f.write(f"CREATE INDEX {idx_name} ON {table_name} ({idx_columns});\n")

        # 添加序列起始值设置
        f.write("\n\n-- ========================================\n")
        f.write("-- 设置序列起始值\n")
        f.write("-- ========================================\n\n")

        # 查找所有使用BIGSERIAL/SERIAL的表
        auto_inc_pattern = r'CREATE\s+TABLE\s+(\w+)\s*\([^;]*?(\w+)\s+(?:BIG)?SERIAL'
        for match in re.finditer(auto_inc_pattern, content, flags=re.IGNORECASE | re.DOTALL):
            table_name = match.group(1)
            column_name = match.group(2)

            # 从原始MySQL脚本中查找AUTO_INCREMENT起始值
            auto_inc_value_pattern = rf'CREATE\s+TABLE\s+{table_name}\s*\([^;]*?\)\s*(?:ENGINE\s*=\s*\w+)?(?:AUTO_INCREMENT\s*=\s*(\d+))?'
            value_match = re.search(auto_inc_value_pattern, original_content, flags=re.IGNORECASE | re.DOTALL)

            if value_match and value_match.group(1):
                start_value = value_match.group(1)
                f.write(f"ALTER SEQUENCE {table_name}_{column_name}_seq RESTART WITH {start_value};\n")

        f.write("\n\nCOMMIT;\n")

    print(f"增强版转换完成!")
    print(f"输入文件: {input_file}")
    print(f"输出文件: {output_file}")

if __name__ == "__main__":
    # 转换主SQL文件
    convert_mysql_to_postgresql_enhanced(
        r"F:\财务后台\RuoYi-Vue\sql\ry_20250522.sql",
        r"F:\财务后台\RuoYi-Vue\sql\ry_20250522_postgresql.sql"
    )

    # 转换quartz SQL文件
    convert_mysql_to_postgresql_enhanced(
        r"F:\财务后台\RuoYi-Vue\sql\quartz.sql",
        r"F:\财务后台\RuoYi-Vue\sql\quartz_postgresql.sql"
    )

    print("\n所有文件转换完成!")
