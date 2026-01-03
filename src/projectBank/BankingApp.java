package projectBank;

import java.io.Console;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.InputMismatchException;
import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BankingApp {
	static Scanner sc = new Scanner(System.in);
	static Console c = System.console();

	private static final Logger logger = LogManager.getLogger("BankingApp");

	public static void main(String args[]) {
		logger.info("Bank App Started");
		boolean flag = true;
		Bank bank = DataManager.getBank();
		BankManager bankManager =bank.getManager();
		Customer.count = bank.dataManager.getCustomersCount();
		Account.count = bank.dataManager.getAccountsCount();
		System.out.println("\u001B[93m" + "┌──────────────────────────────────────────────────┐\n"
				+ "       ======== Welcome to " + bank.getBankName() + " =========  \n"
				+ "└──────────────────────────────────────────────────┘" + "\u001B[0m");
		while (flag) {
			int userOption = 0;
			boolean inputFlag = true;
			while (inputFlag) {
				System.out.println(bank.showOptions());
				System.out.print(ask("Enter any option: "));
				if (sc.hasNextInt()) {
					userOption = sc.nextInt();
					inputFlag = false;
				} else {
					System.out.println(showInvalidString("Invalid input!"));

					sc.nextLine();
				}
			}
			sc.nextLine();
			switch (userOption) {
			case 1:
				logger.trace("Create Account started");
				createAcount(bank);
				break;
			case 2:
				logger.trace("Login Started..");
				loginAccount(bank, bankManager);
				break;
			case 3:
				closeConnection(bank);
				flag = false;
				break;
			default:
				System.out.println(showInvalidString("Invalid input!"));
			}
		}
	}

	// =============================Output
	// String====================================

	static String ask(String question) {
		return "\n" + "\u001B[96m" + question + "\u001B[0m";
	}

	static String showInvalidString(String reason) {
		return "\n" + "\u001B[31m" + "=========================\n" + reason + "\n" + "========================="
				+ "\u001B[0m" + "\n";
	}

	static String warningInvalidString(String reason) {
		return "\n" + "\u001B[93m" + "=============================\n" + reason + "\t\n"
				+ "=============================" + "\u001B[0m" + "\n";
	}

	static String successfullString(String reason) {
		return "\n" + "\u001B[32m" + "===========================\n" + reason + "\t\n" + "==========================="
				+ "\u001B[0m" + "\n";
	}

	// ========================================================================

	// ========================CREATE NEW ACCOUNT==============================

	static boolean createAcount(Bank bank) {
		boolean inputFlag = true;

		String customerName = getName();
		String customerAadarNum = getNumber(12, "Aadhaar", bank);
		int birthYear = 0;
		while (inputFlag) {
			System.out.print(ask("Enter your Year of Birth: "));
			if (sc.hasNextInt()) {
				birthYear = sc.nextInt();
				if (birthYear < (Year.now().getValue() - 3)) {
					inputFlag = false;
				} else {
					System.out.println(warningInvalidString("Minimum Age to create the Account 3."));
				}

			} else {
				System.out.println(showInvalidString("Invalid input!"));
				sc.nextLine();
			}
		}
		sc.nextLine();
		String emailAddress = getEmail(bank);
		String mobileNum = getNumber(10, "Mobile Number", bank);
		System.out.print(ask("Enter your Address: "));
		String address = sc.nextLine();
		inputFlag = true;
		double openingBalance = 0;
		while (inputFlag) {
			System.out.print(ask("Enter the Amount (Opening balance): "));
			if (sc.hasNextDouble()) {
				openingBalance = sc.nextDouble();
				if (openingBalance > 199) {
					sc.nextLine();
					inputFlag = false;
				} else {
					System.out.println(warningInvalidString("Minimum Amount for opening is Rs.200! "));
					sc.nextLine();
				}
			} else {
				System.out.println(showInvalidString("Invalid input!"));
				sc.nextLine();
			}
		}
		inputFlag = true;
		String pass2 = "";
		while (inputFlag) {
			try {
				System.out.print(ask("Enter the 6 Digit Login Number: "));

				String pass = getPassPin();
				if (isAllNumber(pass) && pass.length() == 6) {
					System.out.print(ask("Re-enter the Pin to Confirm: "));
					pass2 = getPassPin();
					if (pass.equals(pass2)) {
						inputFlag = false;
					} else {
						System.out.println(warningInvalidString("Wrong Pass Pin!"));
					}
				} else {
					System.out.println(showInvalidString("Invaild Pass Pin!"));
				}
			} catch (InputMismatchException e) {
				System.out.println(showInvalidString("Invalid Pin!"));
			}
		}

		Account ac = new Account(openingBalance, pass2);
		Customer c = new Customer(customerName, customerAadarNum, birthYear, emailAddress, mobileNum, address);
		if (bank.createAccount(c, ac)) {
			System.out.println(successfullString("Account Created Successfully!"));
			System.out.println("\u001B[96m" + "Your Account number is " + ac.showAccountNumber() + ".");
			System.out.println(warningInvalidString(
					"Please Note it down!.\nNext login this Account number and Pin is Mandatory!"));
			logger.info("New Account created");
			return true;
		} else {
			logger.warn("Already exits account");
			System.out.println(warningInvalidString("Use another Email or PhoneNumber"));
		}
		return false;
	}

	// =========================================================================

	// ===============================GET
	// NAME========================================

	static String getName() {
		boolean inputFlag = true;
		String name = "";
		logger.trace("Name asked");
		while (inputFlag) {
			System.out.print(ask("Enter Account Holder Name: "));
			name = sc.nextLine().toLowerCase();
			if (!name.contains("0") && !name.contains("1") && !name.contains("2") && !name.contains("3")
					&& !name.contains("4") && !name.contains("5") && !name.contains("6") && !name.contains("7")
					&& !name.contains("8") && !name.contains("9") && !name.contains("@") && !name.contains("&")
					&& !name.contains("%") && !name.contains("~") && !name.contains("`") && !name.contains("!")
					&& !name.contains("#") && !name.contains("$") && !name.contains("^") && !name.contains("*")
					&& !name.contains("(") && !name.contains(")") && !name.contains("-") && !name.contains("_")
					&& !name.contains("+") && !name.contains("=") && !name.contains("]") && !name.contains("}")
					&& !name.contains("[") && !name.contains("{") && !name.contains(";") && !name.contains(":")
					&& !name.contains("'") && !name.contains("\\") && !name.contains(",") && !name.contains("<")
					&& !name.contains("..") && !name.contains(">") && !name.contains("/") && !name.contains("?")
					&& !name.contains("/")
					&& (name.contains("a") || name.contains("b") || name.contains("c") || name.contains("d")
							|| name.contains("e") || name.contains("f") || name.contains("g") || name.contains("h")
							|| name.contains("i") || name.contains("j") || name.contains("k") || name.contains("l")
							|| name.contains("m") || name.contains("n") || name.contains("o") || name.contains("p")
							|| name.contains("q") || name.contains("r") || name.contains("s") || name.contains("t")
							|| name.contains("u") || name.contains("v") || name.contains("w") || name.contains("x")
							|| name.contains("y") || name.contains("z"))) {
				inputFlag = false;
			} else {
				logger.warn("Invalid Name entered");
				System.out.println(showInvalidString("Invalid Name!"));
				continue;
			}
		}
		logger.trace("Name correctly entered");
		return name.toUpperCase();
	}

//===============================================================================

//=================================GET NUMBER===============0m856891347860=======================

	static String getNumber(int totalDigit, String type, Bank bank) {
		boolean inputFlag = true;
		String aadarNum = "";
		while (inputFlag) {
			System.out.print(ask("Enter " + type + " Number: "));
			aadarNum = sc.nextLine().toLowerCase().replaceAll(" ", "");
			if (aadarNum.length() == totalDigit && isAllNumber(aadarNum)) {
				if (!bank.isAadarAlreadyExits(aadarNum)) {
					inputFlag = false;
				} else {
					System.out.println(showInvalidString("Already exists!"));
					continue;
				}
			} else {
				System.out.println(showInvalidString("Invalid " + type + "!"));
				continue;
			}
		}
		return aadarNum;
	}

//=============================================================================

	// =============================IS ALL NUMBER CHECK==========================

	static boolean isAllNumber(String str) {
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == '0' || str.charAt(i) == '1' || str.charAt(i) == '2' || str.charAt(i) == '3'
					|| str.charAt(i) == '4' || str.charAt(i) == '5' || str.charAt(i) == '6' || str.charAt(i) == '7'
					|| str.charAt(i) == '8' || str.charAt(i) == '9') {
				continue;
			} else {
				return false;
			}
		}
		return true;

	}

	// =======================================================================

	// ======================GET PASS PIN=======================================

	static String getPassPin() {
		String pass = null;
		if (c != null) {
			char passArr[] = c.readPassword();
			pass = new String(passArr);
		} else {
			pass = sc.nextLine().replaceAll(" ", "");
		}

		return pass;

	}

	// =======================================================================

	// =======================GET EMAIL=======================================

	static String getEmail(Bank bank) {
		boolean inputFlag = true;
		String email = "";
		while (inputFlag) {
			System.out.print(ask("Enter your Email Address: "));
			email = sc.nextLine().toLowerCase().replaceAll(" ", "");
			String arr[] = email.split("@");
			if (email.endsWith(".com") && email.split("@").length == 2
					&& (arr[0].contains("a") || arr[0].contains("b") || arr[0].contains("d") || arr[0].contains("e")
							|| arr[0].contains("f") || arr[0].contains("g") || arr[0].contains("h")
							|| arr[0].contains("i") || arr[0].contains("j") || arr[0].contains("k")
							|| arr[0].contains("l") || arr[0].contains("n") || arr[0].contains("p")
							|| arr[0].contains("q") || arr[0].contains("r") || arr[0].contains("s")
							|| arr[0].contains("t") || arr[0].contains("u") || arr[0].contains("v")
							|| arr[0].contains("w") || arr[0].contains("x") || arr[0].contains("y")
							|| arr[0].contains("z"))
					&& !email.contains("%") && !email.contains("~") && !email.contains("`") && !email.contains("!")
					&& !email.contains("#") && !email.contains("$") && !email.contains("^") && !email.contains("*")
					&& !email.contains("(") && !email.contains(")") && !email.contains("-") && !email.contains("_")
					&& !email.contains("+") && !email.contains("=") && !email.contains("]") && !email.contains("}")
					&& !email.contains("[") && !email.contains("{") && !email.contains(";") && !email.contains(":")
					&& !email.contains("'") && !email.contains("\\") && !email.contains(",") && !email.contains("<")
					&& !email.contains("..") && !email.contains(">") && !email.contains("/") && !email.contains("?")
					&& !email.contains("/")) {
				inputFlag = false;
			} else {
				System.out.println(showInvalidString("Invalid Email Address!"));
				continue;
			}
		}
		return email;

	}

	// ==================================================================================

	// ================================LOGIN ACCOUNT===========================

	static boolean loginAccount(Bank bank, BankManager bankManager) {
		boolean inputFlag = true;
		logger.trace("Account number asked");
		System.out.print(ask("Enter your Account number: "));
		String accountNum = sc.nextLine().replaceAll(" ", "");
		if (bank.checkAccountNum(accountNum)) {
			logger.info("Valid Account number entered");
			int attempt = 3;
			do {
				inputFlag = true;
				String pass = "";
				while (inputFlag) {
					try {
						logger.trace("Pin number asked");
						System.out.print(ask("Enter your 6 digit Pin: "));
						pass = getPassPin();
						if (pass.length() == 6 && isAllNumber(pass)) {
							logger.info("Valid pin entered");
							inputFlag = false;
						} else {
							System.out.println(showInvalidString("Invalid Pass Pin"));
							logger.warn("Invalid pin entered");
						}
					} catch (InputMismatchException e) {
						System.out.print(showInvalidString("Invalid Pin!"));
						logger.warn("Chance over for enter Pin");
					}

				}

				if (bank.checkAccount(accountNum, pass)) {
					logger.info("Login successful");
					System.out.println("\u001B[32m" + "Login successful!" + "\u001B[0m");
					Account account = bank.getAccount(accountNum, pass);
					boolean customerFlag = true;
					while (customerFlag) {
						inputFlag = true;
						int customerOption = 0;
						while (inputFlag) {
							logger.info("Customer Basic options showed");
							System.out.print(Account.showOptions() + ask("\nChoose any option: "));
							if (sc.hasNextInt()) {
								customerOption = sc.nextInt();
								inputFlag = false;
								} else {
								logger.warn("Invalid option entered");
								System.out.println(showInvalidString("Invalid input!"));
								sc.nextLine();
							}
						}
						switch (customerOption) {
						case 1:
							logger.trace("Deposit option choosed");
							deposit(bank, account);
							break;
						case 2:
							logger.trace("WithDraw option choosed");
							withDraw(bank, account);
							break;
						case 3:
							logger.trace("Transfer Amount Choosed");
							transferAmount(bank, account);
							break;
						case 4:
							logger.info("Balance Checked");
							System.out.println("\nCurrent Balance: Rs." + checkBalance(account, bank) + "\n");
							break;
						case 5:
							logger.info("Account summary showed");
							System.out.println("\n\nAccount Summary:\n" + account.showAccountSummary(bank) + "\n");
							break;
						case 6:
							logger.info("All Transaction showed");
							System.out.println("\u001B[32m" + account.showAllTransactions(bank) + "\u001B[0m");
							break;
						case 7:
							logger.trace("Other option choosed");
							otherOptions(bank, bankManager, account);
							break;
						case 8:
							logger.info("Back to menu...");
							System.out.println(warningInvalidString("Thank you!\nBack to Menu...."));
							customerFlag = false;
							break;
						default:
							logger.warn("Invalid input entered");
							System.out.println(showInvalidString("Invalid input!"));
						}
					}
					break;
				} else {
					logger.warn("Invalid pin entered");
					System.out.println(showInvalidString("Invalid Pin"));
					attempt--;
				}

			} while (attempt > 0);
		} else if (accountNum.equals(bankManager.getManagerId())) {
			logger.info("Manger Secret Number entered");
			int count = 3;
			do {
				int managerPin = 0;
				inputFlag = true;
				while (inputFlag) {
					try {
						logger.info("Manager pin asked");
						System.out.print(ask("Enter your 6 Digit Pin: "));
						String pass = getPassPin();
						managerPin = Integer.parseInt(pass);
						inputFlag = false;
					} catch (InputMismatchException e) {
						logger.warn("Invalid pin entered");
						System.out.println(showInvalidString("Invalid Pin!"));
					}
				}
				if (managerPin == bankManager.getManagerPin()) {
					logger.info("Valid manager pin entered AND login successful");
					System.out.println("Welcome " + bankManager.getName() + " Sir!");
					boolean managerOPtionFlag = true;
					while (managerOPtionFlag) {
						inputFlag = true;
						int managerOpt = 0;
						while (inputFlag) {
							logger.info("Manager option showed");
							System.out.print(bankManager.showOptions() + ask("\nChoose any option: "));
							if (sc.hasNextInt()) {
								managerOpt = sc.nextInt();
								sc.nextLine();
								inputFlag = false;
							} else {
								logger.warn("Invalid option");
								System.out.println(showInvalidString("Invalid input!"));
								sc.nextLine();
							}
						}
						switch (managerOpt) {
						case 1:
							logger.info("All Customer showed");
							if (bank.showAllCustomers().equals("")) {
								System.out.println(warningInvalidString("No Customer to show summary!"));
							} else {
								System.out.println(bank.showAllCustomers());
							}
							break;
						case 2:
							logger.info("Close account choosed");
							if (bank.showAllCustomers().equals("")) {
								System.out.println(warningInvalidString("No Customer to close Account"));
							} else {
								closeCustomerAccount(bank);
							}
							break;
						case 3:
							logger.info("Manager Message option showed");
							showMessageOpt(bank, bankManager);
							break;
						case 4:
							managerOPtionFlag = false;
							break;
						default:
							logger.warn("Invalid option entered");
							System.out.println(showInvalidString("Invalid input!"));
						}
					}
					break;

				} else {
					logger.warn("Invalid option entered");
					System.out.println(showInvalidString("Invalid input!"));
					count--;
				}
			} while (count > 0);

		} else {
			logger.warn("No account this Account number");
			System.out.println(warningInvalidString("No Account found this Number!"));
		}

		return true;
	}

	// =======================================================================

	// ==================================Deposit===============================

	static boolean deposit(Bank bank, Account account) {
		int mode = getMode();
		boolean inputFlag = true;
		double depositAmount = 0;
		while (inputFlag) {
			logger.info("Deposit amount asked");
			System.out.print(ask("Enter amount to Deposit: "));
			if (sc.hasNextDouble()) {
				depositAmount = sc.nextDouble();
				inputFlag = false;
			} else {
				sc.nextLine();
				sc.nextLine();
				logger.warn("Invalid amount entered");
				System.out.println(showInvalidString("Invalid input!"));
			}
		}
		if (account.deposit(mode, depositAmount, bank)) {
			logger.info("Deposit successful");
			System.out.println("\u001B[32m" + "Rs." + depositAmount + " deposited successfully!" + "\u001B[0m");
		} else {
			logger.warn("Exceeded Amount entered");
			System.out.println(showInvalidString("Invalid input!"));
		}
		return true;
	}

	// ======================================================================

	// =============================GET MODE===================================

	static int getMode() {
		boolean flag = true;
		int mode = 0;
		while (flag) {
			System.out.println(Transaction.showModes());
			logger.info("Mode asked");
			System.out.print("Choose your Transaction Mode: ");
			if (sc.hasNextInt()) {
				mode = sc.nextInt();
				if (mode < 5 && mode > 0) {
					flag = false;
				} else {
					logger.warn("Invalid mode choosed");
					System.out.println(showInvalidString("Invalid input!"));
					sc.nextLine();
				}
			} else {
				logger.warn("Invalid mode choosed");
				System.out.println(showInvalidString("Invalid input!"));
				sc.nextLine();
			}
		}
		return mode;
	}

	// =============================================================================

	// ========================WITHDRAW============================================

	static boolean withDraw(Bank bank, Account account) {
		int mode = getMode();
		boolean inputFlag = true;
		double withDrawlAmount = 0;
		while (inputFlag) {
			logger.info("WithDraw amount asked");
			System.out.print(ask("Enter amount to Withdraw: "));
			if (sc.hasNextDouble()) {
				withDrawlAmount = sc.nextDouble();
				inputFlag = false;
			} else {
				sc.nextLine();
				sc.nextLine();
				logger.warn("Invalid amount entered");
				System.out.println(showInvalidString("Invalid input!"));	
			}
		}
		if (account.withDrawl(mode, withDrawlAmount, bank)) {
			logger.info("WithDraw successful");
			System.out.println("\u001B[32m" + "Rs." + withDrawlAmount + " Withdrawl successful!" + "\u001B[0m");
		} else {
			logger.warn("Exceeded Amount entered");
			System.out.println(warningInvalidString("Exceeded Amount"));
		}
		return true;
	}

	// ==========================================================================

	// ==========================TRANSFER AMOUNT==================================

	static boolean transferAmount(Bank bank, Account account) {
		int mode = getMode();
		boolean inputFlag = true;
		String transferAccount = "";
		sc.nextLine();
		logger.info("Transfer Account number asked");
		System.out.print(ask("Enter the Account Number to Transfer the amount: "));
		transferAccount = sc.nextLine();
		if (bank.checkAccountNum(transferAccount) && (!transferAccount.equals(account.showAccountNumber()))) {
		} else {
			logger.warn("Invalid Account number entered");
			System.out.println(showInvalidString("Invalid Account Number!"));
			return false;
		}
		double transAmount = 0;
		while (inputFlag) {
			logger.info("Transfer Amount entered");
			System.out.print(ask("Enter amount to Transfer: "));
			if (sc.hasNextDouble()) {
				transAmount = sc.nextDouble();
				if (transAmount > account.getBalance(bank) || transAmount < 1) {
					logger.warn("Exceeded Amount entered");
					System.out.println(warningInvalidString("Exceeded Amount!"));
				} else {
					inputFlag = false;
				}
			} else {
				sc.nextLine();
				sc.nextLine();
				logger.warn("Invalid input entered");
				System.out.println(showInvalidString("Invalid input!"));
				
			}
		}
		if (bank.checkAccountNum(transferAccount)) {
			account.transferMoney(mode, bank, transferAccount, transAmount);
			logger.info("Transfer successfully");
			System.out.println("\u001B[32m" + "Rs." + transAmount + " Transfered successfully!" + "\u001B[0m");
		} else {
			logger.warn("No Account found this Account number");
			System.out.println(warningInvalidString("No account found this Account number!"));
		}
		return true;
	}

	// ===============================================================================

	// ===============================CHECK
	// BALANCE=======================================

	static double checkBalance(Account account, Bank bank) {
		int mode = getMode();
		account.checkBalance(mode, bank);
		return account.getBalance(bank);
	}

	// ===================================================================================

	// ============================Other Options================================

	static boolean otherOptions(Bank bank, BankManager bankManager, Account account) {
		boolean inputFlag = true;
		int option = 0;
		while (inputFlag) {
			boolean flag = true;
			while (flag) {
				System.out.println(Account.showOtherOptions());
				logger.info("Other options showed");
				System.out.print(ask("Choose any option :"));
				if (sc.hasNextInt()) {
					option = sc.nextInt();
					sc.nextLine();
					flag = false;
				} else {
					logger.warn("Invalid option entered");
					System.out.println(showInvalidString("Invalid input!"));
				}
			}
			switch (option) {
			case 1:
				logger.trace("Choosed apply loan");
				applyLoan(bank, bankManager, account);
				break;
			case 2:
				logger.trace("Choosed edit details");
				editDetails(bank, account);
				break;
			case 3:
				logger.trace("Choosed refund request");
				refundRequest(bank, bankManager, account);
				break;
			case 4:
				logger.trace("Choosed show Messages");
				showCustomerMessages(bank, account);
				break;
			case 5:
				logger.trace("Back...");
				System.out.println(warningInvalidString("Back....."));
				inputFlag = false;
				break;
			default:
				logger.warn("Invalid option entered");
				System.out.println(showInvalidString("Invalid input!"));
			}

		}
		return true;
	}

	// ======================================================================

	// ==================================Close
	// Connection=============================

	static boolean closeConnection(Bank bank) {
		bank.dataManager.close();
		logger.trace("Exiting BANK....");
		System.out.println("Thank you!\nExiting....");
		return true;

	}

	static boolean closeCustomerAccount(Bank bank) {
		System.out.println(bank.showAllCustomers());
		logger.info("Account number asked for close");
		System.out.print(ask("Choose a Account by CustomerID: "));
		String choosedCustomerId = sc.nextLine().toLowerCase().replaceAll(" ", "");
		if (bank.checkCustomerById(choosedCustomerId)) {
			bank.closeAccount(choosedCustomerId);
			logger.info("Account closed successful");
			System.out.println("\u001B[32m" + "Account closed successfully!" + "\u001B[0m");
		} else {
			logger.warn("No account this account number");
			System.out.println(warningInvalidString("No Account found this Id"));
		}
		return true;
	}

	static boolean applyLoan(Bank bank, BankManager bankManager, Account account) {
		boolean inputFlag = true;
		boolean flag = true;
		int loanOption = 0;
		while (flag) {
			while (inputFlag) {
				logger.info("Showed type of loans and asked");
				System.out.println(bank.showTypeOfLoans());
				System.out.print(ask("Choose any option: "));
				if (sc.hasNextInt()) {
					loanOption = sc.nextInt();
					inputFlag = false;
				} else {
					logger.warn("Invalid input entered");
					System.out.println(showInvalidString("Invalid input!"));
				}
			}
			inputFlag = true;
			switch (loanOption) {
			case 1:
				boolean input = true;
				double loanAmount = 0;

				try {
					logger.info("Selected a Personal Loan");
					System.out.println("You selected a Personal Loan!");
					while (input) {
						System.out.print(ask("Enter the how much Amount you want: "));
						if (sc.hasNextDouble()) {
							loanAmount = sc.nextDouble();
							if (loanAmount < bank.minimumLoanAmount || loanAmount > bank.maximumPersonalLoanAmount) {
								System.out.println(warningInvalidString("Minimum Amount is Rs." + bank.minimumLoanAmount
										+ " And Maximum Amount is Rs." + bank.maximumPersonalLoanAmount));
							} else {
								logger.info("Valid Amount entered");
								input = false;
							}
						} else {
							logger.warn("Invalid Amount entered");
							System.out.println("Invalid Amount");
							sc.nextLine();
						}
					}
					sc.nextLine();
					logger.info("Request Message asked");
					System.out.println(ask("Enter your request Message: "));
					String discription = sc.nextLine() + " | Loan Amount: " + loanAmount;
					Sms sms = new Sms(account, "Personal Loan", LocalDateTime.now(), discription);
					bankManager.addSms(bank, sms, "Receive");
					logger.info("Personal Loan Applid successfully! ");
					System.out.println("Personal Loan Applid successfully! ");
				} catch (InputMismatchException e) {
					logger.warn("Invalid input");
					System.out.print(showInvalidString("Invalid Input!"));
				}
				break;
			case 2:
				input = true;
				loanAmount = 0;
				try {
					logger.info("Selected a Gold Loan");
					System.out.println("You selected a Gold Loan");
					while (input) {
						System.out.print(ask("Enter the how much Amount you want: "));
						if (sc.hasNextDouble()) {
							loanAmount = sc.nextDouble();
							if (loanAmount < bank.minimumLoanAmount) {
								System.out.println(
										warningInvalidString("Minimum Amount is Rs." + bank.minimumLoanAmount));
							} else {
								logger.info("Valid Amount entered");
								input = false;
							}
						} else {
							logger.warn("Invalid Amount entered");
							System.out.println("Invalid Amount");
							sc.nextLine();
						}
					}
					sc.nextLine();
					logger.info("Request Message asked");
					System.out.println(ask("Enter your request Message: "));
					String discription = sc.nextLine() + " | Loan Amount: " + loanAmount;
					Sms sms = new Sms(account, "Gold Loan", LocalDateTime.now(), discription);
					bankManager.addSms(bank, sms, "Receive");
					logger.info("Gold Loan Applid successfully! ");
					System.out.println("Gold Loan Applid successfully! ");
				} catch (InputMismatchException e) {
					System.out.print(showInvalidString("Invalid Input!"));
				}
				break;
			case 3:
				input = true;
				loanAmount = 0;
				try {
					logger.info("Selected a House Loan");
					System.out.println("You selected a House Loan");
					while (input) {
						System.out.print(ask("Enter the how much Amount you want: "));
						if (sc.hasNextDouble()) {
							loanAmount = sc.nextDouble();
							if (loanAmount < bank.minimumLoanAmount || loanAmount > bank.maximumHouseLoanAmount) {
								System.out.println(warningInvalidString("Minimum Amount is Rs." + bank.minimumLoanAmount
										+ " And Maximum Amount is Rs." + bank.maximumHouseLoanAmount));
							} else {
								logger.info("Valid Amount entered");
								input = false;
							}
						} else {
							logger.warn("Invalid Amount entered");
							System.out.println("Invalid Amount");
							sc.nextLine();
						}
					}
					sc.nextLine();
					logger.info("Request Message asked");
					System.out.println(ask("Enter your request Message: "));
					String discription = sc.nextLine() + " | Loan Amount: " + loanAmount;
					Sms sms = new Sms(account, "House Loan", LocalDateTime.now(), discription);
					bankManager.addSms(bank, sms, "Receive");
					logger.info("House Loan Applid successfully! ");
					System.out.println("House Loan Applid successfully! ");
				} catch (InputMismatchException e) {
					System.out.print(showInvalidString("Invalid Input!"));
				}
				break;
			case 4:
				input = true;
				loanAmount = 0;
				try {
					logger.info("Selected a Business Loan");
					System.out.println("You selected a Business Loan");
					while (input) {
						System.out.print(ask("Enter the how much Amount you want: "));
						if (sc.hasNextDouble()) {
							loanAmount = sc.nextDouble();
							if (loanAmount < bank.minimumLoanAmount || loanAmount > bank.maximumBuisnessLoanAmount) {
								System.out.println(warningInvalidString("Minimum Amount is Rs." + bank.minimumLoanAmount
										+ " And Maximum Amount is Rs." + bank.maximumBuisnessLoanAmount));
							} else {
								logger.info("Valid Amount entered");
								input = false;
							}
						} else {
							logger.warn("Invalid Amount entered");
							System.out.println("Invalid Amount");
							sc.nextLine();
						}
					}
					sc.nextLine();
					logger.info("Request Message asked");
					System.out.println(ask("Enter your request Message: "));
					String discription = sc.nextLine() + " | Loan Amount: " + loanAmount;
					Sms sms = new Sms(account, "Business Loan", LocalDateTime.now(), discription);
					bankManager.addSms(bank, sms, "Receive");
					logger.info("Business Loan Applid successfully! ");
					System.out.println("Business Loan Applid successfully! ");
				} catch (InputMismatchException e) {
					System.out.print(showInvalidString("Invalid Input!"));
				}
				break;
			case 5:
				logger.info("Back...");
				System.out.println(warningInvalidString("Back..."));
				flag = false;
				break;
			default:
				logger.warn("Invalid input entered");
				System.out.println(showInvalidString("Invalid input!"));
			}
		}
		return true;

	}

	/// =============================================================================

	// =======================EDIT DETATILS========================================

	static boolean editDetails(Bank bank, Account account) {
		boolean inputFlag = true;
		int editOption = 0;
		boolean flag = true;
		while (inputFlag) {
			while (flag) {
				System.out.println(Account.showEditOptions());
				logger.info("Edit details options showed and asked");
				System.out.print(ask("Choose any option: "));
				if (sc.hasNextInt()) {
					editOption = sc.nextInt();
					sc.nextLine();
					flag = false;
				} else {
					logger.warn("Invalid input");
					System.out.println(showInvalidString("Invalid input!"));
				}
			}

			switch (editOption) {
			case 1:
				// edit name
				logger.info("Selected edit Name");
				edit(1, account, bank);
				break;
			case 2:
				// edit address
				logger.info("Selected edit Address");
				edit(2, account, bank);
				break;
			case 3:
				// edit pin
				logger.info("Selected edit Pin");
				edit(3, account, bank);
				break;
			case 4:
				// edit mobile number
				logger.info("Selected edit Mobile number");
				edit(4, account, bank);
				break;
			case 5:
				// edit email
				logger.info("Selected edit Email");
				edit(5, account, bank);
				break;
			case 6:
				logger.info("Back...");
				System.out.println(warningInvalidString("Back...."));
				inputFlag = false;
				break;
			default:
				logger.warn("Invalid input entered");
				System.out.print(showInvalidString("Invalid Input!"));

			}
			flag = true;

		}
		return true;
	}

	// =====================================================================================

	static boolean edit(int editID, Account account, Bank bank) {
		String title = (editID == 1) ? "Name"
				: (editID == 2) ? "Address"
						: (editID == 3) ? "Pin"
								: (editID == 4) ? "Mobile Number" : (editID == 5) ? "Email Address" : "";
		System.out.println("-----------Fill your new " + title + "--------");
		Customer customer = null;
		customer = bank.dataManager.getCustomerByAccount(account);
		switch (editID) {
		case 1:
			String newName = getName();
			bank.dataManager.setCustomerName(newName, customer);
			logger.info("Name Changed successfully");
			System.out.println("Name change to " + newName + " successfully!");
			break;
		case 2:
			System.out.println("Enter your new Address: ");
			String address = sc.nextLine();
			bank.dataManager.setCustomerAddress(address, customer);
			logger.info("Address Changed successfully");
			System.out.println("Address change to " + address + " successfully!");
			break;
		case 3:
			String pin = getPassPin();
			bank.dataManager.setAccountPin(pin, account);
			logger.info("Pin Changed successfully");
			System.out.println("Pin chnaged to " + pin + " successfully!");
			break;
		case 4:
			String mobileNumber = getNumber(10, "Mobile Number", bank);
			bank.dataManager.setCustomerMobileNumber(mobileNumber, customer);
			logger.info("Mobile Number Changed successfully");
			System.out.println("Mobile Number changed to " + mobileNumber + " successfully!");
			break;
		case 5:
			String email = getEmail(bank);
			bank.dataManager.setCustomerEmail(email, customer);
			logger.info("Email Address Changed successfully");
			System.out.println("Email Address changed to " + email + " successfully!");
			break;
		}
		return true;
	}

	// =====================================================================

	// ==========================Refund Request=================================

	static boolean refundRequest(Bank bank, BankManager bankManager, Account account) {
		System.out.print(ask("Enter the Transaction Id: "));
		String transactionId = sc.nextLine().replaceAll(" ", "");
		System.out.print(ask("Enter your Request Message: "));
		String discription = sc.nextLine();
		Sms sms = new Sms(account, "Transaction Id: " + transactionId, LocalDateTime.now(), discription);
		bankManager.addSms(bank, sms, "Receive");
		logger.info("Refund Request sent successfully!");
		System.out.println(successfullString("Refund Request sent successfully!"));
		return true;

	}

	// ===================================================================

	// ========================Show Customer Sms====================

	static boolean showCustomerMessages(Bank bank, Account account) {
		boolean inputFlag = true;
		int customerOption = 0;
		boolean flag = true;
		while (flag) {
			while (inputFlag) {
				System.out.println(Account.showMessageOptions());
				logger.info("Customer's Message option showed and asked");
				System.out.print(ask("Choose any option: "));
				if (sc.hasNextInt()) {
					customerOption = sc.nextInt();
					inputFlag = false;
				} else {
					logger.warn("Invalid input entered");
					System.out.println(showInvalidString("Invalid input!"));
					sc.nextLine();
				}
			}
			inputFlag = true;
			switch (customerOption) {
			case 1:
				logger.info("Send messages showed");
				System.out.println(account.showAllSentMsg(bank));
				if (account.showAllSentMsg(bank).equals("")) {
					System.out.println(warningInvalidString("There are no Messages"));
				}
				break;
			case 2:
				logger.info("Receive messages showed");
				System.out.println(account.showAllReceiveMsg(bank));
				if (account.showAllReceiveMsg(bank).equals("")) {
					System.out.println(warningInvalidString("There are no Messages"));
				}
				break;
			case 3:
				logger.info("Choosed Delete send messages");
				if (account.showAllSentMsg(bank).equals("")) {
					System.out.println(warningInvalidString("There are no Messages"));
				} else {
					deleteSentSms(bank, account);
				}
				break;
			case 4:
				logger.info("All send messages are deleted");
				if (account.deleteAllSentSms(bank)) {
					System.out.println(successfullString("All Sent Messages are Deleted"));
				} else {
					System.out.println(warningInvalidString("No Messages to Delete!"));
				}
				break;
			case 5:
				logger.info("Back...");
				System.out.println(warningInvalidString("Back..."));
				flag = false;
				break;
			default:
				logger.info("Invalid input entered");
				System.out.println(showInvalidString("Invalid input!"));
			}
		}
		return true;
	}

	// ======================================================================

	// =======================DELETE SEND MSG===============================

	static boolean deleteSentSms(Bank bank, Account account) {
		boolean inputFlag = true;
		int userOption = 0;
		while (inputFlag) {
			System.out.print(account.showAllSentMsg(bank));
			logger.info("Sms ID asked to delete");
			System.out.print(ask("Enter the SMS ID to Delete: "));
			if (sc.hasNextInt()) {
				userOption = sc.nextInt();
				inputFlag = false;
			} else {
				logger.warn("Invalid input entered");
				System.out.println(showInvalidString("Invalid input!"));
				sc.nextLine();
			}
		}
		if (account.deleteSentBySmsID(bank, userOption)) {
			logger.info("Message deleted successfully");
			System.out.println(successfullString("Message Deleted Successfully!"));
		} else {
			logger.warn("No message this Sms ID");
			System.out.print(warningInvalidString("No Message for this Sms ID"));
		}
		return true;
	}

	// ======================================================================

	// ===========================Show MESSAGES FOR MANAGER================

	static boolean showMessageOpt(Bank bank, BankManager bankManager) {
		boolean inputFlag = true;
		int managerOpt = 0;
		boolean flag = true;
		while (flag) {
			while (inputFlag) {
				logger.trace("Manager SMS option showed");
				System.out.println(bankManager.showMessageOptions());
				System.out.print(ask("Choose any Option: "));
				if (sc.hasNextInt()) {
					managerOpt = sc.nextInt();
					sc.nextLine();
					inputFlag = false;
				} else {
					logger.warn("Invalid input");
					System.out.println(showInvalidString("Invalid input!"));
				}
			}
			inputFlag = true;
			switch (managerOpt) {
			case 1:
				logger.info("Manager view sent messages");
				System.out.println(bankManager.showManagerSentMsg(bank));
				if (bankManager.showManagerSentMsg(bank).equals("")) {
					System.out.println(warningInvalidString("There are no Messages"));
				}
				break;
			case 2:
				logger.info("Manager view receive messages");
				System.out.println(bankManager.showManagerRequests(bank));
				if (bankManager.showManagerRequests(bank).equals("")) {
					System.out.println(warningInvalidString("There are no Messages"));
				}
				break;
			case 3:
				logger.info("Manager select sent SMS");
				sentSmsToCustomer(bankManager, bank);
				break;
			case 4:
				logger.info("Manager select delete SMS");
				deleteMsgForManager(bankManager, bank);
				break;
			case 5:
				logger.trace("Back....");
				System.out.println(warningInvalidString("Back...."));
				flag = false;
				break;
			default:
				logger.warn("Invalid input!");
				System.out.println(showInvalidString("Invalid input!"));

			}
		}
		return true;
	}

	// ==========================================================================
