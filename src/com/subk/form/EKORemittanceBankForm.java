/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author Ramakrishna
 */
public class EKORemittanceBankForm {

    private Long allowedChannel;
    private String name;
    private Long service;
    private Long ifscStatus;
    private Long isVerificationAvailable;
    private String code;

    public Long getAllowedChannel() {
        return allowedChannel;
    }

    public void setAllowedChannel(Long allowedChannel) {
        this.allowedChannel = allowedChannel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getService() {
        return service;
    }

    public void setService(Long service) {
        this.service = service;
    }

    public Long getIfscStatus() {
        return ifscStatus;
    }

    public void setIfscStatus(Long ifscStatus) {
        this.ifscStatus = ifscStatus;
    }

    public Long getIsVerificationAvailable() {
        return isVerificationAvailable;
    }

    public void setIsVerificationAvailable(Long isVerificationAvailable) {
        this.isVerificationAvailable = isVerificationAvailable;
    }

   

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
