package projectBank;

class Bank {
	String bankName;

	float annualInterest;
	float amountInterst;
	double minimumLoanAmount;
	double maximumPersonalLoanAmount;
	double maximumHouseLoanAmount;
	double maximumBuisnessLoanAmount;

	 DataManager dataManager;

	Bank(String bankName, float annualInterest, float amountInterst, double minimumLoanAmount,
			double maximumPersonalLoanAmount, double maximumHouseLoanAmount, double maximumBuisnessLoanAmount){
		this.bankName = bankName;
		this.amountInterst = amountInterst;
		this.annualInterest = annualInterest;
		this.minimumLoanAmount = minimumLoanAmount;
		this.maximumPersonalLoanAmount = maximumPersonalLoanAmount;
		this.maximumHouseLoanAmount = maximumHouseLoanAmount;
		this.maximumBuisnessLoanAmount = maximumBuisnessLoanAmount;
		dataManager = new DataManager(this);
	}

	BankManager getManager() {
		return dataManager.getManager(1);
	}
	
	String getBankName() {
		return bankName;
	}

	String showOptions() {
		return "\u001B[95m" + "1.Create new Account\n2.Login Account\n3.Exit" + "\u001B[0m";
	}

	String showAccountTypes() {
		return "\u001B[95m" + "1.Savings Account\n2.Fixed Deposit\n3.Current Account\n4.Salary Account" + "\u001B[0m";
	}

	boolean createAccount(Customer c, Account ac) {
		return dataManager.addAccount(c, ac);
	}

	boolean isAadarAlreadyExits(String aadarNumber) {
		return (dataManager.checkAadarAlreadyExists(aadarNumber));
	}

	boolean checkAccount(String accountNum, String pin) {
		return (dataManager.checkAccount(accountNum, pin));
	}

	boolean checkAccountNum(String accountNum) {
		return (dataManager.checkAccountNum(accountNum));
	}

	Account getAccount(String accountNum, String pass) {
		return (dataManager.getAccount(accountNum, pass));
	}

	boolean transferAmount(int mode,String sender, String receiver, double amount) {
		return dataManager.transferAmount(mode,sender,receiver,amount,this);
	}

    String showAllCustomers() {
    	return dataManager.showAllCustomers();
    }
    
    boolean checkCustomerById(String customerId) {
        return dataManager.checkCustomerById(customerId);
    }

    Customer getCustomerById(String customerId){
        return dataManager.getCustomerById(customerId);
    }
    
	boolean closeAccount(String customerID){
		return dataManager.closeAccount(customerID);
	}
    
	String showTypeOfLoans() {
		return "\u001B[95m" + "1.Personal Loan\n2.Gold Loan\n3.House Loan\n4.Business Loan\n5.Back" + "\u001B[0m";
	}
}