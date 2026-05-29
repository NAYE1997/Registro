
package com.mycompany.record;

import com.mycompany.record.record.Persona;
import com.mycompany.record.record.Product;

public class Record {

    public static void main(String[] args) {
        
       
        
        Persona persona = new Persona("nayeli ",19);
        System.out.println("data One:"+persona.name());
        System.out.println("Edad:"+persona.age());
        
        Product product =new Product ("Maiz",-20);
        product.displayInfo();
        
        
        
    }
}
