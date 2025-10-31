#!/bin/bash

# Script to replace Integer IDs with String IDs in DTO files

# Find all Java files in dto directory
find src/main/java/com/phnanhky/matrix/dto -name "*.java" -type f | while read file; do
    echo "Processing: $file"
    
    # Replace common ID patterns
    sed -i '' 's/private Integer \([a-zA-Z]*Id\);/private String \1;/g' "$file"
    sed -i '' 's/private Integer \([a-zA-Z]*Id\) /private String \1 /g' "$file"
    
    # Replace List<Integer> patterns for IDs
    sed -i '' 's/List<Integer> \([a-zA-Z]*Ids\)/List<String> \1/g' "$file"
done

echo "Done! Please review the changes."
