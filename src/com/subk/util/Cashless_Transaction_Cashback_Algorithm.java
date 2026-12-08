/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.action.AEPS_Action;
import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.form.CashlessCashback;
import com.subk.form.RBLLoanCollectionData;
import com.subk.sms.ISMS;
import java.security.SecureRandom;
import org.apache.log4j.Logger;


/**
 *
 * @author suresh
 */
public class Cashless_Transaction_Cashback_Algorithm {
    private Logger logger = Logger.getLogger(Cashless_Transaction_Cashback_Algorithm.class);
    
//    public static void main(String[] args) {
//        int SLAB50_Count=5;
//        int SLAB25_Count=23;
//        int SLAB20_Count=23;
//        int SLAB15_Count=23;
//        int SLAB10_Count=20;
//        CashlessCashback cashback=new CashlessCashback();
//        cashback.setSLAB50_Count(SLAB50_Count);
//        cashback.setSLAB50_Percentage(5);
//        cashback.setSLAB25_Count(SLAB25_Count);
//        cashback.setSLAB25_Percentage(23);
//        cashback.setSLAB20_Count(SLAB20_Count);
//        cashback.setSLAB20_Percentage(23);
//        cashback.setSLAB15_Count(SLAB15_Count);
//        cashback.setSLAB15_Percentage(23);
//        cashback.setSLAB10_Count(SLAB10_Count);
//        cashback.setSLAB10_Percentage(26);
//        System.out.println("SLAB50_Count="+SLAB50_Count);
//        System.out.println("SLAB25_Count="+SLAB25_Count);
//        System.out.println("SLAB20_Count="+SLAB20_Count);
//        System.out.println("SLAB15_Count="+SLAB15_Count);
//        System.out.println("SLAB10_Count="+SLAB10_Count);
////        for(int i=0;i<100;i++){
//            String slabStr=new Cashless_Transaction_Cashback_Algorithm().RandomCheck(cashback);
//            switch(slabStr){  
//                //Case statements  
//                case "SLAB50": 
//                    System.out.println("SLAB50");
//                    SLAB50_Count++;
//                    break; 
//                case "SLAB25": 
//                    System.out.println("SLAB25");
//                    SLAB25_Count++;
//                    break;
//                case "SLAB20": 
//                    System.out.println("SLAB20");
//                    SLAB20_Count++;
//                    break;
//                case "SLAB15": 
//                    System.out.println("SLAB15");
//                    SLAB15_Count++;
//                    break;
//                case "SLAB10": 
//                    System.out.println("SLAB10");
//                    SLAB10_Count++;
//                    break;    
//
//            }
////        }
//        System.out.println("SLAB50_Count="+SLAB50_Count);
//        System.out.println("SLAB25_Count="+SLAB25_Count);
//        System.out.println("SLAB20_Count="+SLAB20_Count);
//        System.out.println("SLAB15_Count="+SLAB15_Count);
//        System.out.println("SLAB10_Count="+SLAB10_Count);
//    }
    public String getCashbackAmount(String transID,String loanAccountNo){
        String cashbackAmount="0";
        try{
        CashlessCashback cashback=new TransactionDao().getCashlessCashbackDetails();
                    if(cashback!=null){
                        if((cashback.getSLAB1_Count()+cashback.getSLAB2_Count()+cashback.getSLAB3_Count()+cashback.getSLAB4_Count()+cashback.getSLAB5_Count())
                                ==(cashback.getSLAB1_Percentage()+cashback.getSLAB2_Percentage()+cashback.getSLAB3_Percentage()+cashback.getSLAB4_Percentage()+cashback.getSLAB5_Percentage())){
                            if(new TransactionDao().resetCashbackCounts()){
                               cashback.setSLAB1_Count(0);
                               cashback.setSLAB2_Count(0);
                               cashback.setSLAB3_Count(0);
                               cashback.setSLAB4_Count(0);
                               cashback.setSLAB5_Count(0);
                            }else{
                                logger.info("RBL AEPS  Cashless Transaction resetCashbackCounts Failed");
                            }
                        }
                        logger.info("Cashback Details="+cashback.toString());
                        String slab=RandomCheck(cashback);
                        logger.info("slab="+slab);
                        boolean flag=new TransactionDao().updateCashbackCount(slab, cashback);
                        if(flag){
                            switch(slab){
                                case "SLAB1":
                                    cashbackAmount=String.valueOf(cashback.getSLAB1_Amount());
                                    break;
                                case "SLAB2":
                                    cashbackAmount=String.valueOf(cashback.getSLAB2_Amount());
                                    break;
                                case "SLAB3":
                                    cashbackAmount=String.valueOf(cashback.getSLAB3_Amount());
                                    break;
                                case "SLAB4":
                                    cashbackAmount=String.valueOf(cashback.getSLAB4_Amount());
                                    break;
                                case "SLAB5":
                                    cashbackAmount=String.valueOf(cashback.getSLAB5_Amount());
                                    break;    
                                default:cashbackAmount="0"; 
                            }
//                            String message="आपको A / c नहीं: "+ loanAccountNo+" में रु। की कैशबैक राशि मिलती है: "+ cashbackAmount ;
                            String message="Congratulations on winning a cashback of amount Rs. "+ cashbackAmount+" from Sub-K. You can expect the payment in your bank account within one or two working days.";
                            HibernateDAO hDao=new HibernateDAO();
                            RBLLoanCollectionData collectionData=(RBLLoanCollectionData)hDao.loadObject(RBLLoanCollectionData.class,loanAccountNo );
                            boolean saveflag=new TransactionDao().saveCashlessTxnCashback(transID,cashbackAmount,collectionData.getCusMobile(),message,DateTimeUtil.getDateTime());
                            if(saveflag&&collectionData.getCusMobile()!=null){
                                ISMS sms=new com.subk.sms.SMS();
                                sms.sendCashbackSms(collectionData.getCusMobile(), message);
                            }else{
                                logger.info("SMS not sent. Reason: There No MobileNo in RBLLoanCollectionData");
                            }
                        }else{
                            logger.info("Unble to update CashbackCount");
                        }
                        
                    }else{
                        logger.info("RBL AEPS  Cashless Cashback Details Not Found");
                    }
        }catch(Exception e){
            logger.info("Exception occured:"+e.getMessage());
            e.printStackTrace();
        }            
        return cashbackAmount;
    }
    public String RandomCheck(CashlessCashback cashback){
        
        String slabStr=null;
        SecureRandom secureRandom = new SecureRandom();
        int random = secureRandom.nextInt(5) + 1;
        logger.info("random="+random);
        switch(random){  
        //Case statements  
        case 1: 
            if(cashback.getSLAB1_Count()<cashback.getSLAB1_Percentage())
                slabStr="SLAB1";  
            else
                slabStr=RandomCheck(cashback);
            break;  
        case 2: 
            if(cashback.getSLAB2_Count()<cashback.getSLAB2_Percentage())
                slabStr="SLAB2";
            else
                slabStr=RandomCheck(cashback);
            break;  
        case 3: 
            if(cashback.getSLAB3_Count()<cashback.getSLAB3_Percentage())
                slabStr="SLAB3";
            else
                slabStr=RandomCheck(cashback);
            break; 
        case 4: 
            if(cashback.getSLAB4_Count()<cashback.getSLAB4_Percentage())
                slabStr="SLAB4";
            else
                slabStr=RandomCheck(cashback);
            break; 
        case 5: 
            if(cashback.getSLAB5_Count()<cashback.getSLAB5_Percentage())
                slabStr="SLAB5";
            else
                slabStr=RandomCheck(cashback);
            break;
        //Default case statement  
        default:logger.info("Not in Current SLABS");  
        } 
        return slabStr;
    }

}
