/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna
 */
public class PioneerFarmerProfileForm extends PioneerForm {

    private String hno;
    private String street;
    private String village;
    private String mandal;
    private String district;
    private String state;
    private String pincode;
    private String landmark;
    private Float totalAcres;
    private Float cornAcres;
    private Float riceAcres;
    private Float otherCropAcres;
    private String alternatMobile;
//    private String retailerName;
//    private String distributorName;
    private String otp;
    private String skey;
    private long bcoId;

    public long getBcoId() {
        return bcoId;
    }

    public void setBcoId(long bcoId) {
        this.bcoId = bcoId;
    }
   
   

    public String getHno() {
        return hno;
    }

    public void setHno(String hno) {
        this.hno = hno;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public String getMandal() {
        return mandal;
    }

    public void setMandal(String mandal) {
        this.mandal = mandal;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getLandmark() {
        return landmark;
    }

    public void setLandmark(String landmark) {
        this.landmark = landmark;
    }

    public Float getTotalAcres() {
        return totalAcres;
    }

    public void setTotalAcres(Float totalAcres) {
        this.totalAcres = totalAcres;
    }

    public Float getCornAcres() {
        return cornAcres;
    }

    public void setCornAcres(Float cornAcres) {
        this.cornAcres = cornAcres;
    }

    public Float getRiceAcres() {
        return riceAcres;
    }

    public void setRiceAcres(Float riceAcres) {
        this.riceAcres = riceAcres;
    }

    public Float getOtherCropAcres() {
        return otherCropAcres;
    }

    public void setOtherCropAcres(Float otherCropAcres) {
        this.otherCropAcres = otherCropAcres;
    }

    public String getAlternatMobile() {
        return alternatMobile;
    }

    public void setAlternatMobile(String alternatMobile) {
        this.alternatMobile = alternatMobile;
    }

//    public String getRetailerName() {
//        return retailerName;
//    }
//
//    public void setRetailerName(String retailerName) {
//        this.retailerName = retailerName;
//    }
//
//    public String getDistributorName() {
//        return distributorName;
//    }
//
//    public void setDistributorName(String distributorName) {
//        this.distributorName = distributorName;
//    }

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

    @Override
    public boolean initProperites(HashMap<String, String> map) {
        super.initProperites(map);

      

        if (map.get("ALTERNATE_MOBILE") != null) {
            alternatMobile = Base64Coder.decodeString(map.get("ALTERNATE_MOBILE"));
        }
        if (map.get("CORN") != null) {
            cornAcres = Float.valueOf(Base64Coder.decodeString(map.get("CORN")));
        }
//        if (map.get("DISTRIBUTOR_NAME") != null) {
//            distributorName = Base64Coder.decodeString(map.get("DISTRIBUTOR_NAME"));
//        }
        if (map.get("DISTRICT") != null) {
            district = Base64Coder.decodeString(map.get("DISTRICT"));
        }
        if (map.get("HOUSENO") != null) {
            hno = Base64Coder.decodeString(map.get("HOUSENO"));
        }
        if (map.get("LANDMARK") != null) {
            landmark = Base64Coder.decodeString(map.get("LANDMARK"));
        }
        if (map.get("MANDAL") != null) {
            mandal = Base64Coder.decodeString(map.get("MANDAL"));
        }
        if (map.get("OTHER_CROP") != null) {
            otherCropAcres = Float.valueOf(Base64Coder.decodeString(map.get("OTHER_CROP")));
        }
        if (map.get("PINCODE") != null) {
            pincode = Base64Coder.decodeString(map.get("PINCODE"));
        }
//        if (map.get("RETAILER_NAME") != null) {
//            retailerName = Base64Coder.decodeString(map.get("RETAILER_NAME"));
//        }
        if (map.get("RICE") != null) {
            riceAcres = Float.valueOf(Base64Coder.decodeString(map.get("RICE")));
        }
        if (map.get("STATE") != null) {
            state = Base64Coder.decodeString(map.get("STATE"));
        }
        if (map.get("STREET") != null) {
            street = Base64Coder.decodeString(map.get("STREET"));
        }
//            if (map.get("TOTALACRES") != null) {
//                totalAcres = Base64Coder.decodeString(map.get("TOTALACRES"));
//            }
        if (map.get("VILLAGE") != null) {
            village = Base64Coder.decodeString(map.get("VILLAGE"));
        }
        if (map.get("OTP") != null) {
            otp = Base64Coder.decodeString(map.get("OTP"));
        }
        if (map.get("SKEY") != null) {
            skey = Base64Coder.decodeString(map.get("SKEY"));
        }

        return true;

    }
}
