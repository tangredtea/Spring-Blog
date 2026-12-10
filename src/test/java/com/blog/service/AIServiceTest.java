package com.blog.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

/**
 * AI 服务单元测试
 * @author tangredtea
 */
class AIServiceTest {

    private AIService aiService;

    @BeforeEach
    void setUp() {
        aiService = new AIService();
        ReflectionTestUtils.setField(aiService, "apiKey", "");
        aiService.init();
    }

    @Test
    void testGenerateSummary_WithLongContent() {
        // Given
        String content = "这是一篇关于Spring Boot的博客文章。" +
                "Spring Boot是一个简化Spring应用开发的框架。" +
                "它提供了自动配置、起步依赖等特性，让开发者可以快速搭建项目。" +
                "本文将详细介绍Spring Boot的核心特性和使用方法。";

        // When
        String summary = aiService.generateSummary(content);

        // Then
        assertNotNull(summary);
        assertTrue(summary.length() <= 200);
    }

    @Test
    void testGenerateSummary_WithShortContent() {
        // Given
        String content = "短文测试";

        // When
        String summary = aiService.generateSummary(content);

        // Then
        assertNotNull(summary);
        assertEquals("短文测试", summary);
    }

    @Test
    void testSuggestTags() {
        // Given
        String title = "Spring Boot 入门教程";
        String content = "本文介绍如何使用 Spring Boot 快速开发 Web 应用，包括自动配置、起步依赖等核心概念。";

        // When - 如果 AI 未启用，返回空数组
        String[] tags = aiService.suggestTags(title, content);

        // Then
        assertArrayEquals(new String[0], tags);
    }

    @Test
    void testScoreArticle() {
        // Given
        String title = "测试文章标题";
        String content = "这是一篇测试文章的内容，用于测试评分功能。";

        // When
        AIService.ArticleScore score = aiService.scoreArticle(title, content);

        // Then
        assertNotNull(score);
        assertTrue(score.getScore() >= 0 && score.getScore() <= 100);
        assertNotNull(score.getSuggestion());
    }

    @Test
    void testIsEnabled() {
        assertFalse(aiService.isEnabled());

        ReflectionTestUtils.setField(aiService, "apiKey", "test-key");
        aiService.init();
        assertTrue(aiService.isEnabled());
    }

    @Test
    void testLocalSummaryGeneration() {
        // Given - HTML 内容
        String htmlContent = "<p>这是第一段</p><p>这是第二段，包含更多文字内容用于测试摘要生成功能。</p>";

        // When
        String summary = aiService.generateSummary(htmlContent);

        // Then
        assertNotNull(summary);
        assertFalse(summary.contains("<p>")); // HTML 标签应该被去除
    }
}
