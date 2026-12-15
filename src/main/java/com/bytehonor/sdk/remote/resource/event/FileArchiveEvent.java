package com.bytehonor.sdk.remote.resource.event;

import java.io.Serializable;

/**
 * FILE 存储完成消息。
 *
 * @author lijianqiang
 *
 */
public class FileArchiveEvent implements Serializable {

    private static final long serialVersionUID = 6979006658851111709L;

    private String resid;

    private String subfix;

    private String extra;

    public FileArchiveEvent() {
        this.resid = "";
        this.subfix = "";
        this.extra = "";
    }

    public static FileArchiveEvent of(String resid, String subfix) {
        FileArchiveEvent event = new FileArchiveEvent();
        event.setResid(resid);
        event.setSubfix(subfix);
        return event;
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

    public String getExtra() {
        return extra;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

}
