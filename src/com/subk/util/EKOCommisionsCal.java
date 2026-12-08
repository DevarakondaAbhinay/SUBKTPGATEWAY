/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class EKOCommisionsCal {

    private Logger logger = Logger.getLogger(EKOCommisionsCal.class);
    private float totalComm = 0;
    private float subkComm = 0;
    private float ekoComm = 0;
    private float transAmt;

    public EKOCommisionsCal(float transAmt) {
        this.transAmt = transAmt;
    }

    public void calIMPSCommision() throws Exception {

        ResourceBundle rb = ResourceBundleObject.getInstance();

        float eko1 = Float.valueOf(rb.getString("EKO_IMPS_FEE"));
        logger.info("IMPS cost reimbursment to EKO:" + eko1);
//        double eko2 = (0.1 * transAmt / 100);
        double eko2 = (Float.valueOf(rb.getString("EKO_IMPS_TRANS_FEE")) * transAmt / 100);
        logger.info("Transaction fee to ECO:" + eko2);

//        float eko3 =(float) (eko1 + eko2) * (14.5f / 100);
        float eko3 = (float) (eko1 + eko2) * (Float.valueOf(rb.getString("SERVICE_TAX")) / 100);
        logger.info("Serivice tax to be reimbursed to EKO:" + eko3);

        ekoComm = (float) (eko1 + eko2 + eko3);
        ekoComm = Float.valueOf(String.format("%.2f", ekoComm));
        logger.info("Eco net payable:" + ekoComm);

//        float totalComm1 =(float) (transAmt * 0.6 / 100);
        float totalComm1 = (float) (transAmt * Float.valueOf(rb.getString("IMPS_TOTAL_COMM")) / 100);
        totalComm1 = Float.valueOf(String.format("%.2f", totalComm1));
        logger.info("total commision as per 0.6%:" + totalComm1);

//        float totalComm2 = 10;
        float totalComm2 = Float.valueOf(rb.getString("IMPS_MIN_FEE"));
        logger.info("total commision as per basic fare:" + totalComm2);

        if (totalComm1 > totalComm2) {
            totalComm = totalComm1;
        } else {
            totalComm = totalComm2;
        }
        subkComm = totalComm - ekoComm;
        subkComm = Float.valueOf(String.format("%.2f", subkComm));
        logger.info("Sub K share:" + subkComm);
        logger.info("EKO share:" + ekoComm);
        logger.info("Total comm:" + totalComm);

    }

    public void calNEFTCommision() throws Exception {
        ResourceBundle rb = ResourceBundleObject.getInstance();
//        float eko1 = 2.5f;
        float eko1 = Float.valueOf(rb.getString("EKO_NEFT_FEE"));
        logger.info("NEFT cost reimbursment to EKO:" + eko1);
//        double eko2 = (0.1 * transAmt / 100);
        double eko2 = (Float.valueOf(rb.getString("EKO_NEFT_TRANS_FEE")) * transAmt / 100);
        logger.info("Transaction fee to ECO:" + eko2);

//        float eko3 = (float) (eko1 + eko2) * (14.5f / 100);
        float eko3 = (float) (eko1 + eko2) * (Float.valueOf(rb.getString("SERVICE_TAX")) / 100);
        logger.info("Serivice tax to be reimbursed to EKO:" + eko3);

        ekoComm = (float) (eko1 + eko2 + eko3);
        ekoComm = Float.valueOf(String.format("%.2f", ekoComm));
        logger.info("Eco net payable:" + ekoComm);

//        float totalComm1 = (float) (transAmt * 0.6 / 100);
        float totalComm1 = (float) (transAmt * Float.valueOf(rb.getString("NEFT_TOTAL_COMM")) / 100);
        totalComm1 = Float.valueOf(String.format("%.2f", totalComm1));
        logger.info("total commision as per 0.6%:" + totalComm1);

//        float totalComm2 = 12;
        float totalComm2 = Float.valueOf(rb.getString("NEFT_MIN_FEE"));
        logger.info("total commision as per basic fare:" + totalComm2);

        if (totalComm1 > totalComm2) {
            totalComm = totalComm1;
        } else {
            totalComm = totalComm2;
        }
        subkComm = totalComm - ekoComm;
        subkComm = Float.valueOf(String.format("%.2f", subkComm));
        logger.info("Sub K share:" + subkComm);
        logger.info("EKO share:" + ekoComm);
        logger.info("Total comm:" + totalComm);



    }

    public float getTotalComm() {
        return totalComm;
    }

    public float getSubkComm() {
        return subkComm;
    }

    public float getEkoComm() {
        return ekoComm;
    }

    public static void main(String args[]) throws Exception {
        EKOCommisionsCal e = new EKOCommisionsCal(600);
        e.calIMPSCommision();
        System.out.println("-------------");
        e.calNEFTCommision();

    }
}
