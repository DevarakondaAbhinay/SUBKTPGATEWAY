/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.uniphore.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;

/**
 *
 * @author c003
 */
public class Alert_Messages_Dao {

    public Connection getConnetion() throws SQLException, ClassNotFoundException {
            ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources//uniphoreResource");
            Class.forName(rb.getString("DRIVER"));
            Connection con = DriverManager.getConnection(rb.getString("url"));
            return con;
    }

    public void closeConnection(Connection con) throws SQLException {
        con.close();
    }

    public String dummyResponse() {
       // return null;
        return "Message 1; Regards Subk Team|Message 2; Regards Subk Team|Message 3; Regards Subk Team|Message 4; Regards Subk Team";
    }

    public String getMessages(String bcoMobile) throws SQLException {
        Connection con = null;
        CallableStatement callable = null;
        Alert_Messages_Dao obj = new Alert_Messages_Dao();
        String megs=null;

        try {
            con = obj.getConnetion();
            System.out.println("the mobile number is "+bcoMobile);
            callable = con.prepareCall("{ call Pro_GetBCSA_AlertsMsg(?,?)}");
            callable.setString(1, bcoMobile);
            callable.registerOutParameter(2, java.sql.Types.VARCHAR);
            callable.executeUpdate();
            megs=callable.getString(2);
        } catch (Exception e) {
            System.out.println(e);
            return null;
        } finally {
            obj.closeConnection(con);
        }
        return megs;
    }
}
