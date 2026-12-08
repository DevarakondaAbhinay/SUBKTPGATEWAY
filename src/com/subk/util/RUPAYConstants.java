/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.util.HashMap;

/**
 *
 * @author Ramakrishna-IT
 */
public interface RUPAYConstants {

    String MTI = "MTI";
    String PROCCODE = "ProcCode";
    String TRANSAMT = "TransAmt";
    String TRANSDATETIME = "TransDatetime";
    String TRANSDATETIME_O = "TransDatetime_Old";
    String STAN = "STAN";
    String RRN = "RRN";
    String RRN_O = "RRN_Old";
    String TERMINALID = "TerminalId";
    String TERMINALLOC = "TerminalLoc";
    String STATEID = "StateId";
    String BCONAME = "BcoName";
    String CUSTNAME = "CustName";
    String EXPDATE = "ExpDate";
    String RESPCODE = "RespCode";
    String BALANCE = "Balance";
    String MINISTATEMENT = "Ministatement";
    String CUSTACCNO = "CustAccNo";
    String BENACCNO = "BenAccNo";
    String AUTHCODE = "AuthCode";
    String BCOPINCODE = "BcoPincode";
    String POSMODE="PosMode";
    String TRACK2="Track2";
     String DEVICESERIALNO="DeviceSerialNo";
     String TPKKEY="TPKKey";;
     String PINBLOCK="PinBlock";

    
    String EXTDATA = "ExtData";
    
    
    String SB_RUPAY_DEMO_URL = "/SubK_DEMO/SB_RUPAY";
    
    String MCAB_RUPAY_DEMO_URL = "/SubK_DEMO/MCAB_RUPAY";
    
    
    
     HashMap< String, String> SB_PROCODE = new HashMap<String, String>() {
        {   
            put("041", "210000");
            put("042", "010000");
            put("044", "310000");
            put("045", "900000");

        }
    };
     

      HashMap< String, String> MCAB_PROCODE = new HashMap<String, String>() {
        {   
            put("041", "211000");
            put("042", "001000");
            put("044", "311000");
            put("045", "351000");

        }
    };
      
    
    String SB_MTI = "0200";
    String SB_MTI_R = "0420";
}
