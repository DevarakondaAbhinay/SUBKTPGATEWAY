/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

import com.subk.form.PaypointMTBankForm;
import com.subk.form.PaypointMTBenificiaryForm;
import com.subk.form.PaypointMTForm;
import com.subk.form.PaypointMTIFSCForm;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 *
 * @author Ramakrishna
 */
public class PaypointMTParser {

    public PaypointMTForm parseBenificiaryList(InputStream is) throws Exception {
        System.out.println("inside parse by dom");

//        if (xml == null) {
//            return null;
//        }
//        xml = xml.trim();
//        ByteArrayInputStream bis = new ByteArrayInputStream(xml.getBytes());

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

        // System.out.println("inside parse by dom 1");
        //Using factory get an instance of document builder
        DocumentBuilder db = dbf.newDocumentBuilder();
        //parse using builder to get DOM representation of the XML file
        Document doc = db.parse(is);
        Element element = doc.getDocumentElement();

        PaypointMTForm pForm = new PaypointMTForm();

        try {
            String status = element.getElementsByTagName("Status").item(0).getTextContent();
            pForm.setStatus(status);
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            String errorNo = element.getElementsByTagName("ErrorNo").item(0).getTextContent();
            pForm.setErrorNo(errorNo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            String errorDesc = element.getElementsByTagName("ErrorDesc").item(0).getTextContent();
            pForm.setErrorDesc(errorDesc);
        } catch (Exception e) {
            e.printStackTrace();
        }


        NodeList nlist = element.getElementsByTagName("Beneficiary");
        if (nlist != null && nlist.getLength() > 0) {
            ArrayList<PaypointMTBenificiaryForm> benList = new ArrayList<PaypointMTBenificiaryForm>();
            for (int i = 0; i < nlist.getLength(); i++) {
                PaypointMTBenificiaryForm bForm = new PaypointMTBenificiaryForm();
                Element el = (Element) nlist.item(i);


                try {
                    String benName = el.getElementsByTagName("BeneficiaryName").item(0).getTextContent();
                    bForm.setBenName(benName);
                } catch (Exception e) {
                }

                 try {
                    String benMobile = el.getElementsByTagName("BeneficiaryMobile").item(0).getTextContent();
                    bForm.setBenMobile(benMobile);
                } catch (Exception e) {
                }
                 
                try {
                    String bankName = el.getElementsByTagName("BeneficiaryBankName").item(0).getTextContent();
                    bForm.setBenBankName(bankName);
                } catch (Exception e) {
                }

                try {
                    String acNo = el.getElementsByTagName("BeneficiaryBankAccNo").item(0).getTextContent();
                    bForm.setBenBankAccNo(acNo);
                } catch (Exception e) {
                }

                try {
                    String ifscCode = el.getElementsByTagName("BeneficiaryIFSCCode").item(0).getTextContent();
                    bForm.setBenIFSCCode(ifscCode);
                } catch (Exception e) {
                }

                try {
                    String branchName = el.getElementsByTagName("BeneficiaryBranchName").item(0).getTextContent();
                    bForm.setBenBranchName(branchName);
                } catch (Exception e) {
                }

                try {
                    String benStatus = el.getElementsByTagName("BeneficiaryStatus").item(0).getTextContent();
                    bForm.setBenStatus(benStatus);
                } catch (Exception e) {
                }
                benList.add(bForm);
            }
            pForm.setBenificiaryList(benList);
        }
        return pForm;
    }

    public PaypointMTForm parseBanksList(InputStream is) throws Exception {
        System.out.println("inside parse by dom");

//        if (xml == null) {
//            return null;
//        }
//        xml = xml.trim();
//        ByteArrayInputStream bis = new ByteArrayInputStream(xml.getBytes());

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

        // System.out.println("inside parse by dom 1");
        //Using factory get an instance of document builder
        DocumentBuilder db = dbf.newDocumentBuilder();
        //parse using builder to get DOM representation of the XML file
        Document doc = db.parse(is);
        Element element = doc.getDocumentElement();

        PaypointMTForm pForm = new PaypointMTForm();

        try {
            String status = element.getElementsByTagName("Status").item(0).getTextContent();
            pForm.setStatus(status);
        } catch (Exception e) {
//            e.printStackTrace();
            
        }

        try {
            String errorNo = element.getElementsByTagName("ErrorNo").item(0).getTextContent();
            pForm.setErrorNo(errorNo);
        } catch (Exception e) {
//            e.printStackTrace();
        }

        try {
            String errorDesc = element.getElementsByTagName("ErrorDesc").item(0).getTextContent();
            pForm.setErrorDesc(errorDesc);
        } catch (Exception e) {
//            e.printStackTrace();
        }


        NodeList nlist = element.getElementsByTagName("Bank");
        if (nlist != null && nlist.getLength() > 0) {
            ArrayList<PaypointMTBankForm> bankList = new ArrayList<PaypointMTBankForm>();
            for (int i = 0; i < nlist.getLength(); i++) {
                PaypointMTBankForm bForm = new PaypointMTBankForm();
                Element el = (Element) nlist.item(i);


                try {
                    String bankName = el.getElementsByTagName("BankName").item(0).getTextContent();
                    bForm.setBankName(bankName);
                } catch (Exception e) {
                }

                try {
                    String neftCharge = el.getElementsByTagName("NEFTCharges").item(0).getTextContent();
                    bForm.setNeftCharge(neftCharge);
                } catch (Exception e) {
                }

                try {
                    String serviceTax = el.getElementsByTagName("ServiceTaxPer").item(0).getTextContent();
                    bForm.setServiceTaxPer(serviceTax);
                } catch (Exception e) {
                }


                bankList.add(bForm);
            }
            pForm.setBankList(bankList);
        }
        return pForm;
    }

    public PaypointMTForm parseIFSCCode(InputStream is) throws Exception {
        System.out.println("inside parse by dom");

//        if (xml == null) {
//            return null;
//        }
//        xml = xml.trim();
//        ByteArrayInputStream bis = new ByteArrayInputStream(xml.getBytes());

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

        // System.out.println("inside parse by dom 1");
        //Using factory get an instance of document builder
        DocumentBuilder db = dbf.newDocumentBuilder();
        //parse using builder to get DOM representation of the XML file
        Document doc = db.parse(is);
        Element element = doc.getDocumentElement();

        PaypointMTForm pForm = new PaypointMTForm();

        try {
            String status = element.getElementsByTagName("Status").item(0).getTextContent();
            pForm.setStatus(status);
        } catch (Exception e) {
//            e.printStackTrace();
        }

        try {
            String errorNo = element.getElementsByTagName("ErrorNo").item(0).getTextContent();
            pForm.setErrorNo(errorNo);
        } catch (Exception e) {
//            e.printStackTrace();
        }

        try {
            String errorDesc = element.getElementsByTagName("ErrorDesc").item(0).getTextContent();
            pForm.setErrorDesc(errorDesc);
        } catch (Exception e) {
//            e.printStackTrace();
        }


        NodeList nlist = element.getElementsByTagName("IFSC");
        if (nlist != null && nlist.getLength() > 0) {
            ArrayList<PaypointMTIFSCForm> ifscList = new ArrayList<PaypointMTIFSCForm>();
            for (int i = 0; i < nlist.getLength(); i++) {
                PaypointMTIFSCForm bForm = new PaypointMTIFSCForm();
                Element el = (Element) nlist.item(i);


                try {
                    String ifscCode = el.getElementsByTagName("IFSCCode").item(0).getTextContent();
                    bForm.setIfscCode(ifscCode);
                } catch (Exception e) {
                }

                try {
                    String bankName = el.getElementsByTagName("BankName").item(0).getTextContent();
                    bForm.setBankName(bankName);
                } catch (Exception e) {
                }

                try {
                    String serviceTax = el.getElementsByTagName("BranchName").item(0).getTextContent();
                    bForm.setBranchName(serviceTax);
                } catch (Exception e) {
                }

                try {
                    String city = el.getElementsByTagName("City").item(0).getTextContent();
                    bForm.setCity(city);
                } catch (Exception e) {
                }

                try {
                    String district = el.getElementsByTagName("District").item(0).getTextContent();
                    bForm.setDistrict(district);
                } catch (Exception e) {
                }

                try {
                    String state = el.getElementsByTagName("State").item(0).getTextContent();
                    bForm.setState(state);
                } catch (Exception e) {
                }

                ifscList.add(bForm);
            }
            pForm.setIfscList(ifscList);
        }
        return pForm;
    }
}
