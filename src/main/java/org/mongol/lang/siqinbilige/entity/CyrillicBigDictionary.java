package org.mongol.lang.siqinbilige.entity;

public class CyrillicBigDictionary extends BaseEntity {

	private long parentId;
	private String word;
	private String description;
	private String descriptionMongol;
	private String mongol;
	private String mongolSpelling;

	public long getParentId() {
		return parentId;
	}

	public void setParentId(long parentId) {
		this.parentId = parentId;
	}

	public String getWord() {
		return word;
	}

	public void setWord(String word) {
		this.word = word;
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
