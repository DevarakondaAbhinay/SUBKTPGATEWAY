package com.uniphore.forms;

import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;
import org.apache.struts.action.ActionForm;
/**
 * 
 * @author Thaneswaran KC
 *
 */
public class TransactionForm2 extends ActionForm{

	private String serviceType;

	private String bcoMobile;
	private String bcoPin;
	private String srcCUSMob;
	//private String Cus_MobileNo;
	private String srcCUSPIN;
	private String authType;
	private String dstCUSMob;
	private String transAMT="0";
	private String isDummy;
	private String channel;
	private String bcoDistrict;
	private String bcoID;
	private String bcoName;
	private String bcoState;
	private String bcoBank;
	private String bcoReason;
	private String bcoStatus;
	private String bcoLocation;
	private String desp;
	private int customerID;
	//private String Cus_MobileNo;
	private String Auth_Type;
	private String Subk_status;
	private String AccountOperationType;
	private String Account_No;
	private String cusMobileNo;
	private String userID;
	private String passWord;
	private String authKey;
	private String regFPFlag;
	private String subscrID;
        
        private String fingerPrint;
        
        private String managerMobile;
        private String managerPin;
        private String FloatChecking;

    public String getFloatChecking() {
        return FloatChecking;
    }

    public void setFloatChecking(String FloatChecking) {
        this.FloatChecking = FloatChecking;
    }
        
    public String getManagerMobile() {
        return managerMobile;
    }

    public void setManagerMobile(String managerMobile) {
        this.managerMobile = managerMobile;
    }

    public String getManagerPin() {
        return managerPin;
    }

    public void setManagerPin(String managerPin) {
        this.managerPin = managerPin;
    }
        
        
        
        
        
        public String getFingerPrint() {
        return fingerPrint;
    }

    public void setFingerPrint(String fingerPrint) {
        this.fingerPrint = fingerPrint;
    }
    
	public String getSubscrID() {
		return subscrID;
	}
	public void setSubscrID(String subscrID) {
		this.subscrID = subscrID;
	}
	public String getServicePro() {
		return servicePro;
	}
	public void setServicePro(String servicePro) {
		this.servicePro = servicePro;
	}


	private  String servicePro;
	public String getRegFPFlag() {
		return regFPFlag;
	}
	public void setRegFPFlag(String regFPFlag) {
		this.regFPFlag = regFPFlag;
	}
	public String getUserID() {
		return userID;
	}
	public void setUserID(String userID) {
		this.userID = userID;
	}
	public String getPassWord() {
		return passWord;
	}
	public void setPassWord(String passWord) {
		this.passWord = passWord;
	}
	public String getAuthKey() {
		return authKey;
	}
	public void setAuthKey(String authKey) {
		this.authKey = authKey;
	}
	
	
	/////

	//private int customerID;//serviceType;
	//private String cusMobileNo;
	private String status;
	private int isReg;
	//private String authType;
	private String cusName;
	private String bankAssociated;
	private String returncode;
	//private String bcoPin;
	//private String bcoMobile;
	//private String serviceType;
	private String cusPin;
	
	
	//// BCO transaction form
	private String staffMobile;
	private String staffPin;
	
	
	
