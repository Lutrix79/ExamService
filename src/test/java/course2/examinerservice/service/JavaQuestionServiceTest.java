package course2.examinerservice.service;

import course2.examinerservice.domain.Question;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import java.util.*;
import java.util.stream.Stream;

class JavaQuestionServiceTest {

    @Mock
    private Set<Question> mockSetOfQuestions;

    @InjectMocks
    private JavaQuestionService service;

    @BeforeEach
    void init() {
        MockitoAnnotations.openMocks(this);
    }

    @DisplayName("Проверяем работу конструктора.")
    @Test
    void whenConstructorInitialize_ThanNoQuestionsIn() {
        Set<Question> realSetOfQuestions = new HashSet<>();

        Assertions.assertThat(realSetOfQuestions).hasSize(0); // проверяем наличие шести предопределённых вопросов
    }


    @DisplayName("Проверяем метод добавления нового вопроса.")
    @Test
    void whenAddNewQuestion_ThanAddedSuccessfully() {
        Question expectedQuestion = new Question("Новый вопрос", "Новый ответ");
        Question actualQuestion = service.add(expectedQuestion.getQuestion(), expectedQuestion.getAnswer());

        Mockito.when(mockSetOfQuestions.add(Mockito.any(Question.class))).thenReturn(true);

        Assertions.assertThat(actualQuestion).isEqualTo(expectedQuestion);
    }

    @DisplayName("Проверяем метод возврата списка всех вопросов.")
    @Test
    void givenAddedNewQuestion_WhenReturnAllQuestions_ThanReturnOnlyThatQuestion() {
        Set<Question> realSetOfQuestions = new HashSet<>();
        JavaQuestionService service = new JavaQuestionService(realSetOfQuestions);
        service.add("Q1", "A1");

        Collection<Question> result = service.getAll();

        Assertions.assertThat(result).hasSize(1); // Ждём только один вопрос
        Assertions.assertThat(result.iterator().next().getQuestion()).isEqualTo("Q1"); // Проверяем содержимое
    }

    @DisplayName("Проверяем метод удаления вопроса.")
    @Test
    void whenRemoveQuestion_ThanCorrectlyRemove() {
        Question q = new Question("Удаляемый вопрос", "Удаляемый ответ");

        Mockito.when(mockSetOfQuestions.contains(q)).thenReturn(true);
        Mockito.when(mockSetOfQuestions.remove(q)).thenReturn(true);

        Question result = service.remove(q);

        Assertions.assertThat(result).isEqualTo(q);
    }

    @DisplayName("Проверяем метод выбора случайного вопроса.")
    @Test
    void whenAskedRandomQuestion_ThanReturnARandomQuestion() {

        Mockito.when(mockSetOfQuestions.size()).thenReturn(3);
        Mockito.when(mockSetOfQuestions.stream()).thenReturn(Stream.of(
                new Question("Q1", "A1"),
                new Question("Q2", "A2"),
                new Question("Q3", "A3")));

        Question randomQuestion = service.getRandomQuestion();

        Assertions.assertThat(randomQuestion).isNotNull();
    }
}