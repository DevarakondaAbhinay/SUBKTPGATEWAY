package com.subk.encryption;
import in.gov.uidai.authentication.uid_auth_request_data._1.BioMetricType;
import in.gov.uidai.authentication.uid_auth_request_data._1.BiometricPosition;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Ramakrishna
 */
public class ProtoBuffer {

    public byte[] generateProtoBuf(byte[] fpArray) {


        DeviceCollectedAuthData.BiometricData biometric = new DeviceCollectedAuthData.BiometricData(BiometricPosition.RIGHT_THUMB, BioMetricType.FMR, fpArray);
        List<DeviceCollectedAuthData.BiometricData> biometrics = new ArrayList<DeviceCollectedAuthData.BiometricData>();
        biometrics.add(biometric);
        DeviceCollectedAuthData authData = new DeviceCollectedAuthData();
        authData.setBiometricPosition("RIGHT_THUMB");
        authData.setBiometrics(biometrics);
        in.gov.uidai.authserver.protobuf.Auth.Pid pid = PidCreator.createProtoPid(authData);
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try {
            pid.writeTo(bos);
        } catch (IOException ex) {
            ex.printStackTrace();
        }





        return bos.toByteArray();
    }
}
