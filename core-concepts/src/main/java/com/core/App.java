package com.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.core.concepts.car;
import com.core.concepts.engine;

public class App {
    public static void main(String[] args) {
        System.out.println("project started");
       ApplicationContext container=new ClassPathXmlApplicationContext("config.xml");
       
       Object engine1=container.getBean("engine1",engine.class);
       ((engine) engine1).startEngine();
    }
}
