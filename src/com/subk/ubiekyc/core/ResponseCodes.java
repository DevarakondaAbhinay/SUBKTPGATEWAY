package com.subk.ubiekyc.core;

/**
 *
 * @author subashkumar.s
 */
public enum ResponseCodes {
        PARAMETER_MISSING("01", "Aadhaar Number Not Valid"),
        TERMINALID_NOTMAPPED("02", "TerminalId Not Mapped"),
        MAPPING_SERVER_ERROR("03","Mapping server Error"),
        BANK_ASSOCIATED_ERROR("04","Invalid Bank Associated");
        
        private String code;
        private String reason;
        ResponseCodes(String code, String reason){
            this.code = code;
            this.reason = reason;
        }
        
        public String getErrorCode() {
            return this.code;
        }
        public String getReason(){
            return this.reason;
        }
}
