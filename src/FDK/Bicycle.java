/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package FDK;

import java.time.*;

/**
 *
 * @author Contributor
 */
//q 2.1
public class Bicycle {
    private int id;
    private LocalDate servicedate;
    private String w= "";
    
    //2.2

    public Bicycle(int id, LocalDate servicedate , String inwherehiredfrom ) {
        id = id;
        servicedate = servicedate;
       w  = inwherehiredfrom;
}

    public int getId() {
        return id;
    }

    public LocalDate getServicedate() {
        return servicedate;
    }

    public String getW() {
        return w;
    }

    @Override
    public String toString() {
        return " where hired from:"  + w + "\t" + "bike id " + id + "\n \t Service date : " + servicedate;
    }
    
    
}
