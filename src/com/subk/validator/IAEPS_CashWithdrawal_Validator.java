/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

/**
 *
 * @author Ramakrishna
 */
public interface IAEPS_CashWithdrawal_Validator  extends IAEPS_Validator{
    
        boolean isValidTransAmount(String amount);
}
