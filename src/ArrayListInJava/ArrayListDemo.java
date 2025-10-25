/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ArrayListInJava;

import java.util.*;

/**
 *
 * @author pc
 */
public class ArrayListDemo 
{
    public static void main(String[] args)
    {
        List<Integer> arrayList = new ArrayList<>(5);
        
        for(int i = 1; i <= 5; i++)
        {
            arrayList.add(i);
            
            //printing elements 
            System.out.println(arrayList);   
        }
        
        //removing elements at index 3
        arrayList.remove(3);
        //Displaying the ArrayList after deletion
        System.out.println("Printed ArrayList after removing index 3" + arrayList);
        
        //printing  elements one by one.
        System.out.println("Printed ArrayList one by one");
        for(int l = 0; l < arrayList.size(); l++)
        {
            System.out.print(arrayList.get(l) + " ");
        }  
        
        //We can also use enhaced for loop to all items 
        for(int item : arrayList)
        {
            System.out.print(item);
        }
    }
}
