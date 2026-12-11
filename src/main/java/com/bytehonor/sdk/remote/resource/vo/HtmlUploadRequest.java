package com.bytehonor.sdk.remote.resource.vo;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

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
	@JsonProperty("html_text")
	private String htmlText;

	/**
	 * HTML 上传目标路径。
	 */
	@JsonProperty("html_path")
	private String htmlPath;

	private long ts;

	public HtmlUploadRequest(String htmlText, String htmlPath) {
		this.htmlText = htmlText;
		this.htmlPath = htmlPath;
		this.ts = System.currentTimeMillis();
	}

	public HtmlUploadRequest() {
		this(null, null);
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
