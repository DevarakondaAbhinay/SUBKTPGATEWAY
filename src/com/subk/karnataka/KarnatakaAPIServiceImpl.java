/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.karnataka;

import com.subk.core.APIResponse;
import com.subk.util.HttpConnection;

/**
 *
 * @author suresh
 */
public class KarnatakaAPIServiceImpl implements KarnatakaAPIService{
    HttpConnection httpConnection=null;

    public KarnatakaAPIServiceImpl() {
        httpConnection=new HttpConnection();
    }
    @Override
    public APIResponse doCashWithdrawal(String aepsRequest,String karnatakaApiUrl){
        APIResponse apiResponse=httpConnection.httpsPostRequest(karnatakaApiUrl, aepsRequest);
        return apiResponse;
    }
}
