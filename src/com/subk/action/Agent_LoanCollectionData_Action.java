/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.subk.core.APIResponse;
import com.subk.core.FetchLoanDataAPIRequest;
import com.subk.core.FetchLoanDataAPIResponse;
import com.subk.core.FetchLoanDataRequest;
import com.subk.core.FetchLoanDataResponse;
import com.subk.core.LoanCollectionDataAPIRequest;
import com.subk.core.LoanCollectionDataAPIResponse;
import com.subk.core.LoanCollectionDataRequest;
import com.subk.core.LoanCollectionDataResponse;
import com.subk.core.LoanCollectionPaymentDetails;
import com.subk.core.ResendOTPRequest;
import com.subk.core.Response;
import com.subk.core.SendOtpRequest;
import com.subk.core.SendOtpResponse;
import com.subk.core.ValidateOTPRequest;
import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.form.AgentLoanCollectionDatafetch;
import com.subk.form.AgentLoanCollectionPaymentDetails;
import com.subk.form.AgentLoanCollectionPaymentIDGenerator;
import com.subk.sperry.API_Response;
import com.subk.sperry.SendOTP_API_Response;
import com.subk.sperry.SperryAPIService;
import com.subk.sperry.SperryAPIServiceImpl;
import com.subk.util.DateTimeUtil;
import com.subk.util.HttpConnection;
import com.subk.util.MyException;
import com.subk.util.SHA256withRSA_Alogorithm;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.ResourceBundleObject;
import java.io.InputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author suresh
 */
public class Agent_LoanCollectionData_Action extends DispatchAction{
    private Logger logger = Logger.getLogger(Agent_LoanCollectionData_Action.class);
    
    public ActionForward fetchloandata(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Agent_LoanCollectionData_Action fetchloandata  #########  ");
        PrintWriter out = null;
        TransactionValidator transactionValidator = null;
        FetchLoanDataRequest fetchLoanDataRequest=new FetchLoanDataRequest();
        FetchLoanDataResponse fetchLoanDataResponse=new FetchLoanDataResponse();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                
                java.util.Scanner s = new java.util.Scanner(is);
                    s.useDelimiter("\\A");

                String streamString = s.hasNext() ? s.next() : "";
                logger.info("INPUT S="+streamString);
                
                fetchLoanDataRequest=new Gson().fromJson(streamString, FetchLoanDataRequest.class);
                logger.info("fetchLoanDataRequest="+fetchLoanDataRequest.toString());
                if(fetchLoanDataRequest.getBcoMobile()!=null&&fetchLoanDataRequest.getBcoMobile()!=""){
                   fetchLoanDataRequest.setBcoMobile(Base64Coder.decodeString(fetchLoanDataRequest.getBcoMobile()));
                   logger.info("bcoMobile:" + fetchLoanDataRequest.getBcoMobile());
                }
                if(fetchLoanDataRequest.getBcoPin()!=null&&fetchLoanDataRequest.getBcoPin()!=""){
                   fetchLoanDataRequest.setBcoPin(Base64Coder.decodeString(fetchLoanDataRequest.getBcoPin()));
                }
                if(fetchLoanDataRequest.getBankName()!=null&&fetchLoanDataRequest.getBankName()!=""){
                   fetchLoanDataRequest.setBankName(Base64Coder.decodeString(fetchLoanDataRequest.getBankName()));
                   logger.info("BankName:" + fetchLoanDataRequest.getBankName());
                }
                if(fetchLoanDataRequest.getAccountNo()!=null&&fetchLoanDataRequest.getAccountNo()!=""){
                   fetchLoanDataRequest.setAccountNo(Base64Coder.decodeString(fetchLoanDataRequest.getAccountNo()));
                   logger.info("AccountNo:" + fetchLoanDataRequest.getAccountNo());
                }
                if(fetchLoanDataRequest.getCustId()!=null&&fetchLoanDataRequest.getCustId()!=""){
                   fetchLoanDataRequest.setCustId(Base64Coder.decodeString(fetchLoanDataRequest.getCustId()));
                   logger.info("CustId:" + fetchLoanDataRequest.getCustId());
                }
                
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
                fetchLoanDataResponse.setStatus("S5");
                fetchLoanDataResponse.setReason("Unable to parse request");
                out.print(new Gson().toJson(fetchLoanDataResponse));
                return mapping.findForward("");
            }
            
            transactionValidator = new TransactionValidator();
            if (!transactionValidator.isValidBcoProfile(fetchLoanDataRequest.getBcoMobile(), fetchLoanDataRequest.getBcoPin())) {
                fetchLoanDataResponse.setStatus("S5");
                fetchLoanDataResponse.setReason(transactionValidator.getReason());
                out.print(new Gson().toJson(fetchLoanDataResponse));
                return mapping.findForward("");
            }
            AgentLoanCollectionDatafetch datafetch=new AgentLoanCollectionDatafetch();
            datafetch.setBank(fetchLoanDataRequest.getBankName());
            datafetch.setDatetime(DateTimeUtil.getDateTime());
            
