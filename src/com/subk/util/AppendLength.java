/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.io.ByteArrayOutputStream;

/**
 *
 * @author Ramakrishna-IT
 */
public class AppendLength {
     public static byte[]  appendLength(byte[] data, String type, int length) throws Exception {

        ByteArrayOutputStream outs = new ByteArrayOutputStream();


        if (type.equalsIgnoreCase("LLLVAR") || type.equalsIgnoreCase("LLVAR") || type.equalsIgnoreCase("LLLLVAR")) {

            length = data.length;
            if (type.equalsIgnoreCase("LLLLVAR")) {
                outs.write((length / 1000) + 48);
                if (length >= 100) {
                    outs.write(((length % 1000) / 100) + 48);
                }

            }

            if (type.equalsIgnoreCase("LLLVAR")) {
                outs.write((length / 100) + 48);
//                System.out.println("Added length:" + (length / 100) + 48);
            }
            if (length >= 10) {
                outs.write(((length % 100) / 10) + 48);
//                System.out.println("Added Length1:" + ((length / 100) + 48));
            } else {
                outs.write(48);
//                System.out.println("Added Length2:48");
            }
            outs.write((length % 10) + 48);
//            System.out.println("Added length3:" + (length % 10) + 48);
        } else if (type.equalsIgnoreCase("ALPHA")) {
            if (data == null) {
                data = new byte[]{};
            }
            if (data.length > length) {
                byte[] temp = new byte[length];
                for (int i = 0; i < length; i++) {
                    temp[i] = data[i];
                }

                return temp;
            }
            byte[] c = new byte[length];
            System.arraycopy(data, 0, c, 0, data.length);
            for (int i = data.length; i < c.length; i++) {
                c[i] = ' ';
            }
            return c;
        } else if (type.equalsIgnoreCase("NUMERIC")) {

            byte[] c = new byte[length];
            byte[] x = data;
            if (x.length > length) {
                throw new IllegalArgumentException("Numeric value is larger than intended length: " + data + " LEN " + length);
            }
            int lim = c.length - x.length;
            for (int i = 0; i < lim; i++) {
                c[i] = '0';
            }
            System.arraycopy(x, 0, c, lim, x.length);
            return c;


        }


        outs.write(data);

//        System.out.println("Final Data:" + new String(outs.toByteArray()));
//        System.out.println();

        return outs.toByteArray();
    }
}
