package com.bytehonor.sdk.remote.resource.util;

import com.bytehonor.sdk.framework.lang.core.StringKit;
import com.bytehonor.sdk.framework.lang.util.PathKit;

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
        return PathKit.clearLeftSlash(filePath);
    }

}
