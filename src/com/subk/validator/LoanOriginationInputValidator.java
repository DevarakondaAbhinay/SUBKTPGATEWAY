/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.LoanOriginationInputDao;
import com.subk.form.LoanOriginationForm;
import com.subk.util.MyException;

/**
 *
 * @author Ramakrishna
 */
public class LoanOriginationInputValidator extends TransactionValidator {

    private boolean isValid;
    private LoanOriginationForm loanForm;

    public LoanOriginationInputValidator(LoanOriginationForm loanForm) {
        this.loanForm = loanForm;

        if (!isValidAddressProofCode(loanForm.getAddProof_CODE())
                || !isValidIDProofCode(loanForm.getiDProof_CODE())
                || !isValidIndustryTypeCode(loanForm.getIndustryTypeCode())
                || !isValidActivityCode(loanForm.getActivityCode())
                || !isValidAnnualIncomeCode(loanForm.getAnnual_Income())
                || !isValidSolIdCode(loanForm.getSolID_CODE())
                || !isValidatelocationlatitude(loanForm.getHouseLoc_Latitude(), loanForm.getHouseLoc_Longitude(), loanForm.getBusinessLoc_Latitude(), loanForm.getBusinessLoc_Longitude())) {
            isValid = false;
            return;
        } else {
            isValid = true;
        }

        return;

    }

    public boolean isValidInputForNewSavingAC() {

        if (!isValid) {
            return false;
        }

        if (!isValidOccupationCode(loanForm.getOccupation_CODE())
                || !isValidSchemeCode(loanForm.getScheme_CODE())
                //  || !isValidAnnualTurnoverCode(loanForm.getAnnualTurnover_CODE()) // commented by Suresh
                //                || !isValidAreaBlockCode(loanForm.getAreaBlockCode())
                //                || !isValidAreaDistrictCode(loanForm.getAreaDistrictCode())
                || !isValidAreaStateCode(loanForm.getAreaStateCode())
                || !isValidCasteCode(loanForm.getCaste_CODE())
                //                || !isValidCityCode(loanForm.getCity())
                || !isValidCommunityCode(loanForm.getCommunity_CODE())
                || !isValidConstitutionCode(loanForm.getConstitution_CODE())
                //                || !isValidCustomerStatusCode(loanForm.getCust_Status_CODE())
                || !isValidCustomertypeCode(loanForm.getCust_Type_CODE())
                || !isValidGLSubheadCode(loanForm.getgI_Subhead_CODE())
                || !isValidMaritalStatusCode(loanForm.getMarital_Status_CODE())
                //  || !isValidNetworthCode(loanForm.getNetworth_CODE()) //commented by suresh
                || !isValidOperationCode(loanForm.getOperation_CODE())
                //                || !isValidRelationCode(loanForm.getRelationType())
                || !isValidSRCofIncomeCode(loanForm.getsRCofIncome_CODE())
                || !isValidSchemeCode(loanForm.getScheme_CODE())
                || !isValidStateCode(loanForm.getComm_State_CODE())
                || !isValidStateCode(loanForm.getPermanent_State_CODE())
                || !isValidTitleCode(loanForm.getCust_Title_CODE())
                || !isValidintroducerstatusCode(loanForm.getIntroducer_Status_CODE())
                || !isValidAddressProofCode(loanForm.getAddProof_CODE())
                || !isValidIDProofCode(loanForm.getiDProof_CODE())
                || !isValidintroducerstatusCode(loanForm.getIntroducer_Status_CODE())
                || !isValidSolIdCode(loanForm.getSolID_CODE())) {
            isValid = false;
            return false;
        }

        return true;
    }

    public LoanOriginationInputValidator() {
        loanForm = new LoanOriginationForm();
    }

    public boolean isValid() {
        return isValid;
    }

    public boolean isValidCustPin(String cusPin) {
        if (cusPin == null) {
            reason = "Missing customer pin";
            return false;

        } else {
            return true;
        }
    }

    public boolean isValidCustName(String cusName) {
        if (cusName == null) {
            reason = "Missing customer Name";
            return false;

        } else {
            return true;
        }
    }

    public boolean isValidCustFP(String fingerPrint) {
        if (fingerPrint == null) {
            reason = "Missing customer Finger print";
            return false;

        } else {
            return true;
        }
    }

