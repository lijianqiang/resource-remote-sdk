package com.bytehonor.sdk.remote.resource.event;

import java.io.Serializable;

import com.bytehonor.sdk.remote.resource.util.ResourceKit;

/**
 * FILE 上传请求对象。
 *
 * @author lijianqiang
 *
 */
public class FileStoreEvent implements Serializable {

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

    /**
     * 附加信息
     */
    private String extra;

    public FileStoreEvent() {
        this.originUrl = "";
        this.storePath = "";
        this.permanent = false;
        this.referer = "";
        this.extra = "";
    }

    public static FileStoreEvent of(String originUrl, boolean permanent) {
        FileStoreEvent event = new FileStoreEvent();
        event.setOriginUrl(originUrl);
        event.setPermanent(permanent);
        return event;
    }

    public FileStoreEvent pathWith(String... paths) {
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

    public String getExtra() {
        return extra;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

}
