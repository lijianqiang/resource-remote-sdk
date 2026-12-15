package com.bytehonor.sdk.remote.resource.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.remote.resource.constant.ResourceHost;
import com.bytehonor.sdk.remote.resource.event.FileStoreEvent;
import com.bytehonor.sdk.remote.resource.vo.StoreResult;

public class ResourceStoreKitTest {

    private static final Logger LOG = LoggerFactory.getLogger(ResourceStoreKitTest.class);

    @Test
    public void test() {
        String originUrl = "https://res.weibo.com/path/image.png?time=123";
        FileStoreEvent event = FileStoreEvent.of(originUrl, false).pathWith("weibo", "image");

        StoreResult result = ResourceStoreKit.build(event);
        LOG.info("filePath:{}", result.getFilePath());
        String fileUrl = result.toFileUrl(ResourceHost.DIGITCDN_RES_CDN_HOST);
        LOG.info("fileUrl:{}", fileUrl);
        assertTrue(fileUrl.startsWith(ResourceHost.DIGITCDN_RES_CDN_HOST));
    }
}
