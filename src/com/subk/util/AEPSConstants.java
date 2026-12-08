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
public interface AEPSConstants {

    String MTI = "MTI";
    String PROCCODE = "ProcCode";
    String PROCCODE_TAG = "ProcCodeTag";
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
    String AXIS_AEPS_DEMO_URL = "/SubK_DEMO/Axis_AEPSTransaction";
    String SB_AEPS_DEMO_URL = "/SubK_DEMO/SB_AEPSTransaction";
    String KB_AEPS_DEMO_URL = "/SubK_DEMO/KB_AEPSTransaction";
    String SB_AEPS_eKYC_DEMO_URL = "/SubK_DEMO/SB_AEPS_eKYC";
    String SB_AadhaarSeeding_DEMO_URL = "/SubK_DEMO/SB_AadhaarSeeding";
    String RB_AEPS_DEMO_URL = "/SubK_DEMO/RB_AEPSTransaction";
    
    String SB_RD_AEPS_DEMO_URL = "/SubK_DEMO/SB_RD_AEPSTransaction";
    String RB_RD_AEPS_DEMO_URL = "/SubK_DEMO/RB_RD_AEPSTransaction";
    String KB_RD_AEPS_DEMO_URL = "/SubK_DEMO/KB_RD_AEPSTransaction";
    String Kotak_RD_AEPS_DEMO_URL = "/SubK_DEMO/Kotak_RD_AEPSTransaction";
    //Registered Device Fields(Tags)
    String RD_DPID="DPID";
    String RD_RDSID="RDSID";
    String RD_RDSVER="RDSVER";
    String RD_DC="DC";
    String RD_MI="MI";
    String RD_MC="MC";
    
    String SWITCHRRN="SwitchRRN";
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
        }
    };
    HashMap< String, String> SB_PROCODE_TAG = new HashMap<String, String>() {
        {
            put("068", "45");
           // put("070", "110000");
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
    HashMap< String, String> Kotak_PROCODE = new HashMap<String, String>() {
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
    
    String Kotak_MTI = "1200";
    String Kotak_MTI_R = "1420";
    
    String RB_MTI = "0200";
    String RB_MTI_R = "0420";
    //FINO
    String FINO_VERSION = "1001";
    String FINO_REGISTRATION_SERVID = "166";
    String FINO_AUTH_SERVID = "167";
     HashMap< String, String> FINO_SERVICEID = new HashMap<String, String>() {
        {
            put("231", "151");
            put("230", "152");
            put("232", "159");
        }
     };
    
}
