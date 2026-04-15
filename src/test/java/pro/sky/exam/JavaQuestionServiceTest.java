package pro.sky.exam;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pro.sky.exam.domain.Question;
import pro.sky.exam.service.JavaQuestionService;

import java.util.Collection;
import java.util.HashSet;
import java.util.NoSuchElementException;

public class JavaQuestionServiceTest {
    private JavaQuestionService javaQuestionService;

    @BeforeEach
    void configureMock() {
        javaQuestionService = new JavaQuestionService();

    }

    @Test
    void whenAddNewQuestionThenReturnTrue() {
        javaQuestionService.addQuestion(new Question("q1", "a1"));
        Assertions.assertEquals(1, javaQuestionService.getAllQuestions().size());
    }

    @Test
    void whenAddRepeatedQuestionThenReturnFalse() {
        javaQuestionService.addQuestion(new Question("q1", "a1"));
        javaQuestionService.addQuestion(new Question("q1", "a1"));
        Assertions.assertFalse(javaQuestionService.addQuestion(new Question("q1", "a1")));
        Assertions.assertEquals(1, javaQuestionService.getAllQuestions().size());
    }

    @Test
    void whenRemoveExistQuestionThenReturnTrue() {
        Question question = new Question("q1", "a1");
        javaQuestionService.addQuestion(question);
        javaQuestionService.removeQuestion(question);
        Assertions.assertEquals(0, javaQuestionService.getAllQuestions().size());
    }

    @Test
    void whenRemoveNotExistQuestionThenReturnFalse() {
        javaQuestionService.removeQuestion(new Question("q1", "a1"));
        Assertions.assertFalse(javaQuestionService.removeQuestion(new Question("q1", "a1")));
        Assertions.assertEquals(0, javaQuestionService.getAllQuestions().size());
    }

    @Test
    void whenGetRandomQuestionsAreExistThenReturnTrue() {
        Question question = new Question("q1", "a1");
        Question question2 = new Question("q2", "a2");
        Collection<Question> collection = new HashSet<>();
        collection.add(question2);
        collection.add(question);
        javaQuestionService.addQuestion(question);
        javaQuestionService.addQuestion(question2);
        Question random = javaQuestionService.getRandomQuestion();
        Assertions.assertTrue(collection.contains(random));
    }

    @Test
    void whenGetRandomQuestionsAreNotExistThenReturnException() {
        Assertions.assertThrows(NoSuchElementException.class, () -> javaQuestionService.getRandomQuestion());
    }

    @Test
    void whenGetAllQuestionsTryChangeThenReturnException() {
        Question question = new Question("q1", "a1");
        Collection<Question> collection = javaQuestionService.getAllQuestions();
        Assertions.assertThrows(UnsupportedOperationException.class, () -> collection.add(question));
    }

}
