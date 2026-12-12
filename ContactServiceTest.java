/*
 * Kevin Altomare
 * CS 320
 * Module 3 Milestone
 */

package com.cs320;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

// Unit tests for ContactService operations.
public class ContactServiceTest {
    // Verifies that a contact can be successfully added.
    @Test
    void testAddContact() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1",
                "John",
                "Smith",
                "1234567890",
                "123 Main St");

        service.addContact(contact);

        assertNotNull(service.getContact("1"));
    }

    // Verifies that duplicate contact IDs aren't allowed.
    @Test
    void testAddContactRejectsNullAndDuplicateIds() {
        ContactService service = new ContactService();

        Contact contact1 = new Contact(
                "1",
                "John",
                "Smith",
                "1234567890",
                "123 Main St");

        Contact contact2 = new Contact(
                "1",
                "Jane",
                "Doe",
                "1112223333",
                "456 Oak Ave");

        assertThrows(IllegalArgumentException.class,
                () -> service.addContact(null));

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class,
                () -> service.addContact(contact2));
    }
    // Verifies that a contact can be deleted by ID.
    @Test
    void testDeleteContact() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1",
                "John",
                "Smith",
                "1234567890",
                "123 Main St");

        service.addContact(contact);
        service.deleteContact("1");

        assertNull(service.getContact("1"));
    }

    // Verifies that all updatable fields can be changed.
    @Test
    void testUpdateContact() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1",
                "John",
                "Smith",
                "1234567890",
                "123 Main St");

        service.addContact(contact);

        service.updateContact(
                "1",
                "Jane",
                "Doe",
                "1112223333",
                "456 Oak Ave");

        assertEquals("Jane",
                service.getContact("1").getFirstName());
        assertEquals("Doe", service.getContact("1").getLastName());
        assertEquals("1112223333", service.getContact("1").getPhone());
        assertEquals("456 Oak Ave", service.getContact("1").getAddress());
        assertEquals("1", service.getContact("1").getContactId());
    }
    // Verifies that invalid updates do not partially modify a contact.
    @Test
    void testInvalidUpdateDoesNotPartiallyChangeContact() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1", "John", "Smith", "1234567890", "123 Main St");

        service.addContact(contact);

        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("1", "Jane", "Doe", "invalid", "456 Oak Ave"));

        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    // Verifies that updating a non-existent contact fails.
    @Test
    void testUpdateMissingContactFails() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("missing", "Jane", "Doe", "1112223333", "Address"));
    }
}