package com.uniphore.base64Coder;
import com.uniphore.base64Coder.Base64Coder;

public class MasterEncoderDecoder {
private static MasterEncoderDecoder MED;
public static MasterEncoderDecoder getInstance() {
	
	if(MED==null)
		MED=new MasterEncoderDecoder();
	return MED;
	
}
	
	
private MasterEncoderDecoder() {
}
synchronized public  static String encoder(String toEncrypt)
  {
	  
	  String encode = null;
	  encode=Base64Coder.encodeString(toEncrypt);
	  return encode;
  }
  synchronized public static String decoder(String toDecrypt)
  {
	  String decode = null;
	  decode=Base64Coder.decodeString(toDecrypt);
	  return decode;
  }
  public static void main(String arg[]) {
	 // System.out.println(encoder("jahir"));
	
}

}
