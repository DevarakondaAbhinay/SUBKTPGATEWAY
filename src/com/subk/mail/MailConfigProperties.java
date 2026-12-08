/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.mail;

import java.util.ResourceBundle;

/**
 *
 * @author subashkumar.s
 */
public class MailConfigProperties {

//    private static MailConfigProperties instance;
    private String mailFrom;
    private String mailsTo;
    private String mailsCC;
    private String mailPassword;
    private String mailHost;
    private String smtpHost;

    public MailConfigProperties(String configFilePath) throws Exception {
        init(configFilePath);
    }

//    public static MailConfigProperties getInstance(String configFilePath) {
//        if (instance == null) {
//            instance = new MailConfigProperties(configFilePath);
//        }
//        return instance;
//    }

    private void init(String filePath) throws Exception{
       
        ResourceBundle rb = ResourceBundle.getBundle(filePath);
        mailFrom = rb.getString("mailFrom");
        mailsTo = rb.getString("mailsTo");
        mailPassword = rb.getString("password");
        smtpHost = rb.getString("smtpHost");
        mailHost = rb.getString("mailHost");
        mailsCC = rb.getString("mailsCC");
        
    }

    /**
     * @return the mailFrom
     */
    public String getMailFrom() {
        return mailFrom;
    }

    /**
     * @return the mailsTo
     */
    public String getMailsTo() {
        return mailsTo;
    }

    /**
     * @return the mailPassword
     */
    public String getMailPassword() {
        return mailPassword;
    }

    /**
     * @return the mailHost
     */
    public String getMailHost() {
        return mailHost;
    }

    /**
     * @return the smtpHost
     */
    public String getSmtpHost() {
        return smtpHost;
    }

    /**
     * @return the mailsCC
     */
    public String getMailsCC() {
        return mailsCC;
    }
}
