#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
修复 MyBatis Mapper XML 文件中的 PostgreSQL 语法问题
"""

import os
import re

# 需要修改的目录
mapper_dir = r"F:\财务后台\RuoYi-Vue\ruoyi-system\src\main\resources\mapper\system"

def fix_mapper_file(file_path):
    """修复单个 Mapper 文件"""
    print(f"处理文件: {file_path}")

    with open(file_path, 'r', encoding='utf-8') as f:
        content = f.read()

    original_content = content

    # 1. 替换 sysdate() 为 CURRENT_TIMESTAMP
    content = content.replace('sysdate()', 'CURRENT_TIMESTAMP')

    # 2. 替换反引号为双引号 (只替换字段名的反引号)
    # 匹配 m.`字段名` 或 t.`字段名` 这样的模式
    content = re.sub(r'([a-zA-Z_]\.)(`[a-zA-Z_]+`)', r'\1"\2"', content)
    content = content.replace('`', '"')

    # 3. 替换 ifnull 为 COALESCE (PostgreSQL 函数)
    content = re.sub(r'ifnull\(([^,]+),([^)]+)\)', r'COALESCE(\1,\2)', content)

    # 4. 替换 concat 函数 (如果有的话)
    # MySQL: concat(a, b, c)
    # PostgreSQL: a || b || c 或 concat(a, b, c) 都支持，保持不变

    if content != original_content:
        with open(file_path, 'w', encoding='utf-8') as f:
            f.write(content)
        print(f"  [OK] Fixed")
        return True
    else:
        print(f"  [SKIP] No changes needed")
        return False

def main():
    """主函数"""
    if not os.path.exists(mapper_dir):
        print(f"错误: 目录不存在 {mapper_dir}")
        return

    fixed_count = 0
    total_count = 0

    # 遍历所有 XML 文件
    for filename in os.listdir(mapper_dir):
        if filename.endswith('.xml'):
            total_count += 1
            file_path = os.path.join(mapper_dir, filename)
            if fix_mapper_file(file_path):
                fixed_count += 1

    print(f"\nDone! Processed {total_count} files, fixed {fixed_count} files")

if __name__ == '__main__':
    main()
