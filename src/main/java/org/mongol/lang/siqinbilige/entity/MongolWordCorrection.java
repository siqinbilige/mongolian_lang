package org.mongol.lang.siqinbilige.entity;

public class MongolWordCorrection extends BaseEntity {

	private String invalidWord;
	private String invalidWordSpelling;
	private String validWord;
	private String validWordSpelling;

	public String getInvalidWord() {
		return invalidWord;
	}

	public void setInvalidWord(String invalidWord) {
		this.invalidWord = invalidWord;
	}

	public String getInvalidWordSpelling() {
		return invalidWordSpelling;
	}

	public void setInvalidWordSpelling(String invalidWordSpelling) {
		this.invalidWordSpelling = invalidWordSpelling;
	}

	public String getValidWord() {
		return validWord;
	}

	public void setValidWord(String validWord) {
		this.validWord = validWord;
	}

	public String getValidWordSpelling() {
		return validWordSpelling;
	}

	public void setValidWordSpelling(String validWordSpelling) {
		this.validWordSpelling = validWordSpelling;
	}

}
