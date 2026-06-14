package org.mongol.lang.siqinbilige.entity;

public class CyrillicMongol extends BaseEntity {

	private String cyrillic;
	private String mongol;
	private String mongolSpelling;
	private String mongolOther;
	private String mongolOtherSpelling;
	private int isCorrect = 0;

	public String getCyrillic() {
		return cyrillic;
	}

	public void setCyrillic(String cyrillic) {
		this.cyrillic = cyrillic;
	}

	public String getMongol() {
		return mongol;
	}

	public void setMongol(String mongol) {
		this.mongol = mongol;
	}

	public String getMongolSpelling() {
		return mongolSpelling;
	}

	public void setMongolSpelling(String mongolSpelling) {
		this.mongolSpelling = mongolSpelling;
	}

	public String getMongolOther() {
		return mongolOther;
	}

	public void setMongolOther(String mongolOther) {
		this.mongolOther = mongolOther;
	}

	public String getMongolOtherSpelling() {
		return mongolOtherSpelling;
	}

	public void setMongolOtherSpelling(String mongolOtherSpelling) {
		this.mongolOtherSpelling = mongolOtherSpelling;
	}

	public int getIsCorrect() {
		return isCorrect;
	}

	public void setIsCorrect(int isCorrect) {
		this.isCorrect = isCorrect;
	}


}
