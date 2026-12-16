package com.bytehonor.sdk.remote.resource.util;

import com.bytehonor.sdk.framework.lang.core.Tools;
import com.bytehonor.sdk.framework.lang.util.PathKit;
import com.bytehonor.sdk.remote.resource.constant.ResourceConstants;
import com.bytehonor.sdk.remote.resource.event.FileStoreEvent;
import com.bytehonor.sdk.remote.resource.vo.StoreAction;
import com.bytehonor.sdk.remote.resource.vo.StoreRule;

public class ResourceStoreKit {

    public static StoreAction build(FileStoreEvent event) {
        Tools.requireNonNull(event, "event");

        String resid = ResourceKit.residOf(event.getOriginUrl());
        String subfix = ResourceKit.subfixOf(event.getOriginUrl());
        String name = ResourceKit.nameOf(resid, subfix);
        // permanent 允许为 null，按非永久处理，避免 Boolean 拆箱 NPE
        StoreRule rule = StoreRule.of(event.getStorePath(), name, Boolean.TRUE.equals(event.getPermanent()));

        StoreAction action = new StoreAction();
        action.setResid(resid);
        action.setSubfix(subfix);
        action.setName(name);
        action.setFilePath(buildFilePath(rule));
        return action;
    }

    /**
     * 路径规则： /{prefix}/{path}/{name}
     * 
     * 斜杠开头
     * 
     * @param rule
     * @return
     */
    public static String buildFilePath(StoreRule rule) {
        Tools.requireNonNull(rule, "rule"); // 不能为空

        String fullPath = PathKit.connect(rule.getStorePath(), rule.getStoreName());
        if (rule.isPermanent()) {
            fullPath = PathKit.connect(ResourceConstants.ROOT_DIR, fullPath);
        } else {
            fullPath = PathKit.connect(ResourceConstants.TEMP_DIR, fullPath);
        }
        return fullPath;
    }
}
