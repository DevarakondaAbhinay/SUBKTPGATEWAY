/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.TransactionForm2;
import java.util.HashMap;

/**
 *
 * @author suresh
 */
public class NonPerformanceAssetsForm extends TransactionForm2{
    
    private String transactionId;
    private String npaType;
    private String amount;
    private String collectionDate;
    private String fromDate;
    private String toDate;

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getNpaType() {
        return npaType;
    }

    public void setNpaType(String npaType) {
        this.npaType = npaType;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getCollectionDate() {
        return collectionDate;
    }

    public void setCollectionDate(String collectionDate) {
        this.collectionDate = collectionDate;
    }

    public String getFromDate() {
        return fromDate;
    }

    public void setFromDate(String fromDate) {
        this.fromDate = fromDate;
    }

    public String getToDate() {
        return toDate;
    }

    public void setToDate(String toDate) {
        this.toDate = toDate;
    }
    
    @Override
    public void initializeParameters(HashMap hm) {
        super.initializeParameters(hm);
        try{
            if (hm.get("TRANS_ID") != null) {
                transactionId = Base64Coder.decodeString(hm.get("TRANS_ID").toString());
            }
            if (hm.get("CUSTACCNO") != null) {
               setAccount_No(Base64Coder.decodeString(hm.get("CUSTACCNO").toString()));
            }
            if (hm.get("NPA_TYPE") != null) {
                npaType = (Base64Coder.decodeString(hm.get("NPA_TYPE").toString()));
            }
            if (hm.get("AMOUNT") != null) {
                amount = (Base64Coder.decodeString(hm.get("AMOUNT").toString()));
            }
            if (hm.get("COLLECTION_DATE") != null) {
                collectionDate = (Base64Coder.decodeString(hm.get("COLLECTION_DATE").toString()));
            }
            if (hm.get("FROM_DATE") != null) {
                fromDate = (Base64Coder.decodeString(hm.get("FROM_DATE").toString()));
            }
            if (hm.get("TO_DATE") != null) {
                toDate = (Base64Coder.decodeString(hm.get("TO_DATE").toString()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