    public boolean isValidActivityCode(String code) {
        LoanOriginationInputDao dao = null;
        if (code == null) {
            reason = "Missing Activity code";
            return false;
        }
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getActivityCodeDescription(code);
            logger.info("Activity code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Activy code";
                return false;
            }
//            loanForm.setcus(desc);
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Activity code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidAddressProofCode(String code) {
        LoanOriginationInputDao dao = null;
        if (code == null) {
            reason = "Missing Address proof code";
            return false;
        }
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getAddressProofCodeDescription(code);
            logger.info("Address proof code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Addressproof code";
                return false;
            }
            loanForm.setAddressProof(desc);
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Address proof code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidAnnualIncomeCode(String annualIncome) {
        LoanOriginationInputDao dao = null;
        if (annualIncome == null) {
            reason = "Missing Annual income  amount";
            return false;
        }
        try {
            /*
             dao = new LoanOriginationInputDao();
             String desc = dao.getAnnualIncomeCodeDescription(code);
             logger.info("AnnualIncome code desc:" + desc);
             if (desc == null) {
             reason = "Invalid Annual income code";
             return false;
             }
             */

            long income = Long.valueOf(annualIncome);
            if (income <= 50000) {

                loanForm.setAnnualIncome_CODE("AI001");
                return true;
            } else if (income > 50000 && income <= 100000) {
                loanForm.setAnnualIncome_CODE("AI002");
                return true;
            } else if (income > 100000 && income <= 500000) {
                loanForm.setAnnualIncome_CODE("AI003");
                return true;
            } else if (income > 500000 && income <= 1000000) {
                loanForm.setAnnualIncome_CODE("AI004");
                return true;
            } else if (income > 1000000 && income <= 2500000) {
                loanForm.setAnnualIncome_CODE("AI005");
                return true;
            } else {
                loanForm.setAnnualIncome_CODE("AI006");
                return true;
            }

        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to set AnnualIncome code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    /*public boolean isValidAnnualTurnoverCode(String code) {
        LoanOriginationInputDao dao = null;
        if (code == null) {
            reason = "Missing Annual turnover code";
            return false;
        }
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getAnnualTurnoverCodeDescription(code);
            logger.info("Annual turnover code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Annual turnover code";
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Annual turn over code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }*/ //Commented by Suresh
    public boolean isValidAreaBlockCode(String code) {
        if (code == null) {
            reason = "Missing Area block code code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getAreaBlockCodeDescription(code);
            logger.info("Area block code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Area block code";
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Area block code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidAreaDistrictCode(String code) {
        if (code == null) {
            reason = "Missing Area district  code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getAreaDistrictCodeDescription(code);
            logger.info("Area district code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Area district code";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Area district code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidAreaStateCode(String code) {
        if (code == null) {
            reason = "Missing Area state code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getAreaStateCodeDescription(code);
            logger.info("Area state code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Area state code";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Area state code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidCasteCode(String code) {
        if (code == null) {
            reason = "Missing caste code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getCasteCodeDescription(code);
            logger.info("Caste code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Caste code";
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Caste code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidCityCode(String code) {
        if (code == null) {
            reason = "Missing city code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getCityCodeDescription(code);
            logger.info("City code desc:" + desc);
            if (desc == null) {
                reason = "Invalid city code";
                return false;
            }
            loanForm.setCity(desc);
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate City code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidCommunityCode(String code) {
        if (code == null) {
            reason = "Missing community  code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getCommunityCodeDescription(code);
            logger.info("Community code desc:" + desc);
            if (desc == null) {
                reason = "Invalid community code";
                return false;
            }
            loanForm.setCustomer_Community(desc);
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Community code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidConstitutionCode(String code) {
        if (code == null) {
            reason = "Missing constitution code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getConstitutionCodeDescription(code);
            logger.info("Community code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Constitution code";
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Constitution code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidCustomerStatusCode(String code) {
        if (code == null) {
            reason = "Missing customer status code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getCustomerStatusCodeDescription(code);
            logger.info("Customer status code desc:" + desc);
            if (desc == null) {
                reason = "Invalid customer status code";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Customer status code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidCustomertypeCode(String code) {
        if (code == null) {
            reason = "Missing Customer type code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getCustomerTypeCodeDescription(code);
            logger.info("Community code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Customer type code";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Customer type code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidGLSubheadCode(String code) {
        if (code == null) {
            reason = "Missing Subhead code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getGLSubheadCodeDescription(code);
            logger.info("GL subhead code desc:" + desc);
            if (desc == null) {
                reason = "Invalid GL subhead code";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate GL subhead code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidIDProofCode(String code) {
        if (code == null) {
            reason = "Missing  code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getIDProofCodeDescription(code);
            logger.info("IDProof code desc:" + desc);
            if (desc == null) {
                reason = "Invalid IDProof code";
                return false;
            }
            loanForm.setiDProof(desc);
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unsable to validate IDProof code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidintroducerstatusCode(String code) {
        if (code == null) {
            reason = "Missing introducer status code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getIntroducerStatusCodeDescription(code);
            logger.info("IntroducerStatus  code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Introducer status code";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate IntroducerStatus code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidMaritalStatusCode(String code) {
        if (code == null) {
            reason = "Missing marital status code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getMaritalStatusCodeDescription(code);
            logger.info("Marital stautus code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Marital status code";
                return false;
            }
            loanForm.setMarital_Status(desc);
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Marital status code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    /*public boolean isValidNetworthCode(String code) {
        if (code == null) {
            reason = "Missing networth code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getNetworthCodeDescription(code);
            logger.info("Caste code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Caste code";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Caste code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }*/ // commented By Suresh
    public boolean isValidOccupationCode(String code) {
        if (code == null) {
            reason = "Missing occupation code";
            return false;
        }
        LoanOriginationInputDao oDao = null;
        try {
            oDao = new LoanOriginationInputDao();
            String desc = oDao.getOccupationCodeDescription(code);
            logger.info("Occupation Description:" + desc);
            if (desc == null) {
                reason = "Invalid Occupation code";
                return false;
            }
            loanForm.setCustomer_Occupation(desc);
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Occupation";
            return false;
        } finally {
            if (oDao != null) {
                oDao.closeDBConnections();
            }
        }
    }

    public boolean isValidOperationCode(String code) {
        if (code == null) {
            reason = "Missing operation code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getOperationCodeDescription(code);
            logger.info("Operation code desc:" + desc);
            if (desc == null) {
                reason = "Invalid operation code";
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to Operation Caste code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidRelationCode(String code) {
        if (code == null) {
            reason = "Missing relation code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getRelationCodeDescription(code);
            logger.info("Relation code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Relation code";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Relation code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidSRCofIncomeCode(String code) {
        if (code == null) {
            reason = "Missing Source of income code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getSRCofIncomeCodeDescription(code);
            logger.info("SRC of income code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Source of Income code";
                return false;
            }
            loanForm.setSource_Of_Funds(desc);
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate SRC of income code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidSchemeCode(String code) {
        if (code == null) {
            reason = "Missing scheme code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getSchemeCodeDescription(code);
            logger.info("Scheme code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Scheme code";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Scheme code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidSolIdCode(String code) {
        if (code == null) {
            reason = "Missing Solid code";
            return false;
        }
        /*
         LoanOriginationInputDao dao = null;
         try {
         dao = new LoanOriginationInputDao();
         String desc = dao.getSolIdCodeDescription(code);
         logger.info("SolID code desc:" + desc);
         if (desc == null) {
         reason = dao.getReason();
         return false;
         }
         return true;
         } catch (Exception e) {
         logger.error(MyException.getExceptionLog(e));
         reason = "Unable to validate SolId code";
         return false;
         } finally {
         if (dao != null) {
         dao.closeDBConnections();
         }
         }
         */
        return true;
    }

    public boolean isValidStateCode(String code) {
        if (code == null) {
            reason = "Missing state  code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getStateCodeDescription(code);
            logger.info("State code desc:" + desc);
            if (desc == null) {
                reason = "Invalid state code";
                return false;
            }
            loanForm.setState(desc);
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate State code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidTitleCode(String code) {
        if (code == null) {
            reason = "Missing Title code";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.gettitleCodeDescription(code);
            logger.info("Title code desc:" + desc);
            if (desc == null) {
                reason = "Invalid title code";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Title code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidIndustryTypeCode(String code) {
        if (code == null) {
            reason = "Missing Industry type ";
            return false;
        }
        LoanOriginationInputDao dao = null;
        try {
            dao = new LoanOriginationInputDao();
            String desc = dao.getIndustryTypeCodeDescription(code);
            logger.info(" Industry type code desc:" + desc);
            if (desc == null) {
                reason = "Invalid Industry type code";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate  Industry type code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidatelocationlatitude(String houseLoc_Latitude, String houseLoc_Longitude, String businessLoc_Latitude, String businessLoc_Longitude) {
//        if (houseLoc_Latitude == null || houseLoc_Longitude == null) {
//            reason = "Missing House Location Latitude and Longitude Details";
//            return false;
//        } 
        if (businessLoc_Latitude == null || businessLoc_Longitude == null) {
            reason = "Missing Bussiness Location Latitude and Longitude Details";
            return false;
        } else {
            return true;
        }
    }

}
