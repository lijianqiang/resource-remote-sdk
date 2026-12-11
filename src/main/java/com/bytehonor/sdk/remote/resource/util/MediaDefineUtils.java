package com.bytehonor.sdk.remote.resource.util;

import com.bytehonor.sdk.concept.media.constant.MediaConstants;
import com.bytehonor.sdk.framework.lang.core.Tools;
import com.bytehonor.sdk.framework.lang.util.MD5Kit;
import com.bytehonor.sdk.framework.lang.util.PathKit;

/**
 * 媒体资源标识、文件名与路径规则工具。
 * 
 * @author lijianqiang
 *
 */
public class MediaDefineUtils {

    private static final String DOT = MediaConstants.DOT;

    private static final String TEMP_DIR = MediaConstants.TEMP_DIR;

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
     * @param resid 资源标识
     * @param subfix 文件后缀
     * @return 文件名
     */
    public static String nameByResid(String resid, String subfix) {
        Tools.requireNonNull(resid, "resid");

        StringBuilder sb = new StringBuilder(resid);
        if (subfix != null && subfix.length() > 1) {
            if (subfix.startsWith(DOT) == false) {
                sb.append(DOT);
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
            path = PathKit.connect(TEMP_DIR, path);
        }
        return path;
    }
}
