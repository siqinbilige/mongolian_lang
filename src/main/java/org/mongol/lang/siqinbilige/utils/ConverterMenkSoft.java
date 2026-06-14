package org.mongol.lang.siqinbilige.utils;

import java.util.HashMap;
import java.util.Map;

public class ConverterMenkSoft {

	public static final String MVS = "\u180E";
	
    public static final Map<String, String> MONGOL_PUNCTUATION_MAP = new HashMap<String, String>();
    static
    {
    	MONGOL_PUNCTUATION_MAP.put( "\uE234" , "\u1800" );
    	MONGOL_PUNCTUATION_MAP.put( "\uE235" , "\u1801" );
		MONGOL_PUNCTUATION_MAP.put( "\uE236" , "\u1802" );
		MONGOL_PUNCTUATION_MAP.put( "\uE237" , "\u1803" );
		MONGOL_PUNCTUATION_MAP.put( "\uE238" , "\u1804" );
		MONGOL_PUNCTUATION_MAP.put( "\uE239" , "\u1805" );
		MONGOL_PUNCTUATION_MAP.put( "\uE23A" , "\u1806" );
		MONGOL_PUNCTUATION_MAP.put( "\uE23B" , "\u1807" );
		MONGOL_PUNCTUATION_MAP.put( "\uE23C" , "\u1808" );
		MONGOL_PUNCTUATION_MAP.put( "\uE23D" , "\u1809" );
		MONGOL_PUNCTUATION_MAP.put( "\uE244" , "\u1810" );
		MONGOL_PUNCTUATION_MAP.put( "\uE243" , "\u00B7" );
		MONGOL_PUNCTUATION_MAP.put( "\uE245" , "\u1811" );
		MONGOL_PUNCTUATION_MAP.put( "\uE246" , "\u1812" );
		MONGOL_PUNCTUATION_MAP.put( "\uE247" , "\u1813" );
		MONGOL_PUNCTUATION_MAP.put( "\uE248" , "\u1814" );
		MONGOL_PUNCTUATION_MAP.put( "\uE249" , "\u1815" );
		MONGOL_PUNCTUATION_MAP.put( "\uE24A" , "\u1816" );
		MONGOL_PUNCTUATION_MAP.put( "\uE24B" , "\u1817" );
		MONGOL_PUNCTUATION_MAP.put( "\uE24C" , "\u1818" );
		MONGOL_PUNCTUATION_MAP.put( "\uE24D" , "\u1819" );
		MONGOL_PUNCTUATION_MAP.put( "\uE24E" , "\u2048" );
		MONGOL_PUNCTUATION_MAP.put( "\uE24F" , "\u2049" );
		MONGOL_PUNCTUATION_MAP.put( "\uE250" , "\uFE15" );
		MONGOL_PUNCTUATION_MAP.put( "\uE251" , "\uFE16" );
		MONGOL_PUNCTUATION_MAP.put( "\uE252" , "\uFE14" );
		MONGOL_PUNCTUATION_MAP.put( "\uE253" , "\uFE35" );
		MONGOL_PUNCTUATION_MAP.put( "\uE254" , "\uFE36" );
		MONGOL_PUNCTUATION_MAP.put( "\uE255" , "\uFE3F" );
		MONGOL_PUNCTUATION_MAP.put( "\uE256" , "\uFE40" );
		MONGOL_PUNCTUATION_MAP.put( "\uE257" , "\uFE47" );
		MONGOL_PUNCTUATION_MAP.put( "\uE258" , "\uFE48" );
		MONGOL_PUNCTUATION_MAP.put( "\uE259" , "\uFE3D" );
		MONGOL_PUNCTUATION_MAP.put( "\uE25A" , "\uFE3E" );
		MONGOL_PUNCTUATION_MAP.put( "\uE25B" , "\uFE43" );
		MONGOL_PUNCTUATION_MAP.put( "\uE25C" , "\uFE44" );
		MONGOL_PUNCTUATION_MAP.put( "\uE25D" , "\uFE10" );
		MONGOL_PUNCTUATION_MAP.put( "\uE260" , "\uFE31" );
		MONGOL_PUNCTUATION_MAP.put( "\uE261" , "\uFE31" );
		MONGOL_PUNCTUATION_MAP.put( "\uE262" , "\u0020" );
		MONGOL_PUNCTUATION_MAP.put( "\uE263" , "\u0020" );
    }
    
