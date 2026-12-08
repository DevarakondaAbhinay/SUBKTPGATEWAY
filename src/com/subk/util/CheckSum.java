/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.util.zip.Adler32;
import java.util.zip.Checksum;

/**
 *
 * @author Ramakrishna-IT
 */
public class CheckSum {
      public static long getCheckSum(String data) {
        byte bytes[] = data.getBytes();
          Checksum checksum = new Adler32();
        checksum.update(bytes, 0, bytes.length);
        return checksum.getValue();
    }
}
