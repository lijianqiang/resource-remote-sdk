package com.bytehonor.sdk.remote.resource.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.remote.resource.constant.ResourceHost;
import com.bytehonor.sdk.remote.resource.event.FileStoreEvent;
import com.bytehonor.sdk.remote.resource.vo.StoreAction;
import com.bytehonor.sdk.remote.resource.vo.StoreRule;

/**
 * {@link ResourceStoreKit} 单元测试：StoreAction 构建、路径规则与参数校验。
 */
public class ResourceStoreKitTest {

    private static final Logger LOG = LoggerFactory.getLogger(ResourceStoreKitTest.class);

    private static final String ORIGIN_URL = "https://res.digitcdn.com/path/image.png?time=123";

    @Test
    public void test() {
        String originUrl = "https://res.weibo.com/path/image.png?time=123";
        FileStoreEvent event = FileStoreEvent.of(originUrl, true).pathWith("weibo", "image");

        StoreAction result = ResourceStoreKit.build(event);
        LOG.info("filePath:{}", result.getFilePath());
        String fileUrl = result.toFileUrl(ResourceHost.DIGITCDN_RES_CDN_HOST);
        LOG.info("fileUrl:{}", fileUrl);
        assertTrue(fileUrl.startsWith(ResourceHost.DIGITCDN_RES_CDN_HOST));
    }

    @Test
    public void testBuildPermanent() {
        FileStoreEvent event = FileStoreEvent.of(ORIGIN_URL, true).pathWith("weibo", "image");

        StoreAction action = ResourceStoreKit.build(event);

        String expectedResid = ResourceKit.residOf(ORIGIN_URL);
        assertEquals(expectedResid, action.getResid());
        assertEquals("png", action.getSubfix());
        assertEquals(expectedResid + ".png", action.getName());
        assertEquals("/rt/weibo/image/" + expectedResid + ".png", action.getFilePath());
    }

    @Test
    public void testBuildTemporary() {
        FileStoreEvent event = FileStoreEvent.of(ORIGIN_URL, false).pathWith("news", "image");

        StoreAction action = ResourceStoreKit.build(event);

        String expectedResid = ResourceKit.residOf(ORIGIN_URL);
        assertEquals(expectedResid, action.getResid());
        assertEquals("png", action.getSubfix());
        assertEquals(expectedResid + ".png", action.getName());
        assertEquals("/tmp/news/image/" + expectedResid + ".png", action.getFilePath());
    }

    @Test
    public void testBuildNormalizeStorePath() {
        String expectedSuffix = "/news/image/" + ResourceKit.nameOf(ResourceKit.residOf(ORIGIN_URL), "png");

        FileStoreEvent e1 = FileStoreEvent.of(ORIGIN_URL, true);
        e1.setStorePath("/news/image/");
        assertEquals("/rt" + expectedSuffix, ResourceStoreKit.build(e1).getFilePath());

        FileStoreEvent e2 = FileStoreEvent.of(ORIGIN_URL, false);
        e2.setStorePath("news/image");
        assertEquals("/tmp" + expectedSuffix, ResourceStoreKit.build(e2).getFilePath());

        FileStoreEvent e3 = FileStoreEvent.of(ORIGIN_URL, true).pathWith("/news/", "image/");
        assertEquals("/rt" + expectedSuffix, ResourceStoreKit.build(e3).getFilePath());

        FileStoreEvent e4 = FileStoreEvent.of(ORIGIN_URL, false);
        e4.setStorePath("//news/image//");
        assertEquals("/tmp" + expectedSuffix, ResourceStoreKit.build(e4).getFilePath());
    }

    @Test
    public void testBuildSameUrlDifferentQuerySameAction() {
        FileStoreEvent e1 = FileStoreEvent.of(ORIGIN_URL, true).pathWith("weibo", "image");
        FileStoreEvent e2 = FileStoreEvent.of("https://res.digitcdn.com/path/image.png?time=999&id=1",
                true).pathWith("weibo", "image");

        StoreAction a1 = ResourceStoreKit.build(e1);
        StoreAction a2 = ResourceStoreKit.build(e2);

        assertEquals(a1.getResid(), a2.getResid());
        assertEquals(a1.getSubfix(), a2.getSubfix());
        assertEquals(a1.getName(), a2.getName());
        assertEquals(a1.getFilePath(), a2.getFilePath());
    }

