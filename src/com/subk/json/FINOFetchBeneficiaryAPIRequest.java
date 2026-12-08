/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

/**
 *
 * @author suresh
 */
public class FINOFetchBeneficiaryAPIRequest {

    private Long custMobile;

    public Long getCustMobile() {
        return custMobile;
    }

    public void setCustMobile(Long custMobile) {
        this.custMobile = custMobile;
    }

    @Override
    public String toString() {
        return "FINOFetchBeneficiaryAPIRequest{" + "custMobile=" + custMobile + '}';
    }
}
