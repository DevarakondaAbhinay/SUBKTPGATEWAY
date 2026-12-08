/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author Suresh
 */
public class BCOAlertType {
    private String id;
    private String category; 
    private String type;
    private String positiveButton;
    private String negativeButton;
    private String negativeButtonDesc;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPositiveButton() {
        return positiveButton;
    }

    public void setPositiveButton(String positiveButton) {
        this.positiveButton = positiveButton;
    }

    public String getNegativeButton() {
        return negativeButton;
    }

    public void setNegativeButton(String negativeButton) {
        this.negativeButton = negativeButton;
    }

    public String getNegativeButtonDesc() {
        return negativeButtonDesc;
    }

    public void setNegativeButtonDesc(String negativeButtonDesc) {
        this.negativeButtonDesc = negativeButtonDesc;
    }
    
}
