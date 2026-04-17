#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
修复 PostgreSQL 类型比较问题
将 char 类型字段与整数的比较改为与字符串比较
"""

import os
import re

# 需要修改的目录
mapper_dirs = [
    r"F:\财务后台\RuoYi-Vue\ruoyi-system\src\main\resources\mapper\system",
    r"F:\财务后台\RuoYi-Vue\ruoyi-quartz\src\main\resources\mapper\quartz",
    r"F:\财务后台\RuoYi-Vue\ruoyi-generator\src\main\resources\mapper\generator"
]

def fix_mapper_file(file_path):
    """修复单个 Mapper 文件"""
    print(f"Processing: {file_path}")

    with open(file_path, 'r', encoding='utf-8') as f:
        content = f.read()

    original_content = content

    # 修复 status = 0 -> status = '0'
    content = re.sub(r'\.status\s*=\s*0\b', r".status = '0'", content)

    # 修复 status = 1 -> status = '1'
    content = re.sub(r'\.status\s*=\s*1\b', r".status = '1'", content)

    # 修复 visible = 0 -> visible = '0'
    content = re.sub(r'\.visible\s*=\s*0\b', r".visible = '0'", content)

    # 修复 del_flag = 0 -> del_flag = '0'
    content = re.sub(r'\.del_flag\s*=\s*0\b', r".del_flag = '0'", content)

    # 修复 del_flag = 2 -> del_flag = '2'
    content = re.sub(r'\.del_flag\s*=\s*2\b', r".del_flag = '2'", content)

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
