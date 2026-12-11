package com.bytehonor.sdk.remote.resource.vo;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 视频上传请求对象。
 *
 * @author lijianqiang
 *
 */
public class VideoUploadRequest implements Serializable {

	private static final long serialVersionUID = 4820606737060427383L;

	/**
	 * 视频播放地址。
	 */
	@JsonProperty("play_url")
	private String playUrl;

	@JsonProperty("media_name")
	private String mediaName;

	@JsonProperty("author_name")
	private String authorName;

	private String title;

	private String orientation;

	@JsonProperty("duration_second")
	private Integer durationSecond;

	/**
	 * 视频封面地址。
	 */
	@JsonProperty("cover_url")
	private String coverUrl;

	/**
	 * 超清视频地址。
	 */
	@JsonProperty("video_xhd_url")
	private String videoXhdUrl;

	/**
	 * 高清视频地址。
	 */
	@JsonProperty("video_hd_url")
	private String videoHdUrl;

	/**
	 * 标清视频地址。
	 */
	@JsonProperty("video_ld_url")
	private String videoLdUrl;

	/**
	 * 是否永久存储。
	 */
	private Boolean permanent;

	/**
	 * 资源用途标识。
	 */
	private String usage;

	private long ts;

	public VideoUploadRequest() {
		this.ts = System.currentTimeMillis();
	}

	public String getPlayUrl() {
		return playUrl;
	}

	public void setPlayUrl(String playUrl) {
		this.playUrl = playUrl;
	}

	public String getMediaName() {
		return mediaName;
	}

	public void setMediaName(String mediaName) {
		this.mediaName = mediaName;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getOrientation() {
		return orientation;
	}

	public void setOrientation(String orientation) {
		this.orientation = orientation;
	}

	public Integer getDurationSecond() {
		return durationSecond;
	}

	public void setDurationSecond(Integer durationSecond) {
		this.durationSecond = durationSecond;
	}

	public String getCoverUrl() {
		return coverUrl;
	}

	public void setCoverUrl(String coverUrl) {
		this.coverUrl = coverUrl;
	}

	public String getVideoXhdUrl() {
		return videoXhdUrl;
	}

	public void setVideoXhdUrl(String videoXhdUrl) {
		this.videoXhdUrl = videoXhdUrl;
	}

	public String getVideoHdUrl() {
		return videoHdUrl;
	}

	public void setVideoHdUrl(String videoHdUrl) {
		this.videoHdUrl = videoHdUrl;
	}

	public String getVideoLdUrl() {
		return videoLdUrl;
	}

	public void setVideoLdUrl(String videoLdUrl) {
		this.videoLdUrl = videoLdUrl;
	}

	public Boolean getPermanent() {
		return permanent;
	}

	public void setPermanent(Boolean permanent) {
		this.permanent = permanent;
	}

	public String getUsage() {
		return usage;
	}

	public void setUsage(String usage) {
		this.usage = usage;
	}

	public long getTs() {
		return ts;
	}

	public void setTs(long ts) {
		this.ts = ts;
	}

}
