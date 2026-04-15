package pro.sky.exam.controller;

import org.springframework.web.bind.annotation.*;
import pro.sky.exam.domain.Question;
import pro.sky.exam.service.QuestionService;

import java.util.Collection;
import java.util.NoSuchElementException;

@RequestMapping("/exam/java")
@RestController
public class JavaQuestionController {
    public QuestionService service;

    public JavaQuestionController(QuestionService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public Question addQuestion(@RequestParam String question, @RequestParam String answer) {
        if (service.addQuestion(question, answer)) {
            return new Question(question, answer);
        } else {
            throw new IllegalArgumentException("Не удалось добавить вопрос с ответом.");
        }
    }

    @DeleteMapping("/remove")
    public Question removeQuestion(@RequestParam String question, @RequestParam String answer) {
        Question quesAnswer = new Question(question, answer);
        if (service.removeQuestion(quesAnswer)) {
            return quesAnswer;
        } else {
            throw new NoSuchElementException("Не удалось удалить элемент, скорее всего он не существует ");
        }
    }

    @GetMapping
    public Collection<Question> getAllQuestions() {
        return service.getAllQuestions();
    }
}
