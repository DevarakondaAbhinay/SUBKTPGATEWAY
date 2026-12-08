/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.subk.util.UBILoanOriginationConstants;
import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna
 */
public class CustomerBasicProfileForm {

    protected String customer_ID;
    protected String cus_Name;
    protected String cus_Address;
    protected String cus_MobileNo;
    protected String subkId;
    protected String nREGS_Reg;
    protected String auth_PIN;
    protected String bank_Associated;
    protected String created_DateTime;
    protected String updated_DateTime;
    protected String status;
    protected String state;
    protected String district;
    protected String mandal;
    protected String village;
    protected String city;
    protected String pincode;
    protected String gender;
//    protected String date_Of_Birth;
//    protected String dob;
    protected String dOB;
    protected String marital_Status;
    protected String education;
    protected String customer_Occupation;
    protected String annual_Income;
    protected String source_Of_Funds;
    protected String customer_Category;
    protected String residential_Status;
    protected String risk_Category;
    protected String account_No;
    protected String purpose_Of_Opening_Account;
    protected String accountOperationType;
    protected String subk_status;
    protected String auth_Type;
    protected String is_FP_Captured;
//    protected String mobileNo;
    protected String custcountry;
    protected String customer_Community;
    protected String age;
    protected String bankCustomerId;
    protected String accountOpenDate;
    protected String fingerPrint;
//    protected String applicantYearlyIncome;
//    protected String bcoMobile;
//    protected String bcoPin;
    protected int bcoID;
    protected String loginId;
    protected String password;
    protected String loginDesignation;

    public String getAnnual_Income() {
        return annual_Income;
    }

    public void setAnnual_Income(String annual_Income) {
        this.annual_Income = annual_Income;
    }

    public String getCus_MobileNo() {
        return cus_MobileNo;
    }

    public void setCus_MobileNo(String cus_MobileNo) {
        this.cus_MobileNo = cus_MobileNo;
    }

    public String getLoginDesignation() {
        return loginDesignation;
    }

    public void setLoginDesignation(String loginDesignation) {
        this.loginDesignation = loginDesignation;
    }