    public static final Map<String, String> MONGOL_CHAR_MAP = new HashMap<String, String>();
    static
    {
    	MONGOL_CHAR_MAP.put( "\uE700", "\u1820");
		MONGOL_CHAR_MAP.put( "\uE23E" , "\u180A" );
		MONGOL_CHAR_MAP.put( "\uE264" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE265" , "\u18210\u180B" );
		MONGOL_CHAR_MAP.put( "\uE266" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE267" , "\u1821" );
		MONGOL_CHAR_MAP.put( "\uE268" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE269" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE26A" , "\u180E\u1820" );
		MONGOL_CHAR_MAP.put( "\uE26B" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE26C" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE26D" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE26E" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE26F" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE270" , "\u1821" );
		MONGOL_CHAR_MAP.put( "\uE271" , "\u1821" );
		MONGOL_CHAR_MAP.put( "\uE272" , "\u1821\u180B" );
		MONGOL_CHAR_MAP.put( "\uE273" , "\u1821" );
		MONGOL_CHAR_MAP.put( "\uE274" , "\u180E\u1821" );
		MONGOL_CHAR_MAP.put( "\uE275" , "\u1821" );
		MONGOL_CHAR_MAP.put( "\uE276" , "\u1821" );
		MONGOL_CHAR_MAP.put( "\uE277" , "\u1821" );
		MONGOL_CHAR_MAP.put( "\uE278" , "\u1821" );
		MONGOL_CHAR_MAP.put( "\uE279" , "\u1822" );
		MONGOL_CHAR_MAP.put( "\uE27A" , "\u1822" );
		MONGOL_CHAR_MAP.put( "\uE27B" , "\u1822" );
		MONGOL_CHAR_MAP.put( "\uE27C" , "\u1822" );
		MONGOL_CHAR_MAP.put( "\uE27D" , "\u1822\u180B" );
		MONGOL_CHAR_MAP.put( "\uE27E" , "\u1822" );
		MONGOL_CHAR_MAP.put( "\uE27F" , "\u1822" );
		MONGOL_CHAR_MAP.put( "\uE280" , "\u1822" );
		MONGOL_CHAR_MAP.put( "\uE281" , "\u1822" );
		MONGOL_CHAR_MAP.put( "\uE282" , "\u1822" );
		MONGOL_CHAR_MAP.put( "\uE283" , "\u1823" );
		MONGOL_CHAR_MAP.put( "\uE284" , "\u1823" );
		MONGOL_CHAR_MAP.put( "\uE285" , "\u1823" );
		MONGOL_CHAR_MAP.put( "\uE286" , "\u1823" );
		MONGOL_CHAR_MAP.put( "\uE287" , "\u1823" );
		MONGOL_CHAR_MAP.put( "\uE288" , "\u1823\u180B" );
		MONGOL_CHAR_MAP.put( "\uE289" , "\u1823" );
		MONGOL_CHAR_MAP.put( "\uE28A" , "\u1823" );
		MONGOL_CHAR_MAP.put( "\uE28B" , "\u1824" );
		MONGOL_CHAR_MAP.put( "\uE28C" , "\u1824" );
		MONGOL_CHAR_MAP.put( "\uE28D" , "\u1824" );
		MONGOL_CHAR_MAP.put( "\uE28E" , "\u1824" );
		MONGOL_CHAR_MAP.put( "\uE28F" , "\u1824" );
		MONGOL_CHAR_MAP.put( "\uE290" , "\u1824\u180B" );
		MONGOL_CHAR_MAP.put( "\uE291" , "\u1824" );
		MONGOL_CHAR_MAP.put( "\uE292" , "\u1824" );
		MONGOL_CHAR_MAP.put( "\uE293" , "\u1825" );
		MONGOL_CHAR_MAP.put( "\uE294" , "\u1825\u180B" );
		MONGOL_CHAR_MAP.put( "\uE295" , "\u1825" );
		MONGOL_CHAR_MAP.put( "\uE296" , "\u1825" );
		MONGOL_CHAR_MAP.put( "\uE297" , "\u1825" );
		MONGOL_CHAR_MAP.put( "\uE298" , "\u1825" );
		MONGOL_CHAR_MAP.put( "\uE299" , "\u1825" );
		MONGOL_CHAR_MAP.put( "\uE29A" , "\u1825" );
		MONGOL_CHAR_MAP.put( "\uE29B" , "\u1825\u180C" );
		MONGOL_CHAR_MAP.put( "\uE29C" , "\u1825" );
		MONGOL_CHAR_MAP.put( "\uE29D" , "\u1825" );
		MONGOL_CHAR_MAP.put( "\uE29E" , "\u1825" );
		MONGOL_CHAR_MAP.put( "\uE29F" , "\u1825" );
		MONGOL_CHAR_MAP.put( "\uE2A0" , "\u1826" );
		MONGOL_CHAR_MAP.put( "\uE2A1" , "\u1826\u180B" );
		MONGOL_CHAR_MAP.put( "\uE2A2" , "\u1826" );
		MONGOL_CHAR_MAP.put( "\uE2A3" , "\u1826" );
		MONGOL_CHAR_MAP.put( "\uE2A4" , "\u1826" );
		MONGOL_CHAR_MAP.put( "\uE2A5" , "\u1826" );
		MONGOL_CHAR_MAP.put( "\uE2A6" , "\u1826" );
		MONGOL_CHAR_MAP.put( "\uE2A7" , "\u1826" );
		MONGOL_CHAR_MAP.put( "\uE2A8" , "\u1826\u180C" );
		MONGOL_CHAR_MAP.put( "\uE2A9" , "\u1826" );
		MONGOL_CHAR_MAP.put( "\uE2AA" , "\u1826" );
		MONGOL_CHAR_MAP.put( "\uE2AB" , "\u1826" );
		MONGOL_CHAR_MAP.put( "\uE2AC" , "\u1826" );
		MONGOL_CHAR_MAP.put( "\uE2AD" , "\u1827" );
		MONGOL_CHAR_MAP.put( "\uE2AE" , "\u1827" );
		MONGOL_CHAR_MAP.put( "\uE2AF" , "\u1827" );
		MONGOL_CHAR_MAP.put( "\uE2B0" , "\u1827" );
		MONGOL_CHAR_MAP.put( "\uE2B1" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE2B2" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE2B3" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE2B4" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE2B5" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE2B6" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE2B7" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE2B8" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE2B9" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE2BA" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE2BF" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE2C0" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE2BB" , "\u1829" );
		MONGOL_CHAR_MAP.put( "\uE2BC" , "\u1829" );
		MONGOL_CHAR_MAP.put( "\uE2BD" , "\u1829" );
		MONGOL_CHAR_MAP.put( "\uE2BE" , "\u1829" );
		MONGOL_CHAR_MAP.put( "\uE2C1" , "\u182A" );
		MONGOL_CHAR_MAP.put( "\uE2C2" , "\u182A" );
		MONGOL_CHAR_MAP.put( "\uE2C3" , "\u182A" );
		MONGOL_CHAR_MAP.put( "\uE2C4" , "\u182A" );
		MONGOL_CHAR_MAP.put( "\uE2C5" , "\u182A" );
		MONGOL_CHAR_MAP.put( "\uE2C6" , "\u182A" );
		MONGOL_CHAR_MAP.put( "\uE2C7" , "\u182A" );
		MONGOL_CHAR_MAP.put( "\uE2C8" , "\u182B" );
		MONGOL_CHAR_MAP.put( "\uE2C9" , "\u182B" );
		MONGOL_CHAR_MAP.put( "\uE2CA" , "\u182B" );
		MONGOL_CHAR_MAP.put( "\uE2CB" , "\u182B" );
		MONGOL_CHAR_MAP.put( "\uE2CC" , "\u182B" );
		MONGOL_CHAR_MAP.put( "\uE2CD" , "\u182B" );
		MONGOL_CHAR_MAP.put( "\uE2CE" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2CF" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2D0" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2D1" , "\u182D\u180C" );
		MONGOL_CHAR_MAP.put( "\uE2D2" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2D3" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2D4" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2D5" , "\u182C\u180C" );
		MONGOL_CHAR_MAP.put( "\uE2D6" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2D7" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2D8" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2D9" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2DA" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2DB" , "\u182C\u180C" );
		MONGOL_CHAR_MAP.put( "\uE2DC" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2DD" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2DE" , "\u182C\u180C" );
		MONGOL_CHAR_MAP.put( "\uE2DF" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2E0" , "\u182C\u180C" );
		MONGOL_CHAR_MAP.put( "\uE2E1" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2E2" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2E3" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2E4" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2E5" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE2E6" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2E7" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2E8" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2E9" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2EA" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2EB" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2EC" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2ED" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2EE" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2EF" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2F0" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE2F1" , "\u182E" );
		MONGOL_CHAR_MAP.put( "\uE2F2" , "\u182E" );
		MONGOL_CHAR_MAP.put( "\uE2F3" , "\u182E" );
		MONGOL_CHAR_MAP.put( "\uE2F4" , "\u182E" );
		MONGOL_CHAR_MAP.put( "\uE2F5" , "\u182E" );
		MONGOL_CHAR_MAP.put( "\uE2F6" , "\u182E" );
		MONGOL_CHAR_MAP.put( "\uE2F7" , "\u182F" );
		MONGOL_CHAR_MAP.put( "\uE2F8" , "\u182F" );
		MONGOL_CHAR_MAP.put( "\uE2F9" , "\u182F" );
		MONGOL_CHAR_MAP.put( "\uE2FA" , "\u182F" );
		MONGOL_CHAR_MAP.put( "\uE2FB" , "\u182F" );
		MONGOL_CHAR_MAP.put( "\uE2FC" , "\u182F" );
		MONGOL_CHAR_MAP.put( "\uE2FD" , "\u1830" );
		MONGOL_CHAR_MAP.put( "\uE2FE" , "\u1830" );
		MONGOL_CHAR_MAP.put( "\uE2FF" , "\u1830" );
		MONGOL_CHAR_MAP.put( "\uE300" , "\u1830" );
		MONGOL_CHAR_MAP.put( "\uE301" , "\u1830" );
		MONGOL_CHAR_MAP.put( "\uE302" , "\u1830" );
		MONGOL_CHAR_MAP.put( "\uE303" , "\u1831" );
		MONGOL_CHAR_MAP.put( "\uE304" , "\u1831" );
		MONGOL_CHAR_MAP.put( "\uE305" , "\u1831" );
		MONGOL_CHAR_MAP.put( "\uE306" , "\u1831" );
		MONGOL_CHAR_MAP.put( "\uE307" , "\u1831" );
		MONGOL_CHAR_MAP.put( "\uE308" , "\u1832" );
		MONGOL_CHAR_MAP.put( "\uE309" , "\u1832" );
		MONGOL_CHAR_MAP.put( "\uE30A" , "\u1832" );
		MONGOL_CHAR_MAP.put( "\uE30B" , "\u1832" );
		MONGOL_CHAR_MAP.put( "\uE30C" , "\u1832" );
		MONGOL_CHAR_MAP.put( "\uE30D" , "\u1832" );
		MONGOL_CHAR_MAP.put( "\uE30E" , "\u1832" );
		MONGOL_CHAR_MAP.put( "\uE30F" , "\u1833" );
		MONGOL_CHAR_MAP.put( "\uE310" , "\u1833" );
		MONGOL_CHAR_MAP.put( "\uE311" , "\u1833" );
		MONGOL_CHAR_MAP.put( "\uE312" , "\u1833" );
		MONGOL_CHAR_MAP.put( "\uE313" , "\u1833" );
		MONGOL_CHAR_MAP.put( "\uE314" , "\u1833" );
		MONGOL_CHAR_MAP.put( "\uE315" , "\u1834" );
		MONGOL_CHAR_MAP.put( "\uE316" , "\u1834" );
		MONGOL_CHAR_MAP.put( "\uE317" , "\u1834" );
		MONGOL_CHAR_MAP.put( "\uE318" , "\u1835" );
		MONGOL_CHAR_MAP.put( "\uE319" , "\u1835" );
		MONGOL_CHAR_MAP.put( "\uE31A" , "\u1835" );
		MONGOL_CHAR_MAP.put( "\uE31B" , "\u1835" );
		MONGOL_CHAR_MAP.put( "\uE31C" , "\u1835" );
		MONGOL_CHAR_MAP.put( "\uE31D" , "\u1835" );
		MONGOL_CHAR_MAP.put( "\uE31E" , "\u1836" );
		MONGOL_CHAR_MAP.put( "\uE31F" , "\u1836" );
		MONGOL_CHAR_MAP.put( "\uE320" , "\u1836" );
		MONGOL_CHAR_MAP.put( "\uE321" , "\u1822" );
		MONGOL_CHAR_MAP.put( "\uE322" , "\u1837" );
		MONGOL_CHAR_MAP.put( "\uE323" , "\u1837" );
		MONGOL_CHAR_MAP.put( "\uE324" , "\u1837" );
		MONGOL_CHAR_MAP.put( "\uE325" , "\u1837" );
		MONGOL_CHAR_MAP.put( "\uE326" , "\u1837" );
		MONGOL_CHAR_MAP.put( "\uE327" , "\u1837" );
		MONGOL_CHAR_MAP.put( "\uE328" , "\u1837" );
		MONGOL_CHAR_MAP.put( "\uE329" , "\u1838" );
		MONGOL_CHAR_MAP.put( "\uE32A" , "\u1838" );
		MONGOL_CHAR_MAP.put( "\uE32B" , "\u1838" );
		MONGOL_CHAR_MAP.put( "\uE32C" , "\u1838" );
		MONGOL_CHAR_MAP.put( "\uE32D" , "\u1839" );
		MONGOL_CHAR_MAP.put( "\uE32E" , "\u1839" );
		MONGOL_CHAR_MAP.put( "\uE32F" , "\u1839" );
		MONGOL_CHAR_MAP.put( "\uE330" , "\u1839" );
		MONGOL_CHAR_MAP.put( "\uE331" , "\u1839" );
		MONGOL_CHAR_MAP.put( "\uE332" , "\u1839" );
		MONGOL_CHAR_MAP.put( "\uE333" , "\u183A" );
		MONGOL_CHAR_MAP.put( "\uE334" , "\u183A" );
		MONGOL_CHAR_MAP.put( "\uE335" , "\u183A" );
		MONGOL_CHAR_MAP.put( "\uE336" , "\u183A" );
		MONGOL_CHAR_MAP.put( "\uE337" , "\u183A" );
		MONGOL_CHAR_MAP.put( "\uE338" , "\u183A" );
		MONGOL_CHAR_MAP.put( "\uE339" , "\u183B" );
		MONGOL_CHAR_MAP.put( "\uE33A" , "\u183B" );
		MONGOL_CHAR_MAP.put( "\uE33B" , "\u183B" );
		MONGOL_CHAR_MAP.put( "\uE33C" , "\u183B" );
		MONGOL_CHAR_MAP.put( "\uE33D" , "\u183B" );
		MONGOL_CHAR_MAP.put( "\uE33E" , "\u183B" );
		MONGOL_CHAR_MAP.put( "\uE33F" , "\u183C" );
		MONGOL_CHAR_MAP.put( "\uE340" , "\u183C" );
		MONGOL_CHAR_MAP.put( "\uE341" , "\u183C" );
		MONGOL_CHAR_MAP.put( "\uE342" , "\u183D" );
		MONGOL_CHAR_MAP.put( "\uE343" , "\u183D" );
		MONGOL_CHAR_MAP.put( "\uE344" , "\u183D" );
		MONGOL_CHAR_MAP.put( "\uE345" , "\u183E" );
		MONGOL_CHAR_MAP.put( "\uE346" , "\u183E" );
		MONGOL_CHAR_MAP.put( "\uE347" , "\u183E" );
		MONGOL_CHAR_MAP.put( "\uE348" , "\u183F" );
		MONGOL_CHAR_MAP.put( "\uE349" , "\u183F" );
		MONGOL_CHAR_MAP.put( "\uE34A" , "\u183F" );
		MONGOL_CHAR_MAP.put( "\uE34B" , "\u1840" );
		MONGOL_CHAR_MAP.put( "\uE34C" , "\u1840" );
		MONGOL_CHAR_MAP.put( "\uE34D" , "\u1840" );
		MONGOL_CHAR_MAP.put( "\uE34E" , "\u1841" );
		MONGOL_CHAR_MAP.put( "\uE34F" , "\u1842" );
    }

    public static final Map<String, String> TODO_PUNCTUATION_MAP = new HashMap<String, String>();
    static
    {
        // Todo
    	TODO_PUNCTUATION_MAP.put( "\uE36E" , "\uFE10" );
    	TODO_PUNCTUATION_MAP.put( "\uE36F" , "\uFE11" );
    	TODO_PUNCTUATION_MAP.put( "\uE370" , "\uFE12" );
    	TODO_PUNCTUATION_MAP.put( "\uE40B" , ">-<" );
	};

	public static final Map<String, String> TODO_CHAR_MAP = new HashMap<String, String>();
    static
    {
        // Todo
        TODO_CHAR_MAP.put( "\uE371" , "\u1820" );
        TODO_CHAR_MAP.put( "\uE372" , "\u1820" );
        TODO_CHAR_MAP.put( "\uE373" , "\u1820" );
        TODO_CHAR_MAP.put( "\uE374" , "\u1820" );
        TODO_CHAR_MAP.put( "\uE375" , "\u1820" );
        TODO_CHAR_MAP.put( "\uE376" , "\u1820\u1843" );
        TODO_CHAR_MAP.put( "\uE377" , "\u1843" );
        TODO_CHAR_MAP.put( "\uE378" , "\u1843\u180B" );
        TODO_CHAR_MAP.put( "\uE379" , "\u1820" );
        TODO_CHAR_MAP.put( "\uE37A" , "\u1843" );
        TODO_CHAR_MAP.put( "\uE37B" , "\u1843" );
        TODO_CHAR_MAP.put( "\uE37C" , "\u1844" );
        TODO_CHAR_MAP.put( "\uE37D" , "\u1844" );
        TODO_CHAR_MAP.put( "\uE37E" , "\u1844" );
        TODO_CHAR_MAP.put( "\uE37F" , "\u1844" );
        TODO_CHAR_MAP.put( "\uE380" , "\u1844" );
        TODO_CHAR_MAP.put( "\uE381" , "\u1845" );
        TODO_CHAR_MAP.put( "\uE382" , "\u1845" );
        TODO_CHAR_MAP.put( "\uE383" , "\u1845" );
        TODO_CHAR_MAP.put( "\uE384" , "\u1845" );
        TODO_CHAR_MAP.put( "\uE385" , "\u1845\u180B" );
        TODO_CHAR_MAP.put( "\uE386" , "\u1845" );
        TODO_CHAR_MAP.put( "\uE387" , "\u1846" );
        TODO_CHAR_MAP.put( "\uE388" , "\u1846" );
        TODO_CHAR_MAP.put( "\uE389" , "\u1846" );
        TODO_CHAR_MAP.put( "\uE38A" , "\u1846" );
        TODO_CHAR_MAP.put( "\uE38B" , "\u1846\u180B" );
        TODO_CHAR_MAP.put( "\uE38C" , "\u1846" );
        TODO_CHAR_MAP.put( "\uE38D" , "\u1846" );
        TODO_CHAR_MAP.put( "\uE38E" , "\u1847" );
        TODO_CHAR_MAP.put( "\uE38F" , "\u1847" );
        TODO_CHAR_MAP.put( "\uE390" , "\u1847" );
        TODO_CHAR_MAP.put( "\uE391" , "\u1847" );
        TODO_CHAR_MAP.put( "\uE392" , "\u1847" );
        TODO_CHAR_MAP.put( "\uE393" , "\u1847\u180B" );
        TODO_CHAR_MAP.put( "\uE394" , "\u1847\u180B" );
        TODO_CHAR_MAP.put( "\uE395" , "\u1847" );
        TODO_CHAR_MAP.put( "\uE396" , "\u1847" );
        TODO_CHAR_MAP.put( "\uE397" , "\u1847\u180B" );
        TODO_CHAR_MAP.put( "\uE398" , "\u1848" );
        TODO_CHAR_MAP.put( "\uE399" , "\u1848" );
        TODO_CHAR_MAP.put( "\uE39A" , "\u1848" );
        TODO_CHAR_MAP.put( "\uE39B" , "\u1848" );
        TODO_CHAR_MAP.put( "\uE39C" , "\u1848\u180B" );
        TODO_CHAR_MAP.put( "\uE39D" , "\u1848" );
        TODO_CHAR_MAP.put( "\uE39E" , "\u1848" );
        TODO_CHAR_MAP.put( "\uE39F" , "\u1849" );
        TODO_CHAR_MAP.put( "\uE3A0" , "\u1849" );
        TODO_CHAR_MAP.put( "\uE3A1" , "\u1849" );
        TODO_CHAR_MAP.put( "\uE3A2" , "\u1849" );
        TODO_CHAR_MAP.put( "\uE3A3" , "\u1849" );
        TODO_CHAR_MAP.put( "\uE3A4" , "\u1849\u180B" );
        TODO_CHAR_MAP.put( "\uE3A5" , "\u1849" );
        TODO_CHAR_MAP.put( "\uE3A6" , "\u1849" );
        TODO_CHAR_MAP.put( "\uE3A7" , "\u1828" );
        TODO_CHAR_MAP.put( "\uE3A8" , "\u1828" );
        TODO_CHAR_MAP.put( "\uE3A9" , "\u1828" );
        TODO_CHAR_MAP.put( "\uE3AA" , "\u1828" );
        TODO_CHAR_MAP.put( "\uE3AB" , "\u1828" );
        TODO_CHAR_MAP.put( "\uE3AC" , "\u184A" );
        TODO_CHAR_MAP.put( "\uE3AD" , "\u184A" );
        TODO_CHAR_MAP.put( "\uE3AE" , "\u1828" );
        TODO_CHAR_MAP.put( "\uE3AF" , "\u1828" );
        TODO_CHAR_MAP.put( "\uE3B0" , "\u184B" );
        TODO_CHAR_MAP.put( "\uE3B1" , "\u184B" );
        TODO_CHAR_MAP.put( "\uE3B2" , "\u184B" );
        TODO_CHAR_MAP.put( "\uE3B3" , "\u184B" );
        TODO_CHAR_MAP.put( "\uE3B4" , "\u184B" );
        TODO_CHAR_MAP.put( "\uE3B5" , "\u184B" );
        TODO_CHAR_MAP.put( "\uE3B6" , "\u184C" );
        TODO_CHAR_MAP.put( "\uE3B7" , "\u184C" );
        TODO_CHAR_MAP.put( "\uE3B8" , "\u184C" );
        TODO_CHAR_MAP.put( "\uE3B9" , "\u184C" );
        TODO_CHAR_MAP.put( "\uE3BA" , "\u184C" );
        TODO_CHAR_MAP.put( "\uE3BB" , "\u184C" );
        TODO_CHAR_MAP.put( "\uE3BC" , "\u184D" );
        TODO_CHAR_MAP.put( "\uE3BD" , "\u184D" );
        TODO_CHAR_MAP.put( "\uE3BE" , "\u184D" );
        TODO_CHAR_MAP.put( "\uE3BF" , "\u184D" );
        TODO_CHAR_MAP.put( "\uE3C0" , "\u184D" );
        TODO_CHAR_MAP.put( "\uE3C1" , "\u184D" );
        TODO_CHAR_MAP.put( "\uE3C2" , "\u184D" );
        TODO_CHAR_MAP.put( "\uE3C3" , "\u184D" );
        TODO_CHAR_MAP.put( "\uE3C4" , "\u184E" );
        TODO_CHAR_MAP.put( "\uE3C5" , "\u184E" );
        TODO_CHAR_MAP.put( "\uE3C6" , "\u184E" );
        TODO_CHAR_MAP.put( "\uE3C7" , "\u184E" );
        TODO_CHAR_MAP.put( "\uE3C8" , "\u184E" );
        TODO_CHAR_MAP.put( "\uE3C9" , "\u184E" );
        TODO_CHAR_MAP.put( "\uE3CA" , "\u184E" );
        TODO_CHAR_MAP.put( "\uE3CB" , "\u184E" );
        TODO_CHAR_MAP.put( "\uE3CC" , "\u184F" );
        TODO_CHAR_MAP.put( "\uE3CD" , "\u184F" );
        TODO_CHAR_MAP.put( "\uE3CE" , "\u184F" );
        TODO_CHAR_MAP.put( "\uE3CF" , "\u182F" );
        TODO_CHAR_MAP.put( "\uE3D0" , "\u182F" );
        TODO_CHAR_MAP.put( "\uE3D1" , "\u182F" );
        TODO_CHAR_MAP.put( "\uE3D2" , "\u1830" );
        TODO_CHAR_MAP.put( "\uE3D3" , "\u1830" );
        TODO_CHAR_MAP.put( "\uE3D4" , "\u1830" );
        TODO_CHAR_MAP.put( "\uE3D5" , "\u1831" );
        TODO_CHAR_MAP.put( "\uE3D6" , "\u1831" );
        TODO_CHAR_MAP.put( "\uE3D7" , "\u1831" );
        TODO_CHAR_MAP.put( "\uE3D8" , "\u1850" );
        TODO_CHAR_MAP.put( "\uE3D9" , "\u1850" );
        TODO_CHAR_MAP.put( "\uE3DA" , "\u1850" );
        TODO_CHAR_MAP.put( "\uE3DB" , "\u1851" );
        TODO_CHAR_MAP.put( "\uE3DC" , "\u1851" );
        TODO_CHAR_MAP.put( "\uE3DD" , "\u1852" );
        TODO_CHAR_MAP.put( "\uE3DE" , "\u1852" );
        TODO_CHAR_MAP.put( "\uE3DF" , "\u1852" );
        TODO_CHAR_MAP.put( "\uE3E0" , "\u1853" );
        TODO_CHAR_MAP.put( "\uE3E1" , "\u1853" );
        TODO_CHAR_MAP.put( "\uE3E2" , "\u1853" );
        TODO_CHAR_MAP.put( "\uE3E3" , "\u1854" );
        TODO_CHAR_MAP.put( "\uE3E4" , "\u1854" );
        TODO_CHAR_MAP.put( "\uE3E5" , "\u1854" );
        TODO_CHAR_MAP.put( "\uE3E6" , "\u1834" );
        TODO_CHAR_MAP.put( "\uE3E7" , "\u1834" );
        TODO_CHAR_MAP.put( "\uE3E8" , "\u1834" );
        TODO_CHAR_MAP.put( "\uE3E9" , "\u1855" );
        TODO_CHAR_MAP.put( "\uE3EA" , "\u1855" );
        TODO_CHAR_MAP.put( "\uE3EC" , "\u1837" );
        TODO_CHAR_MAP.put( "\uE3EB" , "\u1837" );
        TODO_CHAR_MAP.put( "\uE3ED" , "\u1837" );
        TODO_CHAR_MAP.put( "\uE3EE" , "\u1836" );
        TODO_CHAR_MAP.put( "\uE3EF" , "\u1856" );
        TODO_CHAR_MAP.put( "\uE3F0" , "\u1856" );
        TODO_CHAR_MAP.put( "\uE3F1" , "\u1838" );
        TODO_CHAR_MAP.put( "\uE3F2" , "\u1838" );
        TODO_CHAR_MAP.put( "\uE3F3" , "\u1857" );
        TODO_CHAR_MAP.put( "\uE3F4" , "\u1857" );
        TODO_CHAR_MAP.put( "\uE3F5" , "\u1857" );
        TODO_CHAR_MAP.put( "\uE3F6" , "\u1857" );
        TODO_CHAR_MAP.put( "\uE3F7" , "\u1857" );
        TODO_CHAR_MAP.put( "\uE3F8" , "\u1857" );
        TODO_CHAR_MAP.put( "\uE3F9" , "\u1858" );
        TODO_CHAR_MAP.put( "\uE3FA" , "\u1858" );
        TODO_CHAR_MAP.put( "\uE3FB" , "\u1858" );
        TODO_CHAR_MAP.put( "\uE3FC" , "\u1858" );
        TODO_CHAR_MAP.put( "\uE3FD" , "\u1858" );
        TODO_CHAR_MAP.put( "\uE3FE" , "\u1858" );
        TODO_CHAR_MAP.put( "\uE3FF" , "\u1859" );
        TODO_CHAR_MAP.put( "\uE400" , "\u1859" );
        TODO_CHAR_MAP.put( "\uE401" , "\u1859" );
        TODO_CHAR_MAP.put( "\uE402" , "\u1840" );
        TODO_CHAR_MAP.put( "\uE403" , "\u1840" );
        TODO_CHAR_MAP.put( "\uE404" , "\u185A" );
        TODO_CHAR_MAP.put( "\uE405" , "\u185A" );
        TODO_CHAR_MAP.put( "\uE406" , "\u185B" );
        TODO_CHAR_MAP.put( "\uE407" , "\u185B" );
        TODO_CHAR_MAP.put( "\uE408" , "\u185C" );
        TODO_CHAR_MAP.put( "\uE409" , "\u185C" );
        TODO_CHAR_MAP.put( "\uE40A" , "\u185C" );
        TODO_CHAR_MAP.put( "\uE40C" , "\u1841" );
        TODO_CHAR_MAP.put( "\uE40D" , "\u1820\u1843" );
	};

	public static String convertToMongol( String lineOfText, MenksoftWordMap menksoftWordMap ) {
		MongolMap mongolMap = new MongolMap();
		MongolMap mongolCorrectionMap = new MongolMap();
		Map<String,String> menksoftWordMapNew = new HashMap<String,String>();

		return convertToMongol( lineOfText, menksoftWordMap, mongolMap, mongolCorrectionMap, menksoftWordMapNew );
	}

	public static String convertToMongol( 
			String lineOfText,
			MenksoftWordMap menksoftWordMap,
			MongolMap mongolMap,
			MongolMap mongolCorrectionMap,
			Map<String,String> menksoftWordMapNew ) {

		if( lineOfText == null ) {
			return lineOfText;
		}

		String line = lineOfText.trim();

		char ch = ' ';
		char next = ' ';
		int len = line.length();
		StringBuilder sbLine = new StringBuilder();
		StringBuilder sb = new StringBuilder();
		for ( int i=0; i<len; i++) {
			ch = line.charAt(i);
			next =' ';
			if( i<(len-1) ) {
				next = line.charAt(i+1);
			}
			if ( isMenkSoftMonglianCharacter( String.valueOf( ch ) ) ) {
				sb.append( ch );
				if( isMenkSoftMonglianLastCharacter(ch) &&
						next != 0xE269 &&
						next != 0xE26A &&
						next != 0xE26B &&
						next != 0xE274 &&
						next != 0xE275 ) {
					String wordUnicode = convertToMongolOneWord( sb.toString(), menksoftWordMap.map, mongolMap, mongolCorrectionMap, menksoftWordMapNew  );
					if( wordUnicode.startsWith(MVS) ) {
						while( sbLine.length() > 0 && sbLine.charAt(sbLine.length()-1) == ' ' ) {
							sbLine.deleteCharAt(sbLine.length()-1);
						}
					}
					sbLine.append( wordUnicode );
					sbLine.append(" ");
					sb = new StringBuilder("");
				}
			} else {
				if( ch == ' ' && ( next == '\uE269' || next == '\uE26A' || next == '\uE26B' || next == '\uE274'  || next == '\uE275' ) ) {
					continue;
				}
				if ( sb.length() > 0 ) {
					String wordUnicode = convertToMongolOneWord( sb.toString(), menksoftWordMap.map, mongolMap, mongolCorrectionMap, menksoftWordMapNew  );
					if( wordUnicode.startsWith(MVS) ) {
						while( sbLine.length() > 0 && sbLine.charAt(sbLine.length()-1) == ' ' ) {
							sbLine.deleteCharAt(sbLine.length()-1);
						}
					}
					sbLine.append( wordUnicode );
					sb = new StringBuilder("");
				}
				if( ch == '\uE236' || 
					ch == '\uE237' || 
					ch == '\uE238' || 
					ch == '\uE239' || 
					ch == '\uE24E' || 
					ch == '\uE24F' || 
					ch == '\uE250' || 
					ch == '\uE251' || 
					ch == '\uE252' ) {

					while( sbLine.length() > 0 && sbLine.charAt(sbLine.length()-1) == ' ' ) {
						sbLine.deleteCharAt(sbLine.length()-1);
					}
				}
				
				if( MONGOL_PUNCTUATION_MAP.containsKey( String.valueOf(ch) ) ) {
					sbLine.append( MONGOL_PUNCTUATION_MAP.get( String.valueOf(ch) ) );
				} else {
					sbLine.append( String.valueOf(ch) );
				}
			}
		}

		if ( sb.length() > 0 ) {
			String wordUnicode = convertToMongolOneWord( sb.toString(), menksoftWordMap.map, mongolMap, mongolCorrectionMap, menksoftWordMapNew  );
			if( wordUnicode.startsWith(MVS) ) {
				while( sbLine.length() > 0 && sbLine.charAt(sbLine.length()-1) == ' ' ) {
					sbLine.deleteCharAt(sbLine.length()-1);
				}
			}
			sbLine.append( wordUnicode );
			sb = new StringBuilder("");
		}
		
		return sbLine.toString();
	}

	private static String convertToMongolOneWord(
			String word,
			Map<String,String> menksoftWordMap,
			MongolMap mongolMap,
			MongolMap mongolCorrectionMap,
			Map<String,String> menksoftWordMapNew ) {

		if( word == null || word.trim().length() <= 0 ) {
			return word;
		}

		String tmp = word.trim();

		if( menksoftWordMap == null ) {
			menksoftWordMap = new HashMap<String,String>();
		}

		if( menksoftWordMap.containsKey(tmp) ) {
			return menksoftWordMap.get(tmp);
		}
		
		int len = tmp.length()-1;
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < tmp.length(); i++) {
			String ch = tmp.substring( i, i+1 );
			String chU = "";
			String prev = " ";
			String next = " ";
			if( i > 0 ) {
				prev = tmp.substring( i-1, i );
			}
			if ( i < len ) {
				next = tmp.substring( i+1, i+2 );
			}

			if ( isMenkSoftMonglianCharacter( String.valueOf( prev ) ) && "\uE23E".equals( ch ) && isMenkSoftMonglianCharacter( String.valueOf( next ) ) ) {
				; // 180A
			} else if ( ("\uE262".equals( ch ) || "\uE263".equals( ch ) ) ) {
				if ( "\uE262".equals( next ) || "\uE263".equals( next ) || !isMenkSoftMonglianCharacter( String.valueOf( next ) ) ) {
					chU = "\u0020";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE267".equals( ch ) ) {
				if( next.equals("\uE26C") || next.equals("\uE26D") ) {
					chU = "\u1820";
					i++;
				} else if( next.equals("\uE27E") ) {
					chU = "\u1822";
				} else if( next.equals("\uE289") ) {
					chU = "\u1823";
					i++;
				} else if( next.equals("\uE291") ) {
					chU = "\u1824";
					i++;
				} else if( next.equals("\uE29E") ) {
					chU = "\u1825";
					i++;
				} else if( next.equals("\uE2AB") ) {
					chU = "\u1826";
					i++;
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE268".equals( ch ) || "\uE273".equals( ch ) ) {
				if( prev.equals("\uE26C") ||
					prev.equals("\uE26D") ||
					prev.equals("\uE26F") ||
					prev.equals("\uE276") ||
					prev.equals("\uE277") ||
					prev.equals("\uE278") ||
					prev.equals("\uE27E") ||
					prev.equals("\uE27F") ||
					prev.equals("\uE280") ||
					prev.equals("\uE286") ||
					prev.equals("\uE287") ||
					prev.equals("\uE289") ||
					prev.equals("\uE28A") ||
					prev.equals("\uE28E") ||
					prev.equals("\uE28F") ||
					prev.equals("\uE291") ||
					prev.equals("\uE292") ||
					prev.equals("\uE299") ||
					prev.equals("\uE29A") ||
					prev.equals("\uE29E") ||
					prev.equals("\uE29F") ||
					prev.equals("\uE2A6") ||
					prev.equals("\uE2A7") ||
					prev.equals("\uE2AB") ||
					prev.equals("\uE2AC") ) {
					chU = "\u1828";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE26A".equals( ch ) ) {
				chU = "\u180E\u1820";
			} else if ( "\uE26C".equals( ch ) ) {
				if( !isMenkSoftMonglianCharacter(next) ) {
					chU = "\u1820\u180A";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE26D".equals( ch ) ) {
				if( !isMenkSoftMonglianCharacter(next) ) {
					chU = "\u1820\u180A";
				} else {
					chU = "\u1820";
				}
			} else if ( "\uE276".equals( ch ) ) {
				if( ( prev.equals("\uE266") ||
						prev.equals("\uE26C") ||
						prev.equals("\uE271") ||
						prev.equals("\uE276") ||
						prev.equals("\uE27A") ||
						prev.equals("\uE27E") ||
						prev.equals("\uE284") ||
						prev.equals("\uE289") ||
						prev.equals("\uE28C") ||
						prev.equals("\uE291") ||
						prev.equals("\uE295") ||
						prev.equals("\uE29B") ||
						prev.equals("\uE29C") ||
						prev.equals("\uE29D") ||
						prev.equals("\uE29E") ||
						prev.equals("\uE2A2") ||
						prev.equals("\uE2A8") ||
						prev.equals("\uE2A9") ||
						prev.equals("\uE2AA") ||
						prev.equals("\uE2AB") ) && 
							( next.equals("\uE2EB") ||
								next.equals("\uE2EE") ||
								next.equals("\uE2EF") ||
								next.equals("\uE2F0")) ) {
					chU = "\u1829";
					i++;
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE27C".equals( ch ) ) {
				if( "\uE26A".equals( next )  || "\uE274".equals( next ) ) {
					chU = "\u1836";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE27E".equals( ch ) || "\uE27F".equals( ch ) || "\uE280".equals( ch ) || "\uE321".equals( ch ) ) {
				if( sb.length() == 0 ) {
					chU = "\u1835";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
					if ( next.equals("\uE27E") || next.equals("\uE280") ) {
						i++;
					}
				}
			} else if ( "\uE281".equals( ch ) ) {
				if( i == 0 ) {
					chU = "\u1835\u1822";
				} else if( isMenkSoftVowels(prev.charAt(0)) ) {
					chU = MONGOL_CHAR_MAP.get(ch);
				} else {
					chU = "\u1822\u1822";
				}
			} else if ( "\uE285".equals( ch ) ) {
				if( prev.equals( "\uE263" ) || prev.equals( " " ) ) {
					chU = "\u1824";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE286".equals( ch ) ) {
				if( !isMenkSoftMonglianCharacter(next) ) {
					chU = "\u1823\u180B";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE289".equals( ch ) ) {
				if( prev.equals( "\uE263" ) || prev.equals( " " ) ) {
					chU = "\u1824";
				} else if( next.equals( "\uE26C" ) || next.equals( "\uE276" ) ) {
					chU = "\u1833";
					i++;
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE28E".equals( ch ) ) {
				if( !isMenkSoftMonglianCharacter(next) ) {
					chU = "\u1823\u180B";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE291".equals( ch ) ) {
				if( next.equals( "\uE26C" ) || next.equals( "\uE276" ) ) {
					chU = "\u1833";
					i++;
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE2AB".equals( ch ) ) {
				if( next.equals("\uE321") || next.equals("\uE27E") || next.equals("\uE280") ) {
					chU = "\u1826\u180B";
					i++;
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE2C0".equals( ch ) ) {
				if( next.equals("\uE2E8") || next.equals("\uE2EF") || next.equals("\uE2F0") ) {
					chU = "\u1829";
					i++;
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE2D8".equals( ch ) || "\uE2DC".equals( ch ) ||"\uE2EE".equals( ch ) ) {
				if( next.equals("\uE26C") ||
						next.equals("\uE26D") ||
						next.equals("\uE26F") ||
						next.equals("\uE276") ||
						next.equals("\uE277") ||
						next.equals("\uE278") ||
						next.equals("\uE285") ||
						next.equals("\uE286") ||
						next.equals("\uE287") ||
						next.equals("\uE289") ||
						next.equals("\uE28D") ||
						next.equals("\uE28E") ||
						next.equals("\uE28F") ||
						next.equals("\uE291") ||
						next.equals("\uE292") ) {
					chU = "\u182C";
				} else {
					chU = "\u182D";
				}
			} else if ( 
					"\uE2FD".equals( ch ) ||
					"\uE2FE".equals( ch ) ||
					"\uE2FF".equals( ch ) ||
					"\uE300".equals( ch ) ||
					"\uE301".equals( ch ) ||
					"\uE302".equals( ch ) ) {
				if( "\uE27B".equals( next ) ||
						"\uE27B".equals( next ) ||
						"\uE27C".equals( next ) ||
						"\uE27E".equals( next ) ||
						"\uE27F".equals( next ) ||
						"\uE280".equals( next ) ||
						"\uE282".equals( next ) ||
						"\uE318".equals( next ) ||
						"\uE319".equals( next ) ||
						"\uE31A".equals( next ) ||
						"\uE321".equals( next ) ) {
					chU = "\u1831";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( 
					"\uE303".equals( ch ) ||
					"\uE304".equals( ch ) ||
					"\uE305".equals( ch ) ||
					"\uE306".equals( ch ) ||
					"\uE307".equals( ch ) ) {
				if( "\uE27B".equals( next ) ||
						"\uE27B".equals( next ) ||
						"\uE27C".equals( next ) ||
						"\uE27E".equals( next ) ||
						"\uE27F".equals( next ) ||
						"\uE280".equals( next ) ||
						"\uE282".equals( next ) ||
						"\uE318".equals( next ) ||
						"\uE319".equals( next ) ||
						"\uE31A".equals( next ) ||
						"\uE321".equals( next ) ) {
					chU = "\u1831\u180C";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE30B".equals( ch ) ) {
				if( !isMenkSoftMonglianCharacter(next) ) {
					chU = "\u1833\u180B";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE30C".equals( ch ) || "\uE30D".equals( ch ) ) {
				if( i > 0 && isMenkSoftMonglianCharacter(next)) {
					chU = "\u1832\u180B";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE310".equals( ch ) ) {
				if( isMenkSoftVowels(next.charAt(0)) ) {
					chU = "\u1833\u180B";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE313".equals( ch ) ) {
				if( !isMenkSoftVowels(next.charAt(0)) ) {
					chU = "\u1833\u180B";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE318".equals( ch ) || "\uE319".equals( ch ) || "\uE31A".equals( ch ) ) {
				if( sb.length()>0 ) {
					chU = "\u1822";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE32C".equals( ch ) ) {
				if( prev.equals("\uE2EF") ) {
					chU = "\u1827";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else {
				if( MONGOL_CHAR_MAP.containsKey(ch) ) {
					chU = MONGOL_CHAR_MAP.get(ch);
				} else {
					chU = ch;
				}
			}
			sb.append( chU );
		}

		String wordTemp = sb.toString();
		if( wordTemp.endsWith("\u182C") ) {
			sb.setLength(sb.length() - 1);
			sb.append("\u182D");
		} if( wordTemp.endsWith("\u1836") ) {
			sb.setLength(sb.length() - 1);
			sb.append("\u1822");
		}

		String wordMongol =  sb.toString();
		if( wordMongol.length() > 2 ) {
			wordMongol = wordMongol.replaceAll("\u1823", "\u1824");
			wordMongol = wordMongol.replaceAll("\u1825", "\u1826");
		}

		if( mongolMap.containsKey( wordMongol ) ) {
			if( tmp.length() > 4 ) {
				// menksoftWordMapNew.put(tmp, wordMongol + ",99");
			} else {
				menksoftWordMapNew.put(tmp, wordMongol + ",0");
			}
		} else if( mongolCorrectionMap.containsKey( wordMongol ) ) {
			wordMongol = mongolCorrectionMap.get( wordMongol );
			if( tmp.length() > 4 ) {
				// menksoftWordMapNew.put(tmp, wordMongol + ",90");
			} else {
				menksoftWordMapNew.put(tmp, wordMongol + ",0");
			}
		} else {
			menksoftWordMapNew.put(tmp, wordMongol + ",0");
		}

		menksoftWordMap.put(tmp, wordMongol);

		return wordMongol;

	}

	private static boolean isMenkSoftMonglianCharacter( String character ) {
		boolean result = false;

		if( MONGOL_CHAR_MAP.containsKey(character) ) {
			result = true;
		}

		return result;
	}

	private static boolean isMenkSoftMonglianLastCharacter( char ch ) {
		boolean result = false;

		if ( ch == 0xE264 ||
				ch == 0xE265 ||
				ch == 0xE268 ||
				ch == 0xE269 ||
				ch == 0xE26A ||
				ch == 0xE26B ||
				ch == 0xE270 ||
				ch == 0xE273 ||
				ch == 0xE274 ||
				ch == 0xE279 ||
				ch == 0xE275 ||
				ch == 0xE27B ||
				ch == 0xE27C ||
				ch == 0xE282 ||
				ch == 0xE283 ||
				ch == 0xE285 ||
				ch == 0xE286 ||
				ch == 0xE287 ||
				ch == 0xE28B ||
				ch == 0xE28D ||
				ch == 0xE28E ||
				ch == 0xE28F ||
				ch == 0xE293 ||
				ch == 0xE294 ||
				ch == 0xE296 ||
				ch == 0xE297 ||
				ch == 0xE298 ||
				ch == 0xE299 ||
				ch == 0xE29A ||
				ch == 0xE2A0 ||
				ch == 0xE2A1 ||
				ch == 0xE2A3 ||
				ch == 0xE2A4 ||
				ch == 0xE2A5 ||
				ch == 0xE2A6 ||
				ch == 0xE2A7 ||
				ch == 0xE2AD ||
				ch == 0xE2AF ||
				ch == 0xE2B5 ||
				ch == 0xE2B6 ||
				ch == 0xE2BB ||
				ch == 0xE2C3 ||
				ch == 0xE2C4 ||
				ch == 0xE2CA ||
				ch == 0xE2D6 ||
				ch == 0xE2D7 ||
				ch == 0xE2E7 ||
				ch == 0xE2E8 ||
				ch == 0xE2E9 ||
				ch == 0xE2F3 ||
				ch == 0xE2F9 ||
				ch == 0xE2FF ||
				ch == 0xE300 ||
				ch == 0xE305 ||
				ch == 0xE30A ||
				ch == 0xE311 ||
				ch == 0xE312 ||
				ch == 0xE316 ||
				ch == 0xE31B ||
				ch == 0xE31C ||
				ch == 0xE31F ||
				ch == 0xE325 ||
				ch == 0xE32A ||
				ch == 0xE32B ||
				ch == 0xE32F ||
				ch == 0xE335 ||
				ch == 0xE33B ||
				ch == 0xE340 ||
				ch == 0xE343 ||
				ch == 0xE346 ) {
			result = true;
		}

		return result;
	}
	
	private static boolean isMenkSoftVowels( char ch ) {

		boolean result = false;

		if( ch >= 0xE264 && ch <= 0xE2AE ) {
			result = true;
		}
		
		return result;
	}


}
