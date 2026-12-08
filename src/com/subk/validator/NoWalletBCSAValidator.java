/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

/**
 *
 * @author Murali
 */
public class NoWalletBCSAValidator {
    
    private String bcoId;
    public NoWalletBCSAValidator(String bcoId){
       this.bcoId = bcoId;
       init();
    }
    
    private void init() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
    public boolean isBCSAExists(){
        
        return false;
    }
    
    public boolean isBCSAActive(){
        
        return false;
    }
    
    public boolean isAssignedToFieldStaff(String fsId){
        
        return false;
    }

    
}
