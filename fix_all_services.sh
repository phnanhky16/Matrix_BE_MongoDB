#!/bin/bash

echo "=== Fixing ALL Service Interfaces and Implementations ==="

# Function to fix service interface file
fix_service_interface() {
    local file=$1
    echo "Fixing interface: $file"
    
    # Replace method signatures with Integer id -> String id
    sed -i '' 's/(\(Integer\) id)/(\1 id)/g; s/(Integer id)/(String id)/g' "$file"
    sed -i '' 's/(Integer \([a-zA-Z]*Id\))/(String \1)/g' "$file"
    sed -i '' 's/(Integer \([a-zA-Z]*Id\),/(String \1,/g' "$file"
    sed -i '' 's/, Integer \([a-zA-Z]*Id\))/, String \1)/g' "$file"
    sed -i '' 's/, Integer \([a-zA-Z]*Id\),/, String \1,/g' "$file"
}

# Fix all service interfaces
for file in src/main/java/com/phnanhky/matrix/service/*.java; do
    if [ -f "$file" ] && [ "$(basename "$file")" != "package-info.java" ]; then
        fix_service_interface "$file"
    fi
done

echo "=== Service Interfaces FIXED ==="
echo ""
echo "Note: Service implementations need manual review for:"
echo "  1. Remove setGrade/setLesson/setSubject calls (use IDs directly)"
echo "  2. Populate response DTOs manually with related entity names"
echo "  3. Update repository method calls (e.g., findBySubjectSubjectId -> findBySubjectId)"
