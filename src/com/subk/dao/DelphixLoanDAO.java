package com.subk.dao;

import com.uniphore.util.ResourceBundleObject;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;
import org.apache.struts.util.MessageResources;
/**
 *
 * @author subashkumar.s
 */
public class DelphixLoanDAO{
    protected Connection con;
    protected ResultSet rs;
    protected CallableStatement cstmt;
    
    protected Logger log = Logger.getLogger(DelphixLoanDAO.class);

    public DelphixLoanDAO()throws Exception{
        initDAO();
    }
    public void initDAO()throws Exception{
//        log.info("Preparing to Stablish the Connection to Delphix.....");
//        try{
           ResourceBundle rb= ResourceBundleObject.getInstance();
            String driver = rb.getString("delphixDriver");
            String url = rb.getString("delphixUrl");
            String user = rb.getString("delphixUser");
            String pwd = rb.getString("delphixPwd");
            log.info("url : "+url);
            log.info("user : "+user);
            Class.forName(driver);
            DriverManager.setLoginTimeout(20);
            con = DriverManager.getConnection(url,user,pwd);
            log.info("Delphix Connection stablished successfully.");
//        }catch(Exception e){
//            log.error("err during stablishing the connection to Delphix : "+e.getMessage());
//        }
    }
    public void closeConnections(){
        try {
            if(cstmt!=null)
                cstmt.close();
        } catch (SQLException ex) {
            log.error("Exception while closing rs "+ex.getMessage());
        }
        try {
            if(rs!=null)
                rs.close();
        } catch (SQLException ex) {
            log.error("Exception while closing rs "+ex.getMessage());
        }
        try {
            if(con!=null)
                con.close();
        } catch (SQLException ex) {
            log.error("Exception while closing con "+ex.getMessage());
        }
    }
    public static void main(String args[]){
        try {
            new DelphixLoanDAO();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }
}