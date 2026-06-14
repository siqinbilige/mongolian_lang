package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.MongolDictionaryPhrase;

public interface MongolDictionaryPhraseDao {

	List<MongolDictionaryPhrase> getAll();

	List<MongolDictionaryPhrase> getByWordId(long wordId);

	List<MongolDictionaryPhrase> found(String keyword, int limit);

	MongolDictionaryPhrase getById(long id);

	void updateWithInsert(MongolDictionaryPhrase entity);

	int delete(long id);
	
    boolean exists(long id);

}
