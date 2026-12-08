/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.util.List;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author suresh
 */
@XmlRootElement(name="UBILoanProductResponse")
public class UBILoanProductResponse {
    private String Status;
    private String Reason;
    private UBILoanProduct loanProduct;
    private List<UBILoanProduct> loanProducts;
    private List<LoanApplication> loanApplications;

    @XmlElement(name="Status")
    public String getStatus() {
        return Status;
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }

    @XmlElement(name="Reason")
    public String getReason() {
        return Reason;
    }

    public void setReason(String Reason) {
        this.Reason = Reason;
    }

    @XmlElement(name="LoanProduct")
    public UBILoanProduct getLoanProduct() {
        return loanProduct;
    }

    public void setLoanProduct(UBILoanProduct loanProduct) {
        this.loanProduct = loanProduct;
    }
    
    @XmlElement(name="LoanProducts")
    public List<UBILoanProduct> getLoanProducts() {
        return loanProducts;
    }

    public void setLoanProducts(List<UBILoanProduct> loanProducts) {
        this.loanProducts = loanProducts;
    }

    @XmlElement(name="LoanApplications")
    public List<LoanApplication> getLoanApplications() {
        return loanApplications;
    }

    public void setLoanApplications(List<LoanApplication> loanApplications) {
        this.loanApplications = loanApplications;
    }
    
    
}
