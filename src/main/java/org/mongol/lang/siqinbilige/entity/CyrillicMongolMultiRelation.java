package org.mongol.lang.siqinbilige.entity;

public class CyrillicMongolMultiRelation extends BaseEntity {

	private long parentId;
	private String cyrillicPrev;
	private String cyrillicNext;
	private String mongol;
	private String mongolSpelling;

	public long getParentId() {
		return parentId;
	}

	public void setParentId(long parentId) {
		this.parentId = parentId;
	}

	public String getCyrillicPrev() {
		return cyrillicPrev;
	}

	public void setCyrillicPrev(String cyrillicPrev) {
		this.cyrillicPrev = cyrillicPrev;
	}

	public String getCyrillicNext() {
		return cyrillicNext;
	}

	public void setCyrillicNext(String cyrillicNext) {
		this.cyrillicNext = cyrillicNext;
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
