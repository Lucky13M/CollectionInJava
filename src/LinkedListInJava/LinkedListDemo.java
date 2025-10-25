/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LinkedListInJava;

import java.util.*;

/**
 *
 * @author pc
 */
public class LinkedListDemo 
{
    public static void main(String[] args)
    {
        LinkedList<String> list = new LinkedList<>();
        
        list.add("A");
        list.add("B");
        System.out.println(list); 
        
        list.addLast("C");
        System.out.println(list);
        
        list.addFirst("D");
        System.out.println(list);
        
        list.add(2, "E");
        System.out.println(list);
        
    }
    
}
