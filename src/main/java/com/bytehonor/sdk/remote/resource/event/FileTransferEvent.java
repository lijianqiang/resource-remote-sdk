package com.bytehonor.sdk.remote.resource.event;

import java.io.Serializable;

/**
 * FILE 转存请求消息。
 *
 * @author lijianqiang
 *
 */
public class FileTransferEvent implements Serializable {

    private static final long serialVersionUID = 6979006658851111709L;

    private String resid;

    private Boolean permanent;

    private Long ts;

    public FileTransferEvent() {
        this.resid = "";
        this.permanent = false;
        this.ts = System.currentTimeMillis();
    }

    public static FileTransferEvent of(String resid, boolean permanent) {
        FileTransferEvent event = new FileTransferEvent();
        event.setResid(resid);
        event.setPermanent(permanent);
        return event;
    }

    public String getResid() {
        return resid;
    }

    public void setResid(String resid) {
        this.resid = resid;
    }

    public Boolean getPermanent() {
        return permanent;
    }

    public void setPermanent(Boolean permanent) {
        this.permanent = permanent;
    }

    public Long getTs() {
        return ts;
    }

    public void setTs(Long ts) {
        this.ts = ts;
    }

}
