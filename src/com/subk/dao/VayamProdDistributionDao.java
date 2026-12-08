/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.VayamProdDistributionForm;
import com.subk.form.VayamProductForm;
import com.subk.util.DateTimeUtil;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author RK
 */
public class VayamProdDistributionDao extends FS_TransactionDao {

    public Float getProdPrice(String prodCode) {
        try {
            String query = "select Price from VayamProducts where ProductCode='" + prodCode + "'";
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Product not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return ((BigDecimal) map.get("Price")).floatValue();
        } catch (Exception e) {
            logger.info("Ex in getProdPrice():" + e.getMessage());
            reason = "Unable to get Product price";
            return null;

        }
    }

    public boolean saveDistributionProducts(VayamProdDistributionForm distributionForm) {

        try {
//            String transId = distributionForm.getTransID();
            float transAmt = Float.valueOf(distributionForm.getTransAmt());
            VayamProductForm[] prods = distributionForm.getProducts();
            String dateTime = DateTimeUtil.getDateTime();
            String transStatus = distributionForm.getStatus();
            String remarks = distributionForm.getReason();
            String sessionKey = distributionForm.getSkey();
            boolean statusFlag = true;

            Connection con = getConnection1();
            PreparedStatement pstmt = null;
            for (int i = 0; i < prods.length; i++) {
                VayamProductForm prod = prods[i];
                String prodCode = prod.getProductCode();
                float price = prod.getPrice();
                int quantity = prod.getQuantity();
                float totalAmt = price * quantity;
                String query = "insert into VayamDistribution(SessionId,ProductCode,Price,Quantity,TotalAmount,Trans_DateTime,Trans_Status,Remarks) values (?,?,?,?,?,?,?,?)";
                pstmt = con.prepareCall(query);
                pstmt.setString(1, sessionKey);
                pstmt.setString(2, prodCode);
                pstmt.setFloat(3, price);
                pstmt.setInt(4, quantity);
                pstmt.setFloat(5, totalAmt);
                pstmt.setString(6, dateTime);
                pstmt.setString(7, transStatus);
                pstmt.setString(8, remarks);
                int rslt = pstmt.executeUpdate();
                if (rslt == 0) {
                    statusFlag = false;
                    break;
                }
            }
            if (!statusFlag) {
//                con.rollback();
                deleteDistProds((sessionKey));
                reason = "Products distribution details not saved";
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error("Ex in saveDistributionProducts():" + e.getMessage());
            reason = "Unable to save products";
            return false;
        }
    }

    public boolean updateBcoFloat(int bcoID, String floatFlag, float transAmt, long transID, String remarks) {
        String paymentUpdateFlag = "No";
        String mode = null;
        String cheque = null;
        String depositedbank = null;
        String cash = null;
        return super.updateBcoFloat(bcoID, floatFlag, transAmt, paymentUpdateFlag, transID, remarks, mode, cheque, depositedbank, cash);
    }

    public boolean deleteDistProds(String sessionId) {
        try {
            String query = "Delete VayamDistribution where SessionId=" + sessionId;
            int rslt = executeUpdate(query);
            if (rslt == 0) {
                reason = "Unable to delete products distribution summary";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.info("Ex in deleteDistProds():" + e.getMessage());
            reason = "Unable to delete distribution products";
            return false;

        }
    }

    public boolean updateDistProds(String sessionId, long transId, String status, String remarks) {
        try {
            String query = "update VayamDistribution set Trans_ID=" + transId + ", Trans_Status='" + status + "',Remarks='" + remarks + "' where SessionId=" + sessionId;
            int rslt = executeUpdate(query);
            if (rslt == 0) {
                reason = "Unable to update products distribution summary";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.info("Ex in updateDistProds():" + e.getMessage());
            reason = "Unable to update distribution products";
            return false;

        }
    }

    public VayamProductForm[] getProdDetails() {
        try {
            String query = "select ProductCode,ProductName,Price from VayamProducts";
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Product not found";
                return null;
            }

            VayamProductForm[] prods = new VayamProductForm[list.size()];
            HashMap map;
            for (int i = 0; i < list.size(); i++) {
                map = (HashMap) list.get(i);
                VayamProductForm prod = new VayamProductForm();
                prod.setProductCode((String) map.get("ProductCode"));
                prod.setProductName((String) map.get("ProductName"));
                BigDecimal bd = (BigDecimal) map.get("Price");
                prod.setPrice(bd.floatValue());
                prods[i] = prod;
            }
            return prods;
        } catch (Exception e) {
            logger.info("Ex in getProdPrice():" + e.getMessage());
            reason = "Unable to get Product price";
            return null;

        }
    }

    public VayamProductForm getProdDetails(String productCode) {
        try {
            String query = "select ProductCode,ProductName,Price from VayamProducts where ProductCode='" + productCode + "'";
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Product not found";
                return null;
            }
            HashMap map;
            map = (HashMap) list.get(0);
            VayamProductForm prod = new VayamProductForm();
            prod.setProductCode((String) map.get("ProductCode"));
            prod.setProductName((String) map.get("ProductName"));
            BigDecimal bd = (BigDecimal) map.get("Price");
            prod.setPrice(bd.floatValue());

            return prod;
        } catch (Exception e) {
            logger.info("Ex in getProdPrice():" + e.getMessage());
            reason = "Unable to get Product price";
            return null;

        }
    }

    public VayamProdDistributionForm getProdDistributionDetails(String sessionId) {
        try {
            String query = "select Trans_ID,ProductCode,Price,Quantity,TotalAmount,Trans_DateTime,Trans_Status,Remarks from VayamDistribution where SessionId='" + sessionId + "'";
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Product not found for this session";
                return null;
            }

            VayamProdDistributionForm distProds = new VayamProdDistributionForm();
            VayamProductForm[] prod = new VayamProductForm[list.size()];
            HashMap map;
             VayamProductForm form=null;
            for (int i = 0; i < list.size(); i++) {
                map = (HashMap) list.get(i);
                 form=new VayamProductForm();
                distProds.setTransID((Long) map.get("Trans_ID")+"");
               form.setProductCode((String) map.get("ProductCode"));
                BigDecimal bd=(BigDecimal)map.get("Price");
                form.setPrice(bd.floatValue());
                form.setQuantity((Integer) map.get("Quantity"));
                bd=(BigDecimal)map.get("TotalAmount");
                form.setTotalAmt(bd.floatValue());
                form.setTransStatus((String) map.get("Trans_Status"));
                prod[i]=form;

            }
            distProds.setProducts(prod);
            return distProds;
        } catch (Exception e) {
            logger.info("Ex in getProdPrice():" + e.getMessage());
            reason = "Unable to get Product price";
            return null;

        }
    }
}
