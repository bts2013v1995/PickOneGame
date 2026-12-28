
package model;

public class Answer {

    private int id;
    private String questionText;
    private String selectedOption;
    private String answeredAt;

    public Answer(int id, String questionText,
                  String selectedOption, String answeredAt) {

        this.id = id;
        this.questionText = questionText;
        this.selectedOption = selectedOption;
        this.answeredAt = answeredAt;
    }

    public int getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getSelectedOption() {
        return selectedOption;
    }

    public String getAnsweredAt() {
        return answeredAt;
    }
}