    public String getLoginId() {
        return loginId;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

//    public String getBcoMobile() {
//        return bcoMobile;
//    }
//
//    public void setBcoMobile(String bcoMobile) {
//        this.bcoMobile = bcoMobile;
//    }
//
//    public String getBcoPin() {
//        return bcoPin;
//    }
//
//    public void setBcoPin(String bcoPin) {
//        this.bcoPin = bcoPin;
//    }
    public int getBcoID() {
        return bcoID;
    }

    public void setBcoID(int bcoID) {
        this.bcoID = bcoID;
    }

    public String getFingerPrint() {
        return fingerPrint;
    }

    public void setFingerPrint(String fingerPrint) {
        this.fingerPrint = fingerPrint;
    }

    public String getCustomer_ID() {
        return customer_ID;
    }

    public void setCustomer_ID(String customer_ID) {
        this.customer_ID = customer_ID;
    }

    public String getCus_Name() {
        return cus_Name;
    }

    public void setCus_Name(String cus_Name) {
        this.cus_Name = cus_Name;
    }

    public String getCus_Address() {
        return cus_Address;
    }

    public void setCus_Address(String cus_Address) {
        this.cus_Address = cus_Address;
    }

    public String getSubkId() {
        return subkId;
    }

    public void setSubkId(String subkId) {
        this.subkId = subkId;
    }

    public String getnREGS_Reg() {
        return nREGS_Reg;
    }

    public void setnREGS_Reg(String nREGS_Reg) {
        this.nREGS_Reg = nREGS_Reg;
    }

    public String getAuth_PIN() {
        return auth_PIN;
    }

    public void setAuth_PIN(String auth_PIN) {
        this.auth_PIN = auth_PIN;
    }

    public String getBank_Associated() {
        return bank_Associated;
    }

    public void setBank_Associated(String bank_Associated) {
        this.bank_Associated = bank_Associated;
    }

    public String getCreated_DateTime() {
        return created_DateTime;
    }

    public void setCreated_DateTime(String created_DateTime) {
        this.created_DateTime = created_DateTime;
    }

    public String getUpdated_DateTime() {
        return updated_DateTime;
    }

    public void setUpdated_DateTime(String updated_DateTime) {
        this.updated_DateTime = updated_DateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getMandal() {
        return mandal;
    }

    public void setMandal(String mandal) {
        this.mandal = mandal;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMarital_Status() {
        return marital_Status;
    }

    public void setMarital_Status(String marital_Status) {
        this.marital_Status = marital_Status;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getCustomer_Occupation() {
        return customer_Occupation;
    }

    public void setCustomer_Occupation(String customer_Occupation) {
        this.customer_Occupation = customer_Occupation;
    }

    public String getSource_Of_Funds() {
        return source_Of_Funds;
    }

    public void setSource_Of_Funds(String source_Of_Funds) {
        this.source_Of_Funds = source_Of_Funds;
    }

    public String getCustomer_Category() {
        return customer_Category;
    }

    public void setCustomer_Category(String customer_Category) {
        this.customer_Category = customer_Category;
    }

    public String getResidential_Status() {
        return residential_Status;
    }

    public void setResidential_Status(String residential_Status) {
        this.residential_Status = residential_Status;
    }

    public String getRisk_Category() {
        return risk_Category;
    }

    public void setRisk_Category(String risk_Category) {
        this.risk_Category = risk_Category;
    }

    public String getAccount_No() {
        return account_No;
    }

    public void setAccount_No(String account_No) {
        this.account_No = account_No;
    }

    public String getPurpose_Of_Opening_Account() {
        return purpose_Of_Opening_Account;
    }

    public void setPurpose_Of_Opening_Account(String purpose_Of_Opening_Account) {
        this.purpose_Of_Opening_Account = purpose_Of_Opening_Account;
    }

    public String getAccountOperationType() {
        return accountOperationType;
    }

    public void setAccountOperationType(String accountOperationType) {
        this.accountOperationType = accountOperationType;
    }

    public String getSubk_status() {
        return subk_status;
    }

    public void setSubk_status(String subk_status) {
        this.subk_status = subk_status;
    }

    public String getAuth_Type() {
        return auth_Type;
    }

    public void setAuth_Type(String auth_Type) {
        this.auth_Type = auth_Type;
    }

    public String getIs_FP_Captured() {
        return is_FP_Captured;
    }

    public void setIs_FP_Captured(String is_FP_Captured) {
        this.is_FP_Captured = is_FP_Captured;
    }

    public String getCustcountry() {
        return custcountry;
    }

    public void setCustcountry(String custcountry) {
        this.custcountry = custcountry;
    }

    public String getCustomer_Community() {
        return customer_Community;
    }

    public void setCustomer_Community(String customer_Community) {
        this.customer_Community = customer_Community;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getBankCustomerId() {
        return bankCustomerId;
    }

    public void setBankCustomerId(String bankCustomerId) {
        this.bankCustomerId = bankCustomerId;
    }

    public String getAccountOpenDate() {
        return accountOpenDate;
    }

    public void setAccountOpenDate(String accountOpenDate) {
        this.accountOpenDate = accountOpenDate;
    }

    public String getdOB() {
        return dOB;
    }

    public void setdOB(String dOB) {
        this.dOB = dOB;
    }

    public boolean init(HashMap<String, String> map) {

        String temp = null;

        if ((temp = map.get(UBILoanOriginationConstants.CUSTOMER_ID)) != null && !temp.equalsIgnoreCase("null")) {
            customer_ID = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CUS_NAME)) != null && !temp.equalsIgnoreCase("null")) {
            cus_Name = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CUS_ADDRESS)) != null && !temp.equalsIgnoreCase("null")) {
            cus_Address = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.SUBKID)) != null && !temp.equalsIgnoreCase("null")) {
            subkId = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.BANK_ASSOCIATED)) != null && !temp.equalsIgnoreCase("null")) {
            bank_Associated = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CREATED_DATETIME)) != null && !temp.equalsIgnoreCase("null")) {
            created_DateTime = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.UPDATED_DATETIME)) != null && !temp.equalsIgnoreCase("null")) {
            updated_DateTime = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.BCOID)) != null && !temp.equalsIgnoreCase("null")) {
            setBcoID(Integer.valueOf(Base64Coder.decodeString(temp)));
        }
        if ((temp = map.get(UBILoanOriginationConstants.STATUS)) != null && !temp.equalsIgnoreCase("null")) {
            status = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.STATE)) != null && !temp.equalsIgnoreCase("null")) {
            state = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.DISTRICT)) != null && !temp.equalsIgnoreCase("null")) {
            district = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.MANDAL)) != null && !temp.equalsIgnoreCase("null")) {
            mandal = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.VILLAGE)) != null && !temp.equalsIgnoreCase("null")) {
            village = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CITY)) != null && !temp.equalsIgnoreCase("null")) {
            city = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.PINCODE)) != null && !temp.equalsIgnoreCase("null")) {
            pincode = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.GENDER)) != null && !temp.equalsIgnoreCase("null")) {
            gender = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.DOB)) != null && !temp.equalsIgnoreCase("null")) {
            dOB = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.MARITAL_STATUS)) != null && !temp.equalsIgnoreCase("null")) {
            marital_Status = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.EDUCATION)) != null && !temp.equalsIgnoreCase("null")) {
            education = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CUSTOMER_OCCUPATION)) != null && !temp.equalsIgnoreCase("null")) {
            customer_Occupation = Base64Coder.decodeString(temp);
        }


        if ((temp = map.get(UBILoanOriginationConstants.CUSTOMER_CATEGORY)) != null && !temp.equalsIgnoreCase("null")) {
            customer_Category = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.RESIDENTIAL_STATUS)) != null && !temp.equalsIgnoreCase("null")) {
            residential_Status = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.ACCOUNT_NO)) != null && !temp.equalsIgnoreCase("null")) {
            account_No = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.PURPOSE_OF_OPENING_ACCOUNT)) != null && !temp.equalsIgnoreCase("null")) {
            purpose_Of_Opening_Account = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.ACCOUNTOPERATIONTYPE)) != null && !temp.equalsIgnoreCase("null")) {
            accountOperationType = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.SUBK_STATUS)) != null && !temp.equalsIgnoreCase("null")) {
            subk_status = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.AUTH_TYPE)) != null && !temp.equalsIgnoreCase("null")) {
            auth_Type = Base64Coder.decodeString(temp);
        }

        if ((temp = map.get(UBILoanOriginationConstants.CUST_PIN)) != null && !temp.equalsIgnoreCase("null")) {
            auth_PIN = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.IS_FP_CAPTURED)) != null && !temp.equalsIgnoreCase("null")) {
            is_FP_Captured = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CUS_MOBILENO)) != null && !temp.equalsIgnoreCase("null")) {
            cus_MobileNo = Base64Coder.decodeString(temp);
        }

        if ((temp = map.get(UBILoanOriginationConstants.CUSTOMER_COMMUNITY)) != null && !temp.equalsIgnoreCase("null")) {
            customer_Community = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.AGE)) != null && !temp.equalsIgnoreCase("null")) {
            age = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.BANKCUSTOMERID)) != null && !temp.equalsIgnoreCase("null")) {
            bankCustomerId = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.ACCOUNTOPENDATE)) != null && !temp.equalsIgnoreCase("null")) {
            accountOpenDate = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.FINGERPRINT)) != null && !temp.equalsIgnoreCase("null")) {
            fingerPrint = (temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.LOGINID)) != null && !temp.equalsIgnoreCase("null")) {
            loginId = (Base64Coder.decodeString(temp));
        }
        if ((temp = map.get(UBILoanOriginationConstants.PASSWORD)) != null && !temp.equalsIgnoreCase("null")) {
            password = (Base64Coder.decodeString(temp));
        }

        if ((temp = map.get(UBILoanOriginationConstants.LOGINDESIGNATION)) != null && !temp.equalsIgnoreCase("null")) {
            loginDesignation = (Base64Coder.decodeString(temp));
        }

        
        if ((temp = map.get(UBILoanOriginationConstants.APPLICANTYEARLYINCOME)) != null && !temp.equalsIgnoreCase("null")) {
            annual_Income = Base64Coder.decodeString(temp);
        }
        
        return true;
    }
}
