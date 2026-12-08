/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.rbl;

import com.google.gson.Gson;
import com.subk.core.APIResponse;
import com.subk.rbl.AEPSResponse;
import com.subk.util.HttpConnection;

/**
 *
 * @author suresh
 */
public class RblAPIServiceImpl implements RblAPIService{
    
    HttpConnection httpConnection=null;

    public RblAPIServiceImpl() {
        httpConnection=new HttpConnection();
    }
    
    public APIResponse doAEPSTransaction(String aepsRequest,String rblApiUrl){
        APIResponse apiResponse=httpConnection.httpsPostRequest(rblApiUrl, aepsRequest);
	return apiResponse;
    }
}
