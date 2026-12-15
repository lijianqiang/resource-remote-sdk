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
        assertEquals("/a/b", ResourceKit.connects("a", "b"));
        assertEquals("/images/2026/a.png", ResourceKit.connects("images", "2026", "a.png"));
    }

    @Test
    public void testConnectsNormalizeSlashes() {
        // 每段仅保留一个前导斜杠，去除尾部斜杠
        assertEquals("/a/b", ResourceKit.connects("/a/", "/b/"));
        assertEquals("/a/b", ResourceKit.connects("/a", "b/"));
        assertEquals("/a/b", ResourceKit.connects("a/", "/b"));
        assertEquals("/a/b/c", ResourceKit.connects("a", "/b", "c/"));
    }

    @Test
    public void testConnectsSinglePath() {
        assertEquals("/a", ResourceKit.connects("a"));
        assertEquals("/a", ResourceKit.connects("a/"));
        assertEquals("/a", ResourceKit.connects("/a"));
        assertEquals("/a/b/c", ResourceKit.connects("a/b/c"));
    }

    @Test
    public void testConnectsSkipsNullAndBlank() {
        assertEquals("/a/b", ResourceKit.connects(null, "a", null, "b", null));
        assertEquals("/a/b", ResourceKit.connects("a", "", "  ", "b"));
        assertEquals("/a/b", ResourceKit.connects("", "a", "\t", "b", ""));
    }

    @Test
    public void testConnectsEmptyOrAllBlank() {
        assertEquals("", ResourceKit.connects());
        assertEquals("", ResourceKit.connects(""));
        assertEquals("", ResourceKit.connects("  "));
        assertEquals("", ResourceKit.connects(null, "", "   "));
    }

    @Test
    public void testConnectsNullArrayThrows() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> ResourceKit.connects((String[]) null));
        assertEquals("paths", ex.getMessage());
    }
}
