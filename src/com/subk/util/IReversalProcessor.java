/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

/**
 *
 * @author Ramakrishna-IT
 */
public interface IReversalProcessor {

    
     boolean setReversalVariables();

    boolean generateReversalRRN();
    
    boolean saveReversalRequest();

    boolean createReversalRequest();
    
    boolean sendReversalRequest();

    boolean readReversalResponse();
    
    boolean saveReversalResponse();
    
    
}
