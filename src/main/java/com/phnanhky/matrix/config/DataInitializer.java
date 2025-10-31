package com.phnanhky.matrix.config;

import com.phnanhky.matrix.entity.*;
import com.phnanhky.matrix.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final SubjectRepository subjectRepository;
    private final GradeRepository gradeRepository;
    private final LessonRepository lessonRepository;
    private final QuestionTypeRepository questionTypeRepository;
    private final LevelRepository levelRepository;
    private final QuestionRepository questionRepository;
    private final OptionRepository optionRepository;
    private final ExamRepository examRepository;
    private final MatrixRepository matrixRepository;
    private final MatrixQuestionRepository matrixQuestionRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        log.info("Starting data initialization...");

        // Check if data already exists
        if (studentRepository.count() > 0) {
            log.info("Data already initialized. Skipping...");
            return;
        }

        // 1. Create Students
        Student student1 = createStudent("John", "Doe", "john.doe@student.com", "0123456789");
        Student student2 = createStudent("Jane", "Smith", "jane.smith@student.com", "0123456788");
        Student student3 = createStudent("Mike", "Johnson", "mike.johnson@student.com", "0123456787");
        log.info("Created {} students", 3);

        // 2. Create Teachers
        Teacher teacher1 = createTeacher("Sarah", "Wilson", "sarah.wilson@teacher.com");
        Teacher teacher2 = createTeacher("David", "Brown", "david.brown@teacher.com");
        log.info("Created {} teachers", 2);

        // 3. Create Subjects
        Subject mathematics = createSubject("Toán học", "TOAN");
        Subject physics = createSubject("Vật lí", "VAT_LI");
        Subject chemistry = createSubject("Hóa học", "HOA_HOC");
        Subject biology = createSubject("Sinh học", "SINH_HOC");
        Subject computerScience = createSubject("Tin học", "TIN_HOC");
        Subject history = createSubject("Lịch sử", "LICH_SU");
        Subject geography = createSubject("Địa lí", "DIA_LI");
        Subject english = createSubject("Tiếng Anh", "TIENG_ANH");
        Subject civicEducation = createSubject("Giáo dục KT và Pháp Luật", "GDKTPL");
        Subject technology = createSubject("Công nghệ công nghiệp", "CONG_NGHE");
        Subject nationalDefense2 = createSubject("KHTN (Cấp 2)", "KHTN_CAP2");
        Subject history2 = createSubject("Lịch sử (Cấp 2)", "LS_CAP2");
        Subject geography2 = createSubject("Địa lí (Cấp 2)", "DL_CAP2");
        Subject civicEducation2 = createSubject("Giáo dục CD (Cấp 2)", "GDCD_CAP2");
        log.info("Created {} subjects", 14);

        // 4. Create Grades (Lớp 6 đến Lớp 12)
        // Toán học (Mathematics)
        Grade grade6Math = createGrade("6", "Lớp 6 - Toán học", "Toán học lớp 6 THCS", mathematics);
        Grade grade7Math = createGrade("7", "Lớp 7 - Toán học", "Toán học lớp 7 THCS", mathematics);
        Grade grade8Math = createGrade("8", "Lớp 8 - Toán học", "Toán học lớp 8 THCS", mathematics);
        Grade grade9Math = createGrade("9", "Lớp 9 - Toán học", "Toán học lớp 9 THCS", mathematics);
        Grade grade10Math = createGrade("10", "Lớp 10 - Toán học", "Toán học lớp 10 THPT", mathematics);
        Grade grade11Math = createGrade("11", "Lớp 11 - Toán học", "Toán học lớp 11 THPT", mathematics);
        Grade grade12Math = createGrade("12", "Lớp 12 - Toán học", "Toán học lớp 12 THPT", mathematics);

        // Vật lí (Physics)
        Grade grade6Physics = createGrade("6", "Lớp 6 - Vật lí", "Vật lí lớp 6 THCS", physics);
        Grade grade7Physics = createGrade("7", "Lớp 7 - Vật lí", "Vật lí lớp 7 THCS", physics);
        Grade grade8Physics = createGrade("8", "Lớp 8 - Vật lí", "Vật lí lớp 8 THCS", physics);
        Grade grade9Physics = createGrade("9", "Lớp 9 - Vật lí", "Vật lí lớp 9 THCS", physics);
        Grade grade10Physics = createGrade("10", "Lớp 10 - Vật lí", "Vật lí lớp 10 THPT", physics);
        Grade grade11Physics = createGrade("11", "Lớp 11 - Vật lí", "Vật lí lớp 11 THPT", physics);
        Grade grade12Physics = createGrade("12", "Lớp 12 - Vật lí", "Vật lí lớp 12 THPT", physics);

        // Hóa học (Chemistry)
        Grade grade6Chemistry = createGrade("6", "Lớp 6 - Hóa học", "Hóa học lớp 6 THCS", chemistry);
        Grade grade7Chemistry = createGrade("7", "Lớp 7 - Hóa học", "Hóa học lớp 7 THCS", chemistry);
        Grade grade8Chemistry = createGrade("8", "Lớp 8 - Hóa học", "Hóa học lớp 8 THCS", chemistry);
        Grade grade9Chemistry = createGrade("9", "Lớp 9 - Hóa học", "Hóa học lớp 9 THCS", chemistry);
        Grade grade10Chemistry = createGrade("10", "Lớp 10 - Hóa học", "Hóa học lớp 10 THPT", chemistry);
        Grade grade11Chemistry = createGrade("11", "Lớp 11 - Hóa học", "Hóa học lớp 11 THPT", chemistry);
        Grade grade12Chemistry = createGrade("12", "Lớp 12 - Hóa học", "Hóa học lớp 12 THPT", chemistry);

        // Sinh học (Biology)
        Grade grade6Biology = createGrade("6", "Lớp 6 - Sinh học", "Sinh học lớp 6 THCS", biology);
        Grade grade7Biology = createGrade("7", "Lớp 7 - Sinh học", "Sinh học lớp 7 THCS", biology);
        Grade grade8Biology = createGrade("8", "Lớp 8 - Sinh học", "Sinh học lớp 8 THCS", biology);
        Grade grade9Biology = createGrade("9", "Lớp 9 - Sinh học", "Sinh học lớp 9 THCS", biology);
        Grade grade10Biology = createGrade("10", "Lớp 10 - Sinh học", "Sinh học lớp 10 THPT", biology);
        Grade grade11Biology = createGrade("11", "Lớp 11 - Sinh học", "Sinh học lớp 11 THPT", biology);
        Grade grade12Biology = createGrade("12", "Lớp 12 - Sinh học", "Sinh học lớp 12 THPT", biology);

        // Tin học (Computer Science)
        Grade grade6CS = createGrade("6", "Lớp 6 - Tin học", "Tin học lớp 6 THCS", computerScience);
        Grade grade7CS = createGrade("7", "Lớp 7 - Tin học", "Tin học lớp 7 THCS", computerScience);
        Grade grade8CS = createGrade("8", "Lớp 8 - Tin học", "Tin học lớp 8 THCS", computerScience);
        Grade grade9CS = createGrade("9", "Lớp 9 - Tin học", "Tin học lớp 9 THCS", computerScience);
        Grade grade10CS = createGrade("10", "Lớp 10 - Tin học", "Tin học lớp 10 THPT", computerScience);
        Grade grade11CS = createGrade("11", "Lớp 11 - Tin học", "Tin học lớp 11 THPT", computerScience);
        Grade grade12CS = createGrade("12", "Lớp 12 - Tin học", "Tin học lớp 12 THPT", computerScience);

        // Lịch sử (History)
        Grade grade6History = createGrade("6", "Lớp 6 - Lịch sử", "Lịch sử lớp 6 THCS", history);
        Grade grade7History = createGrade("7", "Lớp 7 - Lịch sử", "Lịch sử lớp 7 THCS", history);
        Grade grade8History = createGrade("8", "Lớp 8 - Lịch sử", "Lịch sử lớp 8 THCS", history);
        Grade grade9History = createGrade("9", "Lớp 9 - Lịch sử", "Lịch sử lớp 9 THCS", history);
        Grade grade10History = createGrade("10", "Lớp 10 - Lịch sử", "Lịch sử lớp 10 THPT", history);
        Grade grade11History = createGrade("11", "Lớp 11 - Lịch sử", "Lịch sử lớp 11 THPT", history);
        Grade grade12History = createGrade("12", "Lớp 12 - Lịch sử", "Lịch sử lớp 12 THPT", history);

        // Địa lí (Geography)
        Grade grade6Geography = createGrade("6", "Lớp 6 - Địa lí", "Địa lí lớp 6 THCS", geography);
        Grade grade7Geography = createGrade("7", "Lớp 7 - Địa lí", "Địa lí lớp 7 THCS", geography);
        Grade grade8Geography = createGrade("8", "Lớp 8 - Địa lí", "Địa lí lớp 8 THCS", geography);
        Grade grade9Geography = createGrade("9", "Lớp 9 - Địa lí", "Địa lí lớp 9 THCS", geography);
        Grade grade10Geography = createGrade("10", "Lớp 10 - Địa lí", "Địa lí lớp 10 THPT", geography);
        Grade grade11Geography = createGrade("11", "Lớp 11 - Địa lí", "Địa lí lớp 11 THPT", geography);
        Grade grade12Geography = createGrade("12", "Lớp 12 - Địa lí", "Địa lí lớp 12 THPT", geography);

        // Tiếng Anh (English)
        Grade grade6English = createGrade("6", "Lớp 6 - Tiếng Anh", "Tiếng Anh lớp 6 THCS", english);
        Grade grade7English = createGrade("7", "Lớp 7 - Tiếng Anh", "Tiếng Anh lớp 7 THCS", english);
        Grade grade8English = createGrade("8", "Lớp 8 - Tiếng Anh", "Tiếng Anh lớp 8 THCS", english);
        Grade grade9English = createGrade("9", "Lớp 9 - Tiếng Anh", "Tiếng Anh lớp 9 THCS", english);
        Grade grade10English = createGrade("10", "Lớp 10 - Tiếng Anh", "Tiếng Anh lớp 10 THPT", english);
        Grade grade11English = createGrade("11", "Lớp 11 - Tiếng Anh", "Tiếng Anh lớp 11 THPT", english);
        Grade grade12English = createGrade("12", "Lớp 12 - Tiếng Anh", "Tiếng Anh lớp 12 THPT", english);

        // Giáo dục KT và Pháp Luật (Civic Education)
        Grade grade6Civic = createGrade("6", "Lớp 6 - GDKTPL", "Giáo dục KT và Pháp Luật lớp 6 THCS", civicEducation);
        Grade grade7Civic = createGrade("7", "Lớp 7 - GDKTPL", "Giáo dục KT và Pháp Luật lớp 7 THCS", civicEducation);
        Grade grade8Civic = createGrade("8", "Lớp 8 - GDKTPL", "Giáo dục KT và Pháp Luật lớp 8 THCS", civicEducation);
        Grade grade9Civic = createGrade("9", "Lớp 9 - GDKTPL", "Giáo dục KT và Pháp Luật lớp 9 THCS", civicEducation);
        Grade grade10Civic = createGrade("10", "Lớp 10 - GDKTPL", "Giáo dục KT và Pháp Luật lớp 10 THPT", civicEducation);
        Grade grade11Civic = createGrade("11", "Lớp 11 - GDKTPL", "Giáo dục KT và Pháp Luật lớp 11 THPT", civicEducation);
        Grade grade12Civic = createGrade("12", "Lớp 12 - GDKTPL", "Giáo dục KT và Pháp Luật lớp 12 THPT", civicEducation);

        // Công nghệ công nghiệp (Technology)
        Grade grade6Tech = createGrade("6", "Lớp 6 - Công nghệ", "Công nghệ công nghiệp lớp 6 THCS", technology);
        Grade grade7Tech = createGrade("7", "Lớp 7 - Công nghệ", "Công nghệ công nghiệp lớp 7 THCS", technology);
        Grade grade8Tech = createGrade("8", "Lớp 8 - Công nghệ", "Công nghệ công nghiệp lớp 8 THCS", technology);
        Grade grade9Tech = createGrade("9", "Lớp 9 - Công nghệ", "Công nghệ công nghiệp lớp 9 THCS", technology);
        Grade grade10Tech = createGrade("10", "Lớp 10 - Công nghệ", "Công nghệ công nghiệp lớp 10 THPT", technology);
        Grade grade11Tech = createGrade("11", "Lớp 11 - Công nghệ", "Công nghệ công nghiệp lớp 11 THPT", technology);
        Grade grade12Tech = createGrade("12", "Lớp 12 - Công nghệ", "Công nghệ công nghiệp lớp 12 THPT", technology);

        log.info("Created {} grades for all subjects from Grade 6 to Grade 12", 70);

        // 5. Create Question Types
        QuestionType multipleChoice = createQuestionType("Multiple Choice", "Single correct answer from multiple options");
        QuestionType trueFalse = createQuestionType("True/False", "True or false question");
        QuestionType fillInBlank = createQuestionType("Fill in the Blank", "Fill in the missing word or phrase");
        QuestionType essay = createQuestionType("Essay", "Long form written answer");
        log.info("Created {} question types", 4);

        // 6. Create Levels
        Level easy = createLevel("Nhận biết", 1, "Câu hỏi mức độ nhận biết");
        Level medium = createLevel("Thông hiểu", 2, "Câu hỏi mức độ thông hiểu");
        Level hard = createLevel("Vận dụng", 3, "Câu hỏi mức độ vận dụng");
        log.info("Created {} difficulty levels", 3);

        // 7. Auto-generate lessons and questions for all grades
        createLessonsAndQuestionsForAllGrades(multipleChoice, easy, medium, hard);

        log.info("Data initialization completed successfully!");
        log.info("=".repeat(80));
        log.info("LOGIN CREDENTIALS:");
        log.info("=".repeat(80));
        log.info("STUDENTS:");
        log.info("  1. Email: john.doe@student.com     | Password: password123");
        log.info("  2. Email: jane.smith@student.com   | Password: password123");
        log.info("  3. Email: mike.johnson@student.com | Password: password123");
        log.info("");
        log.info("TEACHERS:");
        log.info("  1. Email: sarah.wilson@teacher.com | Password: password123");
        log.info("  2. Email: david.brown@teacher.com  | Password: password123");
        log.info("=".repeat(80));
    }

    private Student createStudent(String firstName, String lastName, String email, String phone) {
        Student student = new Student();
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setPassword(passwordEncoder.encode("password123"));
        student.setPhone(phone);
        student.setStatus(Student.Status.ACTIVE);
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        return studentRepository.save(student);
    }

    private Teacher createTeacher(String firstName, String lastName, String email) {
        Teacher teacher = new Teacher();
        teacher.setFirstName(firstName);
        teacher.setLastName(lastName);
        teacher.setEmail(email);
        teacher.setPassword(passwordEncoder.encode("password123"));
        teacher.setStatus(Teacher.TeacherStatus.ACTIVE);
        teacher.setCreatedAt(LocalDateTime.now());
        teacher.setUpdatedAt(LocalDateTime.now());
        return teacherRepository.save(teacher);
    }

    private Subject createSubject(String name, String code) {
        Subject subject = new Subject();
        subject.setSubjectName(name);
        subject.setSubjectCode(code);
        subject.setCreatedAt(LocalDateTime.now());
        subject.setUpdatedAt(LocalDateTime.now());
        return subjectRepository.save(subject);
    }

    private Grade createGrade(String level, String name, String description, Subject subject) {
        Grade grade = new Grade();
        grade.setGradeLevel(level);
        grade.setGradeName(name);
        grade.setDescription(description);
        grade.setSubjectId(subject.getSubjectId());
        grade.setCreatedAt(LocalDateTime.now());
        grade.setUpdatedAt(LocalDateTime.now());
        return gradeRepository.save(grade);
    }

    private Lesson createLesson(String title, String content, int order, String objectives, Grade grade) {
        Lesson lesson = new Lesson();
        lesson.setLessonTitle(title);
        lesson.setLessonContent(content);
        lesson.setLessonOrder(order);
        lesson.setLearningObjectives(objectives);
        lesson.setGradeId(grade.getGradeId());
        lesson.setCreatedAt(LocalDateTime.now());
        lesson.setUpdatedAt(LocalDateTime.now());
        return lessonRepository.save(lesson);
    }

    private QuestionType createQuestionType(String name, String description) {
        QuestionType type = new QuestionType();
        type.setTypeName(name);
        type.setDescription(description);
        type.setCreatedAt(LocalDateTime.now());
        return questionTypeRepository.save(type);
    }

    private Level createLevel(String name, int score, String description) {
        Level level = new Level();
        level.setLevelName(name);
        level.setDifficultyScore(score);
        level.setDescription(description);
        level.setCreatedAt(LocalDateTime.now());
        return levelRepository.save(level);
    }

    private Question createQuestion(String text, String correctAnswer, Double marks,
                                     String explanation, Lesson lesson,
                                     QuestionType type, Level level) {
        Question question = new Question();
        question.setQuestionText(text);
        question.setCorrectAnswer(correctAnswer);
        question.setMarks(marks);
        question.setExplanation(explanation);
        question.setLessonId(lesson.getLessonId());
        question.setQuestionTypeId(type.getQuestionTypeId());
        question.setLevelId(level.getLevelId());
        question.setCreatedAt(LocalDateTime.now());
        question.setUpdatedAt(LocalDateTime.now());
        return questionRepository.save(question);
    }

    private void createOptions(Question question, List<String> optionTexts, int correctIndex) {
        for (int i = 0; i < optionTexts.size(); i++) {
            Options option = new Options();
            option.setQuestionId(question.getQuestionId());
            option.setOptionText(optionTexts.get(i));
            option.setIsCorrect(i == correctIndex);
            option.setOptionOrder(i + 1);
            option.setCreatedAt(LocalDateTime.now());
            optionRepository.save(option);
        }
    }

    private Exam createExam(String name, String description, int duration,
                            Double totalMarks, Double passingMarks, LocalDateTime examDate) {
        Exam exam = new Exam();
        exam.setExamName(name);
        exam.setDescription(description);
        exam.setDurationMinutes(duration);
        exam.setTotalMarks(totalMarks);
        exam.setPassingMarks(passingMarks);
        exam.setExamDate(examDate);
        exam.setCreatedAt(LocalDateTime.now());
        exam.setUpdatedAt(LocalDateTime.now());
        return examRepository.save(exam);
    }

    private Matrix createMatrix(String name, String description, int totalQuestions, Exam exam) {
        Matrix matrix = new Matrix();
        matrix.setMatrixName(name);
        matrix.setDescription(description);
        matrix.setTotalQuestions(totalQuestions);
        matrix.setExamId(exam.getExamId());
        matrix.setCreatedAt(LocalDateTime.now());
        matrix.setUpdatedAt(LocalDateTime.now());
        return matrixRepository.save(matrix);
    }

    private MatrixQuestion createMatrixQuestion(Matrix matrix, Question question,
                                                int order, Double marks) {
        MatrixQuestion mq = new MatrixQuestion();
        mq.setMatrixId(matrix.getMatrixId());
        mq.setQuestionId(question.getQuestionId());
        mq.setQuestionOrder(order);
        mq.setMarksAllocated(marks);
        mq.setCreatedAt(LocalDateTime.now());
        return matrixQuestionRepository.save(mq);
    }

    private void createLessonsAndQuestionsForAllGrades(QuestionType multipleChoice, Level easy, Level medium, Level hard) {
        List<Grade> grades = gradeRepository.findAll();
        int totalLessons = 0;
        int totalQuestions = 0;

        for (Grade grade : grades) {
            // Create 4 lessons per grade
            for (int lessonIdx = 1; lessonIdx <= 4; lessonIdx++) {
                String lessonTitle = String.format("Bài %d - %s", lessonIdx, grade.getGradeName());
                Lesson lesson = createLesson(
                        lessonTitle,
                        "Nội dung tự động sinh cho " + lessonTitle,
                        lessonIdx,
                        "Mục tiêu học tập cho " + lessonTitle,
                        grade
                );
                totalLessons++;

                // Create 10 questions per lesson
                // Distribution: 4 nhận biết (1-4), 3 thông hiểu (5-7), 3 vận dụng (8-10)
                for (int qIdx = 1; qIdx <= 10; qIdx++) {
                    Level level;
                    if (qIdx <= 4) {
                        level = easy; // Nhận biết
                    } else if (qIdx <= 7) {
                        level = medium; // Thông hiểu
                    } else {
                        level = hard; // Vận dụng
                    }

                    String questionText = String.format("Câu %d.%d: Câu hỏi %s cho %s",
                            lessonIdx, qIdx, level.getLevelName(), grade.getGradeName());
                    String correctAnswer = "Đáp án A";
                    Double marks = 1.0;
                    String explanation = "Giải thích chi tiết cho câu hỏi này";

                    Question question = createQuestion(
                            questionText,
                            correctAnswer,
                            marks,
                            explanation,
                            lesson,
                            multipleChoice,
                            level
                    );

                    // Create 4 options for each question
                    int correctIndex = (totalQuestions % 4); // Rotate correct answer position
                    createOptions(question, List.of("Đáp án A", "Đáp án B", "Đáp án C", "Đáp án D"), correctIndex);

                    totalQuestions++;
                }
            }
        }

        log.info("Auto-generated {} lessons (4 per grade) with {} questions total (10 per lesson, 4 options each)",
                totalLessons, totalQuestions);
        log.info("Question distribution per lesson: 4 Nhận biết + 3 Thông hiểu + 3 Vận dụng");
    }
}
