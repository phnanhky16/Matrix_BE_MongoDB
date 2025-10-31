#!/usr/bin/env python3
"""
Script to fix all Service Implementations for MongoDB
- Change Integer id parameters to String
- Remove relationship setters (setGrade, setLesson, etc.)
- Fix repository method calls
"""

import os
import re
from pathlib import Path

def fix_service_impl(filepath):
    """Fix service implementation for MongoDB"""
    print(f"Processing: {filepath.name}")
    
    with open(filepath, 'r') as f:
        content = f.read()
    
    original_content = content
    
    # Fix method parameter types: Integer id -> String id
    content = re.sub(r'(\w+\()(Integer) (id\))', r'\1String \3', content)
    content = re.sub(r'(\w+\()(Integer) ([a-zA-Z]*[Ii]d\))', r'\1String \3', content)
    content = re.sub(r'(\w+\()(Integer) ([a-zA-Z]*[Ii]d,)', r'\1String \3', content)
    content = re.sub(r'(, )(Integer) ([a-zA-Z]*[Ii]d\))', r'\1String \3', content)
    content = re.sub(r'(, )(Integer) ([a-zA-Z]*[Ii]d,)', r'\1String \3', content)
    
    # Fix findById calls: findById(id) where id is now String
    # (No change needed as these will work with String)
    
    # Fix repository method calls with nested properties
    replacements = {
        'findBySubjectSubjectId': 'findBySubjectId',
        'findByGradeGradeIdOrderByLessonOrder': 'findByGradeIdOrderByLessonOrder',
        'findByLessonLessonId': 'findByLessonId',
        'findByLevelLevelId': 'findByLevelId',
        'findByQuestionTypeQuestionTypeId': 'findByQuestionTypeId',
        'findByQuestionQuestionIdOrderByOptionOrder': 'findByQuestionIdOrderByOptionOrder',
        'findByExamExamId': 'findByExamId',
        'findByStudentStudentId': 'findByStudentId',
        'findByMatrixMatrixId': 'findByMatrixId',
        'findByExamSessionSessionId': 'findBySessionId',
        'findByExamSessionSessionIdAndQuestionQuestionId': 'findBySessionIdAndQuestionId',
        'findByExamSessionSessionIdAndIsCorrect': 'findBySessionIdAndIsCorrect',
        'countByExamSessionSessionId': 'countBySessionId',
        'countByExamSessionSessionIdAndIsCorrect': 'countBySessionIdAndIsCorrect',
        'deleteByExamSessionSessionId': 'deleteBySessionId',
        'findByStudentStudentIdOrderByStartTimeDesc': 'findByStudentIdOrderByStartTimeDesc',
        'findByStudentStudentIdAndStatusOrderByStartTimeDesc': 'findByStudentIdAndStatusOrderByStartTimeDesc',
        'findByStudentStudentIdAndStatus': 'findByStudentIdAndStatus',
        'findByExamExamIdOrderByStartTimeDesc': 'findByExamIdOrderByStartTimeDesc',
        'findByMatrixMatrixIdOrderByStartTimeDesc': 'findByMatrixIdOrderByStartTimeDesc',
        'findBySessionIdAndStudentStudentId': 'findBySessionIdAndStudentId',
        'findByStudentStudentIdOrderByCreatedAtDesc': 'findByStudentIdOrderByCreatedAtDesc',
        'findByExamExamIdOrderByCreatedAtDesc': 'findByExamIdOrderByCreatedAtDesc',
        'findByExamSessionSessionId': 'findBySessionId',
        'findByResultIdAndStudentStudentId': 'findByResultIdAndStudentId',
    }
    
    for old, new in replacements.items():
        content = content.replace(old, new)
    
    # Remove relationship setter calls like .ifPresent(lesson::setGrade)
    # These patterns need to be removed as entities no longer have these setters
    setter_patterns = [
        r'\.ifPresent\([\w]+::setGrade\);',
        r'\.ifPresent\([\w]+::setLesson\);',
        r'\.ifPresent\([\w]+::setSubject\);',
        r'\.ifPresent\([\w]+::setQuestionType\);',
        r'\.ifPresent\([\w]+::setLevel\);',
        r'\.ifPresent\([\w]+::setExam\);',
        r'\.ifPresent\([\w]+::setStudent\);',
        r'\.ifPresent\([\w]+::setMatrix\);',
        r'\.ifPresent\([\w]+::setQuestion\);',
        r'\.ifPresent\([\w]+::setSelectedOption\);',
    ]
    
    for pattern in setter_patterns:
        content = re.sub(pattern, ';  // Removed: relationship setter not needed with MongoDB', content)
    
    # Remove entire if blocks that load relationships
    # Pattern: if (request.getXxxId() != null) { repository.findById(...).ifPresent(entity::setXxx); }
    relationship_load_pattern = r'if \(request\.get\w+Id\(\) != null\) \{\s*\w+Repository\.findById\(request\.get\w+Id\(\)\)\s*\.ifPresent\(\w+::set\w+\);\s*\}'
    content = re.sub(relationship_load_pattern, '// Removed: relationship loading not needed with MongoDB', content, flags=re.MULTILINE)
    
    if content != original_content:
        with open(filepath, 'w') as f:
            f.write(content)
        print(f"  ✓ Fixed: {filepath.name}")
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
    print("Fixing Service Implementations for MongoDB")
    print("=" * 70)
    
    fixed_count = 0
    
    for java_file in impl_dir.glob('*ServiceImpl.java'):
        if fix_service_impl(java_file):
            fixed_count += 1
    
    print("=" * 70)
    print(f"Summary: Fixed {fixed_count} service implementation(s)")
    print("=" * 70)
    print("\nNote: You may need to manually:")
    print("  1. Add code to populate response DTO names from related entities")
    print("  2. Review any complex logic that used relationships")

if __name__ == '__main__':
    main()
