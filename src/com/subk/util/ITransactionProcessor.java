/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

/**
 *
 * @author Ramakrishna-IT
 */
public interface ITransactionProcessor {

    void initTransactionFlow();
    
    boolean setVariables();

    boolean  setDBVariables();
    
    boolean generateRRN();
    
    boolean saveTransDetails();
    

    boolean saveRequestDetails();

    boolean createServerRequest();
    
    boolean sendServerRequest();

    boolean readSeverResponse();
    
    boolean saveResponseDetails();

    boolean updateBcofloat();
    
    boolean updateTransStatus();
    
    boolean updateCustomerTxnLimits();
    
    boolean setFinalResponse();
    
    
    
    
}
