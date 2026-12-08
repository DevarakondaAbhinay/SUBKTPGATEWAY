/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.uniphore.forms;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

/**
 *
 * @author c003
 */
public class Alert_Messages_Bean extends org.apache.struts.action.ActionForm {
    private String Id;
    private String Message;

    public String getId() {
        return Id;
    }

    public void setId(String Id) {
        this.Id = Id;
    }

    public String getMessage() {
        return Message;
    }

    public void setMessage(String Message) {
        this.Message = Message;
    }
    
    
}
