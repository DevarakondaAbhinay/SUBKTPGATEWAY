/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

/**
 *
 * @author Ramakrishna
 */
public class UBILoanConstants {

    public static final String PROCESS = "Process";
    public static final String APPROVED = "Approved";
    public static final String REJECTED = "Rejected";
    public static final String RETURNED = "Returned";
    public static final String PENDING = "Pending";
    public static final String APPRAISALAPPROVED = "AppraisalApproved";
    public static final String APPRAISALREJECTED = "AppraisalRejected";
    public static final String COMPLETED = "Completed";
    public static final String BC = "BC";
    public static final String HD = "HD";
    public static final String OP = "OP";
    public static final String CB = "CB";
    public static final String FX = "FX";
    public static final String TE = "TE";
    public static final String UH = "UH";
    public static final String CM = "CM";
    public static final String HOLC = "HOLC";
    public static final String BM = "BM";
    static public String UBI_CR_DEMO_URL = "/SubK_DEMO/UBI_CRTransaction";
    static public String UBI_PUSH_APP_DETAILS_DEMO_URL = "/SubK_DEMO/ubioriginationDataPush";
//    static public String UBI_PUSH_APP_DETAILS_DEMO_URL = "/UBILoanOrigination/saveApplication";
    static public String UBI_PUSH_APP_DETAILS_MULTIPART_URL = "/UBILoanOrigination/saveApplication";
    
    public enum GuarantorType{
        Guarantor,Coapplicant
    }
    public enum GuarantorProfession{
        GovernmentEmployee("Government employee"),PrivateEmployee("Private employee"),BusinessPerson("Business person"),Farmer("Farmer"),OtherSelfEmployed("Other professional and self employed");
        private String value;
        GuarantorProfession(String value){
            this.value = value;
        }
        @Override
        public String toString() {
            return this.value;
        }
        public static boolean contains(String test) {
            for (GuarantorProfession c : GuarantorProfession.values()) {
                if (c.toString().equals(test)) {
                    return true;
                }
            }
            return false;
        }
        
    }
}
