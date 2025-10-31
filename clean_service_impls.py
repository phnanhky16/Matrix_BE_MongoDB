#!/usr/bin/env python3
"""
Script to clean up Service Implementations after MongoDB migration
- Remove unused repository imports
- Remove unnecessary if blocks with commented setters
"""

import os
import re
from pathlib import Path

def clean_service_impl(filepath):
    """Clean up service implementation"""
    print(f"Processing: {filepath.name}")
    
    with open(filepath, 'r') as f:
        content = f.read()
    
    original_content = content
    
    # Remove lines with just comments about removed setters
    content = re.sub(r'\s*;\s*//\s*Removed:.*\n', '\n', content)
    
    # Remove entire if blocks checking request IDs that just have comments
    # Pattern: if (request.getXId() != null) {\n            xRepository.findById(...)\n        }
    pattern = r'if \(request\.get\w+\(\) != null\) \{\s*\w+Repository\.findById\([^)]+\)\s*\n\s*\}\s*'
    content = re.sub(pattern, '', content, flags=re.MULTILINE)
    
    # More aggressive: remove blocks like:
    # if (request.getGradeId() != null) {
    #     gradeRepository.findById(request.getGradeId())
    # }
    pattern2 = r'if \(request\.\w+\(\) != null\) \{\s+\w+Repository\.\w+\([^)]+\)\s*\n\s+\}'
    content = re.sub(pattern2, '', content, flags=re.MULTILINE)
    
    # Remove comment lines "// Load relationships" or similar
    content = re.sub(r'\s*// Load relationships?\s*\n', '\n', content)
    content = re.sub(r'\s*// Removed:.*\n', '\n', content)
    
    # Clean up multiple consecutive newlines
    content = re.sub(r'\n\n\n+', '\n\n', content)
    
    if content != original_content:
        with open(filepath, 'w') as f:
            f.write(content)
        print(f"  ✓ Cleaned: {filepath.name}")
        return True
    else:
        print(f"  - No changes: {filepath.name}")
        return False

def main():
    impl_dir = Path('src/main/java/com/phnanhky/matrix/service/impl')
    
    if not impl_dir.exists():
        print(f"Error: Directory {impl_dir} not found!")
        return
    
    print("=" * 70)
    print("Cleaning up Service Implementations")
    print("=" * 70)
    
    cleaned_count = 0
    
    for java_file in impl_dir.glob('*ServiceImpl.java'):
        if clean_service_impl(java_file):
            cleaned_count += 1
    
    print("=" * 70)
    print(f"Summary: Cleaned {cleaned_count} service implementation(s)")
    print("=" * 70)

if __name__ == '__main__':
    main()
