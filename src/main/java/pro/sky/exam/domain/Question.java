package pro.sky.exam.domain;

import java.util.Objects;

public class Question {
    private final String question;
    private final String answer;

    public Question(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null)
            return false;
        if (obj.getClass() != this.getClass()) {
            return false;
        }
        Question question1 = (Question) obj;
        return Objects.equals(this.answer, question1.answer) && Objects.equals(this.question, question1.question);
    }

    @Override
    public int hashCode() {
        return Objects.hash(question, answer);
    }
}

