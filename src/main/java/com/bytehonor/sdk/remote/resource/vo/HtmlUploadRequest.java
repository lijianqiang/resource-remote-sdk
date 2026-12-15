package com.bytehonor.sdk.remote.resource.vo;

import java.io.Serializable;

/**
 * HTML 内容上传请求。
 *
 * @author lijianqiang
 *
 */
public class HtmlUploadRequest implements Serializable {

	private static final long serialVersionUID = -1837446214620064488L;

	/**
	 * HTML 原文内容。
	 */
	private String htmlText;

	/**
	 * HTML 上传目标路径。
	 */
	private String htmlPath;

	private long ts;

	public HtmlUploadRequest() {
		this.htmlText = "";
		this.htmlPath = "";
		this.ts = System.currentTimeMillis();
	}

	public String getHtmlText() {
		return htmlText;
	}

	public void setHtmlText(String htmlText) {
		this.htmlText = htmlText;
	}

	public String getHtmlPath() {
		return htmlPath;
	}

	public void setHtmlPath(String htmlPath) {
		this.htmlPath = htmlPath;
	}

	public long getTs() {
		return ts;
	}

	public void setTs(long ts) {
		this.ts = ts;
	}

}
