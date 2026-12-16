package com.bytehonor.sdk.remote.resource.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.util.PathKit;

/**
 * ResourceKit.connects 单元测试。
 */
public class ResourceKitConnectsTest {

    @Test
    public void testConnectsNormal() {
        assertEquals("/a/b", PathKit.connect("a", "b"));
        assertEquals("/images/2026/a.png", PathKit.connect("images", "2026", "a.png"));
    }

    @Test
    public void testConnectsNormalizeSlashes() {
        // 每段仅保留一个前导斜杠，去除尾部斜杠
        assertEquals("/a/b", PathKit.connect("/a/", "/b/"));
        assertEquals("/a/b", PathKit.connect("/a", "b/"));
        assertEquals("/a/b", PathKit.connect("a/", "/b"));
        assertEquals("/a/b/c", PathKit.connect("a", "/b", "c/"));
    }

    @Test
    public void testConnectsSinglePath() {
        assertEquals("/a", PathKit.connect("a"));
        assertEquals("/a", PathKit.connect("a/"));
        assertEquals("/a", PathKit.connect("/a"));
        assertEquals("/a/b/c", PathKit.connect("a/b/c"));
    }

    @Test
    public void testConnectsSkipsNullAndBlank() {
        assertEquals("/a/b", PathKit.connect(null, "a", null, "b", null));
        assertEquals("/a/b", PathKit.connect("a", "", "  ", "b"));
        assertEquals("/a/b", PathKit.connect("", "a", "\t", "b", ""));
    }

    @Test
    public void testConnectsEmptyOrAllBlank() {
        assertEquals("", PathKit.connect());
        assertEquals("", PathKit.connect(""));
        assertEquals("", PathKit.connect("  "));
        assertEquals("", PathKit.connect(null, "", "   "));
    }

    @Test
    public void testConnectsNullArrayThrows() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> PathKit.connect((String[]) null));
        assertEquals("paths", ex.getMessage());
    }
}
