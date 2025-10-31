#!/usr/bin/env python3
"""
Script to fix all Integer IDs to String IDs in Service interfaces
"""

import os
import re
from pathlib import Path

def fix_service_interface(filepath):
    """Fix Integer ID parameters to String in service interface"""
    print(f"Processing: {filepath}")
    
    with open(filepath, 'r') as f:
        content = f.read()
    
    original_content = content
    
    # Replace Integer id parameters with String
    content = re.sub(r'\bInteger\s+id\b', 'String id', content)
    content = re.sub(r'\bInteger\s+([a-zA-Z]*[Ii]d)\b', r'String \1', content)
    
    if content != original_content:
        with open(filepath, 'w') as f:
            f.write(content)
        print(f"  ✓ Fixed: {filepath}")
        return True
    else:
        print(f"  - No changes: {filepath}")
        return False

def main():
    service_dir = Path('src/main/java/com/phnanhky/matrix/service')
    
    if not service_dir.exists():
        print(f"Error: Directory {service_dir} not found!")
        return
    
    print("=" * 60)
    print("Fixing Service Interfaces - Integer ID → String ID")
    print("=" * 60)
    
    fixed_count = 0
    
    # Process all .java files in service directory (not impl subdirectory)
    for java_file in service_dir.glob('*.java'):
        if fix_service_interface(java_file):
            fixed_count += 1
    
    print("=" * 60)
    print(f"Summary: Fixed {fixed_count} service interface(s)")
    print("=" * 60)

if __name__ == '__main__':
    main()
