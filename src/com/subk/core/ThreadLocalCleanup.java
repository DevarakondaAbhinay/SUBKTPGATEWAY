/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

/**
 *
 * @author Ramakrishna
 */
public class ThreadLocalCleanup implements ServletContextListener{
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("******************* CONTEXT INITILIZED ************************");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {

        System.out.println("******************* CONTEXT DESTROYED ***************************");
        try {
            System.err.println("Starting thread locals cleanup..");
            cleanThreadLocals();
            System.err.println("End thread locals cleanup");


        } catch (Throwable t) {
            t.printStackTrace();
        }
    }

    
    private void cleanThreadLocals() throws NoSuchFieldException, ClassNotFoundException, IllegalArgumentException, IllegalAccessException {

        Thread[] threadgroup = new Thread[256];
        Thread.enumerate(threadgroup);

        for (int i = 0; i < threadgroup.length; i++) {
            if (threadgroup[i] != null) {
                cleanThreadLocals(threadgroup[i]);
            }
        }
    }

    private void cleanThreadLocals(Thread thread) throws NoSuchFieldException, ClassNotFoundException, IllegalArgumentException, IllegalAccessException {

        Field threadLocalsField = Thread.class.getDeclaredField("threadLocals");
        threadLocalsField.setAccessible(true);

        Class threadLocalMapKlazz = Class.forName("java.lang.ThreadLocal$ThreadLocalMap");
        Field tableField = threadLocalMapKlazz.getDeclaredField("table");
        tableField.setAccessible(true);

        Object fieldLocal = threadLocalsField.get(thread);
        if (fieldLocal == null) {
            return;
        }
        Object table = tableField.get(fieldLocal);

        int threadLocalCount = Array.getLength(table);

        for (int i = 0; i < threadLocalCount; i++) {
            Object entry = Array.get(table, i);
            if (entry != null) {
                Field valueField = entry.getClass().getDeclaredField("value");
                valueField.setAccessible(true);
                Object value = valueField.get(entry);
                if (value != null) {
                    if (value.getClass().getName().equals("com.sun.enterprise.security.authorize.HandlerData")) {
                        valueField.set(entry, null);
                    }
                }

            }
        }


    }
}
