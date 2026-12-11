package com.bytehonor.sdk.remote.resource.vo;

import java.io.Serializable;

/**
 * 图片删除请求对象。
 *
 * @author lijianqiang
 *
 */
public class ImageRemoveRequest implements Serializable {

    private static final long serialVersionUID = -6625175171115958696L;

    private String resid;

    private long ts;

    public ImageRemoveRequest(String resid) {
        this.resid = resid;
        this.ts = System.currentTimeMillis();
    }

    public ImageRemoveRequest() {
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
