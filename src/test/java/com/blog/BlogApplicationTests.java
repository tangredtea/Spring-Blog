package com.blog;

import com.blog.dao.BlogDao;
import com.blog.service.MessageService;
import com.blog.service.RedisService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest
class BlogApplicationTests {

    // The Docker smoke test exercises the real database and cache.
    @MockBean
    private BlogDao blogDao;

    @MockBean
    private MessageService messageService;

    @MockBean
    private RedisService redisService;

    @Test
    void contextLoads() {
    }
}
