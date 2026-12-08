/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.util.HashMap;

/**
 *
 * @author Suresh
 */
public interface SHGConstants {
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
    String AGENTID = "AgentId";
    String STATEID = "StateId";
    String BCONAME = "BcoName";
    String BIODATA = "BioData";
    String CUSTNAME = "CustName";
    String SESSIONKEY = "SessionKey";
    String EXPDATE = "ExpDate";
    String HMAC = "Hmac";
    String CUSTMOBILE = "CustMobile";
    String BENMOBILE = "BenMobile";
    String CUSTAADHAAR = "CustAadhaarNo";
    String BENAADHAAR = "BenAadhaarNo";
    String CUSTIIN = "CustIINNo";
    String BENIIN = "BenIINNo";
    String RESPCODE = "RespCode";
    String BALANCE = "Balance";
    String MINISTATEMENT = "Ministatement";
    String CUSTACCNO = "CustAccNo";
    String BENACCNO = "BenAccNo";
    String AUTHCODE = "AuthCode";
    String BCOPINCODE = "BcoPincode";
    String POSMODE = "PosMode";
    String TRACK2 = "Track2";
    String CSRID = "CSRId";
    String CSRPASSWORD = "CSRPassword";
    String FRESHNESSFACTOR = "FreshnessFactor";
    String DEVICEID = "DeviceId";
    String EXTDATA = "ExtData";
    String ACCINFO = "AccInfo";
    
    String SB_SHG_DEMO_URL = "/SubK_DEMO/SB_SHGTransaction";
    
    //Registered Device Fields(Tags)
    String RD_DPID="DPID";
    String RD_RDSID="RDSID";
    String RD_RDSVER="RDSVER";
    String RD_DC="DC";
    String RD_MI="MI";
    String RD_MC="MC";
    //Registered Device Fields1(Tags1)
    String RD_DPID1="DPID1";
    String RD_RDSID1="RDSID1";
    String RD_RDSVER1="RDSVER1";
    String RD_DC1="DC1";
    String RD_MI1="MI1";
    String RD_MC1="MC1";
    
    String SESSIONKEY1 = "SessionKey1";
    String EXPDATE1 = "ExpDate1";
    String HMAC1 = "Hmac1";
    String POSMODE1 = "PosMode1";
    String GROUPACCOUNTNO = "GroupAccountNo";
    String UIDAIAUTHCODE = "UIDAIAuthCode";
    HashMap< String, String> AXIS_PROCODE = new HashMap<String, String>() {
        {
            put("071", "210000");
            put("072", "010000");
            put("073", "400000");
            put("074", "310000");
//            put("075", "940000");
            put("076", "110000");
            put("077", "100000");
        }
    };
    HashMap< String, String> SB_PROCODE = new HashMap<String, String>() {
        {
            put("071", "210000");
            put("072", "010000");
            put("073", "900000");
            put("074", "310000");
            //  put("095", "900000");
            put("076", "110000");
            put("080", "00000");
            
            put("066", "210000");
            put("067", "010000");
            put("068", "900000");
            put("069", "310000");
            put("070", "110000");
            
            put("096", "210000");
            put("097", "010000");
            put("098", "900000");
            put("099", "310000");
            put("100", "900000");
        }
    };
    HashMap< String, String> RB_PROCODE = new HashMap<String, String>() {
        {
            put("071", "210000");
            put("072", "010000");
            put("073", "400000");
            put("074", "310000");
            //  put("095", "900000");
//             put("076", "110000");
            put("066", "210000");
            put("067", "010000");
            put("068", "900000");
            put("069", "310000");
            put("070", "110000");

        }
    };
    HashMap< String, String> KB_PROCODE = new HashMap<String, String>() {
        {
            put("071", "210000");
            put("072", "010000");
            put("073", "400000");
            put("074", "310000");
            put("066", "210000");
            put("067", "010000");
            put("068", "400000");
            put("069", "310000");
            put("070", "110000");

        }
    };
    String AXIS_MTI = "1200";
    String AXIS_MTI_R = "0420";
    
    String SB_MTI = "0200";
    String SB_MTI_R = "0420";
    
    String KB_MTI = "0200";
    String KB_MTI_R = "0420";
    
    String RB_MTI = "0200";
    String RB_MTI_R = "0420";
}
