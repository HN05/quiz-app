package core;

import java.util.Iterator;
import java.util.Arrays;

public class Quiz implements Iterable<Question> {
	
	private Question[] questions;
	private String name;

    public String getName() {
		return name;
	}

	public Iterator<Question> iterator() {
		return Arrays.asList(questions).iterator();
	}
}
