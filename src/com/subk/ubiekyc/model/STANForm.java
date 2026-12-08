package com.subk.ubiekyc.model;

/**
 *
 * @author subashkumar.s
 */
public class STANForm {
    private long stanvalue;
    private String stanBankID;

    /**
     * @return the stanvalue
     */
    public long getStanvalue() {
        return stanvalue;
    }

    /**
     * @param stanvalue the stanvalue to set
     */
    public void setStanvalue(long stanvalue) {
        this.stanvalue = stanvalue;
    }

    /**
     * @return the stanBankID
     */
    public String getStanBankID() {
        return stanBankID;
    }

    /**
     * @param stanBankID the stanBankID to set
     */
    public void setStanBankID(String stanBankID) {
        this.stanBankID = stanBankID;
    }
}
