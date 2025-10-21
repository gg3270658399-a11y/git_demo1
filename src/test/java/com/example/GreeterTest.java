package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Greeter类的单元测试
 */
public class GreeterTest {

    @Test
    public void testGreet() {
        Greeter greeter = new Greeter();
        String result = greeter.greet("测试用户");
        assertTrue(result.contains("测试用户"));
        assertTrue(result.contains("欢迎"));
    }
}