package com.subk.util;

import com.subk.dao.EKORemittanceDao;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author subash
 */
/*
Customer charges
=================
    TransAmount            : 5000
    Customer total charges : 5000 * 1% = 50
    GST on cust charges    : 50 * 18/118 = 7.63
    Customer charges amount: 50 - 7.63 = 42.37
    TotalAmount            : 5000 + 50 = 5050

EKO Commission Calculation (new)
===========================
NON-KYC:
    EKO fee Amount        : 6 rs
    Impact of increased GST: 
        transAmt>2000 => max(0.54) || max(transAmt * 0.067%) = 3.35
    EKO total Comm         : 6 + 3.35 = 9.35

KYC:
    EKO fee Amount        : 6 rs
    GST on EKO fee Amount : 6 * 18% = 1.08

    EKO total Comm        : 6 + 1.08 = 7.08

    Sub-K Comm (KYC)      : 42.37 - 7.08 =
    Sub-K Comm (NON-KYC)  : 42.37 - 9.35 =

*/
public class EKOCommisionsWithGSTCal {
    private Logger logger = Logger.getLogger(EKOCommisionsWithGSTCal.class);
    
    private float transAmt;
    private String kycStatus;
    private float custCharges = 0; 
    private float minCustCharges = 0;
    private float gstOnCustCharges = 0;
    private float totalCustCharges = 0;
    
    private float ekoFee = 0;
    private float gstOnEkoFee = 0;
    private float impactOfIncreasedGst = 0;
    private float totalEkoFee = 0;
    
    private float subkComm = 0;
    private float gstOnSubkComm = 0;
    private float tdsOnSubkComm = 0;
    private float netCreditedInWallet = 0;
    private float bcComm = 0;
    private float totalSubkComm = 0;

    public EKOCommisionsWithGSTCal(float transAmt,String kycStatus) {
        this.transAmt = transAmt;
        this.kycStatus = kycStatus;
    }
    
    public void calICommision() throws Exception {

        ResourceBundle rb = ResourceBundleObject.getInstance();
        
        float gst = Float.valueOf(rb.getString("GST"));
        logger.info("GST:" + gst);
        
        totalCustCharges = (Float.valueOf(rb.getString("CUST_CHARGES_ON_TRANS_AMT")) * transAmt / 100);
        totalCustCharges = Float.valueOf(String.format("%.2f", totalCustCharges));
        logger.info("Actual Transaction fee to Customer:" + totalCustCharges);
        
        minCustCharges = Float.valueOf(rb.getString("MIN_FEE"));
        logger.info("Min Fee as per basic fare to Customer:" + minCustCharges);

        if (totalCustCharges < minCustCharges) {
            totalCustCharges = minCustCharges;
        } 
        
        gstOnCustCharges = (totalCustCharges * gst)/ (100+gst);
        gstOnCustCharges = Float.valueOf(String.format("%.2f", gstOnCustCharges));
        logger.info("GST on Customer Charges:" + gstOnCustCharges);
        
        custCharges = totalCustCharges - gstOnCustCharges;
        custCharges = Float.valueOf(String.format("%.2f", custCharges));
        logger.info("Customer Charges Amount:" + custCharges);
        
        logger.info("Total Cust Charges:" + totalCustCharges);
        
        ekoFee = Float.valueOf(rb.getString("EKO_SHARE_IN_RUPEES"));
        logger.info("EKO_SHARE_IN_RUPEES:" + ekoFee);
        if(kycStatus.equalsIgnoreCase("KYC")){
            gstOnEkoFee = (ekoFee * gst) / 100;
            gstOnEkoFee = Float.valueOf(String.format("%.2f", gstOnEkoFee));
            logger.info("GST On EKO Fee:" + gstOnEkoFee);
            totalEkoFee = ekoFee + gstOnEkoFee;
            totalEkoFee = Float.valueOf(String.format("%.2f", totalEkoFee));
            logger.info("IMPACT_OF_INCREASED_GST:" + impactOfIncreasedGst);
        }else{
            logger.info("GST On EKO Fee:" + gstOnEkoFee);
            if(transAmt>2000){
                impactOfIncreasedGst = (Float.valueOf(rb.getString("IMPACT_OF_INCREASED_GST"))*transAmt)/100;
                impactOfIncreasedGst = Float.valueOf(String.format("%.2f", impactOfIncreasedGst));
            }
            logger.info("IMPACT_OF_INCREASED_GST:" + impactOfIncreasedGst);
            totalEkoFee = ekoFee + impactOfIncreasedGst;
            totalEkoFee = Float.valueOf(String.format("%.2f", totalEkoFee));
        }
        logger.info("Total EKO Fee:" + totalEkoFee);
        
        subkComm = custCharges - totalEkoFee;
        subkComm = Float.valueOf(String.format("%.2f", subkComm));
        logger.info("SubK Commission:" + subkComm);
        
        gstOnSubkComm = (subkComm * gst)/ 100;
        gstOnSubkComm = Float.valueOf(String.format("%.2f", gstOnSubkComm));
        logger.info("GST on Subk Comm:" + gstOnSubkComm);
        
        tdsOnSubkComm = (Float.valueOf(rb.getString("TDS_ON_SUBK_COMMISSION"))* subkComm) / 100;
        tdsOnSubkComm = Float.valueOf(String.format("%.2f", tdsOnSubkComm));
        logger.info("TDS on SUBK Commission:" + tdsOnSubkComm);
        
        netCreditedInWallet = subkComm - tdsOnSubkComm;
        netCreditedInWallet = Float.valueOf(String.format("%.2f", netCreditedInWallet));
        
        logger.info("Net Credited in wallet:" + netCreditedInWallet);
        
        logger.info("Total Cust Charges:" + totalCustCharges);
        logger.info("Sub K share:" + subkComm);
        logger.info("EKO share:" + totalEkoFee);
        

    }
    
