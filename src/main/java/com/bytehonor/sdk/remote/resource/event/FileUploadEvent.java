package com.bytehonor.sdk.remote.resource.event;

import java.io.Serializable;

import com.bytehonor.sdk.remote.resource.util.ResourceKit;

/**
 * 图片上传请求对象。
 *
 * @author lijianqiang
 *
 */
public class FileUploadEvent implements Serializable {

    private static final long serialVersionUID = 5838235414008663670L;

    /**
     * 原始地址。
     */
    private String originUrl;

    /**
     * 存放路径。
     */
    private String storePath;

    /**
     * 是否永久存储。
     */
    private Boolean permanent;

    /**
     * 来源页面或业务标识。
     */
    private String referer;

    public FileUploadEvent() {
        this.originUrl = "";
        this.storePath = "";
        this.permanent = false;
        this.referer = "";
    }
    
    public static FileUploadEvent of(String originUrl, boolean permanent) {
        FileUploadEvent event = new FileUploadEvent();
        event.setOriginUrl(originUrl);
        event.setPermanent(permanent);
        return event;
    }
    
    public FileUploadEvent pathWith(String... paths) {
        if (paths != null) {
            this.setStorePath(ResourceKit.pathWith(paths));
        }
        return this;
    }

    public String getOriginUrl() {
        return originUrl;
    }

    public void setOriginUrl(String originUrl) {
        this.originUrl = originUrl;
    }

    public String getStorePath() {
        return storePath;
    }

    public void setStorePath(String storePath) {
        this.storePath = storePath;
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
