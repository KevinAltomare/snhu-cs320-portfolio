/*
 * Kevin Altomare
 * CS 320
 * Module 3 Milestone
 */

package com.cs320;

import java.util.HashMap;
import java.util.Map;

// Manages contacts in memory, including add, update, and delete.
public class ContactService {
    // Stores contacts using contact ID as the key.
    private final Map<String, Contact> contacts = new HashMap<>();
    // Adds a contact if the ID is unique.
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact is required");
        }

        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Duplicate contact ID");
        }

        contacts.put(contact.getContactId(), contact);
    }
    // Removes a contact by contact ID.
    public void deleteContact(String contactId) {
        contacts.remove(contactId);
    }
    // Updates contact information for an existing contact.
    public void updateContact(String contactId,
                              String firstName,
                              String lastName,
                              String phone,
                              String address) {

        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        Contact updatedContact = new Contact(
                contactId, firstName, lastName, phone, address);
        contact.setFirstName(updatedContact.getFirstName());
        contact.setLastName(updatedContact.getLastName());
        contact.setPhone(updatedContact.getPhone());
        contact.setAddress(updatedContact.getAddress());
    }
    // Returns a contact by contact ID.
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }
}
