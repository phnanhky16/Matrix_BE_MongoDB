package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.question.QuestionRequest;
import com.phnanhky.matrix.dto.question.QuestionResponse;
import com.phnanhky.matrix.entity.Question;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Mapper(componentModel = "spring")
public interface QuestionMapper {
    @Mapping(target = "lessonId", source = "lesson.lessonId")
    @Mapping(target = "lessonTitle", source = "lesson.lessonTitle")
    @Mapping(target = "questionTypeId", source = "questionType.questionTypeId")
    @Mapping(target = "questionTypeName", source = "questionType.typeName")
    @Mapping(target = "levelId", source = "level.levelId")
    @Mapping(target = "levelName", source = "level.levelName")
    @Mapping(target = "questionContext", expression = "java(combineQuestionContext(question))")
    QuestionResponse toResponse(Question question);
    
    @Mapping(target = "lesson.lessonId", source = "lessonId")
    @Mapping(target = "questionType.questionTypeId", source = "questionTypeId")
    @Mapping(target = "level.levelId", source = "levelId")
    @Mapping(target = "questionId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "options", ignore = true)
    Question toEntity(QuestionRequest request);
    
    @Mapping(target = "lesson.lessonId", source = "lessonId")
    @Mapping(target = "questionType.questionTypeId", source = "questionTypeId")
    @Mapping(target = "level.levelId", source = "levelId")
    @Mapping(target = "questionId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "options", ignore = true)
    void updateEntityFromRequest(QuestionRequest request, @MappingTarget Question question);

    // Default helper to build a short context string for a question
    default String combineQuestionContext(Question q) {
        if (q == null) return null;
        String lesson = (q.getLesson() != null) ? q.getLesson().getLessonTitle() : null;
        String qtype = (q.getQuestionType() != null) ? q.getQuestionType().getTypeName() : null;
        String level = (q.getLevel() != null) ? q.getLevel().getLevelName() : null;
        String text = q.getQuestionText() != null ? q.getQuestionText() : null;
        if (text != null && text.length() > 120) {
            text = text.substring(0, 120) + "...";
        }
        return Stream.of(lesson, qtype, level, text)
                .filter(Objects::nonNull)
                .collect(Collectors.joining(" | "));
    }
}
