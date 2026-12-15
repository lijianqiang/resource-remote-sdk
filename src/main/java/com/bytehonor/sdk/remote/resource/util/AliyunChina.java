package com.bytehonor.sdk.remote.resource.util;

import com.bytehonor.sdk.remote.resource.constant.ResourceHost;

public final class AliyunChina {

    public static String urlCdn(String path) {
        return ResourceKit.urlOf(ResourceHost.DIGITCDN_RES_CDN_HOST, path);
    }
    
    public static String urlOss(String path) { 
        return ResourceKit.urlOf(ResourceHost.DIGITCDN_RES_OSS_HOST, path);
    }
}
