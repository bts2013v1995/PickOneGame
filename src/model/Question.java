package model;

public class Question {
	
	private int id;
	private String questionText;
	private String optionA;
	private String optionB;
	
	public Question(int id,String questionText,
			String optionA,String optionB) {
		
		this.id = id;
		this.questionText = questionText;
		this.optionA = optionA;
		this.optionB = optionB;
		
	}
	
	public int getId() {
		return id;
	}
	
	public String getQuestionText() {
		return questionText;
	}
	
	public String getOptionA() {
		return optionA;
	}
	
	public String getOptionB() {
		return optionB;
	}
	
	
}
