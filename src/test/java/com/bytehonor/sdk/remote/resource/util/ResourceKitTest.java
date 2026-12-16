package com.bytehonor.sdk.remote.resource.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.util.PathKit;

/**
 * {@link ResourceKit} 单元测试：路径拼接、斜杠处理、resid/文件名/后缀解析。
 */
public class ResourceKitTest {

    @Test
    public void testUrlOfJoinSlash() {
        assertEquals("https://res.digitcdn.com/path/image.png",
                ResourceKit.urlOf("https://res.digitcdn.com", "/path/image.png"));
        assertEquals("https://res.digitcdn.com/path/image.png",
                ResourceKit.urlOf("https://res.digitcdn.com/", "path/image.png"));
        assertEquals("https://res.digitcdn.com/path/image.png",
                ResourceKit.urlOf("https://res.digitcdn.com/", "/path/image.png"));
        assertEquals("https://res.digitcdn.com/path/image.png",
                ResourceKit.urlOf("https://res.digitcdn.com", "path/image.png"));
    }

    @Test
    public void testUrlOfRootPath() {
        assertEquals("https://res.digitcdn.com/", ResourceKit.urlOf("https://res.digitcdn.com", "/"));
        assertEquals("https://res.digitcdn.com/", ResourceKit.urlOf("https://res.digitcdn.com/", "/"));
    }

    @Test
    public void testUrlOfCollapseExtraSlashes() {
        assertEquals("https://res.digitcdn.com/path/image.png",
                ResourceKit.urlOf("https://res.digitcdn.com//", "//path/image.png"));
    }

    @Test
    public void testUrlOfInvalidArgs() {
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class,
                () -> ResourceKit.urlOf(null, "/a"));
        assertEquals("host required", ex1.getMessage());

        IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class,
                () -> ResourceKit.urlOf("  ", "/a"));
        assertEquals("host required", ex2.getMessage());

        IllegalArgumentException ex3 = assertThrows(IllegalArgumentException.class,
                () -> ResourceKit.urlOf("https://res.digitcdn.com", ""));
        assertEquals("path required", ex3.getMessage());

        IllegalArgumentException ex4 = assertThrows(IllegalArgumentException.class,
                () -> ResourceKit.urlOf("https://res.digitcdn.com", null));
        assertEquals("path required", ex4.getMessage());
    }

    @Test
    public void testPathOfNormalize() {
        assertEquals("/a/b", PathKit.connect("a", "b"));
        assertEquals("/a/b", PathKit.connect("/a/", "/b/"));
        assertEquals("/a/b", PathKit.connect("a/", "b"));
        assertEquals("/a/b", PathKit.connect("/a", "b/"));
        assertEquals("/images/2026/a.png", PathKit.connect("images/2026/", "a.png"));
    }

    @Test
    public void testPathOfSingleSlashSegment() {
        assertEquals("/a", PathKit.connect("/", "a"));
        assertEquals("/a", PathKit.connect("a", "/"));
    }

    @Test
    public void testPathOfInvalidArgs() {
        // PathKit.connect 会跳过 null 与空白片段，而不是抛参数异常
        assertEquals("/b", PathKit.connect("", "b"));
        assertEquals("/a", PathKit.connect("a", " "));
        assertEquals("/b", PathKit.connect(null, "b"));
        assertEquals("/a", PathKit.connect("a", null));

        NullPointerException ex = assertThrows(NullPointerException.class,
                () -> PathKit.connect((String[]) null));
        assertEquals("paths", ex.getMessage());
    }

    @Test
    public void testFormatPath() {
        assertEquals("/a", PathKit.format("a"));
        assertEquals("/a", PathKit.format("/a"));
        assertEquals("/a", PathKit.format("a/"));
        assertEquals("/a", PathKit.format("/a/"));
        assertEquals("/a/b/c", PathKit.format("a/b/c"));
        assertEquals("/a/b", PathKit.format("/a/b/"));
    }

    @Test
    public void testFormatPathCollapseExtraSlashes() {
        assertEquals("/a", PathKit.format("//a"));
        assertEquals("/a", PathKit.format("//a//"));
        assertEquals("/a/b", PathKit.format("///a/b///"));
        assertEquals("", PathKit.format("/"));
        assertEquals("", PathKit.format("///"));
    }

    @Test
    public void testFormatPathInvalidArgs() {
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class,
                () -> PathKit.format(null));
        assertEquals("path required", ex1.getMessage());

        IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class,
                () -> PathKit.format("   "));
        assertEquals("path required", ex2.getMessage());
    }

    @Test
    public void testWithLeftSlash() {
        assertEquals("/a", PathKit.withLeftSlash("a"));
        assertEquals("/a", PathKit.withLeftSlash("/a"));
        assertEquals("/a", PathKit.withLeftSlash("//a"));
        assertEquals("/", PathKit.withLeftSlash("/"));
        assertEquals("/", PathKit.withLeftSlash("///"));
        assertEquals("/a/b", PathKit.withLeftSlash("a/b"));
        assertEquals("/", PathKit.withLeftSlash("/"));
    }

    @Test
    public void testWithLeftSlashInvalidArgs() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> PathKit.withLeftSlash(""));
        assertEquals("text required", ex.getMessage());
    }

    @Test
    public void testWithRightSlash() {
        assertEquals("a/", PathKit.withRightSlash("a"));
        assertEquals("a/", PathKit.withRightSlash("a/"));
        assertEquals("a/", PathKit.withRightSlash("a//"));
        assertEquals("a/b/", PathKit.withRightSlash("a/b"));
        assertEquals("/", PathKit.withRightSlash("/"));
        assertEquals("/", PathKit.withRightSlash("//"));
    }

    @Test
    public void testWithRightSlashInvalidArgs() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> PathKit.withRightSlash(null));
        assertEquals("text required", ex.getMessage());
    }

    @Test
    public void testClearLeftSlash() {
        assertEquals("a", PathKit.clearLeftSlash("a"));
        assertEquals("a", PathKit.clearLeftSlash("/a"));
        assertEquals("a/b", PathKit.clearLeftSlash("/a/b"));
        assertEquals("", PathKit.clearLeftSlash("/"));
        assertEquals("a", PathKit.clearLeftSlash("//a"));
        assertEquals("", PathKit.clearLeftSlash("///"));
    }

    @Test
    public void testClearLeftSlashInvalidArgs() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> PathKit.clearLeftSlash(" "));
        assertEquals("text required", ex.getMessage());
    }

    @Test
    public void testClearRightSlash() {
        assertEquals("a", PathKit.clearRightSlash("a"));
        assertEquals("a", PathKit.clearRightSlash("a/"));
        assertEquals("a/b", PathKit.clearRightSlash("a/b/"));
        assertEquals("", PathKit.clearRightSlash("/"));
        assertEquals("a", PathKit.clearRightSlash("a//"));
        assertEquals("", PathKit.clearRightSlash("///"));
    }

    @Test
    public void testClearRightSlashInvalidArgs() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> PathKit.clearRightSlash(""));
        assertEquals("text required", ex.getMessage());
    }

    @Test
    public void testResidOfStableAndExact() {
        String url = "https://res.digitcdn.com/path/image.png";
        String resid = ResourceKit.residOf(url);
        // md5("https://res.digitcdn.com/path/image.png".length() + "-" + url)
        assertEquals("1e2f20ad1fe89a53157b543676165e86", resid);
        assertEquals(resid, ResourceKit.residOf(url));
    }

    @Test
    public void testResidOfIgnoreQuery() {
        String url = "https://res.digitcdn.com/path/image.png";
        String resid1 = ResourceKit.residOf(url + "?time=123");
        String resid2 = ResourceKit.residOf(url + "?time=123&id=456");
        String resid3 = ResourceKit.residOf(url);
        assertEquals(resid1, resid2);
        assertEquals(resid2, resid3);
        assertEquals("1e2f20ad1fe89a53157b543676165e86", resid1);
    }

    @Test
    public void testResidOfDifferentUrl() {
        String resid1 = ResourceKit.residOf("https://res.digitcdn.com/path/image.png");
        String resid2 = ResourceKit.residOf("https://res.digitcdn.com/path/image2.png");
        String resid3 = ResourceKit.residOf("https://res.digitcdn.com/path/IMAGE.png");
        assertNotEquals(resid1, resid2);
        assertNotEquals(resid1, resid3);
    }

    @Test
    public void testResidOfIgnoreFragment() {
        String url = "https://res.digitcdn.com/path/image.png";
        String resid = ResourceKit.residOf(url);
        assertEquals(resid, ResourceKit.residOf(url + "#frag"));
        assertEquals(resid, ResourceKit.residOf(url + "?time=123#frag"));
        assertEquals(resid, ResourceKit.residOf(url + "#frag?time=123"));
    }

    @Test
    public void testResidOfFormat() {
        String resid = ResourceKit.residOf("https://res.digitcdn.com/path/image.png");
        assertEquals(32, resid.length());
        assertTrue(resid.matches("[0-9a-f]{32}"));
    }

    @Test
    public void testResidOfInvalidArgs() {
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class,
                () -> ResourceKit.residOf(null));
        assertEquals("url required", ex1.getMessage());

        IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class,
                () -> ResourceKit.residOf("  "));
        assertEquals("url required", ex2.getMessage());
    }

    @Test
    public void testNameOf() {
        String resid = "1e2f20ad1fe89a53157b543676165e86";
        assertEquals(resid + ".png", ResourceKit.nameOf(resid, "png"));
        assertEquals(resid + ".png", ResourceKit.nameOf(resid, ".png"));
        assertEquals(resid + ".PNG", ResourceKit.nameOf(resid, "PNG"));
        assertEquals(resid + ".tar.gz", ResourceKit.nameOf(resid, "tar.gz"));
    }

    @Test
    public void testNameOfEmptySubfix() {
        String resid = "1e2f20ad1fe89a53157b543676165e86";
        assertEquals(resid, ResourceKit.nameOf(resid, ""));
        assertEquals(resid, ResourceKit.nameOf(resid, null));
        assertEquals(resid, ResourceKit.nameOf(resid, "  "));
    }

    @Test
    public void testNameOfInvalidArgs() {
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class,
                () -> ResourceKit.nameOf(null, "png"));
        assertEquals("resid required", ex1.getMessage());

        IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class,
                () -> ResourceKit.nameOf("", "png"));
        assertEquals("resid required", ex2.getMessage());
    }

    @Test
    public void testSubfixOf() {
        assertEquals("png", ResourceKit.subfixOf("https://res.digitcdn.com/path/image.png?time=123"));
        assertEquals("jpg", ResourceKit.subfixOf("https://res.digitcdn.com/path/IMAGE.JPG?size=large"));
        assertEquals("gz", ResourceKit.subfixOf("https://res.digitcdn.com/path/archive.tar.gz"));
        assertEquals("png", ResourceKit.subfixOf("https://res.digitcdn.com/path/image.png?next=a.jpg"));
        assertEquals("gitignore", ResourceKit.subfixOf("https://localhost/.gitignore"));
        // fragment 不参与后缀解析
        assertEquals("png", ResourceKit.subfixOf("https://res.digitcdn.com/path/image.PNG#frag"));
        assertEquals("png", ResourceKit.subfixOf("//res.digitcdn.com/path/image.png"));
        assertEquals("png", ResourceKit.subfixOf("path/image.png"));
        assertEquals("png", ResourceKit.subfixOf("image.png"));
    }

    @Test
    public void testSubfixOfNoSubfix() {
        // 主机名带点、路径无后缀时不能把主机名/目录名中的点误判为后缀
        assertEquals("", ResourceKit.subfixOf("https://res.digitcdn.com/path/image"));
        assertEquals("", ResourceKit.subfixOf("https://res.digitcdn.com/path/dir.v1/image"));
        assertEquals("", ResourceKit.subfixOf("https://res.digitcdn.com"));
        assertEquals("", ResourceKit.subfixOf("//res.digitcdn.com"));
        // 末尾点号后无内容返回空串
        assertEquals("", ResourceKit.subfixOf("https://res.digitcdn.com/path/image."));
        assertEquals("", ResourceKit.subfixOf("https://localhost/path/image"));
    }

    @Test
    public void testSubfixOfQueryOnly() {
        // 仅查询串/片段中带点号不会作为后缀
        assertEquals("", ResourceKit.subfixOf("https://res.digitcdn.com/path/image?file=a.png"));
        assertEquals("", ResourceKit.subfixOf("https://res.digitcdn.com/path/image#a.png"));
        assertEquals("", ResourceKit.subfixOf("https://localhost/path/image?file=a.png"));
    }

    @Test
    public void testSubfixOfInvalidArgs() {
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class,
                () -> ResourceKit.subfixOf(null));
        assertEquals("url required", ex1.getMessage());

        IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class,
                () -> ResourceKit.subfixOf(" "));
        assertEquals("url required", ex2.getMessage());
    }
}
