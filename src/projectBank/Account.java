package projectBank;

class Account {
	String accountNumber;
	static int count;
	double amount;
	String passPin;
	boolean isLoan;
	boolean isPaid;

	Account(double amount, String passPin) {
		this.amount = amount;
		this.passPin = passPin;
		accountNumber = "85689" + count + "34786" + count;
		count++;
		isLoan = false;
		isPaid = true;
	}

	Account(String accountNumber, double amount, String passPin) {
		this.amount = amount;
		this.passPin = passPin;
		this.accountNumber = accountNumber;
		isLoan = false;
		isPaid = true;
	}

	boolean setAccountNum(String accountNum) {
		accountNumber = accountNum;
		return true;
	}

	boolean withDrawl(int mode, double amount, Bank bank)  {
		return bank.dataManager.withdraw(mode, amount, this);
	}

	boolean deposit(int mode, double amount, Bank bank) {
		return bank.dataManager.deposit(mode, amount, this);
	}

	boolean changePin(String pin) {
		passPin = pin;
		return true;
	}

	String showAccountNumber() {
		return accountNumber;
	}

	double getBalance(Bank bank)  {
		return amount;
	}

	String showAccountSummary(Bank bank) {
		BankingApp.checkBalance(this,bank);
		return "Account Number: " + accountNumber + "  |  Balance: " + amount + (amount < 200 ? " | Low amount!" : " | Good")+"\n"+
				bank.dataManager.showPrfile(this);
	}

	static String showOptions() {
		return "\u001B[95m"
				+ "1.Deposit\n2.Withdraw\n3.Transfer Amount\n4.View Balance\n5.View Profile\n6.View Transaction History\n7.Others\n8.Logout"
				+ "\u001B[0m";
	}

	static String showOtherOptions() {
		return "\u001B[95m" + "1.Apply Loan\n2.Edit My Details\n3.Refund Request\n4.View Messages\n5.Back"
				+ "\u001B[0m";
	}

	static String showMessageOptions() {
		return "\u001B[95m"
				+ "1.Show Sent Messages\n2.Show Received Messages\n3.Delete sent Message\n4.Delete All Sent Messages\n5.Back"
				+ "\u001B[0m";
	}

	String showModifyOptions() {
		return "\u001B[95m"
				+ "1.Modify Customer Name\n2.Modify Address\n3.Change Account Pin\n4.Change mobile Number\n5.Change Year of Birth\n6.Change Email Address\n7.Back to Menu"
				+ "\u001B[0m";
	}

	static String showEditOptions() {
		return "\u001B[95m"
				+ "1.Edit My Name\n2.Edit My Address\n3.Change My Account Pin\n4.Change Mobile Number\n5.Change Email Address\n6.Back"
				+ "\u001B[0m";
	}

	String getPassPin() {
		return passPin;
	}

	boolean transferMoney(int mode, Bank bank, String acNumber, double amount) {
		return (bank.transferAmount(mode, showAccountNumber(), acNumber, amount));
	}

	boolean checkBalance(int mode,Bank bank) {
		return bank.dataManager.checkBalance(mode,this);
		
	}

	String showAllTransactions(Bank bank) {
		return bank.dataManager.showAllTransactions(this);
	}

	boolean addSms(Bank bank,Sms sms,String type){
		
          return bank.dataManager.addSms(sms,type);
	}

	String showAllSentMsg(Bank bank){
		return bank.dataManager.showCustomerSms(this,"Receive");
		
	}
	
	String showAllReceiveMsg(Bank bank) {
		return bank.dataManager.showCustomerSms(this,"Sent");
	}
	
	boolean deleteSentBySmsID(Bank bank,int smsID){
		return bank.dataManager.deleteSmsByID(this,smsID,"Receive");
	}
	
	boolean deleteAllSentSms(Bank bank){
		return bank.dataManager.deleteAllMessages(this,"Receive");
	}
}
