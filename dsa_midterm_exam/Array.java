/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class Array {
   
    Object[] lists;
    int count;

    public Array(Object[] lists) {
        this.lists = lists;
        count = 0;
    }

    public void addElement(Object o) {
        lists[count] = o;
        count += 1;
    }

    public void addElementAfter(Object o, int i) {
        count +=1;
        ShiftToRight(i);
        lists[i+1] = o;
    }

    public void delete() {
       count--;
       lists[count] = null;
    }

    public void deleteElementAt(int i) {
         lists[i] = null;
         count--;
         ShiftToLeft(i);
    }

    public int findElement(Object o) {
         for (int i = 0; i <  count; i++){
              if(o== lists[i]){
                  return i;
              }  
         }
         return -1;
         
    }

    public void showElement() {
        for (Object list : lists) {
            if (list != null){
            System.out.println(list);
        }
    }
  }
    private void ShiftToLeft(int index) {
       for (int i = index; i < count; i++) {
           lists[i] = lists [i+1];
    }
     lists[count] = null;  
  }

    private void ShiftToRight(int index) {
       for (int i = count; i >= index; i--) {
           lists[i+1] = lists[i];
    }
        
  }
}