            FetchLoanDataAPIRequest  fetchLoanDataAPIRequest=new FetchLoanDataAPIRequest();
            fetchLoanDataAPIRequest.setBankName(fetchLoanDataRequest.getBankName());
            
            if(fetchLoanDataRequest.getAccountNo()!=null&&!"".equalsIgnoreCase(fetchLoanDataRequest.getAccountNo().trim())) {
                datafetch.setFetchAccnoOrCustid(fetchLoanDataRequest.getAccountNo());
                fetchLoanDataAPIRequest.setAccountNo(fetchLoanDataRequest.getAccountNo());
            }else if(fetchLoanDataRequest.getCustId()!=null&&!"".equalsIgnoreCase(fetchLoanDataRequest.getCustId().trim())){
                datafetch.setFetchAccnoOrCustid(fetchLoanDataRequest.getCustId());
                fetchLoanDataAPIRequest.setCustId(fetchLoanDataRequest.getCustId());
            }else {
                logger.error("Customer ID/AccountNo  is missing in Request");
		fetchLoanDataResponse.setStatus("S5");
		fetchLoanDataResponse.setReason("Customer ID/AccountNo  is missing in Request");
                out.print(new Gson().toJson(fetchLoanDataResponse));
                return mapping.findForward("");
            }
            HibernateDAO hDao = new HibernateDAO();
            
            long id=(Long)hDao.saveAndFlush(datafetch);
            
            HttpConnection httpConnection=new HttpConnection();
            
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String apiUrl = rb.getString("LoanCollectionPostingApiUrl");
            logger.info("apiBaseUrl="+apiUrl);
            String apiAuthCode = rb.getString("LoanCollectionPostingApiAuthCode");
            logger.info("apiAuthCode="+apiAuthCode);
            String partnerCode = rb.getString("LoanCollectionPostingApiPartnerCode");
            logger.info("api partnerCode="+partnerCode);
            String LoanCollectionEnvironment = rb.getString("LoanCollectionEnvironment");
            logger.info("api LoanCollectionEnvironment=" + LoanCollectionEnvironment);

            //UAT
            APIResponse apiResponse = new APIResponse();
            if ("UAT".equalsIgnoreCase(LoanCollectionEnvironment)) {
                apiResponse = httpConnection.httpsPostRequest(apiUrl + "/fetchloandata", new Gson().toJson(fetchLoanDataAPIRequest), apiAuthCode, partnerCode);
            } else if ("PROD".equalsIgnoreCase(LoanCollectionEnvironment)) {
                //Production
                apiResponse = httpConnection.httpsPostRequest(apiUrl + "/fetchgroupwise", new Gson().toJson(fetchLoanDataAPIRequest), apiAuthCode, partnerCode);
            } else {
                apiResponse = httpConnection.httpsPostRequest(apiUrl + "/fetchgroupwise", new Gson().toJson(fetchLoanDataAPIRequest), apiAuthCode, partnerCode);
            }       
            FetchLoanDataAPIResponse fetchLoanDataAPIResponse=new Gson().fromJson(apiResponse.getResponseBody(), FetchLoanDataAPIResponse.class);
            logger.info(apiResponse.toString());
            
            datafetch.setFetchResponse(apiResponse.getResponseBody());
            hDao.saveOrUpdateObject(datafetch);
            
