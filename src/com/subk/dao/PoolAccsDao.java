/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.PoolAccountsBanks;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.apache.log4j.Logger;

/**
 *
 * @author kalpana
 */
public class PoolAccsDao extends DatabaseDao {

    private final Logger logger = Logger.getLogger(PoolAccsDao.class);

    public List<PoolAccountsBanks> getPoolAccountNum() {
        Connection con = null;
        PreparedStatement pstmt = null;
        List<PoolAccountsBanks> poolAccountsBanksList = new ArrayList<>();
        try {

            String query = "SELECT Bank_ShortName,Account_Number FROM Master_Subk_PoolAccounts";
            con = getConnection1();

            pstmt = con.prepareStatement(query);

            ResultSet rest = pstmt.executeQuery();
            while (rest.next()) {
                PoolAccountsBanks poolAccountsBanks = new PoolAccountsBanks();
                poolAccountsBanks.setPlainAccNum(rest.getString("Bank_ShortName") + "-" + rest.getString("Account_Number"));
//                String maskedAccNum = new StringBuilder(rest.getString("Account_Number"))
//                        .replace(0, rest.getString("Account_Number").length() - 4,
//                                new String(new char[rest.getString("Account_Number").length() - 4]).replace("\0", "X"))
//                        .toString();
                String plainAccountNumber = rest.getString("Account_Number");
                String maskedAccNum = "XXXXXXXX" + plainAccountNumber.substring(plainAccountNumber.length() - 4, plainAccountNumber.length());
                poolAccountsBanks.setMaskedAccNum(rest.getString("Bank_ShortName") + "-" + maskedAccNum);
                poolAccountsBanksList.add(poolAccountsBanks);
            }
            logger.info("poolAccountsBanksList is::::::" + poolAccountsBanksList);
        } catch (Exception e) {
            logger.info("Exception:" + e.getMessage());
            e.printStackTrace();
            return null;
        }
        return poolAccountsBanksList;
    }

}
