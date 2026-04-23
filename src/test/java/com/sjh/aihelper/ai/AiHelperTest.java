package com.sjh.aihelper.ai;

import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AiHelperTest {

    @Resource
    private AiHelper aiCodeHelper;

    @Test
    void chat() {
        aiCodeHelper.chat("你好");
    }

    @Test
    void chatWithMessage() {
        UserMessage userMessage = UserMessage.from(
                TextContent.from("描述图片"),
                ImageContent.from("https://img.3dmgame.com/uploads/images/news/20260423/1776945015_292749_jpg_r.jpg")
        );
        aiCodeHelper.chatWithMessage(userMessage);
    }
}