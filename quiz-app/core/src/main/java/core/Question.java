package core;

import java.util.UUID;

public class Question {
 	private String question;
	private UUID correctOptionId;
	private Option[] options;

	public Option getCorrectOption() {
		for (Option option : options) {
			if (option.getId().equals(correctOptionId)) {
				return option;	
			}
		}
		throw new IllegalStateException("No correct option in correct options");
	}

	public Option[] getOptions() {
		return options;
	}

	public String getQuesition() {
		return question;
	}
}
