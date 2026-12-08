/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Suresh
 */
@XmlRootElement(name = "TP_GATEWAY")
public class SBAccount {

    private String bcoMobile;
    private String bcoPin;
    private String channel;
    private String authType;
    private String serviceType;
    private String terminalID;

    private String CustomerIDString;
    private String userreferenceNumberString;
    private long userreferenceNumber;
    private String date;
    private String customerIc;
//    private long userReferencenumber;
    //Step 1:Personal Details
    //Primary Details
    private String customershortName;
    private String prefix;
    private String firstName;
    private String middleName;
    private String lastName;
    private String dateOfBirth;
    private String sex;
    private String profession;
    private String religion;
    private String maritalStatus;
    //Contact Details
    private String custMobile;
    private String custPhone;
    private String emailID;
    //ekyc mobileno
    private String cust_ekyc_mobileNo;
    //Step 2:Address Details
    //Mailing Address
    private String custAddress1;
    private String custAddress2;
    private String custAddress3;
    private String custCity;
    private String custState;
    private String zipcode;
    private String branchCode;
    private String productCode;
    private String stateCode;
    private String districtCode;
    private String subdistrictCode;
    private String villageCode;
    // Permanent Address
    private String permanentaddrs_sameas_currentaddrs;
    private String currentAddress1;
    private String currentAddress2;
    private String currentAddress3;
    
    
    
    //Step 3:Document Selection
    //Identity Proof
    private String AadhaarNumber;
    private String PANCard;
    private String voterID;
    private String passport;
    private String drivingLicense;
//    private String IDCard;
//    private String otherDocID;
    //Address Proof
    private String SameIDFrAddrProof;
    private String TelephoneBill;
    private String BankStatement;
    private String ElectricityBill;
    private String RationCard;
    private String EmployeeLetter;
    private String LetterFromPub;
    private String OthersDocAddr;

    private String status;
    private String reason;

    private String dedupCheck;
    private String dedupStatus;
    //reponse from server
    private String accountopenstatus;
    private String externalreferencenumber;
    private long CustomerID;
    private String accountnumber;
    
    private String currentCity;
    
    private String selfDeclaration;
    

    public long getCustomerID() {
        return CustomerID;
    }

    public void setCustomerID(long CustomerID) {
        this.CustomerID = CustomerID;
    }

    public long getUserreferenceNumber() {
        return userreferenceNumber;
    }

