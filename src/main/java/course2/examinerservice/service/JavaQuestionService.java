package course2.examinerservice.service;

import course2.examinerservice.domain.Question;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class JavaQuestionService implements QuestionService{
    private final Set<Question> questions;

    public JavaQuestionService(Set<Question> questions) {
        this.questions = questions;
    }

    public void initJavaQuestions() {
        questions.add(new Question("Язык Java компилируемый или интерпретируемый?", "Интерпретируемый"));
        questions.add(new Question("JVM, JDK, JRE — что за абревиатуры?", "Java Virtual Machine, Java Development Kit, Java Runtime Environment"));
        questions.add(new Question("Назови 3 основных принципа ООП.", "Наследование, Полиморфизм, Инкапсуляция. Иногда выделяют четвертый принцип - Абстракция"));
        questions.add(new Question("Модификаторы доступа (private, protected, default, public), расскажи, что знаешь.", "Это означает видимость переменной, объекта или метода. Private виден только внутри класса, default виден внутри класса и своего пакета, protected - виден внутри класса, пакета и внутри классов - наследников, public виден внутри всех классов."));
        questions.add(new Question("Что такое конструкция try->catch->finally? Для чего она предназначена?", "Эта конструкция предназначен для ловли различных ошибок и исключений. блок try - основное выполнение программы, catch - блок, куда мы попадаем в случае наличия ошибки при выполнении блока try, finally - финализирующий блок, куда мы попадаем в любом случае"));
        questions.add(new Question("В каких случаях мы не попадаем в блок finally try->catch->finally?", "Туда попадаем, если выполнится в блоках try->catch инструкция return, или в непредвиденных ситуациях, таких как зависание или вылет JVM, переполнение памяти и т.д."));
    }

    public Question add(String question, String answer) {
        Question questionNew = new Question(question, answer);
        questions.add(questionNew);
        return questionNew;
    }

    public Question add (Question question) {
        return question;
    }

    public Question remove(Question question) {
        return question;
    }

    public Collection <Question> getAll() {
        return questions;
    }

    public Question getRandomQuestion() {
        int i = ThreadLocalRandom.current().nextInt(questions.size());
        return questions.stream().skip(i).findFirst().orElse(null);
    }
}
