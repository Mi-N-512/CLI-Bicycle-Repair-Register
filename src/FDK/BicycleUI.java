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
//q 5.1
public class BicycleUI {
    public static void main(String[] args) {
        //q 5.2
        BycycleManager link = new BycycleManager();
        
        //q 5.3.1
        // dispaly all bicyles
        String dab = link.displayAllBicycles();
        System.out.println(dab);
        
        // 5.3.2
        //search
        System.out.println(link.BicycleCount("The Cradle of Humankind"));
        
        // q 5.3.3
        System.out.println(link.TotalCost());
        
    }
    
}
