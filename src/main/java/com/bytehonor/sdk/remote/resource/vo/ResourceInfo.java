package com.bytehonor.sdk.remote.resource.vo;

public class ResourceInfo {

    private String resid;

    private String subfix;
    
    private String name;
    
    public static ResourceInfo parse(String orginUrl) {
        return null;
    }

    public ResourceInfo() {
        this.resid = "";
        this.subfix = "";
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
