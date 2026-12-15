package com.bytehonor.sdk.remote.resource.util;

import com.bytehonor.sdk.framework.lang.core.Tools;
import com.bytehonor.sdk.remote.resource.constant.ResourceConstants;
import com.bytehonor.sdk.remote.resource.event.FileStoreEvent;
import com.bytehonor.sdk.remote.resource.vo.StoreResult;
import com.bytehonor.sdk.remote.resource.vo.StoreRule;

public class ResourceStoreKit {

    public static StoreResult build(FileStoreEvent event) {
        Tools.requireNonNull(event, "event");
        
        String resid = ResourceKit.residOf(event.getOriginUrl());
        String subfix = ResourceKit.subfixOf(event.getOriginUrl());
        String name = ResourceKit.nameOf(resid, subfix);
        StoreRule rule = StoreRule.of(event.getStorePath(), name, event.getPermanent());

        StoreResult result = new StoreResult();
        result.setResid(resid);
        result.setSubfix(subfix);
        result.setName(name);
        result.setFilePath(buildFilePath(rule));
        return result;
    }
    
    /**
     * 路径规则： /{tmp}/{path}/{name}
     * 
     * 斜杠开头
     * 
     * @param rule
     * @return
     */
    public static String buildFilePath(StoreRule rule) {
        Tools.requireNonNull(rule, "rule"); // 不能为空

        String fullPath = ResourceKit.pathOf(rule.getStorePath(), rule.getStoreName());
        if (rule.isPermanent() == false) {
            fullPath = ResourceKit.pathOf(ResourceConstants.TEMP_DIR, fullPath);
        }
        return fullPath;
    }
}
