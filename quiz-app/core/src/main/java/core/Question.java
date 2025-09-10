package core;

import java.util.Arrays;
import java.util.Iterator;
import java.util.UUID;

public class Question implements Iterable<Option> {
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

	public Iterator<Option> iterator() {
		return Arrays.asList(options).iterator();
	}
}
