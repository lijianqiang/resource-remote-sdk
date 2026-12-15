package com.bytehonor.sdk.remote.resource.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * ResourceKit.connects 单元测试。
 */
public class ResourceKitConnectsTest {

    @Test
    public void testConnectsNormal() {
        assertEquals("/a/b", ResourceKit.pathWith("a", "b"));
        assertEquals("/images/2026/a.png", ResourceKit.pathWith("images", "2026", "a.png"));
    }

    @Test
    public void testConnectsNormalizeSlashes() {
        // 每段仅保留一个前导斜杠，去除尾部斜杠
        assertEquals("/a/b", ResourceKit.pathWith("/a/", "/b/"));
        assertEquals("/a/b", ResourceKit.pathWith("/a", "b/"));
        assertEquals("/a/b", ResourceKit.pathWith("a/", "/b"));
        assertEquals("/a/b/c", ResourceKit.pathWith("a", "/b", "c/"));
    }

    @Test
    public void testConnectsSinglePath() {
        assertEquals("/a", ResourceKit.pathWith("a"));
        assertEquals("/a", ResourceKit.pathWith("a/"));
        assertEquals("/a", ResourceKit.pathWith("/a"));
        assertEquals("/a/b/c", ResourceKit.pathWith("a/b/c"));
    }

    @Test
    public void testConnectsSkipsNullAndBlank() {
        assertEquals("/a/b", ResourceKit.pathWith(null, "a", null, "b", null));
        assertEquals("/a/b", ResourceKit.pathWith("a", "", "  ", "b"));
        assertEquals("/a/b", ResourceKit.pathWith("", "a", "\t", "b", ""));
    }

    @Test
    public void testConnectsEmptyOrAllBlank() {
        assertEquals("", ResourceKit.pathWith());
        assertEquals("", ResourceKit.pathWith(""));
        assertEquals("", ResourceKit.pathWith("  "));
        assertEquals("", ResourceKit.pathWith(null, "", "   "));
    }

    @Test
    public void testConnectsNullArrayThrows() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> ResourceKit.pathWith((String[]) null));
        assertEquals("paths", ex.getMessage());
    }
}
