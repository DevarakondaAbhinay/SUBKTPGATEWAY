package com.subk.ubiekyc.model;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author subashkumar.s
 */
@XmlRootElement(name = "EkycResponse")
public class EkycResponse {
    private long request_Id;
    private String Name;
    private String Gender;
    private String DOB;
    private String PhoneNumber;
    private String FatherName;
    private String District;
    private String SubDistrict;
    private String Street;
    private String House;
    private String PostalCode;
    private String PostOffice;
    private String State;
    private String Photo;
    private String code;
    private String ResponseCode;
    private String ResponseMsg;
    private String TransDatetime;

    /**
     * @return the Name
     */
    @XmlElement(name = "Name")
    public String getName() {
        return Name;
    }

    /**
     * @param Name the Name to set
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * @return the Gender
     */
    @XmlElement(name = "Gender")
    public String getGender() {
        return Gender;
    }

    /**
     * @param Gender the Gender to set
     */
    public void setGender(String Gender) {
        this.Gender = Gender;
    }

    /**
     * @return the DOB
     */
    @XmlElement(name = "DOB")
    public String getDOB() {
        return DOB;
    }

    /**
     * @param DOB the DOB to set
     */
    public void setDOB(String DOB) {
        this.DOB = DOB;
    }

    /**
     * @return the PhoneNumber
     */
    @XmlElement(name = "PhoneNumber")
    public String getPhoneNumber() {
        return PhoneNumber;
    }

    /**
     * @param PhoneNumber the PhoneNumber to set
     */
    public void setPhoneNumber(String PhoneNumber) {
        this.PhoneNumber = PhoneNumber;
    }

    /**
     * @return the FatherName
     */
    @XmlElement(name = "FatherName")
    public String getFatherName() {
        return FatherName;
    }

    /**
     * @param FatherName the FatherName to set
     */
    public void setFatherName(String FatherName) {
        this.FatherName = FatherName;
    }

    /**
     * @return the District
     */
    @XmlElement(name = "District")
    public String getDistrict() {
        return District;
    }

    /**
     * @param District the District to set
     */
    public void setDistrict(String District) {
        this.District = District;
    }

    /**
     * @return the SubDistrict
     */
    @XmlElement(name = "SubDistrict")
    public String getSubDistrict() {
        return SubDistrict;
    }

    /**
     * @param SubDistrict the SubDistrict to set
     */
    public void setSubDistrict(String SubDistrict) {
        this.SubDistrict = SubDistrict;
    }

    /**
     * @return the Street
     */
    @XmlElement(name = "Street")
    public String getStreet() {
        return Street;
    }

    /**
     * @param Street the Street to set
     */
    public void setStreet(String Street) {
        this.Street = Street;
    }

    /**
     * @return the House
     */
    @XmlElement(name = "House")
    public String getHouse() {
        return House;
    }

    /**
     * @param House the House to set
     */
    public void setHouse(String House) {
        this.House = House;
    }

    /**
     * @return the PostalCode
     */
    @XmlElement(name = "PostalCode")
    public String getPostalCode() {
        return PostalCode;
    }

    /**
     * @param PostalCode the PostalCode to set
     */
    public void setPostalCode(String PostalCode) {
        this.PostalCode = PostalCode;
    }

    /**
     * @return the PostOffice
     */
    @XmlElement(name = "PostOffice")
    public String getPostOffice() {
        return PostOffice;
    }

    /**
     * @param PostOffice the PostOffice to set
     */
    public void setPostOffice(String PostOffice) {
        this.PostOffice = PostOffice;
    }

    /**
     * @return the State
     */
    @XmlElement(name = "State")
    public String getState() {
        return State;
    }

    /**
     * @param State the State to set
     */
    public void setState(String State) {
        this.State = State;
    }

    /**
     * @return the Photo
     */
    @XmlElement(name = "Photo")
    public String getPhoto() {
        return Photo;
    }

    /**
     * @param Photo the Photo to set
     */
    public void setPhoto(String Photo) {
        this.Photo = Photo;
    }

    /**
     * @return the code
     */
    @XmlElement(name = "Code")
    public String getCode() {
        return code;
    }

    /**
     * @param code the code to set
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * @return the ResponseCode
     */
    @XmlElement(name = "ResponseCode")
    public String getResponseCode() {
        return ResponseCode;
    }

    /**
     * @param ResponseCode the ResponseCode to set
     */
    public void setResponseCode(String ResponseCode) {
        this.ResponseCode = ResponseCode;
    }

    /**
     * @return the ResponseMsg
     */
    @XmlElement(name = "ResponseMsg")
    public String getResponseMsg() {
        return ResponseMsg;
    }

    /**
     * @param ResponseMsg the ResponseMsg to set
     */
    public void setResponseMsg(String ResponseMsg) {
        this.ResponseMsg = ResponseMsg;
    }
    
    @XmlElement(name = "TransDatetime")
    public String getTransDatetime() {
        return TransDatetime;
    }

    public void setTransDatetime(String TransDatetime) {
        this.TransDatetime = TransDatetime;
    }

    public long getRequest_Id() {
        return request_Id;
    }

    public void setRequest_Id(long request_Id) {
        this.request_Id = request_Id;
    }

    
}
