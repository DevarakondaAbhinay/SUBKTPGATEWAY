/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.karnataka;

import com.subk.core.APIResponse;

/**
 *
 * @author suresh
 */
public interface KarnatakaAPIService {
    public APIResponse doCashWithdrawal(String aepsRequest,String karnatakaApiUrl);
}
