package course2.examinerservice.service;

import course2.examinerservice.domain.Question;

import java.util.Collection;

public interface QuestionService {

    Collection<Question> getAll();

    Question getRandomQuestion();
}
