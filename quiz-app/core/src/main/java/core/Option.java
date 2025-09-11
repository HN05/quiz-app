package core;

import java.util.UUID;

public class Option {
	private String optionString;
	private UUID id;

	public Option(String optionString, UUID id) {
		this.optionString = optionString;
		this.id = id;
	}

	public Option(String optionString) {
		this(optionString, UUID.randomUUID());
	}

	public String getOptionString() {
		return optionString;
	}
	public UUID getId() {
		return id;
	}
}
