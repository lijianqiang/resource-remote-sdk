package com.bytehonor.sdk.remote.resource.vo;

import java.io.Serializable;

/**
 * 视频转存请求对象。
 *
 * @author lijianqiang
 *
 */
public class VideoTransferRequest implements Serializable {

	private static final long serialVersionUID = 500290940463983058L;

	private String resid;

	private Boolean permanent;

	private long ts;

	public VideoTransferRequest(String resid, Boolean permanent) {
		this.resid = resid;
		this.permanent = permanent;
		this.ts = System.currentTimeMillis();
	}

	public VideoTransferRequest() {
		this(null, null);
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

	public long getTs() {
		return ts;
	}

	public void setTs(long ts) {
		this.ts = ts;
	}

}
