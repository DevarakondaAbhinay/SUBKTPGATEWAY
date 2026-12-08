/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.io.PrintWriter;
import java.io.StringWriter;

/**
 *
 * @author Ramakrishna
 */
public class MyException extends Exception {

    public MyException(String message) {
        super(message);
    }

    public static String getExceptionLog(Exception e) {
        StringWriter sw = new StringWriter();
        e.printStackTrace(new PrintWriter(sw));
        return sw.toString();
    }
}
