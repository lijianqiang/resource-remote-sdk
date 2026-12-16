package com.bytehonor.sdk.remote.resource.util;

import java.util.Objects;

import com.bytehonor.sdk.framework.lang.core.StringKit;
import com.bytehonor.sdk.framework.lang.util.KeyBuilder;
import com.bytehonor.sdk.remote.resource.constant.ResourceConstants;

/**
 * 媒体资源标识、文件名与路径规则工具。
 * 
 * @author lijianqiang
 *
 */
public class ResourceKit {

    public static String urlOf(String host, String path) {
        StringKit.requireText(host, "host");
        StringKit.requireText(path, "path");
        return clearRightSlash(host) + withLeftSlash(path);
    }
    
    public static String pathOf(String path1, String path2) {
        StringKit.requireText(path1, "path1");
        StringKit.requireText(path2, "path2");

        return formatPath(path1) + formatPath(path2);
    }

    public static String pathWith(String... paths) {
        Objects.requireNonNull(paths, "paths");

        StringBuilder sb = new StringBuilder();
        for (String path : paths) {
            if (StringKit.isBlank(path)) {
                continue;
            }
            sb.append(formatPath(path));
        }
        return sb.toString();
    }

    /**
     * 返回 /path 格式，仅保留左侧一个斜杠，并去除首尾多余斜杠。
     * 
     * @param path
     * @return
     */
    public static String formatPath(String path) {
        StringKit.requireText(path, "path");
        path = clearLeftSlash(path);
        if (path.isEmpty()) {
            return "";
        }
        path = clearRightSlash(path);
        return withLeftSlash(path);
    }

    /**
     * 保证以单个斜杠开头，多余的前导斜杠会被合并。
     *
     * @param text
     * @return
     */
    public static String withLeftSlash(String text) {
        StringKit.requireText(text, "text");
        int i = 0;
        int length = text.length();
        while (i < length && text.charAt(i) == ResourceConstants.SLASH) {
            i++;
        }
        return ResourceConstants.SLASH + text.substring(i);
    }

    /**
     * 保证以单个斜杠结尾，多余的尾部斜杠会被合并。
     *
     * @param text
     * @return
     */
    public static String withRightSlash(String text) {
        StringKit.requireText(text, "text");
        int end = text.length();
        while (end > 0 && text.charAt(end - 1) == ResourceConstants.SLASH) {
            end--;
        }
        return text.substring(0, end) + ResourceConstants.SLASH;
    }

    /**
     * 去除所有前导斜杠。
     *
     * @param text
     * @return
     */
    public static String clearLeftSlash(String text) {
        StringKit.requireText(text, "text");
        int i = 0;
        int length = text.length();
        while (i < length && text.charAt(i) == ResourceConstants.SLASH) {
            i++;
        }
        return text.substring(i);
    }

    /**
     * 去除所有尾部斜杠。
     *
     * @param text
     * @return
     */
    public static String clearRightSlash(String text) {
        StringKit.requireText(text, "text");
        int end = text.length();
        while (end > 0 && text.charAt(end - 1) == ResourceConstants.SLASH) {
            end--;
        }
        return text.substring(0, end);
    }

    /**
     * 根据 URL 生成资源唯一标识 resid。
     *
     * @param url 原始 URL
     * @return 资源标识
     */
    public static String residOf(String url) {
        StringKit.requireText(url, "url");
        url = cleanUrl(url);
        return KeyBuilder.md5(url.length(), url);
    }

    /**
     * 根据 resid 与后缀生成资源文件名。
     *
     * @param resid  资源标识
     * @param subfix 文件后缀
     * @return 文件名
     */
    public static String nameOf(String resid, String subfix) {
        StringKit.requireText(resid, "resid");

        StringBuilder sb = new StringBuilder().append(resid);
        if (StringKit.isNotBlank(subfix)) {
            if (subfix.charAt(0) != ResourceConstants.DOT) {
                sb.append(ResourceConstants.DOT);
            }
            sb.append(subfix);
        }
        return sb.toString();
    }

    /**
     * 提取 URL 路径部分的后缀（小写，不含点号）。
     * 仅解析路径最后一段，避免把主机名或目录名中的点误判为后缀。
     *
     * @param url 原始 URL
     * @return 文件后缀，无后缀时返回空串
     */
    public static String subfixOf(String url) {
        StringKit.requireText(url, "url");
        String path = pathOfUrl(cleanUrl(url));
        int dot = path.lastIndexOf(ResourceConstants.DOT);
        int slash = path.lastIndexOf(ResourceConstants.SLASH);
        if (dot < 0 || dot <= slash) {
            return "";
        }
        return path.substring(dot + 1).toLowerCase();
    }

    /**
     * 去掉 URL 的查询串（?）与片段（#）。
     */
    private static String cleanUrl(String url) {
        if (StringKit.isEmpty(url)) {
            return "";
        }
        int end = url.length();
        int question = url.indexOf(ResourceConstants.QUT);
        if (question >= 0 && question < end) {
            end = question;
        }
        int hash = url.indexOf(ResourceConstants.HASH);
        if (hash >= 0 && hash < end) {
            end = hash;
        }
        return url.substring(0, end);
    }

    /**
     * 从 URL 中取路径部分；无协议/主机的相对路径原样返回。
     */
    private static String pathOfUrl(String url) {
        int hostStart;
        int scheme = url.indexOf("://");
        if (scheme >= 0) {
            hostStart = scheme + 3;
        } else if (url.startsWith("//")) {
            hostStart = 2;
        } else {
            return url;
        }
        int slash = url.indexOf(ResourceConstants.SLASH, hostStart);
        if (slash < 0) {
            return "";
        }
        return url.substring(slash);
    }
}
