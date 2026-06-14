package org.mongol.lang.siqinbilige.utils;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class MongolMap {

	private static String a = "a";
	private static String e = "e";
	private static String i = "i";
	private static String q = "q";
	private static String v = "v";
	private static String o = "o";
	private static String u = "u";
	private static String n = "n";
	private static String b = "b";
	private static String p = "p";
	private static String h = "h";
	private static String g = "g";
	private static String m = "m";
	private static String l = "l";
	private static String s = "s";
	private static String x = "x";
	private static String t = "t";
	private static String d = "d";
	private static String c = "c";
	private static String j = "j";
	private static String y = "y";
	private static String r = "r";
	private static String w = "w";
	private static String f = "f";
	private static String k = "k";
	private static String z = "z";
	
	@SuppressWarnings("serial")
	private static final Map<String , String> MAP_NAME_MAP = new LinkedHashMap<String , String>() {{
	    put( "\u1820",	a );
	    put( "\u1821",	e );
	    put( "\u1822",	i );
	    put( "\u1823",	q );
	    put( "\u1824",	v );
	    put( "\u1825",	o );
	    put( "\u1826",	u );
	    put( "\u1827",	e );
	    put( "\u1828",	n );
	    put( "\u1829",	n );
	    put( "\u182A",	b );
	    put( "\u182B",	p );
	    put( "\u182C",	h );
	    put( "\u182D",	g );
	    put( "\u182E",	m );
	    put( "\u182F",	l );
	    put( "\u1830",	s );
	    put( "\u1831",	x );
	    put( "\u1832",	t );
	    put( "\u1833",	d );
	    put( "\u1834",	c );
	    put( "\u1835",	j );
	    put( "\u1836",	y );
	    put( "\u1837",	r );
	    put( "\u1838",	w );
	    put( "\u1839",	f );
	    put( "\u183A",	k );
	    put( "\u183B",	k );
	    put( "\u183C",	c );
	    put( "\u183D",	z );
	    put( "\u183E",	h );
	    put( "\u183F",	r );
	    put( "\u1840",	l );
	    put( "\u1841",	z );
	    put( "\u1842",	c );
	}};

	private Map<String,String> aMap;
	private Map<String,String> eMap;
	private Map<String,String> iMap;
	private Map<String,String> qMap;
	private Map<String,String> vMap;
	private Map<String,String> oMap;
	private Map<String,String> uMap;
	private Map<String,String> nMap;
	private Map<String,String> bMap;
	private Map<String,String> pMap; 
	private Map<String,String> hMap;
	private Map<String,String> gMap;
	private Map<String,String> mMap;
	private Map<String,String> lMap;
	private Map<String,String> sMap;
	private Map<String,String> xMap;
	private Map<String,String> tMap;
	private Map<String,String> dMap;
	private Map<String,String> cMap;
	private Map<String,String> jMap;
	private Map<String,String> yMap;
	private Map<String,String> rMap;
	private Map<String,String> wMap;
	private Map<String,String> fMap;
	private Map<String,String> kMap;
	private Map<String,String> zMap;
	private Map<String,Map<String,String>> map;

	public MongolMap() {
		aMap = new HashMap<String,String>();
		eMap = new HashMap<String,String>();
		iMap = new HashMap<String,String>();
		qMap = new HashMap<String,String>();
		vMap = new HashMap<String,String>();
		oMap = new HashMap<String,String>();
		uMap = new HashMap<String,String>();
		nMap = new HashMap<String,String>();
		bMap = new HashMap<String,String>();
		pMap = new HashMap<String,String>(); 
		hMap = new HashMap<String,String>();
		gMap = new HashMap<String,String>();
		mMap = new HashMap<String,String>();
		lMap = new HashMap<String,String>();
		sMap = new HashMap<String,String>();
		xMap = new HashMap<String,String>();
		tMap = new HashMap<String,String>();
		dMap = new HashMap<String,String>();
		cMap = new HashMap<String,String>();
		jMap = new HashMap<String,String>();
		yMap = new HashMap<String,String>();
		rMap = new HashMap<String,String>();
		wMap = new HashMap<String,String>();
		fMap = new HashMap<String,String>();
		kMap = new HashMap<String,String>();
		zMap = new HashMap<String,String>();

		map = new HashMap<String,Map<String,String>>();
		map.put(a, aMap);
		map.put(e, eMap);
		map.put(i, iMap);
		map.put(q, qMap);
		map.put(v, vMap);
		map.put(o, oMap);
		map.put(u, uMap);
		map.put(n, nMap);
		map.put(b, bMap);
		map.put(p, pMap);
		map.put(h, hMap);
		map.put(g, gMap);
		map.put(m, mMap);
		map.put(l, lMap);
		map.put(s, sMap);
		map.put(x, xMap);
		map.put(t, tMap);
		map.put(d, dMap);
		map.put(c, cMap);
		map.put(j, jMap);
		map.put(y, yMap);
		map.put(r, rMap);
		map.put(w, wMap);
		map.put(f, fMap);
		map.put(k, kMap);
		map.put(z, zMap);
	}

	private String getMapName( String key ) {
		String mapName = null;
		if( key != null && key.trim().length() > 0 ) {
			String one = String.valueOf(key.charAt(0));
			if( MAP_NAME_MAP.containsKey(one) ) {
				mapName = MAP_NAME_MAP.get(one);
			}
		}
		return mapName;
	}

	public boolean containsKey( String key ) {
		boolean isExists = false;

		if( key != null && key.trim().length() > 0 ) {
			String mapName = getMapName(key);
			if( map.containsKey(mapName) ) {
				Map<String,String> subMap = map.get(mapName);
				if( subMap.containsKey(key) ) {
					isExists = true;
				}
			}
		}

		return isExists;
	}

	public String get( String key ) {
		String value = null;

		if( key != null && key.trim().length() > 0 ) {
			String mapName = getMapName(key);
			if( map.containsKey(mapName) ) {
				Map<String,String> subMap = map.get(mapName);
				if( subMap.containsKey(key) ) {
					value = subMap.get(key);
				}
			}
		}

		return value;
	}

	public void put( String key, String value ) {
		if( key != null && key.trim().length() > 0 ) {
			String mapName = getMapName(key);
			if( map.containsKey(mapName) ) {
				Map<String,String> subMap = map.get(mapName);
				subMap.put(key,value);
			}
		}
	}

	public void remove( String key ) {
		if( key != null && key.trim().length() > 0 ) {
			String mapName = getMapName(key);
			if( map.containsKey(mapName) ) {
				Map<String,String> subMap = map.get(mapName);
				if( subMap.containsKey(key) ) {
					subMap.remove(key);
				}
			}
		}
	}

	public String toString() {
		StringBuffer sb = new StringBuffer();

		int count = 0;
		for (String key : map.keySet()) {
			sb.append( key );
			sb.append( "=" );
			sb.append( map.get(key).size() );
			sb.append( System.lineSeparator() );
			count += map.get(key).size();
		}
		sb.append( "all=" );
		sb.append( count );

		return sb.toString();
	}
	
}
