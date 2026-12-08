/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.util.MyException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class LoanOriginationInputDao extends TransactionDao {

    public LoanOriginationInputDao() throws SQLException {
    }

    public String getAddressProofCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_ADDProof where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Address Description";
            return null;
        }


    }

    public String getActivityCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Activity where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Activy code Description";
            return null;
        }


    }

    public String getAnnualIncomeCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Annual_Income where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get AnnualIncome Description";
            return null;
        }


    }

    /*public String getAnnualTurnoverCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Annual_Turnover where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Annual turnover Description";
            return null;
        }


    }*/ //commented by Suresh

    public String getAreaBlockCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Area_Block_Code where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Area block code  Description";
            return null;
        }


    }

    public String getAreaDistrictCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Area_Dist_Code where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get area district code Description";
            return null;
        }


    }

    public String getAreaStateCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Area_State_Code where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Area Statecode Description";
            return null;
        }


    }

    public String getCasteCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Caste where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Caste Description";
            return null;
        }


    }

    public String getCityCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_City_Code where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get City code";
            return null;
        }


    }

    public String getCommunityCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Community where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Community details";
            return null;
        }


    }

    public String getConstitutionCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Constitution where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Constitution details";
            return null;
        }


    }

    public String getCustomerStatusCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Cust_Status where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Customer status";
            return null;
        }


    }

    public String getCustomerTypeCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Cust_Type where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get customer type details";
            return null;
        }


    }

    public String getGLSubheadCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Gl_Subhead where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get GL subhead Description";
            return null;
        }


    }

    public String getIDProofCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_IDProof where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get IDproof Description";
            return null;
        }


    }

    public String getIntroducerStatusCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Introducer_status where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Introducer status";
            return null;
        }


    }

    public String getMaritalStatusCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Marital_Status where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Marital Status";
            return null;
        }


    }

    /*public String getNetworthCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Net_Worth where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Networth Description";
            return null;
        }


    }*/ //commented By Suresh

    public String getOccupationCodeDescription(String occupation) {

        String query = "Select DESCRIPTION from Master_Occupation where CODE='" + occupation + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Occupation details";
            return null;
        }


    }

    public String getOperationCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Operation where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get operation Description";
            return null;
        }


    }

    public String getRelationCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Relation_Code where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Relation Description";
            return null;
        }


    }

    public String getRiskCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Risk_Code where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Risk code Description";
            return null;
        }


    }

    public String getSRCofIncomeCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Src_Of_Income where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get SRC of income Description";
            return null;
        }


    }

    public String getSchemeCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Scheme where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Scheme Description";
            return null;
        }


    }

    public String getIndustryTypeCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_IndustryType where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Industry type Description";
            return null;
        }


    }

    public String getSchemeSubheadMapCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Schm_Subhead_Map where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Scheme subhead map Description";
            return null;
        }


    }

    public String getSolIdCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Sol_Id where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get SolId Description";
            return null;
        }


    }

    public String getStateCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_State_Code where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get State code";
            return null;
        }


    }

    public String gettitleCodeDescription(String code) {

        String query = "Select DESCRIPTION from Master_Title where CODE='" + code + "'";
        try {
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("DESCRIPTION");

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Title details";
            return null;
        }


    }

    public String getLocationDistrictsByStateCode(String stateCode) {
        String query = "select DistrictCode, DistrictDesc from Master_UBI_Location_Data where statecode='" + stateCode + "' group by DistrictCode, DistrictDesc";
        StringBuilder resp = new StringBuilder();
        try {
            List<HashMap> list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "District Details not found";
                return null;
            }
            for (HashMap map : list) {
                resp.append(map.get("DistrictDesc")).append("|").append(map.get("DistrictCode")).append("#");
            }

            return resp.toString();

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get details";
            return null;
        }
    }
     public String getLocationDistrictsByAreaStateCode(String AreastateCode) {
        String query = "select DistrictCode, DistrictDesc from Master_UBI_Location_Data where AreaStatecode='" +AreastateCode + "' group by DistrictCode, DistrictDesc";
        StringBuilder resp = new StringBuilder();
        try {
            List<HashMap> list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "District Details not found";
                return null;
            }
            for (HashMap map : list) {
                resp.append(map.get("DistrictDesc")).append("|").append(map.get("DistrictCode")).append("#");
            }

            return resp.toString();

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get details";
            return null;
        }
    }
     public String getLocationSubdistrictsByDistrictCode(String districtCode) {
        String query = "select SubDistrictCode, SubDistrictDesc from Master_UBI_Location_Data where DistrictCode='" + districtCode + "' group by SubDistrictCode, SubDistrictDesc";
        StringBuilder resp = new StringBuilder();
        try {
            List<HashMap> list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Subdistrict Details not found";
                return null;
            }
            for (HashMap map : list) {
                resp.append(map.get("SubDistrictDesc")).append("|").append(map.get("SubDistrictCode")).append("#");
            }

            return resp.toString();

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get details";
            return null;
        }
    }
     
       public String getLocationVillageCodeBySubdistrictCode(String subdistrictCode,String searchValue1) {
           String query="";
           if(searchValue1!=null)
                query = "select VillageCode, VillageDesc from Master_UBI_Location_Data where DistrictCode='"+searchValue1+"' and SubDistrictCode='" + subdistrictCode + "' group by VillageCode, VillageDesc";
           else
               query = "select VillageCode, VillageDesc from Master_UBI_Location_Data where SubDistrictCode='" + subdistrictCode + "' group by VillageCode, VillageDesc";
        StringBuilder resp = new StringBuilder();
        try {
            List<HashMap> list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Village Details not found";
                return null;
            }
            for (HashMap map : list) {
                resp.append(map.get("VillageDesc")).append("|").append(map.get("VillageCode")).append("#");
            }

            return resp.toString();

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get details";
            return null;
        }
    }
    public String getLocationStateByStateDesc(String StateDesc) {
        String query = "select StateDesc from Master_UBI_Location_Data where StateDesc='" + StateDesc + "' group by StateDesc";
        StringBuilder resp = new StringBuilder();
        try {
            List<HashMap> list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "State Details not found";
                return null;
            }
            for (HashMap map : list) {
                resp.append(map.get("StateDesc")).append("|");
            }

            return resp.toString();

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get State details";
            return null;
        }
    }
    public String getLocationDistrictByDistrictDesc(String DistrictDesc,String StateDesc) {
        String query = "select DistrictDesc from Master_UBI_Location_Data where DistrictDesc='" + DistrictDesc + "' and StateDesc='" + StateDesc + "' group by DistrictDesc";
        StringBuilder resp = new StringBuilder();
        try {
            List<HashMap> list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "District Details not found";
                return null;
            }
            for (HashMap map : list) {
                resp.append(map.get("DistrictDesc")).append("|");
            }

            return resp.toString();

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get District details";
            return null;
        }
    }
    public String getLocationSubDistrictBySubDistrictDesc(String SubDistrictDesc,String DistrictDesc,String StateDesc) {
        String query = "select SubDistrictDesc from Master_UBI_Location_Data where SubDistrictDesc='" + SubDistrictDesc + "' and DistrictDesc='" + DistrictDesc + "' and StateDesc='" + StateDesc + "' group by SubDistrictDesc";
        StringBuilder resp = new StringBuilder();
        try {
            List<HashMap> list = executeRawQuery(query);
            if (list.isEmpty()) {
                query = "select SubDistrictDesc from Master_UBI_Location_Data where DistrictDesc='" + DistrictDesc + "' and StateDesc='" + StateDesc + "' group by SubDistrictDesc";
                list = executeRawQuery(query);
                if (list.isEmpty()){
                    reason = "SubDistrict Details not found";
                    return null;
                }
            }
            for (HashMap map : list) {
                resp.append(map.get("SubDistrictDesc")).append("|");
            }

            return resp.toString();

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get SubDistrict details";
            return null;
        }
    }
    public String getLocationVillageByVillageDesc(String VillageDesc,String SubDistrictDesc,String DistrictDesc,String StateDesc) {
        String query = "select VillageDesc from Master_UBI_Location_Data where VillageDesc='" + VillageDesc + "' and SubDistrictDesc='" + SubDistrictDesc + "' and DistrictDesc='" + DistrictDesc + "' and StateDesc='" + StateDesc + "' group by VillageDesc";
        StringBuilder resp = new StringBuilder();
        try {
            List<HashMap> list = executeRawQuery(query);
            if (list.isEmpty()) {
                query = "select VillageDesc from Master_UBI_Location_Data where SubDistrictDesc='" + SubDistrictDesc + "' and DistrictDesc='" + DistrictDesc + "' and StateDesc='" + StateDesc + "' group by VillageDesc";
                list = executeRawQuery(query);
                if (list.isEmpty()){
                    reason = "Village Details not found";
                    return null;
                }
            }
            for (HashMap map : list) {
                resp.append(map.get("VillageDesc")).append("|");
            }

            return resp.toString();

        } catch (Exception e) {

            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get Village details";
            return null;
        }
    }
}
