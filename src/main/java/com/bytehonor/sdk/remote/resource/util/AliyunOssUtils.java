package com.bytehonor.sdk.remote.resource.util;

import com.bytehonor.sdk.concept.media.constant.MediaConstants;
import com.bytehonor.sdk.concept.media.constant.MediaTypeEnum;
import com.bytehonor.sdk.concept.media.constant.MediaUsageEnum;
import com.bytehonor.sdk.framework.lang.core.Tools;
import com.bytehonor.sdk.framework.lang.util.PathKit;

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
        String key = PathKit.connect(MediaConstants.ROOT_V1, filePath);
        if (key.startsWith(MediaConstants.SPL)) {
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

        String fileName = MediaDefineUtils.nameByUrl(originUrl);
        String fileDir = PathKit.connect(usage, type);
        String filePath = MediaDefineUtils.fullPath(fileDir, fileName, permanent);
        return ossKey(filePath);
    }

    /**
     * 拼接完整 OSS 访问地址。
     *
     * @param host 访问域名
     * @param ossKey 对象键
     * @return 完整访问 URL
     */
    public static String ossUrl(String host, String ossKey) {
        Tools.requireNonNull(host, "host");
        Tools.requireNonNull(ossKey, "ossKey");
        return PathKit.connect(host, ossKey);
    }

    /**
     * 生成图片在国内 CDN 的访问地址。
     *
     * @param usage 资源用途
     * @param originUrl 原始地址
     * @param permanent 是否永久资源
     * @return CDN 地址
     */
    public static String imageCdnUrlChina(MediaUsageEnum usage, String originUrl, boolean permanent) {
        Tools.requireNonNull(usage, "usage");
        Tools.requireNonNull(originUrl, "originUrl");

        String ossKey = ossKey(usage.getKey(), MediaTypeEnum.IMAGE.getKey(), originUrl, permanent);
        return cdnUrlChina(ossKey);
    }

    /**
     * 生成指定用途和类型资源的国内 CDN 地址。
     *
     * @param usage 资源用途
     * @param type 媒体类型
     * @param originUrl 原始地址
     * @param permanent 是否永久资源
     * @return CDN 地址
     */
    public static String cdnUrlChina(MediaUsageEnum usage, MediaTypeEnum type, String originUrl, boolean permanent) {
        Tools.requireNonNull(usage, "usage");
        Tools.requireNonNull(type, "type");
        Tools.requireNonNull(originUrl, "originUrl");

        String ossKey = ossKey(usage.getKey(), type.getKey(), originUrl, permanent);
        return ossUrl(AliyunCdnUtils.chinaHost(ossKey), ossKey);
    }

    /**
     * 根据已生成的 OSS Key 获取国内 CDN 地址。
     *
     * @param ossKey 对象键
     * @return CDN 地址
     */
    public static String cdnUrlChina(String ossKey) {
        Tools.requireNonNull(ossKey, "ossKey");
        return ossUrl(AliyunCdnUtils.chinaHost(ossKey), ossKey);
    }

//    public static String cdnUrlGlobal(String ossKey) {
//        Tools.requireNonNull(ossKey, "ossKey");
//        return ossUrl(AliyunCdnUtils.globalHost(ossKey), ossKey);
//    }
}
