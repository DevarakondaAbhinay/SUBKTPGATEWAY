/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.PioneerFarmerProfileForm;

/**
 *
 * @author Ramakrishna
 */
public class PioneerFarmerRegValidator extends PioneerValidator{

    public boolean isValid(PioneerFarmerProfileForm profileForm) {
        if(isRegFarmer(profileForm.getFarmerMobile())){
            reason="Already registered farmer";
            return false;
        }
        return true;
    }
    
    
    
}
