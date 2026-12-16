package com.bytehonor.sdk.remote.resource.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * {@link AliyunOssKit} 单元测试。
 */
public class AliyunOssKitTest {

    @Test
    public void testFormatOssKeyWithoutLeadingSlash() {
        assertEquals("path/image.png", AliyunOssKit.formatOssKey("path/image.png"));
        assertEquals("rt/weibo/image/a.png", AliyunOssKit.formatOssKey("rt/weibo/image/a.png"));
    }

    @Test
    public void testFormatOssKeyRemoveLeadingSlash() {
        assertEquals("path/image.png", AliyunOssKit.formatOssKey("/path/image.png"));
        assertEquals("rt/weibo/image/a.png", AliyunOssKit.formatOssKey("/rt/weibo/image/a.png"));
    }

    @Test
    public void testFormatOssKeyRemoveAllLeadingSlashes() {
        assertEquals("path/a.png", AliyunOssKit.formatOssKey("//path/a.png"));
        assertEquals("path/a.png", AliyunOssKit.formatOssKey("///path/a.png"));
    }

    @Test
    public void testFormatOssKeyRootSlash() {
        assertEquals("", AliyunOssKit.formatOssKey("/"));
    }

    @Test
    public void testFormatOssKeyInvalidArgs() {
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class,
                () -> AliyunOssKit.formatOssKey(null));
        assertEquals("filePath required", ex1.getMessage());

        IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class,
                () -> AliyunOssKit.formatOssKey(""));
        assertEquals("filePath required", ex2.getMessage());

        IllegalArgumentException ex3 = assertThrows(IllegalArgumentException.class,
                () -> AliyunOssKit.formatOssKey("   "));
        assertEquals("filePath required", ex3.getMessage());
    }
}
