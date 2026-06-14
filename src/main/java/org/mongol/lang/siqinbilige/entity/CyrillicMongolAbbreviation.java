package org.mongol.lang.siqinbilige.entity;

public class CyrillicMongolAbbreviation extends BaseEntity {

	private String cyrillicShort;
	private String cyrillic;
	private String mongol;
	private String mongolSpelling;

	public String getCyrillicShort() {
		return cyrillicShort;
	}

	public void setCyrillicShort(String cyrillicShort) {
		this.cyrillicShort = cyrillicShort;
	}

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
