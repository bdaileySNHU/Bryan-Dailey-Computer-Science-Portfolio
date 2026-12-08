package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import projectOne.Contact;
import projectOne.ContactService;

class ContactServiceTest {

	ContactService testContactService = new ContactService();
	Contact testContactOne = new Contact("01","Steve","Rogers","1234567890","123 Main St");

	
	@Test
	void testAddContact() {
		testContactService.addContact(testContactOne);
		assertTrue(testContactService.getContact("01").equals(testContactOne));

	}
	
	@Test
	void testRemoveContact() {
		testContactService.addContact(testContactOne);
		testContactService.removeContact("01");
		assertNull(testContactService.getContact("01"));
		
	}
	
	@Test
	void testUpdateContactFirstName() {
		testContactService.addContact(testContactOne);
		testContactService.updateContactFirstName("01", "Bucky");
		assertTrue(testContactService.getContact("01").getFirstName().equals("Bucky"));
	}
	
	@Test
	void testUpdateContactLastName() {
		testContactService.addContact(testContactOne);
		testContactService.updateContactLastName("01", "Barnes");
		assertTrue(testContactService.getContact("01").getLastName().equals("Barnes"));
	}
	
	@Test
	void testUpdateContactPhone() {
		testContactService.addContact(testContactOne);
		testContactService.updateContactPhone("01", "9876543210");
		assertTrue(testContactService.getContact("01").getPhone().equals("9876543210"));
	}
	
	@Test
	void testUpdateContactAddress() {
		testContactService.addContact(testContactOne);
		testContactService.updateContactAddress("01", "456 Oak St");
		assertTrue(testContactService.getContact("01").getAddress().equals("456 Oak St"));
	}
	

}
