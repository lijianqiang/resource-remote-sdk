package com.bytehonor.sdk.remote.resource.util;

import java.util.ArrayList;
import java.util.List;

import com.bytehonor.sdk.framework.lang.core.StringKit;

/**
 * 
 * <pre>
 * 20220527版
 * 
 * 国内 CDN 域名路由工具，源站为 bytehonor-res。
 * </pre>
 * 
 * @author lijianqiang
 *
 */
@Deprecated
public class AliyunCdnUtils {

    private static final int MAX = 16;

    private static final List<String> CHINA_CDN_HOSTS;

    private static final int CHINA_CDN_SIZE;

    static {
        CHINA_CDN_HOSTS = new ArrayList<String>();
        CHINA_CDN_HOSTS.add("https://cn1.digitcdn.com");
        CHINA_CDN_HOSTS.add("https://cn2.digitcdn.com");
        CHINA_CDN_SIZE = CHINA_CDN_HOSTS.size();
    }

    /**
     * 根据输入字符串稳定选择国内 CDN 域名。
     *
     * @param whatever 任意字符串
     * @return CDN 域名
     */
    public static String chinaHost(String whatever) {
        if (StringKit.isEmpty(whatever)) {
            return CHINA_CDN_HOSTS.get(0);
        }
        int length = whatever.length();
        if (length > MAX) {
            length = MAX;
        }
        int last = whatever.charAt(length - 1);
        return CHINA_CDN_HOSTS.get(last % CHINA_CDN_SIZE);
    }
}
