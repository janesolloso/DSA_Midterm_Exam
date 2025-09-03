/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class DSA_Midterm_Exam {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
       Conditioner Brand1 = new Conditioner ("keratin", "gold",10);
       Conditioner Brand2 = new Conditioner ("pantein", "violet",8);
       Conditioner Brand3 = new Conditioner ("creamsilk", "pink",9); 
       Conditioner Brand4 = new Conditioner ("dove", "white",7);
       
       Conditioner[] contiditoner = new Conditioner[10];
       
       Array list = new Array(Conditioner);
        list.addElement("Keratin");
        list.addElement("Pantein");
        list.addElement("CreamSilk");
        list.addElement("Dove");
       
        System.out.println("List of Conditioner");
        list.showElement();
        
         list.addElement("");
    }
    
}
