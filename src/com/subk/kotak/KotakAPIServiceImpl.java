/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.kotak;

import com.subk.core.APIResponse;
import com.subk.util.HttpConnection;

/**
 *
 * @author suresh
 */
public class KotakAPIServiceImpl implements KotakAPIService{
    
    HttpConnection httpConnection=null;

    public KotakAPIServiceImpl() {
        httpConnection=new HttpConnection();
    }
    @Override
    public APIResponse doCashWithdrawal(String aepsRequest,String kotakApiUrl){
        APIResponse apiResponse=httpConnection.httpsPostRequest(kotakApiUrl, aepsRequest);
        return apiResponse;
    }
}
