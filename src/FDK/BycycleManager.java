/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package FDK;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Contributor
 */
// q 4.1
public class BycycleManager {

    //q 4.2
    private Bicycle[] arr = new Bicycle[100];
    private int size = 0;
    // q 4.3

    public BycycleManager() {
        try {
            Scanner scFile = new Scanner(new File("Bicycle.txt"));
            while (scFile.hasNext()) {
                //retrive a line of text from the file
                String line = scFile.nextLine();
                //create scanner to spilt line into tokens based on the delimiter
                Scanner scLine = new Scanner(line).useDelimiter("#");
                // retrive id
                int id = scLine.nextInt();
                //retrive a string that stores the date
                String date = scLine.next();
                DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy/MM/dd");
                LocalDate dt = LocalDate.parse(date, f);
                // retrive w
                String w = scLine.next();
                if (scLine.hasNext()) {
                    String type = scLine.next();
                    arr[size] = new Fixitup(type, id, dt, w);
                } else {
                    arr[size] = new Bicycle(id, dt, w);
                }
                size++;
                scLine.close();
            }
            scFile.close();
        } catch (FileNotFoundException ex) {
            System.out.println("File not found" + ex);
        }

    }// end constructor
    //q 4.4

    public String displayAllBicycles() {
        String ans = "";
        for (int i = 0; i < size; i++) {
            ans = ans + arr[i] + "\n";
        }
        return ans;
    }

    //q 4.5 bicycle count for only one 
    public int BicycleCount(String a) {
        int count = 0;
        for (int i = 0; i < size; i++) {
            // all loops have the original counter 
            if (arr[i].getW().equalsIgnoreCase(a)) {
                count++;
            } else {
                count++;
            }
        }
        return count;
    }
//Bicycle count
    //q 4.6
    public String TotalCost(){
        double ans = 0;
        String t = "";
        for (int i = 0; i < size; i++) {
            if (arr[i] instanceof Fixitup) {
                Fixitup f = (Fixitup) arr[i];
                ans = ans + f.cost();
                t = t + f.toString() + "\n";
            }
        }
        t = t+ans;
        return t;
    }
    
    //q 7.1
    public void Vacancy(){
        try {
            Scanner scFile = new Scanner(new File("Vacancy.txt"));
            while(scFile.hasNext()){
                String line = scFile.nextLine();
                Scanner scLine = new Scanner(line).useDelimiter("#");
                String sponsor = scLine.next();
                
            }
            
        } catch (FileNotFoundException ex) {
            System.out.println("File not found");
        }
    }
    
    
    //nb good search nb
    private int search(int id){
        int pos =-1;
        int i =0;
        boolean found = false;
        while((i< size)&& (found = false)){
            if (arr[i].getId() == id) {
                pos = i;
                found = true;
            }
            i++;
        }
        return pos;
    }
    
    
    
}
