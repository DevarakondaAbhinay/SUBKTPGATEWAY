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
public class KotakInsuranceDataForm {

    private String bcoMobile;
    private String bcoPin;
    private String bcoId;
    private String remarks;
    private String applicationNo;
    private String title;
    private String surname;
    private String firstName;
    private String middleName;
    private String dob;
    private String gender;
    private String maritalStatus;
    private String maidenName;
    private String contactNo;
    private String village;
    private String mandal;
    private String district;
    private String pincode;
    private String status;
    private String reason;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getBcoId() {
        return bcoId;
    }

    public void setBcoId(String bcoId) {
        this.bcoId = bcoId;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    public String getBcoPin() {
        return bcoPin;
    }

    public void setBcoPin(String bcoPin) {
        this.bcoPin = bcoPin;
    }

    public String getApplicationNo() {
        return applicationNo;
    }

    public void setApplicationNo(String applicationNo) {
        this.applicationNo = applicationNo;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public String getMaidenName() {
        return maidenName;
    }

    public void setMaidenName(String maidenName) {
        this.maidenName = maidenName;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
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

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public void initializeParameters(HashMap hm) {

        try {
            if (hm.get("BCO_MOBILE") != null) {
                bcoMobile = Base64Coder.decodeString(hm.get("BCO_MOBILE").toString());
            }
            if (hm.get("BCO_PIN") != null) {
                bcoPin = Base64Coder.decodeString(hm.get("BCO_PIN").toString());
            }

            if (hm.get("APPLICATION_ID") != null) {
                applicationNo = Base64Coder.decodeString(hm.get("APPLICATION_ID").toString());
            }

            if (hm.get("TITLE") != null) {
                title = Base64Coder.decodeString(hm.get("TITLE").toString());
            }

            if (hm.get("SURNAME") != null) {
                surname = Base64Coder.decodeString(hm.get("SURNAME").toString());
            }

            if (hm.get("FIRSTNAME") != null) {
                firstName = Base64Coder.decodeString(hm.get("FIRSTNAME").toString());
            }

            if (hm.get("MIDDLENAME") != null) {
                middleName = Base64Coder.decodeString(hm.get("MIDDLENAME").toString());
            }

            if (hm.get("DOB") != null) {
                dob = Base64Coder.decodeString(hm.get("DOB").toString());
            }

            if (hm.get("GENDER") != null) {
                gender = Base64Coder.decodeString(hm.get("GENDER").toString());
            }

            if (hm.get("MARITAL_STATUS") != null) {
                maritalStatus = Base64Coder.decodeString(hm.get("MARITAL_STATUS").toString());
            }

            if (hm.get("MAIDEN_NAME") != null) {
                maidenName = Base64Coder.decodeString(hm.get("MAIDEN_NAME").toString());
            }

            if (hm.get("CONTACT_NO") != null) {
                contactNo = Base64Coder.decodeString(hm.get("CONTACT_NO").toString());
            }

            if (hm.get("VILLAGE") != null) {
                village = Base64Coder.decodeString(hm.get("VILLAGE").toString());
            }

            if (hm.get("MANDAL") != null) {
                mandal = Base64Coder.decodeString(hm.get("MANDAL").toString());
            }

            if (hm.get("DISTRICT") != null) {
                district = Base64Coder.decodeString(hm.get("DISTRICT").toString());
            }

            if (hm.get("PINCODE") != null) {
                pincode = Base64Coder.decodeString(hm.get("PINCODE").toString());
            }


        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public String formTPResponse() {
        String resp = "";
        resp += "<SUBK_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";

        resp += "</SUBK_GATEWAY>";
        return resp;
    }
}