	public String getStaffMobile() {
		return staffMobile;
	}
	public void setStaffMobile(String staffMobile) {
		this.staffMobile = staffMobile;
	}
	public String getStaffPin() {
		return staffPin;
	}
	public void setStaffPin(String staffPin) {
		this.staffPin = staffPin;
	}
	
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getIsReg() {
		return isReg;
	}
	public void setIsReg(int isReg) {
		this.isReg = isReg;
	}
	public String getCusName() {
		return cusName;
	}
	public void setCusName(String cusName) {
		this.cusName = cusName;
	}
	public String getBankAssociated() {
		return bankAssociated;
	}
	public void setBankAssociated(String bankAssociated) {
		this.bankAssociated = bankAssociated;
	}
	public String getReturncode() {
		return returncode;
	}
	public void setReturncode(String returncode) {
		this.returncode = returncode;
	}
	public String getCusPin() {
		return cusPin;
	}
	public void setCusPin(String cusPin) {
		this.cusPin = cusPin;
	}
	public String getCusMobileNo() {
		return cusMobileNo;
	}
	public void setCusMobileNo(String cusMobileNo) {
		this.cusMobileNo = cusMobileNo;
	}
	public int getCustomerID() {
		return customerID;
	}
	public void setCustomerID(int customerID) {
		this.customerID = customerID;
	}
//	public String getCus_MobileNo() {
//		return Cus_MobileNo;
//	}
//	public void setCus_MobileNo(String cus_MobileNo) {
//		Cus_MobileNo = cus_MobileNo;
//	}
	public String getAuth_Type() {
		return Auth_Type;
	}
	public void setAuth_Type(String auth_Type) {
		Auth_Type = auth_Type;
	}
	public String getSubk_status() {
		return Subk_status;
	}
	public void setSubk_status(String subk_status) {
		Subk_status = subk_status;
	}
	public String getAccountOperationType() {
		return AccountOperationType;
	}
	public void setAccountOperationType(String accountOperationType) {
		AccountOperationType = accountOperationType;
	}
	public String getAccount_No() {
		return Account_No;
	}
	public void setAccount_No(String account_No) {
		Account_No = account_No;
	}
	public String getServiceType() {
		return serviceType;
	}
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}
	public String getDesp() {
		return desp;
	}
	public void setDesp(String desp) {
		this.desp = desp;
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
	public String getSrcCUSMob() {
		return srcCUSMob;
	}
	public void setSrcCUSMob(String srcCUSMob) {
		this.srcCUSMob = srcCUSMob;
	}
	public String getSrcCUSPIN() {
		return srcCUSPIN;
	}
	public void setSrcCUSPIN(String srcCUSPIN) {
		this.srcCUSPIN = srcCUSPIN;
	}
	public String getAuthType() {
		return authType;
	}
	public void setAuthType(String authType) {
		this.authType = authType;
	}
	public String getDstCUSMob() {
		return dstCUSMob;
	}
	public void setDstCUSMob(String dstCUSMob) {
		this.dstCUSMob = dstCUSMob;
	}
	public String getTransAMT() {
		return transAMT;
	}
	public void setTransAMT(String transAMT) {
		this.transAMT = transAMT;
	}
	public String getIsDummy() {
		return isDummy;
	}
	public void setIsDummy(String isDummy) {
		this.isDummy = isDummy;
	}
	public String getChannel() {
		return channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}
	public String getBcoDistrict() {
		return bcoDistrict;
	}
	public void setBcoDistrict(String bcoDistrict) {
		this.bcoDistrict = bcoDistrict;
	}
	public String getBcoID() {
		return bcoID;
	}
	public void setBcoID(String bcoID) {
		this.bcoID = bcoID;
	}
	public String getBcoName() {
		return bcoName;
	}
	public void setBcoName(String bcoName) {
		this.bcoName = bcoName;
	}
	public String getBcoState() {
		return bcoState;
	}
	public void setBcoState(String bcoState) {
		this.bcoState = bcoState;
	}
	public String getBcoBank() {
		return bcoBank;
	}
	public void setBcoBank(String bcoBank) {
		this.bcoBank = bcoBank;
	}
	public String getBcoReason() {
		return bcoReason;
	}
	public void setBcoReason(String bcoReason) {
		this.bcoReason = bcoReason;
	}
	public String getBcoStatus() {
		return bcoStatus;
	}
	public void setBcoStatus(String bcoStatus) {
		this.bcoStatus = bcoStatus;
	}
	public String getBcoLocation() {
		return bcoLocation;
	}
	public void setBcoLocation(String bcoLocation) {
		this.bcoLocation = bcoLocation;
	}
	
	private String transType;
	
	public String getTransType() {
		return transType;
	}
	public void setTransType(String transType) {
		this.transType = transType;
	}
	
	private String newPin;

	
	public String getnewPin() {
		return newPin;
	}
	public void setnewPin(String newPin) {
		this.newPin = newPin;
	}	
	
	private String fsAuthRequired;
	public String getFsAuthRequired() {
		return fsAuthRequired;
	}
	public void setFsAuthRequired(String fsAuthRequired) {
		this.fsAuthRequired = fsAuthRequired;
	}
        
        
        public void initializeParameters(HashMap hm){
            
            try{
                  if (hm.get("SERVICE_TYPE") != null) {
                    serviceType=Base64Coder.decodeString(hm.get("SERVICE_TYPE").toString());
                }
                
                  if (hm.get("TRANS_TYPE") != null) {
                    transType=Base64Coder.decodeString(hm.get("TRANS_TYPE").toString());
                }
                  
                  
                if (hm.get("BCO_MOBILE") != null) {
                    bcoMobile=Base64Coder.decodeString(hm.get("BCO_MOBILE").toString());
                }
                if (hm.get("BCO_PIN") != null) {
                    bcoPin=Base64Coder.decodeString(hm.get("BCO_PIN").toString());
                }
                
                if (hm.get("BCO_NEW_PIN") != null) {
                    newPin=Base64Coder.decodeString(hm.get("BCO_NEW_PIN").toString());
                }
                
                
                if (hm.get("SOURCE_CUST_MOBILE") != null) {
                     srcCUSMob=Base64Coder.decodeString(hm.get("SOURCE_CUST_MOBILE").toString());
                }
                
                if (hm.get("SOURCE_CUST_PIN") != null) {
                    srcCUSPIN=Base64Coder.decodeString(hm.get("SOURCE_CUST_PIN").toString());
                   
                }
                if (hm.get("CUSNAME") != null) {
                     cusName=Base64Coder.decodeString(hm.get("CUSNAME").toString());
                }
                
                if (hm.get("DEST_CUST_MOBILE") != null) {
                    dstCUSMob=Base64Coder.decodeString(hm.get("DEST_CUST_MOBILE").toString());
                }
                if (hm.get("AUTH_TYPE") != null) {
                    Auth_Type=Base64Coder.decodeString(hm.get("AUTH_TYPE").toString());
                }
//                if (hm.get("IS_DUMMY") != null) {
//                    transGeneralForm.setIsDummy(hm.get("IS_DUMMY").toString());
//                }
                if (hm.get("TRANS_AMOUNT") != null) {
                    transAMT=Base64Coder.decodeString(hm.get("TRANS_AMOUNT").toString());
                }
                if (hm.get("CHANNEL") != null) {
                    channel=Base64Coder.decodeString(hm.get("CHANNEL").toString());
                }
                if (hm.get("USER_ID") != null) {
                    userID=Base64Coder.decodeString(hm.get("USER_ID").toString());
                }
                if (hm.get("PASSWORD") != null) {
                    passWord=Base64Coder.decodeString(hm.get("PASSWORD").toString());
                }
                if (hm.get("AUTH_KEY") != null) {
                    authKey=Base64Coder.decodeString(hm.get("AUTH_KEY").toString());
                }

                if (hm.get("BIO_DATA") != null) {
                    fingerPrint=(hm.get("BIO_DATA").toString().trim());
                }
                
                if (hm.get("SUBSCRIBER_ID") != null) {
                    subscrID=(hm.get("SUBSCRIBER_ID").toString());
                }

                if (hm.get("SERVICE_PRO") != null) {
                    servicePro=Base64Coder.decodeString(hm.get("SERVICE_PRO").toString());
                }

                if(hm.get("MANAGER_MOBILE")!=null){
                    managerMobile=(hm.get("MANAGER_MOBILE").toString());
                }
                if(hm.get("MANAGER_PIN")!=null){
                    managerPin=Base64Coder.decodeString(hm.get("MANAGER_PIN").toString());
                }


                if (hm.get("STAFF_MOBILE") != null) {
                    staffMobile=Base64Coder.decodeString(hm.get("STAFF_MOBILE").toString());
                }

                if (hm.get("STAFF_PIN") != null) {
                    staffPin=Base64Coder.decodeString(hm.get("STAFF_PIN").toString());
                }

                if (hm.get("CUS_MOBILE") != null) {
                    cusMobileNo=Base64Coder.decodeString(hm.get("CUS_MOBILE").toString());
                }

                if (hm.get("CUS_PIN") != null) {
                    cusPin=Base64Coder.decodeString(hm.get("CUS_PIN").toString());
                }

                if (hm.get("REG_FP_FLAG") != null) {
                    regFPFlag=Base64Coder.decodeString(hm.get("REG_FP_FLAG").toString());
                }


                
                
            }catch(Exception e){
                e.printStackTrace();
                
            }
            
            
        }
        
        

}
