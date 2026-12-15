package com.bytehonor.sdk.remote.resource.vo;

import com.bytehonor.sdk.framework.lang.core.StringKit;

public final class StoreRule {

    /**
     * 存放路径。
     */
    private final String storePath;

    /**
     * 存放名称
     */
    private final String storeName;

    /**
     * 是否永久存储。
     */
    private final boolean permanent;

    private StoreRule(String storePath, String storeName, boolean permanent) {
        this.storePath = storePath;
        this.storeName = storeName;
        this.permanent = permanent;
    }

    public static StoreRule of(String storePath, String storeName, boolean permanent) {
        StringKit.requireText(storePath, "storePath");
        StringKit.requireText(storeName, "storeName");
        return new StoreRule(storePath, storeName, permanent);
    }

    public String getStorePath() {
        return storePath;
    }

    public String getStoreName() {
        return storeName;
    }

    public boolean isPermanent() {
        return permanent;
    }

}
