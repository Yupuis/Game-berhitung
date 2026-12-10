/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication4;

import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author niko
 */
public class PrintStatistic<T> {
    
    private FileWriter writer;
    
    public void write(T object, String filepath) {
        try {
        writer = new FileWriter(filepath);
        writer.write(object.toString());
        writer.close();
        System.out.println("Success!");
        } catch (IOException e) {
            System.out.println("Failed");
        }
    }
}
