package pro.sky.exam.service;

import org.springframework.stereotype.Service;
import pro.sky.exam.domain.Question;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    private final List<Question> collectionList;
    private final Collection<Question> collectionSet;
    private final Random random = new Random();

    public JavaQuestionService() {
        collectionSet = new HashSet<>();
        collectionList = new ArrayList<>();
    }

    @Override
    public boolean addQuestion(Question question) {
        if (collectionSet.contains(question))
            return false;
        collectionSet.add(question);
        collectionList.add(question);
        return true;
    }

    @Override
    public boolean addQuestion(String question, String answer) {
        Question quesAnswer = new Question(question, answer);
        if (collectionSet.contains(quesAnswer))
            return false;
        collectionSet.add(quesAnswer);
        collectionList.add(quesAnswer);
        return true;
    }

    @Override
    public boolean removeQuestion(Question question) {
        if (collectionSet.contains(question) && collectionList.contains(question)) {
            collectionSet.remove(question);
            collectionList.remove(question);
            return true;
        }
        return false;
    }

    @Override
    public Collection<Question> getAllQuestions() {
        return Collections.unmodifiableCollection(collectionSet);
    }

    @Override
    public Question getRandomQuestion() {
        if (!collectionList.isEmpty()) {
            int index = random.nextInt(0, collectionList.size());
            return collectionList.get(index);

        } else {
            throw new NoSuchElementException("Нет вопросов по Java");
        }
    }
}
