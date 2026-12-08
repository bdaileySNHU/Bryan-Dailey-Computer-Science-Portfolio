package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import projectOne.Contact;

class ContactTest {

	//Constructor tests
	@Test
	void testContactClass() {
		Contact contact = new Contact("00","Steve","Rogers","1234567890","123 Main St");
		assertTrue(contact.getID().equals("00"));
		assertTrue(contact.getFirstName().equals("Steve"));
		assertTrue(contact.getLastName().equals("Rogers"));
		assertTrue(contact.getPhone().equals("1234567890"));
		assertTrue(contact.getAddress().equals("123 Main St"));
	}
	
	@Test
	void testContactClassIDTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345678901", "Steve", "Rogers", "1234567890", "123 Main St");
		});
	}
	
	@Test
	void testContactClassIDIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null, "Steve", "Rogers", "1234567890", "123 Main St");
		});
	}
	
	
	@Test
	void testContactClassFirstNameTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "StevenRogers", "Rogers", "1234567890", "123 Main St");
		});
	}
	
	@Test
	void testContactClassFirstNameIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", null, "Rogers", "1234567890", "123 Main St");
		});
	}
	
	@Test
	void testContactClassLastNameTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Steve", "SteveRogers", "1234567890", "123 Main St");
		});
	}
	
	@Test
	void testContactClassLastNameIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Steve", null, "1234567890", "123 Main St");
		});
	}
	
	@Test
	void testContactClassPhoneTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Steve", "Rogers", "12345678901", "123 Main St");
		});
	}
	
	@Test
	void testContactClassPhoneIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Steve", "Rogers", null, "123 Main St");
		});
	}
	
	@Test
	void testContactClassAddressTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Steve", "Rogers", "1234567890", "123 Main St Brooklyn New York 12345");
		});
	}
	
	@Test
	void testContactClassAddressIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Steve", "Rogers", "1234567890", null);
		});
	}
	
	//Set First Name tests
	@Test
	void testSetFirstName() {
		Contact contact = new Contact("00","Steve","Rogers","1234567890","123 Main St");
		contact.setFirstName("Bucky");
		assertTrue(contact.getFirstName().equals("Bucky"));
	}
	
	@Test
	void testSetFirstNameTooLong() {
		
		Contact contact = new Contact();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName("BuckyBarnesJr");
        });
        assertEquals("Invalid First Name", exception.getMessage());
	}
	
	@Test
	void testSetFirstNameNull() {
		
		Contact contact = new Contact();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName(null);
        });
        assertEquals("Invalid First Name", exception.getMessage());
	}
	
	//Set Last Name tests
	@Test
	void testSetLastName() {
		Contact contact = new Contact("00","Steve","Rogers","1234567890","123 Main St");
		contact.setLastName("Barnes");
		assertTrue(contact.getLastName().equals("Barnes"));
	}
	
	@Test
	void testSetLastNameTooLong() {
		
		Contact contact = new Contact();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName("BuckyBarnesJr");
        });
        assertEquals("Invalid Last Name", exception.getMessage());
	}
	
	@Test
	void testSetLastNameNull() {
		
		Contact contact = new Contact();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName(null);
        });
        assertEquals("Invalid Last Name", exception.getMessage());
	}
	
	//Set Phone tests
	@Test
	void testSetPhone() {
		Contact contact = new Contact("00","Steve","Rogers","1234567890","123 Main St");
		contact.setPhone("0123456789");
		assertTrue(contact.getPhone().equals("0123456789"));
	}
	
	@Test
	void testSetPhoneTooLong() {
		
		Contact contact = new Contact();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("12345678901");
        });
        assertEquals("Invalid Phone Number", exception.getMessage());
	}
	
	@Test
	void testSetPhoneNull() {
		
		Contact contact = new Contact();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone(null);
        });
        assertEquals("Invalid Phone Number", exception.getMessage());
	}
	
	//Set Address tests
	@Test
	void testSetAddress() {
		Contact contact = new Contact("00","Steve","Rogers","1234567890","123 Main St");
		contact.setAddress("14 E West St");
		assertTrue(contact.getAddress().equals("14 E West St"));
	}
	
	@Test
	void testSetAddressTooLong() {
		
		Contact contact = new Contact();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress("123 Main St Brooklyn New York 12345");
        });
        assertEquals("Invalid Address", exception.getMessage());
	}
	
	@Test
	void testSetAddressNull() {
		
		Contact contact = new Contact();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress(null);
        });
        assertEquals("Invalid Address", exception.getMessage());
	}

}
