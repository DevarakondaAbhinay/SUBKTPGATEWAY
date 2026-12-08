/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

import java.util.HashMap;
import java.util.Iterator;

/**
 *
 * @author Ramakrishna
 */
public class XMLGenerate {

    protected String rootTg;

    public XMLGenerate(String rootTag) {
        this.rootTg = rootTag;
    }

    public String response(String status, String reason) {
        String resp = "";
        resp += "<" + rootTg + ">";
        resp += "<Status>" + status + "</Status>";
        resp += "<Reason>" + reason + "</Reason>";
        resp += "</" + rootTg + ">";
        return resp;
    }
    //create by abhii
    public String sendresponse(String status, String reason) {
        String resp = "";
        resp += "<" + rootTg + ">";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</" + rootTg + ">";
        return resp;
    }
    
    public String response(HashMap tags) {
        String resp = "";
        resp += "<" + rootTg + ">";
        Iterator it = tags.keySet().iterator();
        Object key = null;
        while (it.hasNext()) {
            key = it.next();
            resp += "<" + key + ">" + tags.get(key) + "</" + key + ">";
        }
        resp += "</" + rootTg + ">";
        return resp;
    }

  
}
