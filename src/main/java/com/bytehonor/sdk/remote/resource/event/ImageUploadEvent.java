package com.bytehonor.sdk.remote.resource.event;

import java.io.Serializable;

/**
 * 图片上传请求对象。
 *
 * @author lijianqiang
 *
 */
public class ImageUploadEvent implements Serializable {

    private static final long serialVersionUID = 5838235414008663670L;

    /**
     * 存放路径。
     */
    private String ossPath;

    /**
     * 原始图片地址。
     */
    private String originUrl;

    /**
     * 是否永久存储。
     */
    private Boolean permanent;

    /**
     * 来源页面或业务标识。
     */
    private String referer;

    public ImageUploadEvent() {
        this.ossPath = "";
        this.permanent = false;
        this.originUrl = "";
        this.referer = "";
    }

    public String getOssPath() {
        return ossPath;
    }

    public void setOssPath(String ossPath) {
        this.ossPath = ossPath;
    }

    public String getOriginUrl() {
        return originUrl;
    }

    public void setOriginUrl(String originUrl) {
        this.originUrl = originUrl;
    }

    public Boolean getPermanent() {
        return permanent;
    }

    public void setPermanent(Boolean permanent) {
        this.permanent = permanent;
    }

    public String getReferer() {
        return referer;
    }

    public void setReferer(String referer) {
        this.referer = referer;
    }

}
