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
public class FINODeleteBeneficiaryAPIRequest {

    private Long beneId;

    public Long getBeneId() {
        return beneId;
    }

    public void setBeneId(Long beneId) {
        this.beneId = beneId;
    }

    @Override
    public String toString() {
        return "FINODeleteBeneficiaryAPIRequest{" + "beneId=" + beneId + '}';
    }
}
