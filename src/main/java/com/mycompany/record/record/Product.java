
package com.mycompany.record.record;

public record Product (String name,double price) {
    
    
    public Product{
    if (price<0){
        System.out.println("No se puede ingresar valores negativos");
    }
   
    }
   public String displayInfo(){
   return "name:"+ name + "prince:"+price;
   
   } 
}
