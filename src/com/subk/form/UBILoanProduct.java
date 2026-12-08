/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author suresh
 */
@XmlRootElement(name="Loan_Product")
public class UBILoanProduct {
    private long productCode;
    private String productName;
    private double minLoanAmount;
    private double maxLoanAmount;
    private int minLoanPeriod;
    private int maxLoanPeriod;
    private float mclr;
    private float maleInterest;
    private float femaleInterest;
    private String createDateTime;
    private String updateDateTime;
    private String status;

    @XmlElement(name="ProductCode")
    public long getProductCode() {
        return productCode;
    }

    public void setProductCode(long productCode) {
        this.productCode = productCode;
    }

    @XmlElement(name="ProductName")
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    @XmlElement(name="MinLoanAmount")
    public double getMinLoanAmount() {
        return minLoanAmount;
    }

    public void setMinLoanAmount(double minLoanAmount) {
        this.minLoanAmount = minLoanAmount;
    }

    @XmlElement(name="MaxLoanAmount")
    public double getMaxLoanAmount() {
        return maxLoanAmount;
    }

    public void setMaxLoanAmount(double maxLoanAmount) {
        this.maxLoanAmount = maxLoanAmount;
    }

    @XmlElement(name="MinLoanPeriod")
    public int getMinLoanPeriod() {
        return minLoanPeriod;
    }

    public void setMinLoanPeriod(int minLoanPeriod) {
        this.minLoanPeriod = minLoanPeriod;
    }

    @XmlElement(name="MaxLoanPeriod")
    public int getMaxLoanPeriod() {
        return maxLoanPeriod;
    }

    public void setMaxLoanPeriod(int maxLoanPeriod) {
        this.maxLoanPeriod = maxLoanPeriod;
    }

    @XmlElement(name="Mclr")
    public float getMclr() {
        return mclr;
    }

    public void setMclr(float mclr) {
        this.mclr = mclr;
    }

    @XmlElement(name="MaleInterest")
    public float getMaleInterest() {
        return maleInterest;
    }

    public void setMaleInterest(float maleInterest) {
        this.maleInterest = maleInterest;
    }

    @XmlElement(name="FemaleInterest")
    public float getFemaleInterest() {
        return femaleInterest;
    }

    public void setFemaleInterest(float femaleInterest) {
        this.femaleInterest = femaleInterest;
    }

    @XmlElement(name="CreateDateTime")
    public String getCreateDateTime() {
        return createDateTime;
    }

    public void setCreateDateTime(String createDateTime) {
        this.createDateTime = createDateTime;
    }

    @XmlElement(name="UpdateDateTime")
    public String getUpdateDateTime() {
        return updateDateTime;
    }

    public void setUpdateDateTime(String updateDateTime) {
        this.updateDateTime = updateDateTime;
    }

    @XmlElement(name="Status")
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "UBILoanProduct{" + "productCode=" + productCode + ", productName=" + productName + ", minLoanAmount=" + minLoanAmount + ", maxLoanAmount=" + maxLoanAmount + ", minLoanPeriod=" + minLoanPeriod + ", maxLoanPeriod=" + maxLoanPeriod + ", mclr=" + mclr + ", maleInterest=" + maleInterest + ", femaleInterest=" + femaleInterest + ", createDateTime=" + createDateTime + ", updateDateTime=" + updateDateTime + ", status=" + status + '}';
    }
     
    
}
