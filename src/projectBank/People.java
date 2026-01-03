package projectBank;

class Person {
	String name;
	String aadarNumber;
	int birthYear;
	String emailAddress;
	String phoneNumber;
	String address;

	Person(String name, String aadarNumber, int birthYear, String emailAddress, String phoneNumber, String address) {
		this.name = name;
		this.aadarNumber = aadarNumber;
		this.birthYear = birthYear;
		this.emailAddress = emailAddress;
		this.phoneNumber = phoneNumber;
		this.address = address;
	}

	String getName() {
		return name;
	}

	boolean setName(Bank bank, String name)  {
		return bank.dataManager.setCustomerName(name, (Customer) this);
	}

	boolean setAddress(Bank bank, String address)  {
		return bank.dataManager.setCustomerAddress(address, (Customer) this);
	}

	boolean setAadarNumber(String aadarNumber) {
		this.aadarNumber = aadarNumber;
		return true;
	}

	String getAadarNumber() {
		return aadarNumber;
	}

	boolean setBirthYear(int birthYear) {
		this.birthYear = birthYear;
		return true;
	}

	int getBirthYear() {
		return birthYear;
	}

	boolean setEmail(String email) {
		emailAddress = email;
		return true;
	}

	String getEmailAddress() {
		return emailAddress.toLowerCase();
	}

	boolean setPhoneNum(String phone) {
		phoneNumber = phone;
		return true;
	}

	String getPhoneNumber() {
		return phoneNumber;
	}

	public String toString() {
		return "Name: " + name + "\nBirth year: " + birthYear + "\nEmail : " + emailAddress + "\nPhone: " + phoneNumber
				+ "\nAddress: " + address + "\n=====================================\n\n";
	}

	String getAddress() {
		return address;
	}
}

class Customer extends Person {
	static int count;
	int customerID;

	Customer(String name, String aadarNumber, int birthYear, String emailAddress, String phoneNumber, String address) {
		this(count, name, aadarNumber, birthYear, emailAddress, phoneNumber, address);
		count++;
	}

	Customer(int customerID, String name, String aadarNumber, int birthYear, String emailAddress, String phoneNumber,
			String address) {
		super(name, aadarNumber, birthYear, emailAddress, phoneNumber, address);
		this.customerID = customerID;
	}

	String getCustomerId() {
		return "zs" + customerID;
	}

	public String toString() {
		return "CustomerID: " + getCustomerId() +"\n"+ super.toString();
	}
}

class BankManager extends Person {
	Bank bank;
	double salary;
	String managerId;
	int managerPin;

	BankManager(String name, String aadarNumber, int birthYear, String emailAddress, String phoneNumber, String address,
			double salary, Bank bank, String managerId, int managerPin) {
		super(name, aadarNumber, birthYear, emailAddress, phoneNumber, address);
		this.salary = salary;
		this.bank = bank;
		this.managerId = managerId;
		this.managerPin = managerPin;
	}

	public String toString() {
		return "Bank Name: " + bank.getBankName() + "\nManager" + super.toString();
	}

	String showOptions() {
		return "\u001B[95m" + "1.Show Customer Summary\n2.Close Account\n3.View Messages\n4.Logout" + "\u001B[0m";
	}

	double getSalary() {
		return salary;
	}

	String getManagerId() {
		return managerId;
	}

	int getManagerPin() {
		return bank.dataManager.getManagerPin(1);
	}

	String showMessageOptions() {
		return "\u001B[95m"
				+ "1.Show Sent Messages\n2.Show Requests\n3.Sent Message to Customer\n4.Delete Message\n5.Back"
				+ "\u001B[0m";
	}

	String showOptionOfDeleteMsg() {
		return "\u001B[95m" + "1.Delete Sent Message\n2.Delete Request\n3.Back"
				+ "\u001B[0m";
	}

	boolean addSms(Bank bank, Sms sms, String type)  {
		return bank.dataManager.addSms(sms, type);
	}

	String showManagerSentMsg(Bank bank) {
		return bank.dataManager.showManagerMsg("Sent");
	}

	String showManagerRequests(Bank bank)  {
		return bank.dataManager.showManagerMsg("Receive");
	}

	boolean deleteSentSms(int smsID,Bank bank)  {
		
		return bank.dataManager.deleteSmsByID(smsID,"Sent");
	}

	boolean deleteReceiveSms(int smsID,Bank bank){
		return bank.dataManager.deleteSmsByID(smsID, "Receive");
	}
}
