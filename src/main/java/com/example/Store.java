package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Store {
    protected static List<String> readContent(){
        try{
            return tryReadContent();
        } catch(FileNotFoundException e) {
            System.err.println("Hiba! A fájl nem található!" + e.getMessage());
            return new ArrayList<>();
        }
    }
    protected void writeTour(){}

    protected static List<String> tryReadContent() throws FileNotFoundException{
        List<String> tourList = new ArrayList<>();
        File file = new File("turak.txt");
        Scanner scan = new Scanner(file, "utf-8");

        while(scan.hasNext()){
            tourList.add(scan.nextLine());
        }
        scan.close();
        return tourList;
    }
}
