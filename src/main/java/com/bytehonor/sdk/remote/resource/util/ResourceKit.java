package com.bytehonor.sdk.remote.resource.util;

import java.util.Objects;

import com.bytehonor.sdk.framework.lang.core.StringKit;
import com.bytehonor.sdk.framework.lang.core.Tools;
import com.bytehonor.sdk.framework.lang.util.MD5Kit;
import com.bytehonor.sdk.framework.lang.util.PathKit;
import com.bytehonor.sdk.remote.resource.constant.ResourceConstants;

/**
 * 媒体资源标识、文件名与路径规则工具。
 * 
 * @author lijianqiang
 *
 */
public class ResourceKit {

    public static String connect(String path1, String path2) {
        Objects.requireNonNull(path1, "path1");
        Objects.requireNonNull(path2, "path2");

        return formatPath(path1) + formatPath(path2);
    }

    public static String connects(String... paths) {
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
    private static String formatPath(String path) {
        Objects.requireNonNull(path, "path");
        if (path.startsWith(ResourceConstants.SPL) == false) {
            path = ResourceConstants.SPL + path;
        }
        if (path.endsWith(ResourceConstants.SPL)) {
            path = path.substring(0, path.length() - 1);
        }
        return path;
    }

    /**
     * 根据 URL 生成资源唯一标识 resid。
     *
     * @param url 原始 URL
     * @return 资源标识
     */
    public static String resid(String url) {
        Tools.requireNonNull(url, "url");
        StringBuilder raw = new StringBuilder();
        raw.append(url.length()).append("&").append(url);
        return MD5Kit.md5(raw.toString());
    }

    /**
     * 根据 resid 与后缀生成资源文件名。
     *
     * @param resid  资源标识
     * @param subfix 文件后缀
     * @return 文件名
     */
    public static String nameByResid(String resid, String subfix) {
        Tools.requireNonNull(resid, "resid");

        StringBuilder sb = new StringBuilder(resid);
        if (subfix != null && subfix.length() > 1) {
            if (subfix.startsWith(ResourceConstants.DOT) == false) {
                sb.append(ResourceConstants.DOT);
            }
            sb.append(subfix);
        }
        return sb.toString();
    }

    /**
     * 根据 URL 生成资源文件名。
     *
     * @param url 原始 URL
     * @return 文件名
     */
    public static String nameByUrl(String url) {
        String resid = resid(url);
        String subfix = PathKit.subfixWithDot(url);
        return nameByResid(resid, subfix);
    }

    /**
     * 路径规则： /{tmp}/{fileDir}/{fileName}
     * 
     * 斜杠开头
     * 
     * @param fileDir
     * @param fileName
     * @param permanent
     * @return
     */
    public static String fullPath(String fileDir, String fileName, boolean permanent) {
        Tools.requireNonNull(fileDir, "fileDir"); // 不能为空
        Tools.requireNonNull(fileName, "fileName"); // 不能为空

        String path = PathKit.connect(fileDir, fileName);
        if (permanent == false) {
            path = PathKit.connect(ResourceConstants.TEMP_DIR, path);
        }
        return path;
    }
}
