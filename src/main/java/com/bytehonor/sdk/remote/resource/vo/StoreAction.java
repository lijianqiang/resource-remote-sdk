package com.bytehonor.sdk.remote.resource.vo;

import com.bytehonor.sdk.remote.resource.util.ResourceKit;

public final class StoreAction {

    private String resid;

    private String subfix;

    private String domain;

    private String name;

    private String filePath;

    public StoreAction() {
        this.resid = "";
        this.subfix = "";
        this.name = "";
        this.domain = "";
        this.filePath = "";
    }

    public String toFileUrl(String host) {
        return ResourceKit.urlOf(host, filePath);
    }

    public String getResid() {
        return resid;
    }

    public void setResid(String resid) {
        this.resid = resid;
    }

    public String getSubfix() {
        return subfix;
    }

    public void setSubfix(String subfix) {
        this.subfix = subfix;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

}
