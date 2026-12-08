/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.uniphore.util;

import java.util.ResourceBundle;

/**
 *
 * @author Bhaskar
 */
public class ResourceBundleObject {
    
    // Singleton Instance of this class per database
    private static ResourceBundle resourceBundle = null;
    
    /**
     * gets the instance of ResourceBundleObject
     * @return resourceBundle
     */
    public static ResourceBundle getInstance() throws Exception {
        try {
            resourceBundle = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
        } catch (Exception exception) {
            System.out.println("Exception in getting the ResourceBundle object"+exception.toString());
        }
        return resourceBundle;
    }
    
    /**
     * gets the instance of ResourceBundleObject
     * @return resourceBundle
     */
    public static ResourceBundle getInstance(String propertyfiletype) throws Exception {
        try {
            if(propertyfiletype.equalsIgnoreCase("ERRORCODES")) {
                    resourceBundle = ResourceBundle.getBundle("com.subk.Resources//errorcodes");
            } else if(propertyfiletype.equalsIgnoreCase("MAPPINGSERVER")) {
                    resourceBundle = ResourceBundle.getBundle("com.subk.Resources//subkdemo");
            }
        } catch (Exception exception) {
            System.out.println("Exception in getting the ResourceBundle object"+exception.toString());
        }
        return resourceBundle;
    }
}   

