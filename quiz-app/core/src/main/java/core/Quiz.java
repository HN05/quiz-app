package core;

import java.util.Iterator;
import java.util.List;
import java.io.Serializable;

public class Quiz implements Iterable<Question>, Serializable {
	
	private List<Question> questions;
	private String name;

	public Quiz(List<Question> questions, String name) {
		this.questions = List.copyOf(questions);
		this.name = name;
	}

    public String getName() {
		return name;
	}

	public Iterator<Question> iterator() {
		return questions.iterator();
	}
}
