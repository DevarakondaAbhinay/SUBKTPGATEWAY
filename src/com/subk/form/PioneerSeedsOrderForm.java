/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import java.math.BigDecimal;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna
 */
public class PioneerSeedsOrderForm extends PioneerForm {

    private Long transID;
    
    private String serviceProvider;
    private int bcoID;
    private String productType;
    private String hybridType;
    private Float orderQuantity;
    private Float pricePerKg;
    private String couponCode;
    private Float discountAmtPerKg;
    private Float discountAmount;
    private Float totalAmt;
    private Float distributedQuantity;
    private String orderStatus;
    
    private String bcoName;
    
    
    private Long cancelTranId;
    private String cancelDatetime;
    private Float cancelRefundQuantity;
    private Float cancelRefundAmount;
    
    public Long getCancelTranId() {
        return cancelTranId;
    }

    public void setCancelTranId(Long cancelTranId) {
        this.cancelTranId = cancelTranId;
    }

    public String getCancelDatetime() {
        return cancelDatetime;
    }

    public void setCancelDatetime(String cancelDatetime) {
        this.cancelDatetime = cancelDatetime;
    }

    public Float getCancelRefundQuantity() {
        return cancelRefundQuantity;
    }

    public void setCancelRefundQuantity(Float cancelRefundQuantity) {
        this.cancelRefundQuantity = cancelRefundQuantity;
    }

    public Float getCancelRefundAmount() {
        return cancelRefundAmount;
    }

    public void setCancelRefundAmount(Float cancelRefundAmount) {
        this.cancelRefundAmount = cancelRefundAmount;
    }
    
    public String getBcoName() {
        return bcoName;
    }

    public void setBcoName(String bcoName) {
        this.bcoName = bcoName;
    }
    
    
    
    
  private String transDatetime;
  
    public Float getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(Float discountAmount) {
        this.discountAmount = discountAmount;
    }

    public String getTransDatetime() {
        return transDatetime;
    }

    public void setTransDatetime(String transDatetime) {
        this.transDatetime = transDatetime;
    }

    public String getServiceProvider() {
        return serviceProvider;
    }

    public void setServiceProvider(String serviceProvider) {
        this.serviceProvider = serviceProvider;
    }
    
   
    
    
    

    public Long getTransID() {
        return transID;
    }

    public void setTransID(Long transID) {
        this.transID = transID;
    }

    public int getBcoID() {
        return bcoID;
    }

    public void setBcoID(int bcoID) {
        this.bcoID = bcoID;
    }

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

    public Float getOrderQuantity() {
        return orderQuantity;
    }

    public void setOrderQuantity(Float orderQuantity) {
        this.orderQuantity = orderQuantity;
    }

    public Float getPricePerKg() {
        return pricePerKg;
    }

    public void setPricePerKg(Float pricePerKg) {
        this.pricePerKg = pricePerKg;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public void setCouponCode(String couponCode) {
        this.couponCode = couponCode;
    }

    public Float getDiscountAmtPerKg() {
        return discountAmtPerKg;
    }

    public void setDiscountAmtPerKg(Float discountAmtPerKg) {
        this.discountAmtPerKg = discountAmtPerKg;
    }

    public Float getTotalAmt() {
        return totalAmt;
    }

    public void setTotalAmt(Float totalAmt) {
        this.totalAmt = totalAmt;
    }

    public Float getDistributedQuantity() {
        return distributedQuantity;
    }

    public void setDistributedQuantity(Float distributedQuantity) {
        this.distributedQuantity = distributedQuantity;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    @Override
    public boolean initProperites(HashMap<String, String> map) {
        super.initProperites(map);

        if (map.get("COUPON_CODE") != null) {
            couponCode = Base64Coder.decodeString(map.get("COUPON_CODE"));
        }

        if (map.get("DISCOUNT_AMOUNT") != null) {
            discountAmount = Float.valueOf(Base64Coder.decodeString(map.get("DISCOUNT_AMOUNT")));
        }
        if (map.get("DISTRIBUTED_QUANTITY") != null) {
            distributedQuantity = Float.valueOf(Base64Coder.decodeString(map.get("DISTRIBUTED_QUANTITY")));
        }
        if (map.get("HYBRID_TYPE") != null) {
            hybridType = Base64Coder.decodeString(map.get("HYBRID_TYPE"));
        }
        if (map.get("ORDER_QUANTITY") != null) {
            orderQuantity = Float.valueOf(Base64Coder.decodeString(map.get("ORDER_QUANTITY")));
        }
//        if (map.get("PRICE_PER_KG") != null) {
//            pricePerKg = Float.valueOf(Base64Coder.decodeString(map.get("PRICE_PER_KG")));
//        }
        if (map.get("PRODUCT_TYPE") != null) {
            productType = Base64Coder.decodeString(map.get("PRODUCT_TYPE"));
        }
        if (map.get("TOTAL_AMOUNT") != null) {
            totalAmt = Float.valueOf(Base64Coder.decodeString(map.get("TOTAL_AMOUNT")));
        }
        
        
        if (map.get("TRANS_ID") != null) {
            transID = Long.valueOf(Base64Coder.decodeString(map.get("TRANS_ID")));
        }


        return true;

    }
}
