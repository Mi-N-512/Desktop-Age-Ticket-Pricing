/*Contributor 2020/08/04
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ticketlu7pg119;

import javax.swing.JOptionPane;

/**
 *
 * @author Contributor
 */
public class TicketLu7pg119 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
  int age = Integer.parseInt (JOptionPane.showInputDialog ("enter your age"));
  int price;
  if (age<12)
  {
   price = 100;
  }
   else
  {
   price = 150;
  }
   JOptionPane.showMessageDialog(null,"your ticket costs R"+ price);
        
        
        
        
        
    }
    
}
