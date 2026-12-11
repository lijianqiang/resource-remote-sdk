package com.bytehonor.sdk.remote.resource.vo;

import java.io.Serializable;

/**
 * 视频删除请求对象。
 *
 * @author lijianqiang
 *
 */
public class VideoRemoveRequest implements Serializable {

    private static final long serialVersionUID = 4326514783292099432L;

    private String resid;

    private long ts;

    public VideoRemoveRequest(String resid) {
        this.resid = resid;
        this.ts = System.currentTimeMillis();
    }

    public VideoRemoveRequest() {
        this(null);
    }

    public String getResid() {
        return resid;
    }

    public void setResid(String resid) {
        this.resid = resid;
    }

    public long getTs() {
        return ts;
    }

    public void setTs(long ts) {
        this.ts = ts;
    }

}
