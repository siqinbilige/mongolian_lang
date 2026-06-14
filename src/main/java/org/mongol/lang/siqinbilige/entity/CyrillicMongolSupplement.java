package org.mongol.lang.siqinbilige.entity;

public class CyrillicMongolSupplement extends BaseEntity {

	private String cyrillic;
	private String mongol;
	private String mongolSpelling;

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

}
