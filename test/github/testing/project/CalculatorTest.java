/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github.testing.project;

import org.junit.Test;
import org.hamcrest.SelfDescribing;
import static org.junit.Assert.assertEquals;

/**
 *
 * @author uwama
 */
public class CalculatorTest {
    
    @Test
    public void addsTwoNumbers(){
    Calculator calculator = new Calculator();
    assertEquals("1 + 1  should equal 2", 2, calculator.add(1, 1));
    }
    
    @Test
    public void subtractTwoNumbers(){
    Calculator calculator = new Calculator();
    assertEquals("2 - 1 should equal 1", 1, calculator.subtract(2, 1));
    }
  }
    

