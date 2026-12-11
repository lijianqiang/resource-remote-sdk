package com.bytehonor.sdk.remote.resource.vo;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 图片上传请求对象。
 *
 * @author lijianqiang
 *
 */
public class ImageUploadRequest implements Serializable {

    private static final long serialVersionUID = 5838235414008663670L;

    private String resid;

    /**
     * 图片二进制内容（通常为 Base64）。
     */
    private String media;
//    private String title;

//    @JsonProperty("media_name")
//    private String mediaName;
//
//    @JsonProperty("author_name")
//    private String authorName;

    @JsonProperty("origin_url")
    /**
     * 原始图片地址。
     */
    private String originUrl;

    /**
     * 是否永久存储。
     */
    private Boolean permanent;

    /**
     * 资源用途标识。
     */
    private String usage;

    /**
     * 来源页面或业务标识。
     */
    private String referer;

    public ImageUploadRequest() {
        this.media = "";
        this.permanent = false;
        this.originUrl = "";
        this.usage = "";
        this.referer = "";
    }

    public String getResid() {
        return resid;
    }

    public void setResid(String resid) {
        this.resid = resid;
    }

    public String getMedia() {
        return media;
    }

    public void setMedia(String media) {
        this.media = media;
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

    public String getUsage() {
        return usage;
    }

    public void setUsage(String usage) {
        this.usage = usage;
    }

    public String getReferer() {
        return referer;
    }

    public void setReferer(String referer) {
        this.referer = referer;
    }

}
