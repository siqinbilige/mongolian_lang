package org.mongol.lang.siqinbilige.entity;

public class SainbiligMongol extends BaseEntity {

	private String sainbilig;
	private String mongol;
	private String mongolSpelling;
	private int confirmed;

	public String getSainbilig() {
		return sainbilig;
	}

	public void setSainbilig(String sainbilig) {
		this.sainbilig = sainbilig;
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
