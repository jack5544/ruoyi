#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
修复 Quartz Mapper XML 文件中的 PostgreSQL 语法问题
"""

import os
import re

# 需要修改的目录
mapper_dirs = [
    r"F:\财务后台\RuoYi-Vue\ruoyi-quartz\src\main\resources\mapper\quartz",
    r"F:\财务后台\RuoYi-Vue\ruoyi-generator\src\main\resources\mapper\generator"
]

def fix_mapper_file(file_path):
    """修复单个 Mapper 文件"""
    print(f"Processing: {file_path}")

    with open(file_path, 'r', encoding='utf-8') as f:
        content = f.read()

    original_content = content

    # 1. 替换 sysdate() 为 CURRENT_TIMESTAMP
    content = content.replace('sysdate()', 'CURRENT_TIMESTAMP')

    # 2. 替换反引号为双引号
    content = content.replace('`', '"')

    # 3. 替换 ifnull 为 COALESCE
    content = re.sub(r'ifnull\(([^,]+),([^)]+)\)', r'COALESCE(\1,\2)', content)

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
    fixed_count = 0
    total_count = 0

    for mapper_dir in mapper_dirs:
        if not os.path.exists(mapper_dir):
            print(f"Skip: Directory not found {mapper_dir}")
            continue

        print(f"\nProcessing directory: {mapper_dir}")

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