    @Test
    public void testBuildToFileUrl() {
        FileStoreEvent event = FileStoreEvent.of(ORIGIN_URL, true).pathWith("weibo", "image");
        StoreAction action = ResourceStoreKit.build(event);

        String expectedName = ResourceKit.nameOf(ResourceKit.residOf(ORIGIN_URL), "png");
        assertEquals("https://res.digitcdn.com/rt/weibo/image/" + expectedName,
                action.toFileUrl("https://res.digitcdn.com"));
        assertEquals("https://res.digitcdn.com/rt/weibo/image/" + expectedName,
                action.toFileUrl("https://res.digitcdn.com/"));
    }

    @Test
    public void testBuildWithSubfixlessUrl() {
        // 主机名带点且路径无后缀：subfix 为空，文件名不带点，避免主机名 dot 被误判
        String url = "https://res.digitcdn.com/path/image";
        FileStoreEvent event = FileStoreEvent.of(url, true).pathWith("a");

        StoreAction action = ResourceStoreKit.build(event);

        String expectedResid = ResourceKit.residOf(url);
        assertEquals("", action.getSubfix());
        assertEquals(expectedResid, action.getName());
        assertEquals("/rt/a/" + expectedResid, action.getFilePath());
    }

    @Test
    public void testBuildNullEvent() {
        NullPointerException ex = assertThrows(NullPointerException.class,
                () -> ResourceStoreKit.build(null));
        assertEquals("event", ex.getMessage());
    }

    @Test
    public void testBuildInvalidOriginUrl() {
        FileStoreEvent e1 = FileStoreEvent.of(null, true).pathWith("a");
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class,
                () -> ResourceStoreKit.build(e1));
        // 由 ResourceKit.residOf 校验 originUrl，消息为 "url required"
        assertEquals("url required", ex1.getMessage());

        FileStoreEvent e2 = FileStoreEvent.of("", true).pathWith("a");
        IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class,
                () -> ResourceStoreKit.build(e2));
        assertEquals("url required", ex2.getMessage());
    }

    @Test
    public void testBuildMissingStorePath() {
        FileStoreEvent e1 = FileStoreEvent.of(ORIGIN_URL, true);
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class,
                () -> ResourceStoreKit.build(e1));
        assertEquals("storePath required", ex1.getMessage());

        FileStoreEvent e2 = FileStoreEvent.of(ORIGIN_URL, false).pathWith();
        IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class,
                () -> ResourceStoreKit.build(e2));
        assertEquals("storePath required", ex2.getMessage());
    }

    @Test
    public void testBuildNullPermanentTreatedAsTemporary() {
        // permanent 为 null 时按非永久处理，不再因 Boolean 拆箱抛 NPE
        FileStoreEvent event = new FileStoreEvent();
        event.setOriginUrl(ORIGIN_URL);
        event.setStorePath("/a");
        event.setPermanent(null);

        StoreAction action = ResourceStoreKit.build(event);

        String expectedName = ResourceKit.nameOf(ResourceKit.residOf(ORIGIN_URL), "png");
        assertEquals(expectedName, action.getName());
        assertEquals("/tmp/a/" + expectedName, action.getFilePath());
    }

    @Test
    public void testBuildFilePathPermanent() {
        StoreRule rule = StoreRule.of("/weibo/image", "abc.png", true);
        assertEquals("/rt/weibo/image/abc.png", ResourceStoreKit.buildFilePath(rule));
    }

    @Test
    public void testBuildFilePathTemporary() {
        StoreRule rule = StoreRule.of("/weibo/image", "abc.png", false);
        assertEquals("/tmp/weibo/image/abc.png", ResourceStoreKit.buildFilePath(rule));
    }

    @Test
    public void testBuildFilePathNormalize() {
        assertEquals("/rt/weibo/image/abc.png",
                ResourceStoreKit.buildFilePath(StoreRule.of("weibo/image/", "abc.png", true)));
        assertEquals("/tmp/weibo/image/abc.png",
                ResourceStoreKit.buildFilePath(StoreRule.of("/weibo/image", "abc.png", false)));
    }

    @Test
    public void testBuildFilePathNullRule() {
        NullPointerException ex = assertThrows(NullPointerException.class,
                () -> ResourceStoreKit.buildFilePath(null));
        assertEquals("rule", ex.getMessage());
    }
}
