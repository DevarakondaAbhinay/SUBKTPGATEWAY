/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.mail;

import com.uniphore.log.Log;
import org.apache.log4j.Logger;

public class MailSender {

    Logger logger = new Log().getLogger(MailSender.class);

    public void sendNonwalletReplenishmentMail(String bcoId, String bcoName, String areaName, String cityName, String Amount, String depositDate, String bankName, String fsId, String fsName) throws Exception {
        String depositMode = "Cash";
        String filePath = "com.uniphore.Resources/nonwallet-mail-config";
        logger.info("config filePath:" + filePath);
        MailConfigProperties props = new MailConfigProperties(filePath);
        String mailFrom = props.getMailFrom();
        logger.info("mailFrom:" + mailFrom);
        String mailsCC = props.getMailsCC();
        logger.info("mailsCC:" + mailsCC);
        String mailsTo = props.getMailsTo();
        logger.info("mailsTo:" + mailsTo);
        String password = props.getMailPassword();
//        logger.info("mailsCC:"+mailsCC);
        String smtpHost = props.getSmtpHost();
        logger.info("smtpHost:" + smtpHost);
        String mailHost = props.getMailHost();
        logger.info("mailHost:" + mailHost);

        String subject = getReplenishmentSubject(bcoId, bcoName, Amount);
        logger.info("subject:" + subject);
        String body = getReplenishmentBody(bcoId, bcoName, areaName, cityName, bankName, Amount, depositDate, depositMode, fsId, fsName);
        logger.info("body:" + body);
        Mail mail = new Mail();
        mail.prepareMail(mailHost, smtpHost, mailsTo, mailsCC, mailFrom, subject, body);
//        mail.addAttachment(attachmentFile.getAbsolutePath(), attachmentFile.getName());
        mail.sendMail(smtpHost, mailFrom, password);
    }

    private  String getReplenishmentSubject(String bcoId, String bcoName, String replenishmentAmount) {
        return "Float Replenishment of BCSA ID:" + bcoId + " BCSA Name:" + bcoName + " amount:" + replenishmentAmount + "/-";
    }

    private  String getReplenishmentBody(String bcoId, String bcoName, String areaName, String cityName, String bankName, String Amount, String depositDate, String depositMode, String fsId, String fsName) {


        String temp = "<html><style type='text/css'>table.gridtable {font-family: verdana,arial,sans-serif;font-size:11px;color:#333333;border-width: 1px;border-color: #666666;border-collapse: collapse;}table.gridtable th {border-width: 1px;padding: 8px;border-style: solid;border-color: #666666;background-color: #dedede;}table.gridtable td {border-width: 1px;padding: 8px;border-style: solid;border-color: #666666;background-color: #ffffff;}</style>Dear Float Team,<br><br>With refer to above subject, kindly request you to replenish the float as per following table and attachment <br><br><table class='gridtable'><tr><th>Sl. No.</th><th>Particulars</th><th>Details</th></tr><tr>";
        temp += "<td>1</td><td>BCSA ID </td><td>" + bcoId + "</td>";
        temp += "</tr><tr><td>2</td><td>BCSA Name</td><td>" + bcoName + "</td>";
        temp += "</tr><tr><td>3</td><td>Area Name &City Name</td><td>" + areaName + "," + cityName + "</td>";
        temp += "</tr><tr><td>4</td><td>Bank associated with</td><td>" + bankName + "</td>";
        temp += "</tr><tr><td>6</td><td>Initial/Replenish Float Amount (Rs.)</td><td>" + Amount + "/-</td>";
        temp += "</tr><tr><td>7</td><td>Deposit Date </td><td>" + depositDate + "</td>";
        temp += "</tr><tr><td>8</td><td>Mode of Deposit </td><td>" + depositMode + "</td>";
        temp += "</tr><tr><td>9</td><td>Field Staff Emp. ID & Name </td><td>" + fsId + "," + fsName + "</td>";
        temp += "</tr></table><br>"
                + "<br><br>Please do the needful.<br><br>Regards,<br>Emp Name: " + fsName + "<br>Emp ID: " + fsId + "<br><br><br><i>This is auto generated mail no need to sign. </i></html>";
//                      + "<br><br>Please do the needful.<br><br>Regards,<br>Production Support<br><br><br><i>This is auto generated mail no need to sign. </i></html>";

        logger.info("ReplenishmentBody:" + temp);
        return temp;
    }

    public static void main(String ar[]) throws Exception {

        MailSender mailSender = new MailSender();
        mailSender.sendNonwalletReplenishmentMail("99999951", "Ramakrishna", "Hyderabad", "koti", "250", "08/04/2015", "RBL Remittance", "123", "Murali");


    }
}
