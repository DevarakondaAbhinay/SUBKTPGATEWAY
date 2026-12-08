/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import java.util.List;

/**
 *
 * @author suresh
 */
public class LoanCollectionGroup {
    
    private String groupName;
    private String centerName;
    private List<LoanCollectionData> loanCollectionData;

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getCenterName() {
        return centerName;
    }

    public void setCenterName(String centerName) {
        this.centerName = centerName;
    }

    public List<LoanCollectionData> getLoanCollectionData() {
        return loanCollectionData;
    }

    public void setLoanCollectionData(List<LoanCollectionData> loanCollectionData) {
        this.loanCollectionData = loanCollectionData;
    }

    @Override
    public String toString() {
        return "LoanCollectionGroup{" + "groupName=" + groupName + ", centerName=" + centerName + ", loanCollectionData=" + loanCollectionData + '}';
    }
    
    
}
