package com.bytehonor.sdk.remote.resource.util;

import com.bytehonor.sdk.framework.lang.core.StringKit;
import com.bytehonor.sdk.framework.lang.core.Tools;
import com.bytehonor.sdk.remote.resource.constant.ResourceConstants;
import com.bytehonor.sdk.remote.resource.vo.StoreRule;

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
     * @param text
     * @return
     */
    private static String formatOssKey(String text) {
        StringKit.requireText(text, "text");
        return ResourceKit.clearLeftSlash(text);
    }

    /**
     * OSS的KEY规则： {tmp}/{path}/{name}
     * 
     * 无斜杠开头
     * 
     * @param rule
     * @return
     */
    public static String buildOssKey(StoreRule rule) {
        String ossPath = buildOssPath(rule);
        return formatOssKey(ossPath);
    }

    /**
     * 路径规则： /{tmp}/{path}/{name}
     * 
     * 斜杠开头
     * 
     * @param rule
     * @return
     */
    private static String buildOssPath(StoreRule rule) {
        Tools.requireNonNull(rule, "rule"); // 不能为空

        String fullPath = ResourceKit.pathOf(rule.getStorePath(), rule.getStoreName());
        if (rule.isPermanent() == false) {
            fullPath = ResourceKit.pathOf(ResourceConstants.TEMP_DIR, fullPath);
        }
        return fullPath;
    }

//    /**
//     * 不能以斜杆开头
//     * 
//     * @param usage
//     * @param type
//     * @param originUrl
//     * @param permanent
//     * @return
//     */
//    public static String ossKey(String usage, String type, String originUrl, boolean permanent) {
//        Tools.requireNonNull(usage, "usage");
//        Tools.requireNonNull(type, "type");
//        Tools.requireNonNull(originUrl, "originUrl");
//
//        String fileName = ResourceKit.nameByUrl(originUrl);
//        String fileDir = PathKit.connect(usage, type);
//        StoreRule rule = StoreRule.of(fileDir, fileName, permanent);
//        return formatOssKey(buildOssPath(rule));
//    }
//
//    public static String urlCdnImage(MediaUsageEnum usage, String originUrl, boolean permanent) {
//        Tools.requireNonNull(usage, "usage");
//        Tools.requireNonNull(originUrl, "originUrl");
//
//        String ossKey = ossKey(usage.getKey(), MediaTypeEnum.IMAGE.getKey(), originUrl, permanent);
//        return ResourceKit.pathOf(ResourceHost.DIGITCDN_RES_CDN_HOST, ossKey);
//    }
//
//    public static String urlCdn(MediaUsageEnum usage, MediaTypeEnum type, String originUrl, boolean permanent) {
//        Tools.requireNonNull(usage, "usage");
//        Tools.requireNonNull(type, "type");
//        Tools.requireNonNull(originUrl, "originUrl");
//
//        String ossKey = ossKey(usage.getKey(), type.getKey(), originUrl, permanent);
//        return ResourceKit.pathOf(ResourceHost.DIGITCDN_RES_CDN_HOST, ossKey);
//    }
//
//    public static String urlOssImage(MediaUsageEnum usage, String originUrl, boolean permanent) {
//        Tools.requireNonNull(usage, "usage");
//        Tools.requireNonNull(originUrl, "originUrl");
//
//        String ossKey = ossKey(usage.getKey(), MediaTypeEnum.IMAGE.getKey(), originUrl, permanent);
//        return ResourceKit.pathOf(ResourceHost.DIGITCDN_RES_OSS_HOST, ossKey);
//    }
//
//    public static String urlOss(MediaUsageEnum usage, MediaTypeEnum type, String originUrl, boolean permanent) {
//        Tools.requireNonNull(usage, "usage");
//        Tools.requireNonNull(type, "type");
//        Tools.requireNonNull(originUrl, "originUrl");
//
//        String ossKey = ossKey(usage.getKey(), type.getKey(), originUrl, permanent);
//        return ResourceKit.pathOf(ResourceHost.DIGITCDN_RES_OSS_HOST, ossKey);
//    }

}
