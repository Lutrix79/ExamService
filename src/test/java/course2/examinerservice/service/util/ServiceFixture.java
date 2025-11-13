package course2.examinerservice.service.util;

import course2.examinerservice.domain.Question;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ServiceFixture {
    // Вспомогательная функция для создания фейковых объектов типа Question
    public List<Question> createFakeQuestions(int count) {
        List<Question> fakeQuestions = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            fakeQuestions.add(new Question("Вопрос " + i, "Ответ" + i));
        }
        return fakeQuestions;
    }

}
