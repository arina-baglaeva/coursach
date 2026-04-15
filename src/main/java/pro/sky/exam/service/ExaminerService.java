package pro.sky.exam.service;

import org.springframework.stereotype.Service;
import pro.sky.exam.domain.Question;

import java.util.Collection;

@Service
public interface ExaminerService {
    Collection<Question> getQuestions(int amount);
}
