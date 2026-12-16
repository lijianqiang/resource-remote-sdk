package com.bytehonor.sdk.remote.resource.util;

import com.bytehonor.sdk.framework.lang.core.StringKit;

/**
 * 阿里云 OSS Key 工具。
 * 
 * @author lijianqiang
 *
 */
public class AliyunOssKit {

    /**
     * 不能以斜杆开头
     * 
     * @param filePath
     * @return
     */
    public static String formatOssKey(String filePath) {
        StringKit.requireText(filePath, "filePath");
        return ResourceKit.clearLeftSlash(filePath);
    }

}
