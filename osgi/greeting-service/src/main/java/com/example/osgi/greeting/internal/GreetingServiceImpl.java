package com.example.osgi.greeting.internal;

import com.example.osgi.greeting.api.GreetingService;

public class GreetingServiceImpl implements GreetingService {

    @Override
    public String greet(String name) {
        return "Hola " + name + ", bienvenido a OSGi con Apache Karaf!";
    }
}
