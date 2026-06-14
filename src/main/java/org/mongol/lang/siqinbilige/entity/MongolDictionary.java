package org.mongol.lang.siqinbilige.entity;

public class MongolDictionary extends BaseEntity {

	private int wordType;
	private String word;
	private String wordOther;
	private String pronunciation;
	private String description;
	private String wordSpelling;
	private String wordOtherSpelling;
	private String wordAmbiguous;

	public int getWordType() {
		return wordType;
	}

	public void setWordType(int wordType) {
		this.wordType = wordType;
	}

	public String getWordOther() {
		return wordOther;
	}

	public void setWordOther(String wordOther) {
		this.wordOther = wordOther;
	}

	public String getWord() {
		return word;
	}

	public void setWord(String word) {
		this.word = word;
	}

	public String getPronunciation() {
		return pronunciation;
	}

	public void setPronunciation(String pronunciation) {
		this.pronunciation = pronunciation;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getWordSpelling() {
		return wordSpelling;
	}

	public void setWordSpelling(String wordSpelling) {
		this.wordSpelling = wordSpelling;
	}

	public String getWordOtherSpelling() {
		return wordOtherSpelling;
	}

	public void setWordOtherSpelling(String wordOtherSpelling) {
		this.wordOtherSpelling = wordOtherSpelling;
	}

	public String getWordAmbiguous() {
		return wordAmbiguous;
	}

	public void setWordAmbiguous(String wordAmbiguous) {
		this.wordAmbiguous = wordAmbiguous;
	}

}
