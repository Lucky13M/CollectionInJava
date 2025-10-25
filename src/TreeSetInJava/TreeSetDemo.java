/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TreeSetInJava;

import java.util.*;
/**
 *
 * @author pc
 */
public class TreeSetDemo 
{
    public static void main(String[] args)
    {
        TreeSet<String> treeSet = new TreeSet<>();
        
        treeSet.add("B");
        treeSet.add("A");
        treeSet.add("C");
        treeSet.add("C");
        
        System.out.println(treeSet);
    }
}
