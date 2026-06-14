package org.mongol.lang.siqinbilige.entity;

public class MenksoftMongol extends BaseEntity {

	private String menksoft;
	private String mongol;
	private String mongolSpelling;
	private int confirmed;

	public String getMenksoft() {
		return menksoft;
	}

	public void setMenksoft(String menksoft) {
		this.menksoft = menksoft;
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

	public int getConfirmed() {
		return confirmed;
	}

	public void setConfirmed(int confirmed) {
		this.confirmed = confirmed;
	}

}
