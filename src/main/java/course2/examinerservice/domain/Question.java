package course2.examinerservice.domain;

public record Question(String question, String answer) {


    public String getQuestion() {
        return this.question;
    }

    public String getAnswer() {
        return this.answer;
    }
}
