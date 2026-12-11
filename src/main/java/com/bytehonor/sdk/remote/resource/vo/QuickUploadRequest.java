package com.bytehonor.sdk.remote.resource.vo;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 快速上传请求对象。
 *
 * @author lijianqiang
 *
 */
public class QuickUploadRequest implements Serializable {

    private static final long serialVersionUID = -3717127198234720122L;

    /**
     * 资源唯一标识。
     */
    private String resid;

    /**
     * 资源用途标识。
     */
    private String usage;

    /**
     * 媒体类型标识。
     */
    private String type;

    @JsonProperty("origin_url")
    /**
     * 原始资源地址。
     */
    private String originUrl;

    /**
     * 是否永久存储。
     */
    private Boolean permanent;

    private long ts;

    public QuickUploadRequest() {
        this.ts = System.currentTimeMillis();
    }

    public String getResid() {
        return resid;
    }

    public void setResid(String resid) {
        this.resid = resid;
    }

    public String getUsage() {
        return usage;
    }

    public void setUsage(String usage) {
        this.usage = usage;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public long getTs() {
        return ts;
    }

    public void setTs(long ts) {
        this.ts = ts;
    }

}
