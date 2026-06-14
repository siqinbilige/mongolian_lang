UPDATE menu SET
	menu_name = translate(menu_name, U&'\202F', U&'\180E');

UPDATE almas_mongol SET
	mongol = translate(mongol, U&'\202F', U&'\180E'),
	mongol2 = translate(mongol2, U&'\202F', U&'\180E');

UPDATE cyrillic_big_dictionary SET
	mongol = translate(mongol, U&'\202F', U&'\180E'),
	mongol_org = translate(mongol_org, U&'\202F', U&'\180E');

UPDATE cyrillic_dictionary SET
	mongol = translate(mongol, U&'\202F', U&'\180E');

UPDATE cyrillic_mongol SET
	mongol = translate(mongol, U&'\202F', U&'\180E'),
	mongol_other = translate(mongol_other, U&'\202F', U&'\180E');

UPDATE cyrillic_mongol_abbreviation SET
	mongol = translate(mongol, U&'\202F', U&'\180E');

UPDATE cyrillic_mongol_multi_relation SET
	mongol = translate(mongol, U&'\202F', U&'\180E');

UPDATE cyrillic_mongol_special SET
	mongol = translate(mongol, U&'\202F', U&'\180E');

UPDATE cyrillic_mongol_supplement SET
	mongol = translate(mongol, U&'\202F', U&'\180E');

UPDATE menksoft_mongol SET
	mongol = translate(mongol, U&'\202F', U&'\180E');

UPDATE mongol_dictionary SET
	description = translate(description, U&'\202F', U&'\180E');

UPDATE mongol_dictionary_phrase SET
	phrase = translate(phrase, U&'\202F', U&'\180E'),
	description = translate(description, U&'\202F', U&'\180E');

UPDATE sainbilig_mongol SET
	mongol = translate(mongol, U&'\202F', U&'\180E');

UPDATE vertical_dictionary SET
	word = translate(word, U&'\202F', U&'\180E'),
	word_ambiguous = translate(word_ambiguous, U&'\202F', U&'\180E'),
	description = translate(description, U&'\202F', U&'\180E');
