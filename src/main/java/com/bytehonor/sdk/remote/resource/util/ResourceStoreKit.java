package com.bytehonor.sdk.remote.resource.util;

import com.bytehonor.sdk.framework.lang.core.Tools;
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
        StoreRule rule = StoreRule.of(event.getStorePath(), name, event.getPermanent());

        StoreAction action = new StoreAction();
        action.setResid(resid);
        action.setSubfix(subfix);
        action.setName(name);
        action.setFilePath(buildFilePath(rule));
        return action;
    }

    public static void build(FileStoreEvent event, ResourceCallback callback) {
        String resid = ResourceKit.residOf(event.getOriginUrl());
        String subfix = ResourceKit.subfixOf(event.getOriginUrl());
        String name = ResourceKit.nameOf(resid, subfix);
        StoreRule rule = StoreRule.of(event.getStorePath(), name, event.getPermanent());

        StoreAction action = new StoreAction();
        action.setResid(resid);
        action.setSubfix(subfix);
        action.setName(name);
        action.setFilePath(buildFilePath(rule));

        if (callback != null) {
            callback.handle(action);
        }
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

        String fullPath = ResourceKit.pathOf(rule.getStorePath(), rule.getStoreName());
        if (rule.isPermanent()) {
            fullPath = ResourceKit.pathOf(ResourceConstants.ROOT_DIR, fullPath);
        } else {
            fullPath = ResourceKit.pathOf(ResourceConstants.TEMP_DIR, fullPath);
        }
        return fullPath;
    }
}
