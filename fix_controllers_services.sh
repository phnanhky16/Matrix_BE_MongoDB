#!/bin/bash

# Script to replace Integer IDs with String IDs in Controller and Service files

echo "Fixing Controllers..."
find src/main/java/com/phnanhky/matrix/controller -name "*.java" -type f | while read file; do
    echo "Processing: $file"
    
    # Replace @PathVariable Integer id with @PathVariable String id
    sed -i '' 's/@PathVariable Integer id/@PathVariable String id/g' "$file"
    sed -i '' 's/@PathVariable Integer \([a-zA-Z]*Id\)/@PathVariable String \1/g' "$file"
    
    # Replace @RequestParam Integer patterns
    sed -i '' 's/@RequestParam Integer \([a-zA-Z]*Id\)/@RequestParam String \1/g' "$file"
    sed -i '' 's/@RequestParam(required = false) Integer \([a-zA-Z]*Id\)/@RequestParam(required = false) String \1/g' "$file"
done

echo "Fixing Service interfaces..."
find src/main/java/com/phnanhky/matrix/service -name "*.java" -type f -not -path "*/impl/*" | while read file; do
    echo "Processing: $file"
    
    # Replace method parameters
    sed -i '' 's/(Integer \([a-zA-Z]*Id\))/(String \1)/g' "$file"
    sed -i '' 's/(Integer \([a-zA-Z]*Id\),/(String \1,/g' "$file"
    sed -i '' 's/, Integer \([a-zA-Z]*Id\))/, String \1)/g' "$file"
    sed -i '' 's/, Integer \([a-zA-Z]*Id\),/, String \1,/g' "$file"
    
    # Replace Optional<Entity> findById(Integer to Optional<Entity> findById(String
    sed -i '' 's/findById(Integer id)/findById(String id)/g' "$file"
    sed -i '' 's/deleteById(Integer id)/deleteById(String id)/g' "$file"
done

echo "Fixing Service implementations..."
find src/main/java/com/phnanhky/matrix/service/impl -name "*.java" -type f | while read file; do
    echo "Processing: $file"
    
    # Replace method parameters
    sed -i '' 's/(Integer \([a-zA-Z]*Id\))/(String \1)/g' "$file"
    sed -i '' 's/(Integer \([a-zA-Z]*Id\),/(String \1,/g' "$file"
    sed -i '' 's/, Integer \([a-zA-Z]*Id\))/, String \1)/g' "$file"
    sed -i '' 's/, Integer \([a-zA-Z]*Id\),/, String \1,/g' "$file"
    
    # Replace findById, deleteById
    sed -i '' 's/findById(Integer id)/findById(String id)/g' "$file"
    sed -i '' 's/deleteById(Integer id)/deleteById(String id)/g' "$file"
done

echo "Done! Please review the changes and run: mvn clean compile"
