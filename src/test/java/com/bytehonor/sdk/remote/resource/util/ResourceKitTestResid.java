package com.bytehonor.sdk.remote.resource.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ResourceKitTestResid {

    private static final Logger LOG = LoggerFactory.getLogger(ResourceKitTestResid.class);

    @Test
    public void test() {
        String url = "https://res.digitcdn.com/path/image.png?time=123";
        String resid1 = ResourceKit.residOf(url);
        String resid2 = ResourceKit.residOf(url + "&id=456");
        LOG.info("resid1:{}", resid1);
        LOG.info("resid2:{}", resid2);
        assertTrue(resid1.equals(resid2));

        String subfix = ResourceKit.subfixOf(url);
        assertTrue("png".equals(subfix));
    }

}
