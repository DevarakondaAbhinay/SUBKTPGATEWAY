/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author suresh
 */
public class FINOEncryptedRequest {

    private String bcoMobile;
    private String Data;

    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    public String getData() {
        return Data;
    }

    public void setData(String Data) {
        this.Data = Data;
    }

    @Override
    public String toString() {
        return "FINOEncryptedRequest{" + "bcoMobile=" + bcoMobile + ", Data=" + Data + '}';
    }

}
