/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author kalpana
 */
public class PoolAccountsBanks {

    private String plainAccNum;
    private String maskedAccNum;

    public String getPlainAccNum() {
        return plainAccNum;
    }

    public void setPlainAccNum(String plainAccNum) {
        this.plainAccNum = plainAccNum;
    }

    public String getMaskedAccNum() {
        return maskedAccNum;
    }

    public void setMaskedAccNum(String maskedAccNum) {
        this.maskedAccNum = maskedAccNum;
    }

    @Override
    public String toString() {
        return "PoolAccountsBanks{" + "plainAccNum=" + plainAccNum + ", maskedAccNum=" + maskedAccNum + '}';
    }

}
