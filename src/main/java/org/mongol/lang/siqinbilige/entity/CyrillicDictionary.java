package org.mongol.lang.siqinbilige.entity;

public class CyrillicDictionary extends BaseEntity {

	private int dicType;
	private String cyrillic;
	private String mongol;
	private String mongolSpelling;
	private String description;
	private String descriptionMongol;

	public int getDicType() {
		return dicType;
	}

	public void setDicType(int dicType) {
		this.dicType = dicType;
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDescriptionMongol() {
		return descriptionMongol;
	}

	public void setDescriptionMongol(String descriptionMongol) {
		this.descriptionMongol = descriptionMongol;
	}

}
