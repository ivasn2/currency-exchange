package com.example.app;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        
        System.out.println(DatabaseConnection.getConnection());
        DatabaseInitializer.initialize();
    }
}
