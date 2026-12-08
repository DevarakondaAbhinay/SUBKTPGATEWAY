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
public interface FIGConstants {

    String MTI = "MTI";
    String PROCCODE = "ProcCode";
    String TRANSAMT = "TransAmt";
    String TRANSDATETIME = "TransDatetime";
    String STAN = "STAN";
    String RRN = "RRN";
    String TERMINALID = "TerminalId";
    String TERMINALLOC = "TerminalLoc";
    String BIODATA = "BioData";
    String CUSTNAME = "CustName";
    String SESSIONKEY = "SessionKey";
    String EXPDATE = "ExpDate";
    String CUSTMOBILE = "CustMobile";
    String BENMOBILE = "BenMobile";
    String RESPCODE = "RespCode";
    String BALANCE = "Balance";
    String MINISTATEMENT = "Ministatement";
    String CUSTACCNO = "CustAccNo";
    String BENACCNO = "BenAccNo";
    //Codes used for Axis 
    String AGENTID = "AgentId";
    String STATEID = "StateId";
    String BCONAME = "BcoName";
    String BCOPINCODE = "BcoPincode";
    String AUTHCODE = "AuthCode";
    //Used for Reversal
    String TRANSDATETIME_O = "TransDatetime_Old";
    String RRN_O = "RRN_Old";
    String EXTDATA = "ExtData";
    String SB_FIG_DEMO_URL = "/SubK_DEMO/SB_FIGTransaction";
    String SB_FIG_Ac_DEMO_URL = "/SubK_DEMO/SB_FIGAcTransaction";
    String KB_FIG_DEMO_URL = "/SubK_DEMO/KB_FIGTransaction";
    
    String AXIS_FIG_DEMO_URL = "/SubK_DEMO/Axis_FIGTransaction";
    HashMap< String, String> SB_PROCODE = new HashMap<String, String>() {
        {
            put(Constants.SB_FIG_CASHDEPOSIT, "210000");
            put(Constants.SB_FIG_CASHWITHDRAWAL, "010000");
            put(Constants.EBT_Type, "010000");
            put(Constants.SB_FIG_FUNDTRANSFER, "900000");
            put(Constants.SB_FIG_BALANCEENQUIRY, "310000");
            put(Constants.SB_FIG_MINISTATEMENT, "900000");

        }
    };
    HashMap< String, String> AXIS_PROCODE = new HashMap<String, String>() {
        {
            put(Constants.AXIS_FIG_CASHDEPOSIT, "210000");
            put(Constants.AXIS_FIG_CASHWITHDRAWAL, "010000");
            put(Constants.EBT_Type, "010000");
            put(Constants.AXIS_FIG_FUNDTRANSFER, "400000");
            put(Constants.AXIS_FIG_BALANCEENQUIRY, "310000");
//            put("080", "940000");
//            put("086", "110000");
//            put("087", "100000");
        }
    };
    HashMap< String, String> KB_PROCODE = new HashMap<String, String>() {
        {
            put(Constants.KB_FIG_CASHDEPOSIT, "210000");
            put(Constants.KB_FIG_CASHWITHDRAWAL, "010000");
            put(Constants.KB_FIG_FUNDTRANSFER, "400000");
            put(Constants.KB_FIG_BALANCEENQUIRY, "310000");
            put(Constants.KB_FIG_MINISTATEMENT, "900000");

        }
    };
    String SB_MTI = "1200";
    String SB_MTI_R = "0420";
    String KB_MTI = "0200";
    String KB_MTI_R = "0420";
    String AXIS_MTI = "1200";
}
