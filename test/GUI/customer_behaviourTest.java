/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

import Code.product_code;
import java.util.ArrayList;
import junit.framework.TestCase;
import static junit.framework.TestCase.assertNotNull;
import static junit.framework.TestCase.assertTrue;
import static junit.framework.TestCase.fail;

/**
 *
 * @author user
 */
public class customer_behaviourTest extends TestCase {
    
    public customer_behaviourTest(String testName) {
        super(testName);
    }
    
    protected void setUp() throws Exception {
        super.setUp();
    }
    
    protected void tearDown() throws Exception {
        super.tearDown();
    }

    /**
     * Test of ProductList method, of class customer
     */
    public void testProductList() {
        System.out.println("Testing ProductList method");
        customer_behaviour instance = new customer_behaviour();
        try {
            ArrayList<product_code> result = instance.ProductList();
            assertNotNull("ProductList should not return null", result);
            // Optionally, check that the list has at least one item if the DB has data
            // assertTrue("ProductList should have at least one product", result.size() > 0);
        } catch (Exception e) {
            fail("ProductList method threw an exception: " + e.getMessage());
        }
    }

    /**
     * Test of show_sales method, of class customer_
     */
    public void testShow_sales() {
        System.out.println("Testing show_sales method");
        customer_behaviour instance = new customer_behaviour();
        try {
            instance.show_sales();
            assertTrue("show_sales executed successfully", true);
        } catch (Exception e) {
            fail("show_sales method threw an exception: " + e.getMessage());
        }
    }

    /**
     * Test of main method, of class customer
     */
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        customer_behaviour.main(args);
        // TODO review the generated test code and remove the default call to fail.
        
    }
    
}
