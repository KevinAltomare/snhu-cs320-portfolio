/*
 * Kevin Altomare
 * CS 320
 * Module 3 Milestone
 */

package com.cs320;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

// Unit tests for the Contact class.
public class ContactTest {
    // Verifies that a valid contact can be created.
    @Test
    void testValidContact() {
        Contact contact = new Contact(
                "123",
                "John",
                "Smith",
                "1234567890",
                "123 Main St");

        assertEquals("123", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }
    // Verifies that a null contact ID is rejected.
    @Test
    void testNullContactId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(null, "John", "Smith",
                        "1234567890", "Address"));
    }

    // Verifies that contact IDs longer than 10 characters are rejected.
    @Test
    void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("12345678901", "John", "Smith",
                        "1234567890", "Address"));
    }
    // Verifies that a null first name is rejected.
    @Test
    void testNullFirstName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", null, "Smith",
                        "1234567890", "Address"));
    }
    // Verifies that first names longer than 10 characters are rejected.
    @Test
    void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "12345678901", "Smith",
                        "1234567890", "Address"));
    }
    // Verifies that a null last name is rejected.
    @Test
    void testNullLastName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "John", null,
                        "1234567890", "Address"));
    }
    // Verifies that last names longer than 10 characters are rejected.
    @Test
    void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "John", "12345678901",
                        "1234567890", "Address"));
    }
    // Verifies that a null phone number is rejected.
    @Test
    void testNullPhone() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "John", "Smith",
                        null, "Address"));
    }
    // Verifies that phone numbers with fewer than 10 digits are rejected.
    @Test
    void testPhoneTooShort() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "John", "Smith",
                        "123456789", "Address"));
    }

    // Verifies that phone numbers with more than 10 digits are rejected.
    @Test
    void testPhoneTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(
                        "1",
                        "John",
                        "Smith",
                        "12345678901",
                        "Address"));
    }
    // Verifies that phone numbers containing non-numeric characters are rejected.
    @Test
    void testPhoneContainsLetters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "John", "Smith",
                        "12345abcde", "Address"));
    }
    // Verifies that a null address is rejected.
    @Test
    void testNullAddress() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "John", "Smith",
                        "1234567890", null));
    }
    // Verifies that addresses longer than 30 characters are rejected.
    @Test
    void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "John", "Smith",
                        "1234567890",
                        "1234567890123456789012345678901"));
    }
}