            if(fetchLoanDataAPIResponse.getStatusCode()!=200){
                fetchLoanDataResponse.setStatus(String.valueOf(fetchLoanDataAPIResponse.getStatusCode()));
                fetchLoanDataResponse.setReason(fetchLoanDataAPIResponse.getMessage());
            }else{
                fetchLoanDataResponse.setFetchRefId(fetchLoanDataAPIResponse.getFetchRefId());
                fetchLoanDataResponse.setLoanCollectionGroup(fetchLoanDataAPIResponse.getLoanCollectionGroup());
            }
            out.print(new Gson().toJson(fetchLoanDataResponse));
            return mapping.findForward("");
        }
        catch (org.hibernate.ObjectNotFoundException obj) {
            logger.error("Error:" + MyException.getExceptionLog(obj));
//            finalResp = xmlGen.response("S5", "No Account Found for A/c No:"+accountNo);
            fetchLoanDataResponse.setStatus("S5");
            fetchLoanDataResponse.setReason(MyException.getExceptionLog(obj));
            out.print(new Gson().toJson(fetchLoanDataResponse));
            return mapping.findForward("");
        }catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
            fetchLoanDataResponse.setStatus("S5");
            fetchLoanDataResponse.setReason(MyException.getExceptionLog(e));
            out.print(new Gson().toJson(fetchLoanDataResponse));
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + new Gson().toJson(fetchLoanDataResponse));
            logger.info("--------- END -----------");
        }
        
    }
    public ActionForward postloancollectiondata(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Agent_LoanCollectionData_Action postloancollectiondata  #########  ");
        PrintWriter out = null;
        TransactionValidator transactionValidator = null;
        LoanCollectionDataRequest collectionDataRequest=new LoanCollectionDataRequest();
        LoanCollectionDataResponse collectionDataResponse=new LoanCollectionDataResponse();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                
                java.util.Scanner s = new java.util.Scanner(is);
                    s.useDelimiter("\\A");

                String streamString = s.hasNext() ? s.next() : "";
                logger.info("INPUT S="+streamString);
                
                collectionDataRequest=new Gson().fromJson(streamString, LoanCollectionDataRequest.class);
                logger.info("collectionDataRequest="+collectionDataRequest.toString());
                if(collectionDataRequest.getBcoMobile()!=null&&collectionDataRequest.getBcoMobile()!=""){
                   collectionDataRequest.setBcoMobile(Base64Coder.decodeString(collectionDataRequest.getBcoMobile()));
                   logger.info("bcoMobile:" + collectionDataRequest.getBcoMobile());
                }
                if(collectionDataRequest.getBcoPin()!=null&&collectionDataRequest.getBcoPin()!=""){
                   collectionDataRequest.setBcoPin(Base64Coder.decodeString(collectionDataRequest.getBcoPin()));
                }
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
                collectionDataResponse.setStatus("S5");
                collectionDataResponse.setReason("Unable to parse request");
                out.print(new Gson().toJson(collectionDataResponse));
                return mapping.findForward("");
            }
            
            transactionValidator = new TransactionValidator();
            if (!transactionValidator.isValidBcoProfile(collectionDataRequest.getBcoMobile(), collectionDataRequest.getBcoPin())) {
                collectionDataResponse.setStatus("S5");
                collectionDataResponse.setReason(transactionValidator.getReason());
                out.print(new Gson().toJson(collectionDataResponse));
                return mapping.findForward("");
            }
            //code here
            float transTotalAmount=0f;
            if(collectionDataRequest.getPaymentDetails()!=null&&!(collectionDataRequest.getPaymentDetails().isEmpty()))
                for(LoanCollectionPaymentDetails paymentDetails:collectionDataRequest.getPaymentDetails())
                    transTotalAmount+=paymentDetails.getTransAmount();
            logger.info("transTotalAmount="+transTotalAmount);
            
            AgentLoanCollectionPaymentIDGenerator iDGenerator=new AgentLoanCollectionPaymentIDGenerator();
            iDGenerator.setFetchRefID(Long.parseLong(collectionDataRequest.getFetchRefId()));
            iDGenerator.setDatetime(DateTimeUtil.getDateTime());

            HibernateDAO hDao = new HibernateDAO();
            
            long paymentID=(Long)hDao.saveAndFlush(iDGenerator);
            logger.info("paymentID="+paymentID);
            collectionDataResponse.setPaymentID(paymentID);
            collectionDataResponse.setPaymentAmount(transTotalAmount);
            collectionDataResponse.setPaymentDatetime(iDGenerator.getDatetime());
            
            TransactionDao tDao = new TransactionDao();
            
            int bcoId=tDao.getBcoId(collectionDataRequest.getBcoMobile());
            logger.info("bcoId="+bcoId);
            
            boolean rslt = tDao.updateBcoFloat(bcoId, "DEC", transTotalAmount, "NO", paymentID, "AGT LC "+paymentID, "", "", "", "");
            if (!rslt) {
                String reason = tDao.getReason();
                logger.info("Float updation failed:" + reason);
                collectionDataResponse.setStatus("S5");
                collectionDataResponse.setReason(tDao.getReason());
                out.print(new Gson().toJson(collectionDataResponse));
                return mapping.findForward("");
            }
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String partnerCode = rb.getString("LoanCollectionPostingApiPartnerCode");
            logger.info("api partnerCode="+partnerCode);
            String subPartnerCode = rb.getString("LoanCollectionPostingApiSubPartnerCode");
            logger.info("api subPartnerCode="+subPartnerCode);
            String apiAuthCode = rb.getString("LoanCollectionPostingApiAuthCode");
            logger.info("apiAuthCode="+apiAuthCode);
            String apiPrivateKey = rb.getString("LoanCollectionPostingApiPrivateKey");
            logger.info("apiPrivateKey="+apiPrivateKey);
            String apiUrl = rb.getString("LoanCollectionPostingApiUrl");
            logger.info("apiBaseUrl="+apiUrl);
            String LoanCollectionEnvironment = rb.getString("LoanCollectionEnvironment");
            logger.info("api LoanCollectionEnvironment=" + LoanCollectionEnvironment);

            List<AgentLoanCollectionPaymentDetails> paymentEntitiesList=new ArrayList<AgentLoanCollectionPaymentDetails>();
            
            if(collectionDataRequest.getPaymentDetails()!=null&&!(collectionDataRequest.getPaymentDetails().isEmpty()))
                for(LoanCollectionPaymentDetails paymentDetails:collectionDataRequest.getPaymentDetails()){
                    AgentLoanCollectionPaymentDetails paymentEntity=new AgentLoanCollectionPaymentDetails();
                    paymentEntity.setPaymentID(paymentID);
                    paymentEntity.setFetchRefId(Long.parseLong(collectionDataRequest.getFetchRefId()));
                    paymentEntity.setBankCode(collectionDataRequest.getBankCode());
                    paymentEntity.setTransStatus("SUCCESS");
                    paymentEntity.setDepositorName(collectionDataRequest.getDepositorName());
                    paymentEntity.setDepositorMobile(Long.parseLong(collectionDataRequest.getDepositorMobile()));
                    paymentEntity.setPatnerCode(partnerCode);
                    paymentEntity.setSubPartnerCode(subPartnerCode);
                    paymentEntity.setSourceIP(request.getRemoteAddr());
                    paymentEntity.setDatetime(DateTimeUtil.getDateTime());
                    paymentEntity.setCustomerID(paymentDetails.getCustomerId());
                    paymentEntity.setLoanAccountNo(paymentDetails.getLoanAccountNumber());
                    paymentEntity.setCenterName("");
                    paymentEntity.setGroupName(paymentDetails.getGroupId());
                    paymentEntity.setTransAmount(paymentDetails.getTransAmount());
                    if(paymentDetails.getCustMobile()!=null&&!("".equalsIgnoreCase(paymentDetails.getCustMobile())))
                        paymentEntity.setCustomerMobile(Long.parseLong(paymentDetails.getCustMobile()));
                    paymentEntity.setCustomerName(paymentDetails.getCustomerName());
                    paymentEntity.setLoanPaymentType(paymentDetails.getLoanPaymentType());
                    paymentEntity.setBcoID(bcoId);
                    
                    long paymentDetailsSaveId=(Long)hDao.saveAndFlush(paymentEntity);
                    logger.info("paymentDetailsSaveId="+paymentDetailsSaveId);
                    paymentEntity.setId(paymentDetailsSaveId);
                    
                    paymentEntitiesList.add(paymentEntity);
                }
            logger.info("paymentEntitiesList="+paymentEntitiesList.toString());
            //removing Time Difference between Two servers
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(new Date().getTime()-(8*60*1000));
		
