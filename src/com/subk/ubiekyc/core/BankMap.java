package com.subk.ubiekyc.core;

import java.util.LinkedHashMap;

/**
 *
 * @author subashkumar.s
 */
public class BankMap {
    public static LinkedHashMap<String,String> bankColMap = new LinkedHashMap<String,String>();
    static{
        bankColMap.put("SB", "001");
        bankColMap.put("UBI", "002");
        bankColMap.put("RB", "003");
        bankColMap.put("SG", "006");
        bankColMap.put("CLAB", "008");
        bankColMap.put("AXIS", "011");
        bankColMap.put("KB", "013");
        bankColMap.put("ING", "014");
        bankColMap.put("YES_BANK", "015");
    }
}
