package pro.sky.exam;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sky.exam.domain.Question;
import pro.sky.exam.service.ExaminerServiceImpl;
import pro.sky.exam.service.QuestionService;

import java.util.Set;

@ExtendWith(MockitoExtension.class)
public class ExaminerServiceImplTest {
    @Mock
    private QuestionService questionService;
    @InjectMocks
    private ExaminerServiceImpl examinerServiceImpl;

    @Test
    void whenAmountIsMoreThanQuestionsThanReturnException() {
        int amount = 5;
        Set<Question> testSet = Set.of(new Question("q1", "a1"), new Question("q2", "a2"), new Question("q3", "a3"));
        Mockito.doReturn(testSet).when(questionService).getAllQuestions();
        Assertions.assertThrows(IllegalArgumentException.class, () -> examinerServiceImpl.getQuestions(amount));
    }
    @Test
    void whenAmountIsEmptyThanReturnEmptyCollection() {
        int amount = 0;
        Set<Question> testSet = Set.of();
        Mockito.doReturn(testSet).when(questionService).getAllQuestions();
        Assertions.assertTrue(examinerServiceImpl.getQuestions(amount).isEmpty());
    }
    @Test
    void whenAmountIsEqualsOrLessThanQuestionsThanReturnCollectionOfQuestions() {
        int amount = 3;
        Question q1 = new Question("q1", "a1");
        Question q2 = new Question("q2", "a2");
        Question q3 = new Question("q3", "a3");
        Set<Question> testSet = Set.of(q1, q2, q3);

        Mockito.when(questionService.getRandomQuestion()).thenReturn(q1, q2, q3);
        Mockito.doReturn(testSet).when(questionService).getAllQuestions();
        Assertions.assertEquals(testSet, examinerServiceImpl.getQuestions(amount));
        Mockito.verify(questionService, Mockito.times(3)).getRandomQuestion();

    }
}