    public void setUserreferenceNumber(long userreferenceNumber) {
        this.userreferenceNumber = userreferenceNumber;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getCustomerIc() {
        return customerIc;
    }

    public void setCustomerIc(String customerIc) {
        this.customerIc = customerIc;
    }

    @XmlElement(name = "Prefix")
    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    @XmlElement(name = "FirstName")
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @XmlElement(name = "MiddleName")
    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    @XmlElement(name = "LastName")
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @XmlElement(name = "DateOfBirth")
    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    @XmlElement(name = "Sex")
    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    @XmlElement(name = "Profession")
    public String getProfession() {
        return profession;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    @XmlElement(name = "Religion")
    public String getReligion() {
        return religion;
    }

    public void setReligion(String religion) {
        this.religion = religion;
    }

    @XmlElement(name = "MaritalStatus")
    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    @XmlElement(name = "MobileNo")
    public String getCustMobile() {
        return custMobile;
    }

    public void setCustMobile(String custMobile) {
        this.custMobile = custMobile;
    }

    @XmlElement(name = "CustPhone")
    public String getCustPhone() {
        return custPhone;
    }

    public void setCustPhone(String custPhone) {
        this.custPhone = custPhone;
    }

    @XmlElement(name = "Cust_ekyc_Mobileno")
    public String getCust_ekyc_mobileNo() {
        return cust_ekyc_mobileNo;
    }

    public void setCust_ekyc_mobileNo(String cust_ekyc_mobileNo) {
        this.cust_ekyc_mobileNo = cust_ekyc_mobileNo;
    }

    @XmlElement(name = "EmailID")
    public String getEmailID() {
        return emailID;
    }

    public void setEmailID(String emailID) {
        this.emailID = emailID;
    }

    @XmlElement(name = "CustAddress1")
    public String getCustAddress1() {
        return custAddress1;
    }

    public void setCustAddress1(String custAddress1) {
        this.custAddress1 = custAddress1;
    }

    @XmlElement(name = "CustAddress2")
    public String getCustAddress2() {
        return custAddress2;
    }

    public void setCustAddress2(String custAddress2) {
        this.custAddress2 = custAddress2;
    }

    @XmlElement(name = "CustAddress3")
    public String getCustAddress3() {
        return custAddress3;
    }

    public void setCustAddress3(String custAddress3) {
        this.custAddress3 = custAddress3;
    }

    @XmlElement(name = "CustCity")
    public String getCustCity() {
        return custCity;
    }

    public void setCustCity(String custCity) {
        this.custCity = custCity;
    }

    @XmlElement(name = "CustState")
    public String getCustState() {
        return custState;
    }

    public void setCustState(String custState) {
        this.custState = custState;
    }

    @XmlElement(name = "Zipcode")
    public String getZipcode() {
        return zipcode;
    }

    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    @XmlElement(name = "CustomershortName")
    public String getCustomershortName() {
        return customershortName;
    }

    public void setCustomershortName(String customershortName) {
        this.customershortName = customershortName;
    }

    @XmlElement(name = "StateCode")
    public String getStateCode() {
        return stateCode;
    }

    public void setStateCode(String stateCode) {
        this.stateCode = stateCode;
    }

    @XmlElement(name = "DistrictCode")
    public String getDistrictCode() {
        return districtCode;
    }

    public void setDistrictCode(String districtCode) {
        this.districtCode = districtCode;
    }

    @XmlElement(name = "SubdistrictCode")
    public String getSubdistrictCode() {
        return subdistrictCode;
    }

    public void setSubdistrictCode(String subdistrictCode) {
        this.subdistrictCode = subdistrictCode;
    }

    @XmlElement(name = "VillageCode")
    public String getVillageCode() {
        return villageCode;
    }

    public void setVillageCode(String villageCode) {
        this.villageCode = villageCode;
    }

    @XmlElement(name = "BranchCode")
    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    @XmlElement(name = "ProductCode")
    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    @XmlElement(name = "AadhaarNumber")
    public String getAadhaarNumber() {
        return AadhaarNumber;
    }

    public void setAadhaarNumber(String AadhaarNumber) {
        this.AadhaarNumber = AadhaarNumber;
    }

    @XmlElement(name = "PanCard")
    public String getPANCard() {
        return PANCard;
    }

    public void setPANCard(String PANCard) {
        this.PANCard = PANCard;
    }

    @XmlElement(name = "VoterID")
    public String getVoterID() {
        return voterID;
    }

    public void setVoterID(String voterID) {
        this.voterID = voterID;
    }

    @XmlElement(name = "Passport")
    public String getPassport() {
        return passport;
    }

    public void setPassport(String passport) {
        this.passport = passport;
    }

    @XmlElement(name = "DrivingLicense")
    public String getDrivingLicense() {
        return drivingLicense;
    }

    public void setDrivingLicense(String drivingLicense) {
        this.drivingLicense = drivingLicense;
    }

    @XmlElement(name = "SameIDFrAddrProof")
    public String getSameIDFrAddrProof() {
        return SameIDFrAddrProof;
    }

    public void setSameIDFrAddrProof(String SameIDFrAddrProof) {
        this.SameIDFrAddrProof = SameIDFrAddrProof;
    }

    @XmlElement(name = "TelephoneBill")
    public String getTelephoneBill() {
        return TelephoneBill;
    }

    public void setTelephoneBill(String TelephoneBill) {
        this.TelephoneBill = TelephoneBill;
    }

    @XmlElement(name = "BankStatement")
    public String getBankStatement() {
        return BankStatement;
    }

    public void setBankStatement(String BankStatement) {
        this.BankStatement = BankStatement;
    }

    @XmlElement(name = "ElectricityBill")
    public String getElectricityBill() {
        return ElectricityBill;
    }

    public void setElectricityBill(String ElectricityBill) {
        this.ElectricityBill = ElectricityBill;
    }

    @XmlElement(name = "RationCard")
    public String getRationCard() {
        return RationCard;
    }

    public void setRationCard(String RationCard) {
        this.RationCard = RationCard;
    }

    @XmlElement(name = "EmployeeLetter")
    public String getEmployeeLetter() {
        return EmployeeLetter;
    }

    public void setEmployeeLetter(String EmployeeLetter) {
        this.EmployeeLetter = EmployeeLetter;
    }

    @XmlElement(name = "LetterFromPub")
    public String getLetterFromPub() {
        return LetterFromPub;
    }

    public void setLetterFromPub(String LetterFromPub) {
        this.LetterFromPub = LetterFromPub;
    }

    @XmlElement(name = "OthersDocAddr")
    public String getOthersDocAddr() {
        return OthersDocAddr;
    }

    public void setOthersDocAddr(String OthersDocAddr) {
        this.OthersDocAddr = OthersDocAddr;
    }

    @XmlElement(name = "STATUS")
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @XmlElement(name = "REASON")
    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getAccountopenstatus() {
        return accountopenstatus;
    }

    public void setAccountopenstatus(String accountopenstatus) {
        this.accountopenstatus = accountopenstatus;
    }

    public String getDedupCheck() {
        return dedupCheck;
    }

    public void setDedupCheck(String dedupCheck) {
        this.dedupCheck = dedupCheck;
    }

    public String getDedupStatus() {
        return dedupStatus;
    }

    public void setDedupStatus(String dedupStatus) {
        this.dedupStatus = dedupStatus;
    }

    
    
    @XmlElement(name = "BcoMobile")
    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    @XmlElement(name = "BcoPin")
    public String getBcoPin() {
        return bcoPin;
    }

    public void setBcoPin(String bcoPin) {
        this.bcoPin = bcoPin;
    }

    @XmlElement(name = "Channel")
    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    @XmlElement(name = "AuthType")
    public String getAuthType() {
        return authType;
    }

    public void setAuthType(String authType) {
        this.authType = authType;
    }

    @XmlElement(name = "ServiceType")
    public String getServiceType() {
        return serviceType;
    }
    @XmlElement(name = "CurrentAddress1")
    public String getCurrentAddress1() {
        return currentAddress1;
    }
    
    public void setCurrentAddress1(String currentAddress1) {
        this.currentAddress1 = currentAddress1;
    }
    @XmlElement(name = "CurrentAddress2")
    public String getCurrentAddress2() {
        return currentAddress2;
    }

    public void setCurrentAddress2(String currentAddress2) {
        this.currentAddress2 = currentAddress2;
    }
    @XmlElement(name = "CurrentAddress3")
    public String getCurrentAddress3() {
        return currentAddress3;
    }

    public void setCurrentAddress3(String currentAddress3) {
        this.currentAddress3 = currentAddress3;
    }
    
    @XmlElement(name = "CurrentCity")
    public String getCurrentCity() {
        return currentCity;
    }

    public void setCurrentCity(String currentCity) {
        this.currentCity = currentCity;
    }
    
    @XmlElement(name = "Permanentaddrs_sameas_currentaddrs")
    public String getPermanentaddrs_sameas_currentaddrs() {
        return permanentaddrs_sameas_currentaddrs;
    }

    public void setPermanentaddrs_sameas_currentaddrs(String permanentaddrs_sameas_currentaddrs) {
        this.permanentaddrs_sameas_currentaddrs = permanentaddrs_sameas_currentaddrs;
    }
    
    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getTerminalID() {
        return terminalID;
    }

    public void setTerminalID(String terminalID) {
        this.terminalID = terminalID;
    }

    public String getCustomerIDString() {
        return CustomerIDString;
    }

    public void setCustomerIDString(String CustomerIDString) {
        this.CustomerIDString = CustomerIDString;
    }

    @XmlElement(name = "UserreferenceNumber")
    public String getUserreferenceNumberString() {
        return userreferenceNumberString;
    }

    public void setUserreferenceNumberString(String userreferenceNumberString) {
        this.userreferenceNumberString = userreferenceNumberString;
    }

    public String getExternalreferencenumber() {
        return externalreferencenumber;
    }

    public void setExternalreferencenumber(String externalreferencenumber) {
        this.externalreferencenumber = externalreferencenumber;
    }

    public String getAccountnumber() {
        return accountnumber;
    }

    public void setAccountnumber(String accountnumber) {
        this.accountnumber = accountnumber;
    }
    
    @XmlElement(name = "SelfDeclaration")
    public String getSelfDeclaration() {
        return selfDeclaration;
    }

    public void setSelfDeclaration(String selfDeclaration) {
        this.selfDeclaration = selfDeclaration;
    }

    
    //Encode model object into Base64 format of individual fields
    public void encodeModel() {
        //Step 1:Personal Details
        //Primary Details
        if (prefix != null) {
            this.prefix = Base64Coder.encodeString(this.prefix);
        }
        if (firstName != null) {
            this.firstName = Base64Coder.encodeString(this.firstName);
        }
        if (middleName != null) {
            this.middleName = Base64Coder.encodeString(this.middleName);
        }
        if (lastName != null) {
            this.lastName = Base64Coder.encodeString(this.lastName);
        }
        if (dateOfBirth != null) {
            this.dateOfBirth = Base64Coder.encodeString(this.dateOfBirth);
        }
        if (sex != null) {
            this.sex = Base64Coder.encodeString(this.sex);
        }
        if (profession != null) {
            this.profession = Base64Coder.encodeString(this.profession);
        }
        if (religion != null) {
            this.religion = Base64Coder.encodeString(this.religion);
        }
        if (maritalStatus != null) {
            this.maritalStatus = Base64Coder.encodeString(this.maritalStatus);
        }
        //Contact Details
        if (custMobile != null) {
            this.custMobile = Base64Coder.encodeString(this.custMobile);
        }
        if (custPhone != null) {
            this.custPhone = Base64Coder.encodeString(this.custPhone);
        }
        if (emailID != null) {
            this.emailID = Base64Coder.encodeString(this.emailID);
        }
        //Step 2:Address Details
        //Mailing Address
        if (custAddress1 != null) {
            this.custAddress1 = Base64Coder.encodeString(this.custAddress1);
        }
        if (custAddress2 != null) {
            this.custAddress2 = Base64Coder.encodeString(this.custAddress2);
        }
        if (custAddress3 != null) {
            this.custAddress3 = Base64Coder.encodeString(this.custAddress3);
        }
        if (custCity != null) {
            this.custCity = Base64Coder.encodeString(this.custCity);
        }
        if (custState != null) {
            this.custState = Base64Coder.encodeString(this.custState);
        }
        if (zipcode != null) {
            this.zipcode = Base64Coder.encodeString(this.zipcode);
        }
        if (branchCode != null) {
            this.branchCode = Base64Coder.encodeString(this.branchCode);
        }
        if (productCode != null) {
            this.productCode = Base64Coder.encodeString(this.productCode);
        }
        //Step 3:Document Selection
        //Identity Proof
        if (AadhaarNumber != null) {
            this.AadhaarNumber = Base64Coder.encodeString(this.AadhaarNumber);
        }
        if (PANCard != null) {
            this.PANCard = Base64Coder.encodeString(this.PANCard);
        }
        if (voterID != null) {
            this.voterID = Base64Coder.encodeString(this.voterID);
        }
        if (passport != null) {
            this.passport = Base64Coder.encodeString(this.passport);
        }
        if (drivingLicense != null) {
            this.drivingLicense = Base64Coder.encodeString(this.drivingLicense);
        }

        //Address Proof
        if (SameIDFrAddrProof != null) {
            this.SameIDFrAddrProof = Base64Coder.encodeString(this.SameIDFrAddrProof);
        }
        if (TelephoneBill != null) {
            this.TelephoneBill = Base64Coder.encodeString(this.TelephoneBill);
        }
        if (BankStatement != null) {
            this.BankStatement = Base64Coder.encodeString(this.BankStatement);
        }
        if (ElectricityBill != null) {
            this.ElectricityBill = Base64Coder.encodeString(this.ElectricityBill);
        }
        if (RationCard != null) {
            this.RationCard = Base64Coder.encodeString(this.RationCard);
        }
        if (EmployeeLetter != null) {
            this.EmployeeLetter = Base64Coder.encodeString(this.EmployeeLetter);
        }
        if (LetterFromPub != null) {
            this.LetterFromPub = Base64Coder.encodeString(this.LetterFromPub);
        }
        if (OthersDocAddr != null) {
            this.OthersDocAddr = Base64Coder.encodeString(this.OthersDocAddr);
        }

        if (status != null) {
            this.status = Base64Coder.encodeString(this.status);
        }
        if (reason != null) {
            this.reason = Base64Coder.encodeString(this.reason);
        }

    }

    //Decode model object from Base64 format of individual fields
    public void decodeModel() {

        if (bcoMobile != null && !bcoMobile.equals("")) {
            this.bcoMobile = Base64Coder.decodeString(this.bcoMobile);
        }
        if (bcoPin != null && !bcoPin.equals("")) {
            this.bcoPin = Base64Coder.decodeString(this.bcoPin);
        }
        if (channel != null && !channel.equals("")) {
            this.channel = Base64Coder.decodeString(this.channel);
        }
        if (authType != null && !authType.equals("")) {
            this.authType = Base64Coder.decodeString(this.authType);
        }
        if (serviceType != null && !serviceType.equals("")) {
            this.serviceType = Base64Coder.decodeString(this.serviceType);
        }

        //Step 1:Personal Details
        //Primary Details
        if (userreferenceNumberString != null && !userreferenceNumberString.equals("")) {
            this.userreferenceNumber = Long.valueOf(Base64Coder.decodeString(this.userreferenceNumberString));
        }
        if (customershortName != null && !customershortName.equals("")) {
            this.customershortName = Base64Coder.decodeString(this.customershortName);
        }
        if (prefix != null && !prefix.equals("")) {
            this.prefix = Base64Coder.decodeString(this.prefix);
        }
        if (firstName != null && !firstName.equals("")) {
            this.firstName = Base64Coder.decodeString(this.firstName);
        }
        if (middleName != null && !middleName.equals("")) {
            this.middleName = Base64Coder.decodeString(this.middleName);
        }
        if (lastName != null && !lastName.equals("")) {
            this.lastName = Base64Coder.decodeString(this.lastName);
        }
        if (dateOfBirth != null && !dateOfBirth.equals("")) {
            this.dateOfBirth = Base64Coder.decodeString(this.dateOfBirth);
        }
        if (sex != null && !sex.equals("")) {
            this.sex = Base64Coder.decodeString(this.sex);
        }
        if (profession != null && !profession.equals("")) {
            this.profession = Base64Coder.decodeString(this.profession);
        }
        if (religion != null && !religion.equals("")) {
            this.religion = Base64Coder.decodeString(this.religion);
        }
        if (maritalStatus != null && !maritalStatus.equals("")) {
            this.maritalStatus = Base64Coder.decodeString(this.maritalStatus);
        }
        //Contact Details
        if (custMobile != null && !custMobile.equals("")) {
            this.custMobile = Base64Coder.decodeString(this.custMobile);
        }
        if (custPhone != null && !custPhone.equals("")) {
            this.custPhone = Base64Coder.decodeString(this.custPhone);
        }
        if (cust_ekyc_mobileNo != null && !cust_ekyc_mobileNo.equals("")) {
            this.cust_ekyc_mobileNo = Base64Coder.decodeString(this.cust_ekyc_mobileNo);
        }
        if (emailID != null && !emailID.equals("")) {
            this.emailID = Base64Coder.decodeString(this.emailID);
        }
        //Step 2:Address Details
        //Mailing Address
        if (custAddress1 != null && !custAddress1.equals("")) {
            this.custAddress1 = Base64Coder.decodeString(this.custAddress1);
        }
        if (custAddress2 != null && !custAddress2.equals("")) {
            this.custAddress2 = Base64Coder.decodeString(this.custAddress2);
        }
        if (custAddress3 != null && !custAddress3.equals("")) {
            this.custAddress3 = Base64Coder.decodeString(this.custAddress3);
        }
        
        if (currentAddress1 != null && !currentAddress1.equals("")) {
            this.currentAddress1 = Base64Coder.decodeString(this.currentAddress1);
        }
        if (currentAddress2 != null && !currentAddress2.equals("")) {
            this.currentAddress2 = Base64Coder.decodeString(this.currentAddress2);
        }
        if (currentAddress3 != null && !currentAddress3.equals("")) {
            this.currentAddress3 = Base64Coder.decodeString(this.currentAddress3);
        }
        if (currentCity != null && !currentCity.equals("")) {
            this.currentCity = Base64Coder.decodeString(this.currentCity);
        }
        if (permanentaddrs_sameas_currentaddrs != null && !permanentaddrs_sameas_currentaddrs.equals("")) {
            this.permanentaddrs_sameas_currentaddrs = Base64Coder.decodeString(this.permanentaddrs_sameas_currentaddrs);
        }
        
        if (custCity != null && !custCity.equals("")) {
            this.custCity = Base64Coder.decodeString(this.custCity);
        }
        if (custState != null && !custState.equals("")) {
            this.custState = Base64Coder.decodeString(this.custState);
        }
        if (zipcode != null && !zipcode.equals("")) {
            this.zipcode = Base64Coder.decodeString(this.zipcode);
        }
        if (branchCode != null && !branchCode.equals("")) {
            this.branchCode = Base64Coder.decodeString(this.branchCode);
        }
        if (productCode != null && !productCode.equals("")) {
            this.productCode = Base64Coder.decodeString(this.productCode);
        }
        if (stateCode != null && !stateCode.equals("")) {
            this.stateCode = Base64Coder.decodeString(this.stateCode);
        }
        if (districtCode != null && !districtCode.equals("")) {
            this.districtCode = Base64Coder.decodeString(this.districtCode);
        }
        if (subdistrictCode != null && !subdistrictCode.equals("")) {
            this.subdistrictCode = Base64Coder.decodeString(this.subdistrictCode);
        }
        if (villageCode != null && !villageCode.equals("")) {
            this.villageCode = Base64Coder.decodeString(this.villageCode);
        }
        //Step 3:Document Selection
        //Identity Proof
        if (AadhaarNumber != null && !AadhaarNumber.equals("")) {
            this.AadhaarNumber = Base64Coder.decodeString(this.AadhaarNumber);
        }
        if (PANCard != null && !PANCard.equals("")) {
            this.PANCard = Base64Coder.decodeString(this.PANCard);
        }
        if (voterID != null && !voterID.equals("")) {
            this.voterID = Base64Coder.decodeString(this.voterID);
        }
        if (passport != null && !passport.equals("")) {
            this.passport = Base64Coder.decodeString(this.passport);
        }
        if (drivingLicense != null && !drivingLicense.equals("")) {
            this.drivingLicense = Base64Coder.decodeString(this.drivingLicense);
        }
        //Address Proof
        if (SameIDFrAddrProof != null && !SameIDFrAddrProof.equals("")) {
            this.SameIDFrAddrProof = Base64Coder.decodeString(this.SameIDFrAddrProof);
        }
        if (TelephoneBill != null && !TelephoneBill.equals("")) {
            this.TelephoneBill = Base64Coder.decodeString(this.TelephoneBill);
        }
        if (BankStatement != null && !BankStatement.equals("")) {
            this.BankStatement = Base64Coder.decodeString(this.BankStatement);
        }
        if (ElectricityBill != null && !ElectricityBill.equals("")) {
            this.ElectricityBill = Base64Coder.decodeString(this.ElectricityBill);
        }
        if (RationCard != null && !RationCard.equals("")) {
            this.RationCard = Base64Coder.decodeString(this.RationCard);
        }
        if (EmployeeLetter != null && !EmployeeLetter.equals("")) {
            this.EmployeeLetter = Base64Coder.decodeString(this.EmployeeLetter);
        }
        if (LetterFromPub != null && !LetterFromPub.equals("")) {
            this.LetterFromPub = Base64Coder.decodeString(this.LetterFromPub);
        }
        if (OthersDocAddr != null && !OthersDocAddr.equals("")) {
            this.OthersDocAddr = Base64Coder.decodeString(this.OthersDocAddr);
        }
        if (status != null && !status.equals("")) {
            this.status = Base64Coder.decodeString(this.status);
        }
        if (reason != null && !reason.equals("")) {
            this.reason = Base64Coder.decodeString(this.reason);
        }
        if(selfDeclaration !=null && !selfDeclaration.equals("")){
            this.selfDeclaration = Base64Coder.decodeString(this.selfDeclaration);
        }
    }

    @Override
    public String toString() {
        return "SBAccount{" + "bcoMobile=" + bcoMobile + ", bcoPin=" + bcoPin + ", channel=" + channel + ", authType=" + authType + ", serviceType=" + serviceType + ", terminalID=" + terminalID + ", CustomerIDString=" + CustomerIDString + ", userreferenceNumberString=" + userreferenceNumberString + ", userreferenceNumber=" + userreferenceNumber + ", date=" + date + ", customerIc=" + customerIc + ", customershortName=" + customershortName + ", prefix=" + prefix + ", firstName=" + firstName + ", middleName=" + middleName + ", lastName=" + lastName + ", dateOfBirth=" + dateOfBirth + ", sex=" + sex + ", profession=" + profession + ", religion=" + religion + ", maritalStatus=" + maritalStatus + ", custMobile=" + custMobile + ", custPhone=" + custPhone + ", emailID=" + emailID + ", cust_ekyc_mobileNo=" + cust_ekyc_mobileNo + ", custAddress1=" + custAddress1 + ", custAddress2=" + custAddress2 + ", custAddress3=" + custAddress3 + ", custCity=" + custCity + ", custState=" + custState + ", zipcode=" + zipcode + ", branchCode=" + branchCode + ", productCode=" + productCode + ", stateCode=" + stateCode + ", districtCode=" + districtCode + ", subdistrictCode=" + subdistrictCode + ", villageCode=" + villageCode + ", permanentaddrs_sameas_currentaddrs=" + permanentaddrs_sameas_currentaddrs + ", currentAddress1=" + currentAddress1 + ", currentAddress2=" + currentAddress2 + ", currentAddress3=" + currentAddress3 + ", AadhaarNumber=" + AadhaarNumber + ", PANCard=" + PANCard + ", voterID=" + voterID + ", passport=" + passport + ", drivingLicense=" + drivingLicense + ", SameIDFrAddrProof=" + SameIDFrAddrProof + ", TelephoneBill=" + TelephoneBill + ", BankStatement=" + BankStatement + ", ElectricityBill=" + ElectricityBill + ", RationCard=" + RationCard + ", EmployeeLetter=" + EmployeeLetter + ", LetterFromPub=" + LetterFromPub + ", OthersDocAddr=" + OthersDocAddr + ", status=" + status + ", reason=" + reason + ", dedupCheck=" + dedupCheck + ", dedupStatus=" + dedupStatus + ", accountopenstatus=" + accountopenstatus + ", externalreferencenumber=" + externalreferencenumber + ", CustomerID=" + CustomerID + ", accountnumber=" + accountnumber + ", currentCity=" + currentCity + ", selfDeclaration=" + selfDeclaration + '}';
    }

    

   
    
}
