package com.example;

/**
 * 简单的Java应用程序主类
 */
public class App {
    /**
     * 应用程序的入口点
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        System.out.println("Hello, 华为软件开发生产线!");
        Greeter greeter = new Greeter();
        System.out.println(greeter.greet("Java开发者"));
    }
}