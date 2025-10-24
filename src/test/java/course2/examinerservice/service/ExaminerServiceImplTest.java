package course2.examinerservice.service;

import course2.examinerservice.domain.Question;
import course2.examinerservice.service.util.ServiceFixture;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

class ExaminerServiceImplTest {
    private final ServiceFixture serviceFixture = new ServiceFixture();

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @DisplayName("Успешный выбор небольшого числа вопросов")
    @Test
    void givenListOfQuestions_WhenGetRandomQuestionsIsSmallAmount_ThenSuccessfullyReturnSmallAmountOfQuestions() {
        List<Question> questions = serviceFixture.createFakeQuestions(10);
        int requestedAmount = 3;
        AtomicInteger counter = new AtomicInteger();

        Mockito.when(questionService.getAll()).thenReturn(questions);
        Mockito.when(questionService.getRandomQuestion())
                .thenAnswer(invocation -> questions.get(counter.getAndIncrement() % questions.size()));

        Collection<Question> actualResult = examinerService.getQuestions(requestedAmount);

        Assertions.assertEquals(requestedAmount, actualResult.size());
    }

    @DisplayName("Тест #2: Запрашиваем больше вопросов, чем доступно")
    @Test
    void givenListOfQuestions_WhenGetRandomQuestionsIsMoreThanAvailable_ThenThrowBadRequest() {
        List<Question> questions = serviceFixture.createFakeQuestions(5);

        Mockito.when(questionService.getAll()).thenReturn(new ArrayList<>(questions));

        Assertions.assertThrows(ResponseStatusException.class, () -> examinerService.getQuestions(6));
    }

    @DisplayName("Тест #3: Выбор ровно всех доступных вопросов")
    @Test
    void givenListOfQuestions_WhenRequestAllQuestions_ThanGetExactlyAllAvailableQuestions() {
        List<Question> questions = serviceFixture.createFakeQuestions(8);
        AtomicInteger counter = new AtomicInteger();

        Mockito.when(questionService.getAll()).thenReturn(questions);
        Mockito.when(questionService.getRandomQuestion())
                .thenAnswer(invocation -> questions.get(counter.getAndIncrement() % questions.size()));

        Collection<Question> actualResult = examinerService.getQuestions(8);

        Assertions.assertEquals(8, actualResult.size());
    }
}
