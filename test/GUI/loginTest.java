/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

import junit.framework.TestCase;
import db.database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import static junit.framework.TestCase.assertFalse;
import static junit.framework.TestCase.assertNotNull;
import static junit.framework.TestCase.assertTrue;
import static junit.framework.TestCase.fail;

/**
 *
 * @author user
 */
public class loginTest extends TestCase {
    
    public loginTest(String testName) {
        super(testName);
    }
    
    protected void setUp() throws Exception {
        super.setUp();
    }
    
    protected void tearDown() throws Exception {
        super.tearDown();
    }

    /**
     * Test of main method, of class login.
     */
    
    public void testDatabaseConnection() {
        System.out.println("Testing database connection");
        try {
            Connection con = database.getConnection();
            assertNotNull("Database connection should not be null", con);
            con.close();
        } catch (Exception e) {
            fail("Database connection failed: " + e.getMessage());
        }
    }
    public void testValidLogin() {
        System.out.println("Testing valid login");
        String username = "asma";
        String password = "asma@123";
        String role = "user";
        boolean loginSuccess = false;

        try {
            Connection con = database.getConnection();
            String query = "SELECT username, password FROM user WHERE username=? AND password=? AND role=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, username);
            pst.setString(2, password);
            pst.setString(3, role);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                loginSuccess = true;
            }
            con.close();
        } catch (Exception e) {
            fail("Database query failed: " + e.getMessage());
        }

        assertTrue("Valid credentials should result in successful login", loginSuccess);
    }

    /**
     * Test of invalid login.
     */
    public void testInvalidLogin() {
        System.out.println("Testing invalid login");
        String username = "wrongUser";
        String password = "wrongPass";
        String role = "User";
        boolean loginSuccess = false;

        try {
            Connection con = database.getConnection();
            String query = "SELECT username, password FROM user WHERE username=? AND password=? AND role=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, username);
            pst.setString(2, password);
            pst.setString(3, role);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                loginSuccess = true;
            }
            con.close();
        } catch (Exception e) {
            fail("Database query failed: " + e.getMessage());
        }

        assertFalse("Invalid credentials should not result in successful login", loginSuccess);
    }

    
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        login.main(args);
        // TODO review the generated test code and remove the default call to fail.
        
    }
    
}
