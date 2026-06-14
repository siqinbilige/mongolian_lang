package org.mongol.lang.siqinbilige.entity;

public class MongolWord extends BaseEntity {

	private int wordType;
	private String word;
	private String pronunciation;
	private String rootWord;
	private String supplement;
	private String increase;
	private String decrease;
	private String description;
	private String spelling;
	private String wordAmbiguous;

	public int getWordType() {
		return wordType;
	}

	public void setWordType(int wordType) {
		this.wordType = wordType;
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

	public String getRootWord() {
		return rootWord;
	}

	public void setRootWord(String rootWord) {
		this.rootWord = rootWord;
	}

	public String getSupplement() {
		return supplement;
	}

	public void setSupplement(String supplement) {
		this.supplement = supplement;
	}

	public String getIncrease() {
		return increase;
	}

	public void setIncrease(String increase) {
		this.increase = increase;
	}

	public String getDecrease() {
		return decrease;
	}

	public void setDecrease(String decrease) {
		this.decrease = decrease;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getSpelling() {
		return spelling;
	}

	public void setSpelling(String spelling) {
		this.spelling = spelling;
	}

	public String getWordAmbiguous() {
		return wordAmbiguous;
	}

	public void setWordAmbiguous(String wordAmbiguous) {
		this.wordAmbiguous = wordAmbiguous;
	}

}