//            String transDatetime=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(calendar.getTime());
            String transDatetime=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            String sign=collectionDataRequest.getFetchRefId()+"|"+collectionDataRequest.getBankCode()+"|"+transTotalAmount+"|"+transDatetime+"|"+collectionDataRequest.getDepositorMobile()+"|"+partnerCode;
            logger.info("sign="+sign);
            
            LoanCollectionDataAPIRequest apiRequest=new LoanCollectionDataAPIRequest();
            apiRequest.setFetchRefId(collectionDataRequest.getFetchRefId());
            apiRequest.setBankCode(collectionDataRequest.getBankCode());
            apiRequest.setTrans_totalAmount(transTotalAmount);
            apiRequest.setDepositorName(collectionDataRequest.getDepositorName());
            apiRequest.setDepositorMobile(collectionDataRequest.getDepositorMobile());
            apiRequest.setPartnerCode(partnerCode);
            apiRequest.setSubPartnerCode(subPartnerCode);
            apiRequest.setClientRefId(String.valueOf(paymentID));
            apiRequest.setSourceIp(request.getRemoteAddr());
            apiRequest.setDateTime(transDatetime);
            apiRequest.setPaymentDetails(collectionDataRequest.getPaymentDetails());
            
            SHA256withRSA_Alogorithm alogorithm=new SHA256withRSA_Alogorithm();
            
            HttpConnection httpConnection=new HttpConnection();
            
            //UAT
            APIResponse apiResponse = new APIResponse();
            if ("UAT".equalsIgnoreCase(LoanCollectionEnvironment)) {

                apiResponse = httpConnection.httpsPostRequest(apiUrl + "/postloancollectiondata", alogorithm.generatesign(sign, apiPrivateKey), transDatetime, apiAuthCode, partnerCode, new Gson().toJson(apiRequest));
            } else if ("PROD".equalsIgnoreCase(LoanCollectionEnvironment)) {
//Production
                apiResponse = httpConnection.httpsPostRequest(apiUrl + "/transdatapost", alogorithm.generatesign(sign, apiPrivateKey), transDatetime, apiAuthCode, partnerCode, new Gson().toJson(apiRequest));
            } else {
                apiResponse = httpConnection.httpsPostRequest(apiUrl + "/transdatapost", alogorithm.generatesign(sign, apiPrivateKey), transDatetime, apiAuthCode, partnerCode, new Gson().toJson(apiRequest));
            }
             LoanCollectionDataAPIResponse collectionDataAPIResponse=new Gson().fromJson(apiResponse.getResponseBody(), LoanCollectionDataAPIResponse.class);
            logger.info(apiResponse.toString());
            
            if(collectionDataAPIResponse.getStatusCode()!=200){
//                rslt = tDao.updateBcoFloat(bcoId, "INC", transTotalAmount, "NO", paymentID, "AGT LC "+paymentID+" Reversal", "", "", "", "");
//                if (!rslt) {
//                    String reason = tDao.getReason();
//                    logger.info("Float updation failed:" + reason);
//                    collectionDataResponse.setStatus("S5");
//                    collectionDataResponse.setReason(tDao.getReason());
//                    out.print(new Gson().toJson(collectionDataResponse));
//                    return mapping.findForward("");
//                }
                
                if(paymentEntitiesList!=null&&!(paymentEntitiesList.isEmpty()))
                for(AgentLoanCollectionPaymentDetails paymentEntity:paymentEntitiesList){
                    paymentEntity.setDataPostingStatus("Fail");
                    hDao.saveOrUpdateObject(paymentEntity);
                }
                
//                collectionDataResponse.setStatus(String.valueOf(collectionDataAPIResponse.getStatusCode()));
//                collectionDataResponse.setReason(collectionDataAPIResponse.getMessage());
            }else{
                collectionDataResponse.setTransdetails(collectionDataAPIResponse.getTransdetails());
                
                if(paymentEntitiesList!=null&&!(paymentEntitiesList.isEmpty()))
                for(AgentLoanCollectionPaymentDetails paymentEntity:paymentEntitiesList){
                    paymentEntity.setDataPostingStatus("Success");
                    hDao.saveOrUpdateObject(paymentEntity);
                }
            }
            
            out.print(new Gson().toJson(collectionDataResponse));
            return mapping.findForward("");
        }
        catch (org.hibernate.ObjectNotFoundException obj) {
            logger.error("Error:" + MyException.getExceptionLog(obj));
//            finalResp = xmlGen.response("S5", "No Account Found for A/c No:"+accountNo);
            collectionDataResponse.setStatus("S5");
            collectionDataResponse.setReason(MyException.getExceptionLog(obj));
            out.print(new Gson().toJson(collectionDataResponse));
            return mapping.findForward("");
        }catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
            collectionDataResponse.setStatus("S5");
            collectionDataResponse.setReason(MyException.getExceptionLog(e));
            out.print(new Gson().toJson(collectionDataResponse));
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + new Gson().toJson(collectionDataResponse));
            logger.info("--------- END -----------");
        }
    }
    public ActionForward manualpostloancollectiondata(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Agent_LoanCollectionData_Action manualpostloancollectiondata  #########  ");
        PrintWriter out = null;
        LoanCollectionDataRequest collectionDataRequest=new LoanCollectionDataRequest();
        LoanCollectionDataResponse collectionDataResponse=new LoanCollectionDataResponse();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                
                java.util.Scanner s = new java.util.Scanner(is);
                    s.useDelimiter("\\A");

                String streamString = s.hasNext() ? s.next() : "";
                logger.info("INPUT S="+streamString);
                
                collectionDataRequest=new Gson().fromJson(streamString, LoanCollectionDataRequest.class);
                logger.info("collectionDataRequest="+collectionDataRequest.toString());
                
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
                collectionDataResponse.setStatus("S5");
                collectionDataResponse.setReason("Unable to parse request");
                out.print(new Gson().toJson(collectionDataResponse));
                return mapping.findForward("");
            }
            
            //code here
            float transTotalAmount=0f;
            HibernateDAO hDao = new HibernateDAO();
            List<AgentLoanCollectionPaymentDetails> paymentEntitiesList=hDao.loadObjectsList("from AgentLoanCollectionPaymentDetails where paymentID='"+collectionDataRequest.getExistingTransactionId()+"' and dataPostingStatus='fail'");
            
            if(paymentEntitiesList!=null&&!(paymentEntitiesList.isEmpty())){
                for(AgentLoanCollectionPaymentDetails paymentEntity:paymentEntitiesList)
                    transTotalAmount+=paymentEntity.getTransAmount();
            }else{
                collectionDataResponse.setStatus("S5");
                collectionDataResponse.setReason("No Record Found");
                out.print(new Gson().toJson(collectionDataResponse));
                return mapping.findForward("");
            }
            logger.info("transTotalAmount="+transTotalAmount);

            long paymentID=collectionDataRequest.getExistingTransactionId();
            logger.info("paymentID="+paymentID);

            ResourceBundle rb = ResourceBundleObject.getInstance();
            String partnerCode = rb.getString("LoanCollectionPostingApiPartnerCode");
            logger.info("api partnerCode="+partnerCode);
            String subPartnerCode = rb.getString("LoanCollectionPostingApiSubPartnerCode");
            logger.info("api subPartnerCode="+subPartnerCode);
            String apiAuthCode = rb.getString("LoanCollectionPostingApiAuthCode");
            logger.info("apiAuthCode="+apiAuthCode);
            String apiPrivateKey = rb.getString("LoanCollectionPostingApiPrivateKey");
            logger.info("apiPrivateKey="+apiPrivateKey);
            String apiUrl = rb.getString("LoanCollectionPostingApiUrl");
            logger.info("apiBaseUrl="+apiUrl);
            
            logger.info("paymentEntitiesList="+paymentEntitiesList.toString());
            //removing Time Difference between Two servers
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(new Date().getTime()-(8*60*1000));
		
