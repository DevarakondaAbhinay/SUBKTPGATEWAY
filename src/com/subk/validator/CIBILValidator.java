/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;

/**
 *
 * @author Murali
 */
public class CIBILValidator {
    
   // private String approvalCriteria = "";//650|651|652
    private String rejectCriteria = "";//0|599
    private String holcCriteria = "";//1|2|3|600-649
    private String teCriteria = "";//-1|4|5|650

    public CIBILValidator() {
        try{
            ResourceBundle rb = ResourceBundleObject.getInstance();
            //approvalCriteria = rb.getString("UBI_CIBIL_ApprovalCriteria");
            rejectCriteria = rb.getString("UBI_CIBIL_RejectCriteria");
            holcCriteria = rb.getString("UBI_CIBIL_HOLCCriteria");
            teCriteria = rb.getString("UBI_CIBIL_TECriteria");
            }catch(Exception e){
                e.printStackTrace();
            }
    }
            
    public static void main(String args[]){
        
        CIBILValidator validator = new CIBILValidator();
        
//        System.out.println("Can Approve: "+validator.canApprove(651));
//        System.out.println("Can Approve: "+validator.canApprove(650));
//        
//        System.out.println("Can Reject: "+validator.canReject(599));
//        System.out.println("Can send to HOLC "+ validator.canSendToHOLC(3));
        int score = 700;

        if (validator.canReject(score)) {
            System.out.println("Rejected from canReject");
        } else {

            if (validator.isInTERecommendation(score)) {
                System.out.println("In TE Recomendation");
            } else if (validator.canSendToHOLC(score)) {
                System.out.println("Send to HOLC");
            } else {
                System.out.println("Application Rejected because no criteria matched");
            }

        }
    }
    
//    private boolean canApprove(int score){
//        String[] approvals = approvalCriteria.split("\\|");
//        
//        if( score >= (Integer.parseInt(approvals[approvals.length-1])) ){
//            return true;
//        }
//        
//        for(int i=0; i<approvals.length-1; i++){
//            if(Integer.parseInt(approvals[i]) == score){
//             return true;   
//            }
//                
//        }
//        return false;
//    }
    
    public boolean canReject(int score) {
        String[] rejects = rejectCriteria.split("\\|");

        if ((score <= (Integer.parseInt(rejects[rejects.length - 1]))) && (score > 5)) {
            return true;
        }
        for (int i = 0; i < rejects.length - 1; i++) {
            if (Integer.parseInt(rejects[i]) == score) {
                return true;
            }
        }

        return false;
    }
    
    public boolean canSendToHOLC(int score) {
        String[] holcApprovals = holcCriteria.split("\\|");
        String[] approvalsBetween = holcApprovals[holcApprovals.length - 1].split("-");
        if (score >= Integer.parseInt(approvalsBetween[0]) && score <= Integer.parseInt(approvalsBetween[1])) {
            return true;
        }
        for (int i = 0; i < holcApprovals.length - 1; i++) {
            if (Integer.parseInt(holcApprovals[i]) == score) {
                return true;
            }
        }

        return false;
    }

    public boolean isInTERecommendation(int score) {
        String[] teApprovals = teCriteria.split("\\|");

         if (score >= (Integer.parseInt(teApprovals[teApprovals.length - 1]))) {
            return true;
        }
        
        for (int i = 0; i < teApprovals.length-1; i++) {
            if (Integer.parseInt(teApprovals[i]) == score) {
                return true;
            }
        }
        return false;
    }
}