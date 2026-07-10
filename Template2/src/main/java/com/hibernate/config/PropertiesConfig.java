package com.hibernate.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Properties;

import com.hibernate.exception.InternalServiceException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.io.*;

//@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PropertiesConfig {

    private static final Properties PROPERTIES=new Properties();
    private static final PropertiesConfig instance=new PropertiesConfig();

    private PropertiesConfig(){
        List<String> filesToLoad= Arrays.asList("message.properties");
        for(String fileName:filesToLoad){
            try(InputStream inputStream=getClass().getClassLoader().getResourceAsStream(fileName)){
                if (inputStream!=null){
                    PROPERTIES.load(inputStream);
                }else {
                    throw new InternalServiceException("Failed to load"+fileName);
                }
            } catch (IOException e) {
                throw new InternalServiceException(e.getMessage());
            }
        }
    }
    public static PropertiesConfig getInstance(){
        return instance;
    }

    public String getProperties(String key){
        return PROPERTIES.getProperty(key);
    }
}