//            String transDatetime=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(calendar.getTime());
            SimpleDateFormat collectionPlatformDateFormat=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String transDatetime=null;
            String currentDatetime=collectionPlatformDateFormat.format(new Date());
            SimpleDateFormat tpDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            try{
                transDatetime=collectionPlatformDateFormat.format(tpDateFormat.parse(paymentEntitiesList.get(0).getDatetime()));
            }catch(Exception e){
                logger.error("Error: "+e);
                collectionDataResponse.setStatus("S5");
                collectionDataResponse.setReason("Date Time Parsing Exception");
                out.print(new Gson().toJson(collectionDataResponse));
                return mapping.findForward("");
            }
            LoanCollectionDataAPIRequest apiRequest=new LoanCollectionDataAPIRequest();
            List<LoanCollectionPaymentDetails> paymentDetailsList=new ArrayList<LoanCollectionPaymentDetails>();
            for(AgentLoanCollectionPaymentDetails paymentEntity:paymentEntitiesList){
                apiRequest.setFetchRefId(String.valueOf(paymentEntity.getFetchRefId()));
                apiRequest.setBankCode(paymentEntity.getBankCode());
                apiRequest.setTrans_totalAmount(transTotalAmount);
                apiRequest.setDepositorName(paymentEntity.getDepositorName());
                apiRequest.setDepositorMobile(String.valueOf(paymentEntity.getDepositorMobile()));
                apiRequest.setPartnerCode(partnerCode);
                apiRequest.setSubPartnerCode(subPartnerCode);
                apiRequest.setClientRefId(String.valueOf(paymentID));
                apiRequest.setSourceIp(paymentEntity.getSourceIP());
                apiRequest.setDateTime(transDatetime);
                
                LoanCollectionPaymentDetails paymentDetails=new LoanCollectionPaymentDetails();
                paymentDetails.setCustomerId(paymentEntity.getCustomerID());
                paymentDetails.setLoanAccountNumber(paymentEntity.getLoanAccountNo());
                paymentDetails.setGroupId(paymentEntity.getGroupName());
                paymentDetails.setTransAmount(paymentEntity.getTransAmount());
                paymentDetails.setCustMobile(String.valueOf(paymentEntity.getCustomerMobile()));
                paymentDetails.setCustomerName(paymentEntity.getCustomerName());
                paymentDetails.setLoanPaymentType(paymentEntity.getLoanPaymentType());
                
                paymentDetailsList.add(paymentDetails);
            }
            
            apiRequest.setPaymentDetails(paymentDetailsList);
            
            String sign=apiRequest.getFetchRefId()+"|"+apiRequest.getBankCode()+"|"+transTotalAmount+"|"+currentDatetime+"|"+apiRequest.getDepositorMobile()+"|"+partnerCode;
            logger.info("sign="+sign);
            
            SHA256withRSA_Alogorithm alogorithm=new SHA256withRSA_Alogorithm();
            
            HttpConnection httpConnection=new HttpConnection();
            
            //UAT
