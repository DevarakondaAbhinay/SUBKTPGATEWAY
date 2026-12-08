/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

/**
 *
 * @author Suresh
 */
public interface ISHG_CashDeposit_Validator extends ISHG_Validator{
    boolean isValidTransAmount(String amount);
}
