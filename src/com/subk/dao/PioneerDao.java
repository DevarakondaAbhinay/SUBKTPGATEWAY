/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.PioneerFarmerProfileForm;
import com.subk.form.PioneerSeedsMasterForm;
import com.subk.form.PioneerSeedsOrderForm;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.PioneerConstants;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class PioneerDao extends TransactionDao {

    public boolean saveFarmerProfile(PioneerFarmerProfileForm profileForm) {

        try {
            String query = "insert into PioneerFarmerReg(FarmerMobile,FarmerName,BCO_ID,HNO,Streat,Village,Mandal,District,State,Pincode,Landmark,CornAcres,RiceAcres,OtherCropAcres,AlternatMobile) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            logger.info("Query:" + query);
            Connection connection = getConnection1();
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setString(1, profileForm.getFarmerMobile());
            pstmt.setString(2, profileForm.getFarmerName());
            pstmt.setLong(3, profileForm.getBcoId());
            pstmt.setString(4, profileForm.getHno());
            pstmt.setString(5, profileForm.getStreet());
            pstmt.setString(6, profileForm.getVillage());
            pstmt.setString(7, profileForm.getMandal());
            pstmt.setString(8, profileForm.getDistrict());
            pstmt.setString(9, profileForm.getState());
            pstmt.setString(10, profileForm.getPincode());
            pstmt.setString(11, profileForm.getLandmark());
            pstmt.setFloat(12, profileForm.getCornAcres());
            pstmt.setFloat(13, profileForm.getRiceAcres());
            pstmt.setFloat(14, profileForm.getOtherCropAcres());
            pstmt.setString(15, profileForm.getAlternatMobile());
            int reslt = pstmt.executeUpdate();
            if (reslt > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            reason="Unable to save farmer profile";
            logger.error("Ex:" + e.getMessage());
            return false;

        }
    }

    public PioneerFarmerProfileForm fetchFarmerProfile(String farmerMobile) {
        PioneerFarmerProfileForm farmerProfile = null;
        try {
            String query = "select FarmerMobile,FarmerName,BCO_ID,HNO,Streat,Village,Mandal,District,State,Pincode,Landmark,CornAcres,RiceAcres,OtherCropAcres,AlternatMobile from PioneerFarmerReg where FarmerMobile='" + farmerMobile + "'";
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            farmerProfile = new PioneerFarmerProfileForm();
            HashMap map = (HashMap) list.get(0);
            farmerProfile.setFarmerMobile((String) map.get("FarmerMobile"));
            farmerProfile.setFarmerName((String) map.get("FarmerName"));
            farmerProfile.setHno((String) map.get("HNO"));
            farmerProfile.setStreet((String) map.get("Streat"));
            farmerProfile.setVillage((String) map.get("Village"));
            farmerProfile.setMandal((String) map.get("Mandal"));
            farmerProfile.setDistrict((String) map.get("District"));
            farmerProfile.setState((String) map.get("State"));
            farmerProfile.setPincode((String) map.get("Pincode"));
            farmerProfile.setLandmark((String) map.get("Landmark"));
            farmerProfile.setCornAcres(((BigDecimal) map.get("CornAcres")).floatValue());
            farmerProfile.setRiceAcres(((BigDecimal) map.get("RiceAcres")).floatValue());
            farmerProfile.setOtherCropAcres(((BigDecimal) map.get("OtherCropAcres")).floatValue());
            farmerProfile.setAlternatMobile((String) map.get("AlternatMobile"));
            farmerProfile.setBcoId((Long) map.get("BCO_ID"));

            return farmerProfile;
        } catch (Exception e) {
            reason="Unable to get Farmer profile";
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }

    public boolean isUsedCoupon(String couponCode) {
        if (couponCode == null) {
            reason = "Invalid Coupon Code";
            return false;
        }
        try {
            String query = "select * from PioneerSeedsOrder where CouponCode='" + couponCode + "' and OrderStatus!='" + PioneerConstants.ORDER_CANCEL_STATUS + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            reason="Unable to check coupon used status";
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }

    public PioneerSeedsMasterForm getProductDetails(String prodType, String hybridType) {
        PioneerSeedsMasterForm seedsmaster = null;
        try {
            String query = "Select ProductType,HybridType,PricePerKg,DiscountamtPerKg,KgsPerPacket from PioneerSeedsMaster where ProductType='" + prodType + "' and HybridType='" + hybridType + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Product details not found";
                return null;
            }
            seedsmaster = new PioneerSeedsMasterForm();
            HashMap map = (HashMap) list.get(0);
            logger.info("map:" + map);
            seedsmaster.setProductType((String) map.get("ProductType"));
            seedsmaster.setHybridType((String) map.get("HybridType"));
            seedsmaster.setPricePerKg((BigDecimal) map.get("PricePerKg"));
            seedsmaster.setDiscountAmtPerKg((BigDecimal) map.get("DiscountamtPerKg"));
            seedsmaster.setKgsperPacket(((BigDecimal) map.get("KgsPerPacket")).floatValue());
            return seedsmaster;

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to get Product details";
            return null;
        }
    }

    public long saveTransactionUpdatFloat(PioneerSeedsOrderForm orderForm) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            String ucid = sdf.format(new Date());
            String stan = "0";
            String bcoID = String.valueOf(orderForm.getBcoID());
            String transAmt = orderForm.getTotalAmt().toString();
            String serviceType = orderForm.getTransType();
            String cusMobile = orderForm.getFarmerMobile();
            String bcoBank = orderForm.getServiceProvider();
            String transStatus = "Success";
            String floatFlat = Constants.DEC_FLOAT_FLAG;
            String remarks = null;
            return insertTxnDetailsUpdateFloat(stan, bcoID, ucid, transAmt, serviceType, cusMobile, bcoBank, transStatus, floatFlat, remarks);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to update TransDetails";
            return 0;
        }
    }
    
    
    
      public long saveTransactionCancelUpdatFloat(PioneerSeedsOrderForm orderForm) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            String ucid = sdf.format(new Date());
            String stan = "0";
            String bcoID = String.valueOf(orderForm.getBcoID());
            String transAmt = orderForm.getTotalAmt().toString();
            String serviceType = orderForm.getTransType();
            String cusMobile = orderForm.getFarmerMobile();
            String bcoBank = orderForm.getServiceProvider();
            String transStatus = "Success";
            String floatFlat = Constants.INC_FLOAT_FLAG;
            String remarks = null;
            return insertTxnDetailsUpdateFloat(stan, bcoID, ucid, transAmt, serviceType, cusMobile, bcoBank, transStatus, floatFlat, remarks);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to update TransDetails";
            return 0;
        }
    }

    public boolean saveSeedsOrder(PioneerSeedsOrderForm orderForm) {

        try {
            String query = "insert into PioneerSeedsOrder(Trans_ID,BCO_ID,FarmerMobile,ProductType,HybridType,OrderQuantity,PricePerKg,CouponCode,DiscountAmtPerKg,TotalAmount,DistributedQuantity,OrderStatus,DiscountAmount,CreatedDatetime) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            logger.info(query);
            PreparedStatement pstmt = getPrepareStatement(query);
            pstmt.setLong(1, orderForm.getTransID());
            pstmt.setInt(2, orderForm.getBcoID());
            pstmt.setString(3, orderForm.getFarmerMobile());
            pstmt.setString(4, orderForm.getProductType());
            pstmt.setString(5, orderForm.getHybridType());
            pstmt.setFloat(6, orderForm.getOrderQuantity());
            pstmt.setBigDecimal(7, new BigDecimal(orderForm.getPricePerKg()));
            pstmt.setString(8, orderForm.getCouponCode());
            pstmt.setBigDecimal(9, new BigDecimal(orderForm.getDiscountAmtPerKg()));
            pstmt.setFloat(10, orderForm.getTotalAmt());
            pstmt.setFloat(11, orderForm.getDistributedQuantity());
            pstmt.setString(12, PioneerConstants.ORDER_INIT_STATUS);
            pstmt.setFloat(13, orderForm.getDiscountAmount());
            pstmt.setString(14, DateTimeUtil.getDateTime());
            int rslt = pstmt.executeUpdate();
            if (rslt > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unablt to save order details";
            return false;
        }
    }



    public boolean refundFloat(int bcoId, float transAmt, long transId, String floatFlag, String remarks) {
        try {
            String paymentUpdateFlag = "0";
            String mode = null;
            String cheque = null;
            String depositedbank = null;
            String cash = null;
            return updateBcoFloat(bcoId, floatFlag, transAmt, paymentUpdateFlag, transId, remarks, mode, cheque, depositedbank, cash);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to refund float";
            return false;

        }

    }

    public String getTransIdStatus(long transId) {
        if (transId == 0) {
            reason = "Invalid transId";
            return null;
        }
        try {
            String query = "Select Trans_Status from Transaction_Details where Trans_ID=" + transId;
            logger.info(query);

            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "TransId not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            logger.info(map);
            return (String) map.get("Trans_Status");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to verify TransId";
            return null;
        }

    }

    public String getOrderStatus(long transId) {
        if (transId == 0) {
            reason = "Invalid transId";
            return null;
        }
        try {
            String query = "Select orderStatus from PioneerSeedsOrder where Trans_ID=" + transId;
            logger.info(query);

            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "TransId not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            logger.info(map);
            return (String) map.get("orderStatus");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to get order status";
            return null;
        }

    }

    public PioneerSeedsOrderForm getOrderDetails(long transId) {

        if (transId == 0) {
            reason = "Invalid transId";
            return null;
        }
        PioneerSeedsOrderForm orderForm = null;
        try {
            String query = "select Trans_ID,BCO_ID,FarmerMobile,ProductType,HybridType,PricePerKg,DiscountAmtPerKg,OrderQuantity,DiscountAmount,TotalAmount,CouponCode,DistributedQuantity,OrderStatus,Remarks,CreatedDatetime from PioneerSeedsOrder  where Trans_ID=" + transId;
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Order details not found";
                return null;
            }
            orderForm = new PioneerSeedsOrderForm();
            HashMap map = (HashMap) list.get(0);
            logger.info(map);

            long l = (Long) map.get("Trans_ID");
            orderForm.setTransID(l);
            orderForm.setBcoID((Integer) map.get("BCO_ID"));
            orderForm.setFarmerMobile(((String) map.get("FarmerMobile")));
            orderForm.setProductType(((String) map.get("ProductType")));
            orderForm.setHybridType(((String) map.get("HybridType")));
            orderForm.setPricePerKg(((BigDecimal) map.get("PricePerKg")).floatValue());
            orderForm.setDiscountAmtPerKg(((BigDecimal) map.get("DiscountAmtPerKg")).floatValue());
            orderForm.setOrderQuantity(((BigDecimal) map.get("OrderQuantity")).floatValue());
            orderForm.setDiscountAmount(((BigDecimal) map.get("DiscountAmount")).floatValue());
            orderForm.setTotalAmt(((BigDecimal) map.get("TotalAmount")).floatValue());
            orderForm.setCouponCode(((String) map.get("CouponCode")));
            orderForm.setDistributedQuantity(((BigDecimal) map.get("DistributedQuantity")).floatValue());
            orderForm.setOrderStatus(((String) map.get("OrderStatus")));
            orderForm.setTransDatetime(((String) map.get("CreatedDatetime")));
            return orderForm;
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to verify TransId";
            return null;
        }
    }
    
    
     

    public Float getPendingOrderQuantity(long transId) {
        if (transId == 0) {
            reason = "Invalid transId";
            return null;
        }
        try {
            String query = "select (OrderQuantity-DistributedQuantity) PendingQuantity from PioneerSeedsOrder  where Trans_ID=" + transId;
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Order details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            logger.info(map);
            return ((BigDecimal) map.get("PendingQuantity")).floatValue();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to get Pending Quantity";
            return null;
        }
    }

    public String getRetailerName(int bcoId) {
        if (bcoId == 0) {
            reason = "Invalid Bco ID";
            return null;
        }
        try {
            String query = "select RetailerName,DistributorName from PioneerRetailerDetails where BCO_ID=" + bcoId;
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Retailer not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            logger.info(map);
            return (String) map.get("RetailerName");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to get Retailer details";
            return null;
        }
    }

    public boolean updateDistributingQuanity(long transId, float distributingQuantity) {
        try {
            String ordeStatus = null;
            PioneerSeedsOrderForm distForm = getOrderDetails(transId);
            float sOrderQuantity = distForm.getOrderQuantity();
            float sDistQuantity = distForm.getDistributedQuantity();

            float pendingQuantity = sOrderQuantity - sDistQuantity;
            if (pendingQuantity <= 0.0f) {
                reason = "Already distributed order quantity";
                return false;
            }

            float rslt = distributingQuantity - pendingQuantity;
            if (rslt > 0.0f) {
                reason = "Trying to distribute more than order";
                return false;
            }
            if (rslt == 0.0f) {
                ordeStatus = PioneerConstants.ORDER_COMPLETED_STATUS;
            } else {
                ordeStatus = PioneerConstants.ORDER_PART_COMPLETE_STATUS;
            }

            String query = "Update PioneerSeedsOrder set DistributedQuantity=" + (sDistQuantity + distributingQuantity) + ", orderStatus='" + ordeStatus + "'  where Trans_ID=" + transId;
            logger.info(query);
            int result = executeUpdate(query);
            if (result == 0) {
                reason = "Distributing quantity not updated";
                return false;
            }
            return true;


        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to udpate Distributing quantity";
            return false;

        }
    }

    public boolean updateOrderStatus(long transId, String orderStatus, String remarks) {
        try {
            String query = "Update PioneerSeedsOrder set orderStatus='" + orderStatus + "', Remarks='" + remarks + "'  where Trans_ID=" + transId;
            logger.info(query);
            int result = executeUpdate(query);
            if (result == 0) {
                reason = "Order status not updated";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to udpate Pioneerseeds order";
            return false;

        }
    }

    public boolean updateOrderCancelStatus(long transId, String orderStatus, long cancelTranId, String cancelDatetime, float cancelQuantity, float cancelRefundAmt, String remarks) {
        try {
            String query = "Update PioneerSeedsOrder set OrderStatus='" + orderStatus + "', CancelTransID='" + cancelTranId + "',CancelDatetime='" + cancelDatetime + "', CancelQuantity=" + cancelQuantity + " ,  cancelRefundAmount='" + cancelRefundAmt + "' where Trans_ID=" + transId;
            logger.info(query);
            int result = executeUpdate(query);
            if (result == 0) {
                reason = "Order status not updated";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to udpate cancellation details";
            return false;

        }
    }

    public String getproductsDetails() {
        String resp = "";

        try {
            String query = "select ProductType,HybridType,PricePerKg,DiscountAmtPerKg,KgsPerPacket from PioneerSeedsMaster";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Product details not found";
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                logger.info(map);
                resp += map.get("ProductType") + "|" + map.get("HybridType") + "|" + ((BigDecimal) map.get("PricePerKg")).floatValue() + "|" + ((BigDecimal) map.get("DiscountAmtPerKg")).floatValue() + "|" + ((BigDecimal) map.get("KgsPerPacket")).floatValue() + "#";
            }
            return resp;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to get Product details";
            return null;
        }

    }

    public String getPendingOrders(String farmerMobile) {
        String resp = "";

        try {
            String query = "select Trans_ID,BCO_ID,FarmerMobile,ProductType,HybridType,PricePerKg,DiscountAmtPerKg,OrderQuantity,DiscountAmount,TotalAmount,CouponCode,DistributedQuantity,OrderStatus,Remarks,CreatedDatetime from PioneerSeedsOrder  where FarmerMobile='" + farmerMobile + "' and OrderStatus!='" + PioneerConstants.ORDER_COMPLETED_STATUS + "' and  OrderStatus!='" + PioneerConstants.ORDER_CANCEL_STATUS +"'  ";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Pending records not found";
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                logger.info(map);
                resp += map.get("Trans_ID") + "|";
                resp += map.get("BCO_ID") + "|";
                resp += map.get("FarmerMobile") + "|";
                resp += map.get("ProductType") + "|";
                resp += map.get("HybridType") + "|";
                resp += ((BigDecimal) map.get("PricePerKg")).floatValue() + "|";
                resp += ((BigDecimal) map.get("DiscountAmtPerKg")).floatValue() + "|";
                resp += map.get("OrderQuantity") + "|";
                resp += ((BigDecimal) map.get("DiscountAmount")).floatValue() + "|";
                resp += ((BigDecimal) map.get("TotalAmount")).floatValue() + "|";
                resp += map.get("CouponCode") + "|";
                resp += map.get("DistributedQuantity") + "|";
                resp += map.get("OrderStatus") + "|";
                resp += map.get("CreatedDatetime") + "#";
                
            }
            return resp;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to get Pending order details";
            return null;
        }

    }
    
    
    public String getOrderdetails(long transId) {
        String resp = "";

        try {
            String query = "select Trans_ID,BCO_ID,FarmerMobile,ProductType,HybridType,PricePerKg,DiscountAmtPerKg,OrderQuantity,DiscountAmount,TotalAmount,CouponCode,DistributedQuantity,OrderStatus,Remarks,CreatedDatetime from PioneerSeedsOrder  where Trans_ID="+transId;
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Records not found";
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                logger.info(map);
                resp += map.get("Trans_ID") + "|";
                resp += map.get("BCO_ID") + "|";
                resp += map.get("FarmerMobile") + "|";
                resp += map.get("ProductType") + "|";
                resp += map.get("HybridType") + "|";
                resp += ((BigDecimal) map.get("PricePerKg")).floatValue() + "|";
                resp += ((BigDecimal) map.get("DiscountAmtPerKg")).floatValue() + "|";
                resp += map.get("OrderQuantity") + "|";
                resp += ((BigDecimal) map.get("DiscountAmount")).floatValue() + "|";
                resp += ((BigDecimal) map.get("TotalAmount")).floatValue() + "|";
                resp += map.get("CouponCode") + "|";
                resp += map.get("DistributedQuantity") + "|";
                resp += map.get("OrderStatus") + "|";
                resp += map.get("CreatedDatetime") + "#";
            }
            return resp;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to get order details";
            return null;
        }

    }

     public String getLast5Orderdetails(int bcoId) {
        String resp = "";

        try {
            String query = "select top 5 Trans_ID,BCO_ID,FarmerMobile,ProductType,HybridType,PricePerKg,DiscountAmtPerKg,OrderQuantity,DiscountAmount,TotalAmount,CouponCode,DistributedQuantity,OrderStatus,Remarks,CreatedDatetime from PioneerSeedsOrder  where BCO_ID="+bcoId +" order by CreatedDatetime desc";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Records not found";
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                logger.info(map);
                resp += map.get("Trans_ID") + "|";
                resp += map.get("BCO_ID") + "|";
                resp += map.get("FarmerMobile") + "|";
                resp += map.get("ProductType") + "|";
                resp += map.get("HybridType") + "|";
                resp += ((BigDecimal) map.get("PricePerKg")).floatValue() + "|";
                resp += ((BigDecimal) map.get("DiscountAmtPerKg")).floatValue() + "|";
                resp += map.get("OrderQuantity") + "|";
                resp += ((BigDecimal) map.get("DiscountAmount")).floatValue() + "|";
                resp += ((BigDecimal) map.get("TotalAmount")).floatValue() + "|";
                resp += map.get("CouponCode") + "|";
                resp += map.get("DistributedQuantity") + "|";
                resp += map.get("OrderStatus") + "|";
                resp += map.get("CreatedDatetime") + "#";
            }
            return resp;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to get order details";
            return null;
        }

    }
     
    public boolean saveDistribution(long transId, Float orderQuantity, Float distributedQuantity) {
        try {
            String query = "insert into pioneerdistributionaudit(Trans_ID,OrderQuantity,DistributedQuantity,DistributedDatetime) values (" + transId + "," + orderQuantity + "," + distributedQuantity + ",'" + DateTimeUtil.getDateTime() + "')";
            logger.info(query);
            int result = executeUpdate(query);
            if (result == 0) {
                reason = "Order status not updated";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to save distribution audit";
            return false;

        }
    }
}