//            APIResponse apiResponse=httpConnection.httpsPostRequest(apiUrl+"/postloancollectiondata", alogorithm.generatesign(sign, apiPrivateKey), currentDatetime, apiAuthCode, partnerCode, new Gson().toJson(apiRequest));
            //Production
            APIResponse apiResponse=httpConnection.httpsPostRequest(apiUrl+"/transdatapost", alogorithm.generatesign(sign, apiPrivateKey), currentDatetime, apiAuthCode, partnerCode, new Gson().toJson(apiRequest));
            LoanCollectionDataAPIResponse collectionDataAPIResponse=new Gson().fromJson(apiResponse.getResponseBody(), LoanCollectionDataAPIResponse.class);
            logger.info(apiResponse.toString());
            
            if(collectionDataAPIResponse.getStatusCode()!=200){
                
//                if(paymentEntitiesList!=null&&!(paymentEntitiesList.isEmpty()))
//                for(AgentLoanCollectionPaymentDetails paymentEntity:paymentEntitiesList){
//                    paymentEntity.setDataPostingStatus("Fail");
//                    hDao.saveOrUpdateObject(paymentEntity);
//                }
                
                collectionDataResponse.setStatus(String.valueOf(collectionDataAPIResponse.getStatusCode()));
                collectionDataResponse.setReason(collectionDataAPIResponse.getMessage());
            }else{
                collectionDataResponse.setTransdetails(collectionDataAPIResponse.getTransdetails());
                
                if(paymentEntitiesList!=null&&!(paymentEntitiesList.isEmpty()))
                for(AgentLoanCollectionPaymentDetails paymentEntity:paymentEntitiesList){
                    paymentEntity.setDataPostingStatus("Success");
                    hDao.saveOrUpdateObject(paymentEntity);
                }
                collectionDataResponse.setPaymentID(paymentID);
                collectionDataResponse.setPaymentAmount(transTotalAmount);
                collectionDataResponse.setPaymentDatetime(DateTimeUtil.getDateTime());
            }
            
            out.print(new Gson().toJson(collectionDataResponse));
            return mapping.findForward("");
        }
        catch (org.hibernate.ObjectNotFoundException obj) {
            logger.error("Error:" + MyException.getExceptionLog(obj));
//            finalResp = xmlGen.response("S5", "No Account Found for A/c No:"+accountNo);
            collectionDataResponse.setStatus("S5");
            collectionDataResponse.setReason(MyException.getExceptionLog(obj));
            out.print(new Gson().toJson(collectionDataResponse));
            return mapping.findForward("");
        }catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
            collectionDataResponse.setStatus("S5");
            collectionDataResponse.setReason(MyException.getExceptionLog(e));
            out.print(new Gson().toJson(collectionDataResponse));
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + new Gson().toJson(collectionDataResponse));
            logger.info("--------- END -----------");
        }
    }
    public ActionForward sendOtp(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Agent_LoanCollectionData_Action sendOtp  #########  ");
        PrintWriter out = null;
        SendOtpRequest sendOtpRequest=new SendOtpRequest();
        SendOtpResponse sendOtpResponse=new SendOtpResponse();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                
                java.util.Scanner s = new java.util.Scanner(is);
                    s.useDelimiter("\\A");

                String streamString = s.hasNext() ? s.next() : "";
                logger.info("INPUT S="+streamString);
                
                sendOtpRequest=new Gson().fromJson(streamString, SendOtpRequest.class);
                logger.info("SendOtpRequest="+sendOtpRequest.toString());
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
                sendOtpResponse.setStatus("S5");
                sendOtpResponse.setReason("Unable to parse request");
                out.print(new Gson().toJson(sendOtpResponse));
                return mapping.findForward("");
            }
            
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String sperryApiUrl = rb.getString("SperryApiUrl");
            logger.info("sperryApiUrl="+sperryApiUrl);
            
            SperryAPIService sperryAPIService=new SperryAPIServiceImpl();
