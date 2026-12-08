package projectOne;

import java.util.HashMap;
import java.util.Map;


public class ContactService {
	
	private Map<String, Contact> contacts = new HashMap<>(); // Map to store contacts

	public ContactService() {
		// TODO Auto-generated constructor stub
	}
	
	/**
	 * Adds a contact to the service.
	 * @param contact
	 */
	public void addContact(Contact contact) {
		contacts.put(contact.getID(),contact);
	}
	
	/**
	 * Gets a contact from the service by ID.
	 * @param id
	 * @return the contact with the specified ID.
	 */
	public Contact getContact(String id) {
		return contacts.get(id);
	}
	
	/**
	 * Removes a contact from the service.
	 * @param id
	 */
	public void removeContact(String id) {
		contacts.remove(id);
	}
	
	/**
	 * Updates the first name of a contact.
	 * @param id
	 * @param newFirstName
	 */
	public void updateContactFirstName(String id, String newFirstName) {
		contacts.get(id).setFirstName(newFirstName);
	}
	
	/**
	 * Updates the last name of a contact.
	 * @param id
	 * @param newLastName
	 */
	public void updateContactLastName(String id, String newLastName) {
		contacts.get(id).setLastName(newLastName);
	}
	
	/**
	 * Updates the phone number of a contact.
	 * @param id
	 * @param newPhoneNumber
	 */
	public void updateContactPhone(String id, String newPhoneNumber) {
		contacts.get(id).setPhone(newPhoneNumber);
	}
	
	/**
	 * Updates the address of a contact.
	 * @param id
	 * @param newAddress
	 */
	public void updateContactAddress(String id, String newAddress) {
		contacts.get(id).setAddress(newAddress);
	}

}
