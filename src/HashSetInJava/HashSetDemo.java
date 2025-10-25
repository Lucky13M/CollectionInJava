/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HashSetInJava;

import java.util.*;

/**
 *
 * @author pc
 */
public class HashSetDemo 
{
    public static void main(String[] args)
    {
        HashSet<String> hashSet = new HashSet<>();
        
        hashSet.add("A");
        hashSet.add("B");
        hashSet.add("C");
        hashSet.add("C");
        
        System.out.println(hashSet);
        
        System.out.println("List Contains C or Not? "+ hashSet.contains("C"));
        
        hashSet.remove("A");
        System.out.println("List After removing A: "+hashSet);
        
        for(String item: hashSet)
        {
            System.out.println(item);
        }
        
    }
}
