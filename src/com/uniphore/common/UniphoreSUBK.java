package com.uniphore.common;

import java.util.ResourceBundle;

public class UniphoreSUBK {
    private String username = null;
    private String password = null;
 
    private String MSG = null;
    private String encrypted = null;

    public String getEncrypted() {
        return encrypted;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }
    
  

    public UniphoreSUBK() {
        try {
        	//com/uniphore/Resources
            //ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.resources/uniphore");
            ResourceBundle rb = ResourceBundle.getBundle("com/uniphore/Resources/uniphoreResource");
            username = rb.getString("UID");
            password = rb.getString("PID");
            MSG = rb.getString("AID");
            encrypted = encrypt(MSG);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public String getMSG() {
		return MSG;
	}

	public void setMSG(String msg) {
		MSG = msg;
	}

	private String encrypt(String msg) {
        String encrypt = "";
        try {
            for (int i = 0; i < msg.length(); i++) {
                char ch = msg.charAt(i);
                if (ch >= 'A' && ch <= 'Z') {
                    char ec = (char) (((int) 'Z' - (int) ch) + (char) 'A');
                    encrypt = encrypt + ec;
                } else if (ch >= 'a' && ch <= 'z') {
                    char ec = (char) (((int) 'z' - (int) ch) + (char) 'a');
                    encrypt = encrypt + ec;
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return encrypt;
    }
  /*  public static void main(String[] args) {
        UniphoreSUBK uni = new UniphoreSUBK();
        System.out.println(uni.username);
        System.out.println(uni.password);
        System.out.println(uni.getEncrypted());
    }*/
}