    public static void main(String args[]) throws Exception {
        EKOCommisionsWithGSTCal e = new EKOCommisionsWithGSTCal(2050,"NON-KYC");
//        EKORemittanceDao dao = new EKORemittanceDao();
        e.calICommision();
//        dao.saveEkoComm(1000021, 99999951, 5000, e);
        System.out.println("-------------");

    }

    /**
     * @return the transAmt
     */
    public float getTransAmt() {
        return transAmt;
    }

    /**
     * @param transAmt the transAmt to set
     */
    public void setTransAmt(float transAmt) {
        this.transAmt = transAmt;
    }

    /**
     * @return the kycStatus
     */
    public String getKycStatus() {
        return kycStatus;
    }

    /**
     * @param kycStatus the kycStatus to set
     */
    public void setKycStatus(String kycStatus) {
        this.kycStatus = kycStatus;
    }

    /**
     * @return the impactOfIncreasedGst
     */
    public float getImpactOfIncreasedGst() {
        return impactOfIncreasedGst;
    }

    /**
     * @param impactOfIncreasedGst the impactOfIncreasedGst to set
     */
    public void setImpactOfIncreasedGst(float impactOfIncreasedGst) {
        this.impactOfIncreasedGst = impactOfIncreasedGst;
    }

    /**
     * @return the custCharges
     */
    public float getCustCharges() {
        return custCharges;
    }

    /**
     * @param custCharges the custCharges to set
     */
    public void setCustCharges(float custCharges) {
        this.custCharges = custCharges;
    }

    /**
     * @return the minCustCharges
     */
    public float getMinCustCharges() {
        return minCustCharges;
    }

    /**
     * @param minCustCharges the minCustCharges to set
     */
    public void setMinCustCharges(float minCustCharges) {
        this.minCustCharges = minCustCharges;
    }

    /**
     * @return the gstOnCustCharges
     */
    public float getGstOnCustCharges() {
        return gstOnCustCharges;
    }

    /**
     * @param gstOnCustCharges the gstOnCustCharges to set
     */
    public void setGstOnCustCharges(float gstOnCustCharges) {
        this.gstOnCustCharges = gstOnCustCharges;
    }

    /**
     * @return the totalCustCharges
     */
    public float getTotalCustCharges() {
        return totalCustCharges;
    }

    /**
     * @param totalCustCharges the totalCustCharges to set
     */
    public void setTotalCustCharges(float totalCustCharges) {
        this.totalCustCharges = totalCustCharges;
    }

    /**
     * @return the ekoFee
     */
    public float getEkoFee() {
        return ekoFee;
    }

    /**
     * @param ekoFee the ekoFee to set
     */
    public void setEkoFee(float ekoFee) {
        this.ekoFee = ekoFee;
    }

    /**
     * @return the gstOnEkoFee
     */
    public float getGstOnEkoFee() {
        return gstOnEkoFee;
    }

    /**
     * @param gstOnEkoFee the gstOnEkoFee to set
     */
    public void setGstOnEkoFee(float gstOnEkoFee) {
        this.gstOnEkoFee = gstOnEkoFee;
    }

    /**
     * @return the totalEkoFee
     */
    public float getTotalEkoFee() {
        return totalEkoFee;
    }

    /**
     * @param totalEkoFee the totalEkoFee to set
     */
    public void setTotalEkoFee(float totalEkoFee) {
        this.totalEkoFee = totalEkoFee;
    }

    /**
     * @return the subkComm
     */
    public float getSubkComm() {
        return subkComm;
    }

    /**
     * @param subkComm the subkComm to set
     */
    public void setSubkComm(float subkComm) {
        this.subkComm = subkComm;
    }

    /**
     * @return the gstOnSubkComm
     */
    public float getGstOnSubkComm() {
        return gstOnSubkComm;
    }

    /**
     * @param gstOnSubkComm the gstOnSubkComm to set
     */
    public void setGstOnSubkComm(float gstOnSubkComm) {
        this.gstOnSubkComm = gstOnSubkComm;
    }

    /**
     * @return the tdsOnSubkComm
     */
    public float getTdsOnSubkComm() {
        return tdsOnSubkComm;
    }

    /**
     * @param tdsOnSubkComm the tdsOnSubkComm to set
     */
    public void setTdsOnSubkComm(float tdsOnSubkComm) {
        this.tdsOnSubkComm = tdsOnSubkComm;
    }

    /**
     * @return the netCreditedInWallet
     */
    public float getNetCreditedInWallet() {
        return netCreditedInWallet;
    }

    /**
     * @param netCreditedInWallet the netCreditedInWallet to set
     */
    public void setNetCreditedInWallet(float netCreditedInWallet) {
        this.netCreditedInWallet = netCreditedInWallet;
    }

    /**
     * @return the bcComm
     */
    public float getBcComm() {
        return bcComm;
    }

    /**
     * @param bcComm the bcComm to set
     */
    public void setBcComm(float bcComm) {
        this.bcComm = bcComm;
    }

    /**
     * @return the totalSubkComm
     */
    public float getTotalSubkComm() {
        return totalSubkComm;
    }

    /**
     * @param totalSubkComm the totalSubkComm to set
     */
    public void setTotalSubkComm(float totalSubkComm) {
        this.totalSubkComm = totalSubkComm;
    }

    
    
}
