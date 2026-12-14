package com.bytehonor.sdk.remote.resource.util;

import com.bytehonor.sdk.concept.media.constant.MediaTypeEnum;
import com.bytehonor.sdk.concept.media.constant.MediaUsageEnum;
import com.bytehonor.sdk.framework.lang.core.Tools;
import com.bytehonor.sdk.framework.lang.util.PathKit;
import com.bytehonor.sdk.remote.resource.constant.ResourceConstants;
import com.bytehonor.sdk.remote.resource.constant.ResourceHost;

/**
 * 阿里云 OSS Key 与 CDN URL 生成工具。
 * 
 * @author lijianqiang
 *
 */
public class AliyunOssUtils {

    /**
     * 不能以斜杆开头
     * 
     * @param filePath
     * @return
     */
    public static String ossKey(String filePath) {
        Tools.requireNonNull(filePath, "filePath");
        String key = PathKit.connect(ResourceConstants.ROOT_V1, filePath);
        if (key.startsWith(ResourceConstants.SPL)) {
            key = key.substring(1);
        }
        return key;
    }

    /**
     * 不能以斜杆开头
     * 
     * @param usage
     * @param type
     * @param originUrl
     * @param permanent
     * @return
     */
    public static String ossKey(String usage, String type, String originUrl, boolean permanent) {
        Tools.requireNonNull(usage, "usage");
        Tools.requireNonNull(type, "type");
        Tools.requireNonNull(originUrl, "originUrl");

        String fileName = ResourceKit.nameByUrl(originUrl);
        String fileDir = PathKit.connect(usage, type);
        String filePath = ResourceKit.fullPath(fileDir, fileName, permanent);
        return ossKey(filePath);
    }

    public static String connect(String host, String ossKey) {
        Tools.requireNonNull(host, "host");
        Tools.requireNonNull(ossKey, "ossKey");
        return PathKit.connect(host, ossKey);
    }

    public static String urlCdnImage(MediaUsageEnum usage, String originUrl, boolean permanent) {
        Tools.requireNonNull(usage, "usage");
        Tools.requireNonNull(originUrl, "originUrl");

        String ossKey = ossKey(usage.getKey(), MediaTypeEnum.IMAGE.getKey(), originUrl, permanent);
        return connect(ResourceHost.DIGIT_RES_CDN_HOST, ossKey);
    }

    public static String urlCdn(MediaUsageEnum usage, MediaTypeEnum type, String originUrl, boolean permanent) {
        Tools.requireNonNull(usage, "usage");
        Tools.requireNonNull(type, "type");
        Tools.requireNonNull(originUrl, "originUrl");

        String ossKey = ossKey(usage.getKey(), type.getKey(), originUrl, permanent);
        return connect(ResourceHost.DIGIT_RES_CDN_HOST, ossKey);
    }

    public static String urlOssImage(MediaUsageEnum usage, String originUrl, boolean permanent) {
        Tools.requireNonNull(usage, "usage");
        Tools.requireNonNull(originUrl, "originUrl");

        String ossKey = ossKey(usage.getKey(), MediaTypeEnum.IMAGE.getKey(), originUrl, permanent);
        return connect(ResourceHost.DIGIT_RES_OSS_HOST, ossKey);
    }

    public static String urlOss(MediaUsageEnum usage, MediaTypeEnum type, String originUrl, boolean permanent) {
        Tools.requireNonNull(usage, "usage");
        Tools.requireNonNull(type, "type");
        Tools.requireNonNull(originUrl, "originUrl");

        String ossKey = ossKey(usage.getKey(), type.getKey(), originUrl, permanent);
        return connect(ResourceHost.DIGIT_RES_OSS_HOST, ossKey);
    }

}
