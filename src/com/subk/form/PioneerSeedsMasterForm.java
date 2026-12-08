/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.math.BigDecimal;

/**
 *
 * @author Ramakrishna
 */
public class PioneerSeedsMasterForm {
    private String productType;
    private String hybridType;
    private BigDecimal pricePerKg;
    private BigDecimal discountAmtPerKg;
    private float kgsperPacket;

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getHybridType() {
        return hybridType;
    }

    public void setHybridType(String hybridType) {
        this.hybridType = hybridType;
    }

    public BigDecimal getPricePerKg() {
        return pricePerKg;
    }

    public void setPricePerKg(BigDecimal pricePerKg) {
        this.pricePerKg = pricePerKg;
    }

    public BigDecimal getDiscountAmtPerKg() {
        return discountAmtPerKg;
    }

    public void setDiscountAmtPerKg(BigDecimal discountAmtPerKg) {
        this.discountAmtPerKg = discountAmtPerKg;
    }

    public float getKgsperPacket() {
        return kgsperPacket;
    }

    public void setKgsperPacket(float kgsperPacket) {
        this.kgsperPacket = kgsperPacket;
    }
    
    
}
