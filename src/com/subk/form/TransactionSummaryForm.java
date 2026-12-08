/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.TransactionForm2;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

/**
 *
 * @author Suresh
 */
public class TransactionSummaryForm extends TransactionForm2{
    private String transDate;
    private String reason;
    private String transCount;
    private String successCount;
    private String failCount;
    private String successAmount;
    private String failAmount;
    private String totalAmount;

    private String currentPage;
    private String entriesPerPage;
    
    private BCOProfile bCOProfile;
    private Map<Long,String> idsWithBalance;
    private List<TransactionDetails> details;
    
    public String getTransDate() {
        return transDate;
    }

    public void setTransDate(String transDate) {
        this.transDate = transDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getTransCount() {
        return transCount;
    }

    public void setTransCount(String transCount) {
        this.transCount = transCount;
    }

    public String getSuccessCount() {
        return successCount;
    }

    public void setSuccessCount(String successCount) {
        this.successCount = successCount;
    }

    public String getFailCount() {
        return failCount;
    }

    public void setFailCount(String failCount) {
        this.failCount = failCount;
    }

    public String getSuccessAmount() {
        return successAmount;
    }

    public void setSuccessAmount(String successAmount) {
        this.successAmount = successAmount;
    }

    public String getFailAmount() {
        return failAmount;
    }

    public void setFailAmount(String failAmount) {
        this.failAmount = failAmount;
    }

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(String currentPage) {
        this.currentPage = currentPage;
    }

    public String getEntriesPerPage() {
        return entriesPerPage;
    }

    public void setEntriesPerPage(String entriesPerPage) {
        this.entriesPerPage = entriesPerPage;
    }

    public BCOProfile getbCOProfile() {
        return bCOProfile;
    }

    public void setbCOProfile(BCOProfile bCOProfile) {
        this.bCOProfile = bCOProfile;
    }

    public Map<Long, String> getIdsWithBalance() {
        return idsWithBalance;
    }

    public void setIdsWithBalance(Map<Long, String> idsWithBalance) {
        this.idsWithBalance = idsWithBalance;
    }

    public List<TransactionDetails> getDetails() {
        return details;
    }

    public void setDetails(List<TransactionDetails> details) {
        this.details = details;
    }    
    @Override
    public void initializeParameters(HashMap hm) {
        super.initializeParameters(hm);
       try{
            if (hm.get("TRANSDATE") != null) {
                transDate = Base64Coder.decodeString(hm.get("TRANSDATE").toString());
            }
            if(hm.get("PAGE") != null){
                currentPage=Base64Coder.decodeString(hm.get("PAGE").toString());//hm.get("PAGE").toString();//
            }
            if(hm.get("ENTRIES_PER_PAGE") != null){
                entriesPerPage=Base64Coder.decodeString(hm.get("ENTRIES_PER_PAGE").toString());//hm.get("ENTRIES_PER_PAGE").toString();//
            }
          } catch (Exception e) {
            e.printStackTrace();
          }
    }
    
    public String getXmlResponse() {
        String resp = "<TP_GATEWAY>";

        resp += "<BCO_MOBILE>"+getBcoMobile()+"</BCO_MOBILE>";
        resp += "<TRANSDATE>"+getTransDate()+"</TRANSDATE>";
        resp += "<STATUS>"+getStatus()+"</STATUS>";
        resp += "<REASON>"+getReason()+"</REASON>";
        resp += "<SERVICE_TYPE>"+getServiceType()+"</SERVICE_TYPE>";
        if(getbCOProfile()!=null){
            resp += "<BCOID>"+getbCOProfile().getBcoID()+"</BCOID>";
            resp += "<BCONAME>"+getbCOProfile().getBcoName()+"</BCONAME>";
            resp += "<AGENTID>"+getbCOProfile().getAgentId()+"</AGENTID>";
            resp += "<TERMINALID>"+getbCOProfile().getTerminalId()+"</TERMINALID>";
            resp += "<TERMINALLOC>"+getbCOProfile().getTerminalLoc()+"</TERMINALLOC>";
        }
        resp += "<PAGE>"+getCurrentPage()+"</PAGE>";
        resp += "<ENTRIES_PER_PAGE>"+getEntriesPerPage()+"</ENTRIES_PER_PAGE>";
        if(getDetails()!=null){
        for(TransactionDetails detail:getDetails()){
            resp += "<TRANSACTION>";
            resp += "<SERVICE_TYPE>"+detail.getTransType()+"</SERVICE_TYPE>";
            resp += "<TRANSDATETIME>"+detail.getTransDateTime()+"</TRANSDATETIME>";
            resp += "<SOURCE_AADHAAR_NO>"+detail.getCusMob()+"</SOURCE_AADHAAR_NO>";
            resp += "<STAN>"+detail.getStan()+"</STAN>";
            resp += "<RRN>"+detail.getSubkRRN()+"</RRN>";
            resp += "<TRANSACTIONID>"+detail.getTransID()+"</TRANSACTIONID>";
            resp += "<TRANS_STATUS>"+detail.getTransStatus()+"</TRANS_STATUS>";
            resp += "<TRANSAMT>"+detail.getTransAMT()+"</TRANSAMT>";
            resp += "<BALANCE>"+getIdsWithBalance().get(detail.getTransID())+"</BALANCE>";
            resp += "</TRANSACTION>";
        }}
        resp += "</TP_GATEWAY>";

        return resp;

    }
    public int getPageCount(int totalTransactions,int entriesPerPageIntValue){
        int page=0;
        if(totalTransactions%entriesPerPageIntValue==0)
            page=totalTransactions/entriesPerPageIntValue;
        else if(totalTransactions%entriesPerPageIntValue<=entriesPerPageIntValue)
            page=(totalTransactions/entriesPerPageIntValue)+1;
        return page;
    }
	
}
