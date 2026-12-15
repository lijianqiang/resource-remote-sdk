package com.bytehonor.sdk.remote.resource.vo;

public class ResourceMeta {

    private String resid;

    private String subfix;

    private String name;

    public ResourceMeta() {
        this.resid = "";
        this.subfix = "";
        this.name = "";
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
