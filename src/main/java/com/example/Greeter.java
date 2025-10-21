package com.example;

/**
 * 问候服务类
 */
public class Greeter {
    /**
     * 向指定的人或实体发出问候
     * @param name 要问候的对象名称
     * @return 问候语
     */
    public String greet(String name) {
        return "欢迎，" + name + "！这是一个简单的Java项目。";
    }
}