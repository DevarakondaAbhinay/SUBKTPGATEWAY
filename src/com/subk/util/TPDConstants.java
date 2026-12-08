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
public interface TPDConstants {
    
    String MTI = "MTI";
    String PROCCODE = "ProcCode";
    String TRANSAMT = "TransAmt";
    String TRANSDATETIME = "TransDatetime";
    String STAN = "STAN";
    String RRN = "RRN";
    String POSMODE = "PosMode";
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
    String SB_TPD_DEMO_URL = "/SubK_DEMO/SB_TPDTransaction";
  
    HashMap< String, String> SB_PROCODE = new HashMap<String, String>() {
        {
            put(Constants.SB_TPD_CASHDEPOSIT, "210000");
            

        }
    };
    
    String SB_MTI = "0200";
    String SB_MTI_R = "0420";
}
