/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;

/**
 *
 * @author RK
 */
public class VayamProdDistributionForm extends FS_TransactionForm {

    private VayamProductForm[] products;
    private String otp;
    private String skey;

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public String getSkey() {
        return skey;
    }

    public void setSkey(String skey) {
        this.skey = skey;
    }

    public VayamProductForm[] getProducts() {
        return products;
    }

    public void setProducts(VayamProductForm[] products) {
        this.products = products;
    }

    @Override
    public void initializeParameters(HashMap fields) {
        super.initializeParameters(fields);
        try {

            if (fields.get("SKEY") != null) {
                skey = Base64Coder.decodeString((String) fields.get("SKEY"));
            }
            if (fields.get("OTP") != null) {
                otp = Base64Coder.decodeString((String) fields.get("OTP"));
            }
            if (fields.get("PRODUCTS") != null) {
                String prs = Base64Coder.decodeString(String.valueOf(fields.get("PRODUCTS")));
//                System.out.println("products:" + prs);
                String[] prods = prs.split("#");
                products = new VayamProductForm[prods.length];
                for (int i = 0; i < prods.length; i++) {
                    VayamProductForm prodObj = new VayamProductForm();
//                    System.out.println("prod:"+prods[i]);
                    String[] sprod = prods[i].split("\\|");
                    String prodCode = sprod[0];
                    String quantity = sprod[1];
//                    String quantity=sprod[1];
                    prodObj.setProductCode(prodCode);
                    prodObj.setQuantity(Integer.valueOf(quantity));
                    products[i] = prodObj;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();

        }


    }
}
