package core;

import java.util.Arrays;
import java.util.UUID;

public class Question {
 	private String question;
	private UUID correctOptionId;
	private Option[] options;

	public Question(String question, UUID correctOptionId, Option[] options) {
		this.question = question;
		this.correctOptionId = correctOptionId;
		this.options = Arrays.copyOf(options, options.length);
	}

	public Option getCorrectOption() {
		for (Option option : options) {
			if (option.getId().equals(correctOptionId)) {
				return option;	
			}
		}
		throw new IllegalStateException("No correct option in correct options");
	}

	public Option[] getOptions() {
		return Arrays.copyOf(options, options.length);
	}

	public String getQuesition() {
		return question;
	}
}
