package com.library.patterns;

public class DatabaseConfig {

    private static DatabaseConfig instance;

    private DatabaseConfig(){}

    public static DatabaseConfig getInstance(){
        if(instance == null){
            instance = new DatabaseConfig();
        }
        return instance;
    }

    public String getUrl(){
        return "jdbc:postgresql://localhost:5432/librarydb";
    }
}
