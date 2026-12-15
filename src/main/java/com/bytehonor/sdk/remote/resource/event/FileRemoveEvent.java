package com.bytehonor.sdk.remote.resource.event;

import java.io.Serializable;

/**
 * FILE 删除请求对象。
 *
 * @author lijianqiang
 *
 */
public class FileRemoveEvent implements Serializable {

    private static final long serialVersionUID = -6625175171115958696L;

    private String resid;

    private Long ts;

    public FileRemoveEvent() {
        this.resid = "";
        this.ts = System.currentTimeMillis();
    }

    public static FileRemoveEvent of(String resid) {
        FileRemoveEvent event = new FileRemoveEvent();
        event.setResid(resid);
        return event;
    }

    public String getResid() {
        return resid;
    }

    public void setResid(String resid) {
        this.resid = resid;
    }

    public Long getTs() {
        return ts;
    }

    public void setTs(Long ts) {
        this.ts = ts;
    }

}
