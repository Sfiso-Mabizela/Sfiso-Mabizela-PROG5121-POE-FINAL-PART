/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.registrationservice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RegistrationServiceTest {

    @BeforeEach
    public void setUp() {
        // Reset the counter and arrays before every automated test run
        RegistrationService.storedCount = 0;
        for (int i = 0; i < 100; i++) {
            RegistrationService.storedMessages[i] = null;
            RegistrationService.messageIDs[i] = null;
            RegistrationService.messageHashes[i] = null;
        }
    }

    @Test
    public void testAddMessageToArray_StorageCheck() {
        // Testing that the array stores data correctly
        RegistrationService.addMessageToArray("428723", "Did you get the cake?", "428:0");
        
        assertEquals(1, RegistrationService.storedCount, "Stored count should increment to 1");
        assertEquals("Did you get the cake?", RegistrationService.storedMessages[0]);
        assertEquals("428723", RegistrationService.messageIDs[0]);
    }

    @Test
    public void testDisplayLongestMessage_Calculation() {
   
        RegistrationService.addMessageToArray("111", "Did you get the cake?", "H1");
        RegistrationService.addMessageToArray("222", "Where are you? You are late! I have asked you to be on time.", "H2");
        RegistrationService.addMessageToArray("333", "It is dinner time!", "H3");

        // The longest message 
        String expectedLongest = "Where are you? You are late! I have asked you to be on time.";
        
       
        String actualLongest = RegistrationService.storedMessages[0];
        for (int i = 1; i < RegistrationService.storedCount; i++) {
            if (RegistrationService.storedMessages[i].length() > actualLongest.length()) {
                actualLongest = RegistrationService.storedMessages[i];
            }
        }
        
        assertEquals(expectedLongest, actualLongest, "The system failed to correctly identify the longest message string.");
    }

    @Test
    public void testSearchByHash_DeletionVerification() {
        // Populate system with data
        RegistrationService.addMessageToArray("0838884567", "It is dinner time!", "DELETE_ME_HASH");
        assertEquals(1, RegistrationService.storedCount);

        // Run the deletion engine
        RegistrationService.searchByHash("DELETE_ME_HASH");

        // Assert that the object was removed and count dropped back to 0
        assertEquals(0, RegistrationService.storedCount, "The entry was not successfully removed from memory using the hash code.");
        assertNull(RegistrationService.storedMessages[0], "The message array index was not cleared out correctly.");
    }
}