package com.neckfurry.finalexam;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Базовый тест для проверки контекста Spring Boot
 * Этот тест проверяет, что приложение успешно запускается
 * и все бины корректно создаются
 */
@SpringBootTest
class FinalexamApplicationTests {

    @Test
    void contextLoads() {
        // Этот тест проверяет, что Spring контекст загружается успешно
        // Если он проходит, значит базовая конфигурация приложения правильная
    }

}
