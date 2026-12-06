package com.example.ecommerse.bd;

import java.io.FileInputStream;
import java.util.Properties;

public class Conexion {
    private static Properties props = new Properties();

    static {
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            props.load(fis);
        } catch (Exception ex) {
            System.err.println(ex);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }
}

