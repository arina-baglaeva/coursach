package pro.sky.exam.service;

import org.springframework.stereotype.Service;
import pro.sky.exam.domain.Question;

import java.util.Collection;

@Service
public interface QuestionService {
    boolean addQuestion(Question question);

    boolean addQuestion(String question, String answer);

    boolean removeQuestion(Question question);

    Collection<Question> getAllQuestions();

    Question getRandomQuestion();
}
