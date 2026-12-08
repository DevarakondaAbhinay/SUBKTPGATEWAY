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
public class FINODeleteBeneficiaryRequest {

    private String beneId;

    public String getBeneId() {
        return beneId;
    }

    public void setBeneId(String beneId) {
        this.beneId = beneId;
    }

    @Override
    public String toString() {
        return "FINODeleteBeneficiaryRequest{" + "beneId=" + beneId + '}';
    }

}
