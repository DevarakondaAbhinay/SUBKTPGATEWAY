package com.subk.ubiekyc.model;

/**
 *
 * @author subashkumar.s
 */
public class BCOProfile {
    private long bcoid;
    private String mobileno;
    private String terminalid;
    private String bankAssociated;
    private String bankCode;
    private String bcoName;
    private String status;

    /**
     * @return the bcoid
     */
    public long getBcoid() {
        return bcoid;
    }

    /**
     * @param bcoid the bcoid to set
     */
    public void setBcoid(long bcoid) {
        this.bcoid = bcoid;
    }

    /**
     * @return the mobileno
     */
    public String getMobileno() {
        return mobileno;
    }

    /**
     * @param mobileno the mobileno to set
     */
    public void setMobileno(String mobileno) {
        this.mobileno = mobileno;
    }

    /**
     * @return the terminalid
     */
    public String getTerminalid() {
        return terminalid;
    }

    /**
     * @param terminalid the terminalid to set
     */
    public void setTerminalid(String terminalid) {
        this.terminalid = terminalid;
    }

    /**
     * @return the bankAssociated
     */
    public String getBankAssociated() {
        return bankAssociated;
    }

    /**
     * @param bankAssociated the bankAssociated to set
     */
    public void setBankAssociated(String bankAssociated) {
        this.bankAssociated = bankAssociated;
    }

    /**
     * @return the bankCode
     */
    public String getBankCode() {
        return bankCode;
    }

    /**
     * @param bankCode the bankCode to set
     */
    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    /**
     * @return the bcoName
     */
    public String getBcoName() {
        return bcoName;
    }

    /**
     * @param bcoName the bcoName to set
     */
    public void setBcoName(String bcoName) {
        this.bcoName = bcoName;
    }

    /**
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }
}
