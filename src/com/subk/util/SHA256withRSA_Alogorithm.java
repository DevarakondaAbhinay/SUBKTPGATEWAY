/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
/**
 *
 * @author suresh
 */
public class SHA256withRSA_Alogorithm {
    public String generatesign(String plainText,String privateKey) throws Exception {
		Signature privateSignature = Signature.getInstance("SHA256withRSA");
		privateSignature.initSign(getPrivateKey(privateKey));
		privateSignature.update(plainText.getBytes(StandardCharsets.UTF_8));

		byte[] signature = privateSignature.sign();

		return Base64.getEncoder().encodeToString(signature);
	}
	
	
	private PrivateKey getPrivateKey(String privateKeyString) {
		byte[] privateKeyBytes = Base64.getDecoder().decode(privateKeyString);
		try {
			KeyFactory kf = KeyFactory.getInstance("RSA");
			PrivateKey privateKeyoriginal = kf.generatePrivate(new PKCS8EncodedKeySpec(privateKeyBytes));
			PrivateKey privateKey = privateKeyoriginal;
			return privateKey;
		} catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
			e.printStackTrace();
		}
		return null;
	}
}
