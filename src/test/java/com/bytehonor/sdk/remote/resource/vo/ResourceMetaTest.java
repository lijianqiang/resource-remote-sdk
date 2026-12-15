package com.bytehonor.sdk.remote.resource.vo;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.remote.resource.util.ResourceKit;

public class ResourceMetaTest {

    private static final Logger LOG = LoggerFactory.getLogger(ResourceMetaTest.class);

    @Test
    public void test() {
        String url = "https://res.digitcdn.com/path/image.png?time=123";
        String resid = ResourceKit.residOf(url);
        String subfix = ResourceKit.subfixOf(url);
        String name = ResourceKit.nameOf(resid, subfix);
        LOG.info("name:{}", name); // 1e2f20ad1fe89a53157b543676165e86.png
        assertTrue("png".equals(subfix));
    }

}