// 
	static boolean deleteSentSmsForManager(BankManager bankManager, Bank bank) {
		boolean inputFlag = true;
		int managerOpt = 0;
		while (inputFlag) {
			System.out.println(bankManager.showManagerSentMsg(bank));
			System.out.print(ask("Enter the Sms ID to Delete the Message: "));
			if (sc.hasNextInt()) {
				managerOpt = sc.nextInt();
				inputFlag = false;
			} else {
				logger.warn("Invalid input!");
				System.out.println(showInvalidString("Invalid input!"));
				sc.nextLine();
			}
		}
		if (bankManager.deleteSentSms(managerOpt, bank)) {
			logger.info("Manager deleted SMS");
			System.out.println(successfullString("Message Deleted Successfully!"));
		} else {
			logger.info("No SMS found this SMS ID");
			System.out.println(warningInvalidString("No Message found this index!"));
		}
		return true;
	}

	static boolean deleteRequesttSmsForManager(BankManager bankManager, Bank bank) {
		boolean inputFlag = true;
		int managerOpt = 0;
		while (inputFlag) {
			System.out.println(bankManager.showManagerRequests(bank));
			System.out.print(ask("Enter the index number to Delete the Message: "));
			if (sc.hasNextInt()) {
				managerOpt = sc.nextInt();
				inputFlag = false;
			} else {
				System.out.println(showInvalidString("Invalid input!"));
				sc.nextLine();
			}
		}
		if (bankManager.deleteReceiveSms(managerOpt, bank)) {

			System.out.println(successfullString("Message Deleted Successfully!"));
		} else {
			System.out.println(warningInvalidString("No Message found this index!"));
		}
		return true;
	}

	static boolean deleteMsgForManager(BankManager bankManager, Bank bank) {
		int managerOpt = 0;
		boolean flag = true;
		boolean inputFlag = true;
		while (flag) {
			while (inputFlag) {
				System.out.println(bankManager.showOptionOfDeleteMsg());
				System.out.print(ask("Choose any option: "));
				if (sc.hasNextInt()) {
					managerOpt = sc.nextInt();
					inputFlag = false;
				} else {
					System.out.println(showInvalidString("Invalid input!"));
					sc.nextLine();
				}
			}

			inputFlag = true;
			switch (managerOpt) {
			case 1:
				logger.trace("Manager choosed Delete Sent SMS");
				if (bankManager.showManagerSentMsg(bank).equals("")) {
					System.out.println(warningInvalidString("There are no Messages"));
				} else {
					deleteSentSmsForManager(bankManager, bank);
				}
				break;
			case 2:
				logger.trace("Manager choosed Delete Receive SMS");
				if (bankManager.showManagerRequests(bank).equals("")) {
					System.out.println(warningInvalidString("There are no Messages"));
				} else {
					deleteRequesttSmsForManager(bankManager, bank);
				}
				break;
			case 3:
				logger.trace("Back...");
				System.out.println(warningInvalidString("Back...."));
				flag = false;
				break;
			default:
				logger.warn("Invalid input");
				System.out.println(showInvalidString("Invalid input!"));
			}

		}
		return true;
	}

	static boolean sentSmsToCustomer(BankManager bankManager, Bank bank) {
		System.out.println(bank.showAllCustomers());
		if (!bank.showAllCustomers().equals("")) {
			System.out.print("Enter the Customer ID to sent a message: ");
			String customerID = sc.nextLine().toLowerCase();
			System.out.print(ask("Enter your Message: "));
			String discription = sc.nextLine();
			Account account = bank.dataManager.getAccountByCustomerID(customerID);
			Sms sms = new Sms(account, "Bank-Message", LocalDateTime.now(), discription);
			bankManager.addSms(bank, sms, "Receive");
			logger.info("Message sent successfully!");
			System.out.println(successfullString("Message sent successfully!"));
			return true;
		} else {
			System.out.println(warningInvalidString("No customer to send a message"));
		}
		return false;

	}

}