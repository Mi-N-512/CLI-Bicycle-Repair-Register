/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package FDK;

import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author Contributor
 */
//q3.1
public class Fixitup extends Bicycle {

    private String type = "";
    public static final char BIKECHAIN = 'C';
    public static final char BIKESEAT = 'S';
    public static final char BIKEBREAKS = 'B';
    public static final char BIKETYRES = 'A';

    //q 3.2
    public Fixitup(String intype, int id, LocalDate servicedate, String inwherehiredfrom) {
        super(id, servicedate, inwherehiredfrom);
        type = intype;

    }

    //q 3.3
    public double cost() {
        double temp = 0.0;
        Scanner scLine = new Scanner(type).useDelimiter(",");
        while (scLine.hasNext()) {
            char ch = scLine.next().charAt(0);
            switch (ch) {
                case 'C':
                    temp = temp + 200;
                    break;
                case 'S':
                    temp = temp + 700;
                    break;
                case 'B':
                    temp = temp + 550;
                    break;
                case 'A':
                    temp = temp + 800;
                    break;

                default:
                    System.out.println("Not valid");
            }
        }
        scLine.close();

        //check for discount
        LocalDate dt = this.getServicedate();
        // obtains current date
        LocalDate curr = LocalDate.now();
        if (curr.minusMonths(2).isBefore(dt)) {

            temp = temp * 0.70;
        }

        return temp;
    }

    //q 3.4

    @Override
    public String toString() {
        return super.toString() + "\t" + "Repair Cost R" + cost(); 
    }
    
    
}
