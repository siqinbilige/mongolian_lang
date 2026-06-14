package org.mongol.lang.siqinbilige.entity;

public class MongolDictionaryPhrase extends BaseEntity {

	private long wordId;
	private String phrase;
	private String description;

	public long getWordId() {
		return wordId;
	}

	public void setWordId(long wordId) {
		this.wordId = wordId;
	}

	public String getPhrase() {
		return phrase;
	}

	public void setPhrase(String phrase) {
		this.phrase = phrase;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
