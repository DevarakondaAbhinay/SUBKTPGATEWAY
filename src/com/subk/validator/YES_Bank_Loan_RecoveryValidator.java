/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.BCO_Delphix_MappingDao;
import com.subk.form.YES_Bank_Loan_Details;
import com.subk.form.YES_Bank_SHG_Group_Details;
import java.util.ArrayList;
import java.util.Iterator;

/**
 *
 * @author Ramakrishna-IT
 */
public class YES_Bank_Loan_RecoveryValidator extends Validations{
    
    private String reason;

    public String getReason() {
        return reason;
    }
    
    
    
    public boolean isDelphixDataMappedToBCO(int bcoID){
        try{
            BCO_Delphix_MappingDao delphixMapping=new BCO_Delphix_MappingDao(bcoID);
            return delphixMapping.isBCOMapped();
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean validateTotalPaidAmount(YES_Bank_SHG_Group_Details sgDetails){
        try{
            String totalAmt=sgDetails.getTotalPaidAmout();
            int totalAmtI=Integer.parseInt(totalAmt);
            String paidAmt="";
            int paidAmtI=0;
            ArrayList<YES_Bank_Loan_Details> list= sgDetails.getLoanDetailsList();
            Iterator it= list.iterator();
            while(it.hasNext()){
           YES_Bank_Loan_Details details=(YES_Bank_Loan_Details)it.next();
           paidAmt= details.getPaidAmount();
           if( paidAmt==null ||  Integer.parseInt(paidAmt) ==0){
               reason="Invalid Paid Amount";
               return false;
           }
           paidAmtI+=Integer.parseInt(paidAmt);
            }
            if(totalAmtI==paidAmtI){
                return true;
            }else{
                reason="Invalid Total Amount";
                return false;
            }
        }catch(Exception e){
            e.printStackTrace();
            reason="Invalid Amount";
            return false;
        }
        
       
    }
    
    
}
