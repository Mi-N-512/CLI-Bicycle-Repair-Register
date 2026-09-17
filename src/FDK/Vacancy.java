/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package FDK;

/**
 *
 * @author Contributor
 */
// q 6.1
public class Vacancy {
    
    private String company;
    private Bicycle[] bicycle;
    private int size = 0;

    //q 6.2
    public Vacancy(String incompany, Bicycle[] inbicycle) {
        company = incompany;
        bicycle = inbicycle;
    }
    
    //q 6.3

    @Override
    public String toString() {
        String ans = "";
        ans = "SPONSORED BT :" + "\t" + company.toUpperCase() + "\n \t" ;
        for (int i = 0; i < bicycle.length; i++) {
            ans = ans + bicycle[i].toString()+ "\n\t";
        }
        return ans;
    }
    


 
    
    
    
}
