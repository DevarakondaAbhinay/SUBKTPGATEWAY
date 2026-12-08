package com.subk.core;

/**
 *
 * @author subashkumar.s
 */
public class TradersAddendum {
    private String currentStocks;
    private String purchaseValue;
    private String salesValue;

    /**
     * @return the currentStocks
     */
    public String getCurrentStocks() {
        return currentStocks;
    }

    /**
     * @param currentStocks the currentStocks to set
     */
    public void setCurrentStocks(String currentStocks) {
        this.currentStocks = currentStocks;
    }

    /**
     * @return the purchaseValue
     */
    public String getPurchaseValue() {
        return purchaseValue;
    }

    /**
     * @param purchaseValue the purchaseValue to set
     */
    public void setPurchaseValue(String purchaseValue) {
        this.purchaseValue = purchaseValue;
    }

    /**
     * @return the salesValue
     */
    public String getSalesValue() {
        return salesValue;
    }

    /**
     * @param salesValue the salesValue to set
     */
    public void setSalesValue(String salesValue) {
        this.salesValue = salesValue;
    }
}
