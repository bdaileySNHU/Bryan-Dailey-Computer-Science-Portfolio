package projectOne;

public class Contact {
	String ID; // Contact ID
	String firstName; // First name
	String lastName; // Last name
	String phone; // Phone number
	String address; // Address
	
	
	
	public Contact() {
	}
	/**
	 * Constructor for Contact class
	 */
	public Contact(String ID, String firstName, String lastName, String phone, String address) {
		
		if(ID == null || ID.length() > 10) {
			throw new IllegalArgumentException("Invalid ID");
		}
		if(firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid First Name");
		}
		if(lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid Last Name");
		}
		if(phone ==	null || phone.length() != 10) {
			throw new IllegalArgumentException("Invalid Phone Number");
		}
		if(address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid Address");
		}
		
		this.ID = ID;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.address = address;
		
	}
	
	/**
	 * Getter method for ID
	 * @return the ID of the contact.
	 */
	public String getID() {
		return ID;
	}
	
	/**
	 * Setter method for First Name
	 * @param firstName
	 */
	public void setFirstName(String firstName) {
		if(firstName ==	null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid First Name");
		}
		this.firstName = firstName;
	}
	
	/**
	 * Getter method for First Name
	 * @return the First Name of the contact.
	 */
	public String getFirstName() {
		return firstName;
	}
	
	/**
	 * Setter method for Last Name
	 * @param lastName
	 */
	public void setLastName(String lastName) {
		if(lastName ==	null || lastName.length() >	10) {
			throw new IllegalArgumentException("Invalid Last Name");
		}
		this.lastName = lastName;
	}
	
	/**
	 * Getter method for Last Name
	 * @return the Last Name of the contact.
	 */
	public String getLastName() {
		return lastName;
	}
	
	/**
	 * Setter method for Phone Number
	 * @param phone
	 */
	public void setPhone(String phone) {
		if(phone == null || phone.length() != 10) {
			throw new IllegalArgumentException("Invalid Phone Number");
		}
		this.phone = phone;
	}
	
	/**
	 * Getter method for Phone Number
	 * @return the Phone Number of the contact.
	 */
	public String getPhone() {
		return phone;
	}
	
	/**
	 * Setter method for Address
	 * @param address
	 */
	public void setAddress(String address) {
		if(address ==	null || address.length() >	30) {
			throw new IllegalArgumentException("Invalid Address");
		}
		this.address = address;
	}
	
	/**
	 * Getter method for Address
	 * @return the Address of the contact.
	 */
	public String getAddress() {
		return address;
	}

}
