package com.bytehonor.sdk.remote.resource.util;

import java.util.Objects;

import com.bytehonor.sdk.framework.lang.core.StringKit;
import com.bytehonor.sdk.framework.lang.util.KeyBuilder;
import com.bytehonor.sdk.remote.resource.constant.ResourceConstants;
import com.bytehonor.sdk.remote.resource.vo.ResourceMeta;

/**
 * 媒体资源标识、文件名与路径规则工具。
 * 
 * @author lijianqiang
 *
 */
public class ResourceKit {

    public static String urlOf(String host, String path) {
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
     * 返回 /path 格式，仅左侧斜杠
     * 
     * @param path
     * @return
     */
    public static String formatPath(String path) {
        StringKit.requireText(path, "path");
        if (path.charAt(0) != ResourceConstants.SLASH) {
        }
        path = withLeftSlash(path);
        path = clearRightSlash(path);
        return path;
    }

    public static String withLeftSlash(String text) {
        StringKit.requireText(text, "text");
        if (text.charAt(0) != ResourceConstants.SLASH) {
            text = ResourceConstants.SLASH + text;
        }
        return text;
    }

    public static String withRightSlash(String text) {
        StringKit.requireText(text, "text");
        int last = text.length() - 1;
        if (text.charAt(last) != ResourceConstants.SLASH) {
            text = text + ResourceConstants.SLASH;
        }
        return text;
    }

    public static String clearLeftSlash(String text) {
        StringKit.requireText(text, "text");
        if (text.charAt(0) == ResourceConstants.SLASH) {
            text = text.substring(1);
        }
        return text;
    }

    public static String clearRightSlash(String text) {
        StringKit.requireText(text, "text");
        int last = text.length() - 1;
        if (text.charAt(last) == ResourceConstants.SLASH) {
            text = text.substring(0, last);
        }
        return text;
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
        if (StringKit.isNotEmpty(subfix)) {
            if (subfix.charAt(0) != ResourceConstants.DOT) {
                sb.append(ResourceConstants.DOT);
            }
            sb.append(subfix);
        }
        return sb.toString();
    }

    public static String subfixOf(String url) {
        StringKit.requireText(url, "url");
        url = cleanUrl(url);
        int at = url.lastIndexOf(ResourceConstants.DOT);
        if (at < 0) {
            return "";
        }
        return url.substring(at + 1).toLowerCase();
    }

    private static String cleanUrl(String url) {
        if (StringKit.isEmpty(url)) {
            return "";
        }
        int at = url.indexOf(ResourceConstants.QUT);
        if (at > 0) {
            url = url.substring(0, at);
        }
        return url;
    }

    public static ResourceMeta metaOf(String url) {
        StringKit.requireText(url, "url");

        ResourceMeta info = new ResourceMeta();
        info.setResid(ResourceKit.residOf(url));
        info.setSubfix(ResourceKit.subfixOf(url));
        info.setName(ResourceKit.nameOf(info.getResid(), info.getSubfix()));
        return info;
    }
}
