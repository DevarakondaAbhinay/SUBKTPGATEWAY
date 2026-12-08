/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.util.ResourceBundle;

/**
 *
 * @author Suresh
 */
public class ResourceBundleObjectForUBI {
    // Singleton Instance of this class per database
    private static ResourceBundle resourceBundle = null;
    
    /**
     * gets the instance of ResourceBundleObject
     * @return resourceBundle
     */
    public static ResourceBundle getInstance() throws Exception {
        try {
            resourceBundle = ResourceBundle.getBundle("com.subk.Resources/UBIResource");
        } catch (Exception exception) {
            System.out.println("Exception in getting the ResourceBundle object"+exception.toString());
        }
        return resourceBundle;
    }
}
