/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class Conditioner {
   String name;
   String color;
   public int price;
   
   public Conditioner(String name, String colors,int price){
       this.name = name;
       this.color = colors;
       this.price = price;
   }
   public Conditioner(){
   }
   
@Override
        public String toString(){
           String info = String.format(
                   "NAME: %-15s  COLOR: %-15s \t PRICE: %.2f", 
                   name, color, price
                   
           );
           return info;    
}         
   }
   
        
    
    
    
        
    }
 