//            String otpMessage="Dear Customer, your loan payment confirmation OTP is ?@" + "\r\n" + "Regards, Sub-K IMPACT Solutions Ltd.";
            String otpMessage="Dear customer, Greetings from Sub-K. ?@ is the OTP. Sub-K IMPACT Solutions Ltd.";
            SendOTP_API_Response api_Response=sperryAPIService.sendOtp(sendOtpRequest.getMobileNo(),otpMessage,sperryApiUrl);
		if("00".equalsIgnoreCase(api_Response.getStatus())) {
			sendOtpResponse.setSessionKey(api_Response.getSessionKey());
			
		}else {
			logger.error("Unable To Create OTP");
                        sendOtpResponse.setStatus("S5");
                        sendOtpResponse.setReason("Unable To Create OTP");
		}
            out.print(new Gson().toJson(sendOtpResponse));
            return mapping.findForward("");
        }
        catch (org.hibernate.ObjectNotFoundException obj) {
            logger.error("Error:" + MyException.getExceptionLog(obj));
//            finalResp = xmlGen.response("S5", "No Account Found for A/c No:"+accountNo);
            sendOtpResponse.setStatus("S5");
            sendOtpResponse.setReason(MyException.getExceptionLog(obj));
            out.print(new Gson().toJson(sendOtpResponse));
            return mapping.findForward("");
        }catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
            sendOtpResponse.setStatus("S5");
            sendOtpResponse.setReason(MyException.getExceptionLog(e));
            out.print(new Gson().toJson(sendOtpResponse));
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + new Gson().toJson(sendOtpResponse));
            logger.info("--------- END -----------");
        }
    }
    public ActionForward validateOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Agent_LoanCollectionData_Action sendOtp  #########  ");
        PrintWriter out = null;
        ValidateOTPRequest validateOTPRequest=new ValidateOTPRequest();
        Response validateOTPResponse=new Response();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                
                java.util.Scanner s = new java.util.Scanner(is);
                    s.useDelimiter("\\A");

                String streamString = s.hasNext() ? s.next() : "";
                logger.info("INPUT S="+streamString);
                
                validateOTPRequest=new Gson().fromJson(streamString, ValidateOTPRequest.class);
                logger.info("ValidateOTPRequest="+validateOTPRequest.toString());
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
                validateOTPResponse.setStatus("S5");
                validateOTPResponse.setReason("Unable to parse request");
                out.print(new Gson().toJson(validateOTPResponse));
                return mapping.findForward("");
            }
            
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String sperryApiUrl = rb.getString("SperryApiUrl");
            logger.info("sperryApiUrl="+sperryApiUrl);
            
            SperryAPIService sperryAPIService=new SperryAPIServiceImpl();
            
            API_Response api_Response=sperryAPIService.validateOtp(validateOTPRequest.getCustomerMobile(),validateOTPRequest.getSessionKey(),validateOTPRequest.getOtp(),sperryApiUrl);
                if("00".equalsIgnoreCase(api_Response.getStatus())) {
			
		}else {
			logger.error("Unable To Verify OTP");
                        validateOTPResponse.setStatus("S5");
                        validateOTPResponse.setReason("Unable To Verify OTP");
		}
		
            out.print(new Gson().toJson(validateOTPResponse));
            return mapping.findForward("");
        }
        catch (org.hibernate.ObjectNotFoundException obj) {
            logger.error("Error:" + MyException.getExceptionLog(obj));
//            finalResp = xmlGen.response("S5", "No Account Found for A/c No:"+accountNo);
            validateOTPResponse.setStatus("S5");
            validateOTPResponse.setReason(MyException.getExceptionLog(obj));
            out.print(new Gson().toJson(validateOTPResponse));
            return mapping.findForward("");
        }catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
            validateOTPResponse.setStatus("S5");
            validateOTPResponse.setReason(MyException.getExceptionLog(e));
            out.print(new Gson().toJson(validateOTPResponse));
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + new Gson().toJson(validateOTPResponse));
            logger.info("--------- END -----------");
        }
    }
    public ActionForward resendOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Agent_LoanCollectionData_Action resendOTP  #########  ");
        PrintWriter out = null;
        ResendOTPRequest resendOTPRequest=new ResendOTPRequest();
        Response validateOTPResponse=new Response();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                
                java.util.Scanner s = new java.util.Scanner(is);
                    s.useDelimiter("\\A");

                String streamString = s.hasNext() ? s.next() : "";
                logger.info("INPUT S="+streamString);
                
                resendOTPRequest=new Gson().fromJson(streamString, ResendOTPRequest.class);
                logger.info("ResendOTPRequest="+resendOTPRequest.toString());
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
                validateOTPResponse.setStatus("S5");
                validateOTPResponse.setReason("Unable to parse request");
                out.print(new Gson().toJson(validateOTPResponse));
                return mapping.findForward("");
            }
            
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String sperryApiUrl = rb.getString("SperryApiUrl");
            logger.info("sperryApiUrl="+sperryApiUrl);
            
            SperryAPIService sperryAPIService=new SperryAPIServiceImpl();
            
            API_Response api_Response=sperryAPIService.resendOtp(resendOTPRequest.getCustomerMobile(),resendOTPRequest.getSessionKey(),sperryApiUrl);
            if(!"00".equalsIgnoreCase(api_Response.getStatus())) {
			logger.error("Unable To resend OTP");
                    validateOTPResponse.setStatus("S5");
                    validateOTPResponse.setReason("Unable To resend OTP");
		}    	
            out.print(new Gson().toJson(validateOTPResponse));
            return mapping.findForward("");
        }
        catch (org.hibernate.ObjectNotFoundException obj) {
            logger.error("Error:" + MyException.getExceptionLog(obj));
//            finalResp = xmlGen.response("S5", "No Account Found for A/c No:"+accountNo);
            validateOTPResponse.setStatus("S5");
            validateOTPResponse.setReason(MyException.getExceptionLog(obj));
            out.print(new Gson().toJson(validateOTPResponse));
            return mapping.findForward("");
        }catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
            validateOTPResponse.setStatus("S5");
            validateOTPResponse.setReason(MyException.getExceptionLog(e));
            out.print(new Gson().toJson(validateOTPResponse));
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + new Gson().toJson(validateOTPResponse));
            logger.info("--------- END -----------");
        }
    }
}
