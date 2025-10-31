#!/bin/bash

# Script to fix Mapper files for MongoDB (remove nested object mappings)

echo "Fixing Mapper files for MongoDB..."

# Fix LessonMapper
sed -i '' 's/@Mapping(target = "gradeId", source = "grade.gradeId")/@Mapping(target = "gradeName", ignore = true)/g' src/main/java/com/phnanhky/matrix/mapper/LessonMapper.java
sed -i '' 's/@Mapping(target = "gradeName", source = "grade.gradeName")//g' src/main/java/com/phnanhky/matrix/mapper/LessonMapper.java
sed -i '' 's/@Mapping(target = "grade.gradeId", source = "gradeId")//g' src/main/java/com/phnanhky/matrix/mapper/LessonMapper.java
sed -i '' 's/@Mapping(target = "questions", ignore = true)//g' src/main/java/com/phnanhky/matrix/mapper/LessonMapper.java

# Fix MatrixMapper  
sed -i '' 's/@Mapping(target = "examId", source = "exam.examId")/@Mapping(target = "examName", ignore = true)/g' src/main/java/com/phnanhky/matrix/mapper/MatrixMapper.java
sed -i '' 's/@Mapping(target = "examName", source = "exam.examName")//g' src/main/java/com/phnanhky/matrix/mapper/MatrixMapper.java
sed -i '' 's/@Mapping(target = "exam.examId", source = "examId")//g' src/main/java/com/phnanhky/matrix/mapper/MatrixMapper.java

# Fix QuestionMapper
sed -i '' 's/@Mapping(target = "lessonId", source = "lesson.lessonId")//g' src/main/java/com/phnanhky/matrix/mapper/QuestionMapper.java
sed -i '' 's/@Mapping(target = "lessonTitle", source = "lesson.lessonTitle")/@Mapping(target = "lessonTitle", ignore = true)/g' src/main/java/com/phnanhky/matrix/mapper/QuestionMapper.java
sed -i '' 's/@Mapping(target = "questionTypeId", source = "questionType.questionTypeId")//g' src/main/java/com/phnanhky/matrix/mapper/QuestionMapper.java
sed -i '' 's/@Mapping(target = "questionTypeName", source = "questionType.typeName")/@Mapping(target = "questionTypeName", ignore = true)/g' src/main/java/com/phnanhky/matrix/mapper/QuestionMapper.java
sed -i '' 's/@Mapping(target = "levelId", source = "level.levelId")//g' src/main/java/com/phnanhky/matrix/mapper/QuestionMapper.java
sed -i '' 's/@Mapping(target = "levelName", source = "level.levelName")/@Mapping(target = "levelName", ignore = true)/g' src/main/java/com/phnanhky/matrix/mapper/QuestionMapper.java
sed -i '' 's/@Mapping(target = "lesson.lessonId", source = "lessonId")//g' src/main/java/com/phnanhky/matrix/mapper/QuestionMapper.java
sed -i '' 's/@Mapping(target = "questionType.questionTypeId", source = "questionTypeId")//g' src/main/java/com/phnanhky/matrix/mapper/QuestionMapper.java
sed -i '' 's/@Mapping(target = "level.levelId", source = "levelId")//g' src/main/java/com/phnanhky/matrix/mapper/QuestionMapper.java
sed -i '' 's/@Mapping(target = "options", ignore = true)//g' src/main/java/com/phnanhky/matrix/mapper/QuestionMapper.java

# Fix OptionMapper
sed -i '' 's/@Mapping(target = "question.questionId", source = "questionId")//g' src/main/java/com/phnanhky/matrix/mapper/OptionMapper.java

# Fix ExamResultMapper
sed -i '' 's/@Mapping(target = "sessionId", source = "examSession.sessionId")//g' src/main/java/com/phnanhky/matrix/mapper/ExamResultMapper.java
sed -i '' 's/@Mapping(target = "studentId", source = "student.studentId")//g' src/main/java/com/phnanhky/matrix/mapper/ExamResultMapper.java
sed -i '' 's/@Mapping(target = "studentName", expression.*$/  @Mapping(target = "studentName", ignore = true)/g' src/main/java/com/phnanhky/matrix/mapper/ExamResultMapper.java
sed -i '' 's/@Mapping(target = "examId", source = "exam.examId")//g' src/main/java/com/phnanhky/matrix/mapper/ExamResultMapper.java
sed -i '' 's/@Mapping(target = "examName", source = "exam.examName")/@Mapping(target = "examName", ignore = true)/g' src/main/java/com/phnanhky/matrix/mapper/ExamResultMapper.java

# Fix ExamSessionMapper
sed -i '' 's/@Mapping(target = "studentId", source = "student.studentId")//g' src/main/java/com/phnanhky/matrix/mapper/ExamSessionMapper.java
sed -i '' 's/@Mapping(target = "studentName", expression.*$/  @Mapping(target = "studentName", ignore = true)/g' src/main/java/com/phnanhky/matrix/mapper/ExamSessionMapper.java
sed -i '' 's/@Mapping(target = "examId", source = "exam.examId")//g' src/main/java/com/phnanhky/matrix/mapper/ExamSessionMapper.java
sed -i '' 's/@Mapping(target = "examName", source = "exam.examName")/@Mapping(target = "examName", ignore = true)/g' src/main/java/com/phnanhky/matrix/mapper/ExamSessionMapper.java
sed -i '' 's/@Mapping(target = "matrixId", source = "matrix.matrixId")//g' src/main/java/com/phnanhky/matrix/mapper/ExamSessionMapper.java
sed -i '' 's/@Mapping(target = "matrixName", source = "matrix.matrixName")/@Mapping(target = "matrixName", ignore = true)/g' src/main/java/com/phnanhky/matrix/mapper/ExamSessionMapper.java

# Fix StudentAnswerMapper
sed -i '' 's/@Mapping(target = "sessionId", source = "examSession.sessionId")//g' src/main/java/com/phnanhky/matrix/mapper/StudentAnswerMapper.java
sed -i '' 's/@Mapping(target = "questionId", source = "question.questionId")//g' src/main/java/com/phnanhky/matrix/mapper/StudentAnswerMapper.java
sed -i '' 's/@Mapping(target = "questionText", source = "question.questionText")/@Mapping(target = "questionText", ignore = true)/g' src/main/java/com/phnanhky/matrix/mapper/StudentAnswerMapper.java
sed -i '' 's/@Mapping(target = "selectedOptionId", source = "selectedOption.optionId")//g' src/main/java/com/phnanhky/matrix/mapper/StudentAnswerMapper.java

echo "Done! Mappers have been updated for MongoDB."
echo "Note: Some Response DTOs may need manual fixes in Service layer to populate related names."
