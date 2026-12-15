package com.bytehonor.sdk.remote.resource.util;

import com.bytehonor.sdk.remote.resource.constant.ResourceHost;

public final class AliyunAmerica {

    public static String urlCdn(String path) {
        return ResourceKit.urlOf(ResourceHost.BYTEHONOR_VPN_CDN_HOST, path);
    }
    
    public static String urlOss(String path) { 
        return ResourceKit.urlOf(ResourceHost.BYTEHONOR_VPN_OSS_HOST, path);
    }
    
}
