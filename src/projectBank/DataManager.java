package projectBank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

class DataManager {
	Bank bank;
	DBConnection dbConnection;
	Connection connection;
	private static final Logger logger = LogManager.getLogger("DataManager");

	DataManager(Bank bank) {
		this.bank = bank;
		dbConnection = DBConnection.getInstance();
		connection = dbConnection.getConnection();
		try {
			Class.forName(Queries.FOR_NAME);
		} catch (ClassNotFoundException e) {
			logger.error(e.getMessage());
		}
	}

	static Bank getBank() {
		Bank bank = null;
		Connection connection = DBConnection.getInstance().getConnection();
		try {
			connection.setAutoCommit(false);
			PreparedStatement ps = connection.prepareStatement(Queries.GET_BANK);
			ps.setInt(1, 1);
			ps.execute();
			connection.commit();

			ResultSet rs = ps.getResultSet();
			if (rs.next()) {
				String bankName = rs.getString("BankName");
				float annualInterest = rs.getFloat("AnnualInterest");
				float amountInterst = rs.getFloat("AmountInterst");
				double minimumLoanAmount = rs.getDouble("MinimumLoanAmount");
				double maximumPersonalLoanAmount = rs.getDouble("MaximumPersonalLoanAmount");
				double maximumHouseLoanAmount = rs.getDouble("MaximumHouseLoanAmount");
				double maximumBuisnessLoanAmount = rs.getDouble("MaximumBuisnessLoanAmount");

				bank = new Bank(bankName, annualInterest, amountInterst, minimumLoanAmount, maximumPersonalLoanAmount,
						maximumHouseLoanAmount, maximumBuisnessLoanAmount);

			}
		} catch (Exception e) {
			logger.error("Get Bank: " + e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error(e1.getMessage());
			}
		}
		return bank;
	}

	BankManager getManager(int bankID) {
		BankManager bankManager = null;
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.GET_MANAGER);
			ps.setInt(1, bankID);
			ps.execute();

			connection.commit();

			ResultSet rs = ps.getResultSet();

			if (rs.next()) {
               String name=rs.getString("ManagerName");
               String mail=rs.getString("Mail");
               int birthYear=rs.getInt("BirthYear");
               String mobileNumber = rs.getString("MobileNumber");
               String aadharNumber = rs.getString("AadharNumber");
               String address=rs.getString("Address");
               double salary = rs.getDouble("Salary");
               String secretNumber=rs.getString("SecretNumber");
               String pin=rs.getString("Pin");
               
               bankManager=new BankManager(name,aadharNumber,birthYear,mail,mobileNumber,address,salary,getBank(),secretNumber,Integer.parseInt(secretNumber));
			}

		} catch (Exception e) {
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error(e.getMessage());
			}
			logger.error(e.getMessage());
		}
		return bankManager;
	}
	
   int getManagerPin(int bankID) {
	   int pin=0;
	   try {
		   connection.setAutoCommit(false);
		   
		   PreparedStatement ps = connection.prepareStatement(Queries.GET_MANAGER_PIN);
		   ps.setString(1,"uzumaki");
		   ps.setInt(2, bankID);
		   ps.execute();
		   connection.commit();
		   
		   ResultSet rs = ps.getResultSet();
		   if(rs.next()) {
			   pin=Integer.parseInt(rs.getString("Pin"));
		   }
		   
	   }catch(Exception e) {
		   logger.error(e.getMessage());
		   try {
			connection.rollback();
		} catch (SQLException e1) {
			   logger.error(e.getMessage());
		}
		   
	   }
	   return pin;
   }

	int getCustomersCount() {
		try {
			Statement stmt = connection.createStatement();
			stmt.execute(Queries.CUSTOMERS_COUNT);

			ResultSet rs = stmt.getResultSet();
			if (rs.next()) {
				return rs.getInt(1);
			}
			logger.info("Query Execute successfully");
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		return 0;
	}

	int getAccountsCount() {
		try {
			Statement stmt = connection.createStatement();
			stmt.execute(Queries.ACCOUNTS_COUNT);

			ResultSet rs = stmt.getResultSet();
			if (rs.next()) {
				return rs.getInt(1);
			}
			logger.info("Query Execute successfully");
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		return 0;
	}

	boolean addAccount(Customer c, Account ac) {
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps1 = connection.prepareStatement(Queries.INSERT_CUSTOMER);
			ps1.setString(1, c.getName());
			ps1.setInt(2, c.getBirthYear());
			ps1.setString(3, c.getEmailAddress());
			ps1.setString(4, c.getPhoneNumber());
			ps1.setString(5, c.getAadarNumber());
			ps1.setString(6, c.getAddress());
			ps1.execute();

			ps1 = connection.prepareStatement(Queries.GET_CUSTOMERID_FROM_CUSTOMERS);
			ps1.setString(1, c.getAadarNumber());
			ps1.execute();

			ResultSet rs = ps1.getResultSet();
			int customerID = 0;
			if (rs.next()) {
				customerID = rs.getInt("CustomerID");
			}

			PreparedStatement ps2 = connection.prepareStatement(Queries.INSERT_ACCOUNT);
			ps2.setString(1, ac.showAccountNumber());
			ps2.setInt(2, customerID);
			ps2.setDouble(3, ac.getBalance(bank));
			ps2.setString(4, String.valueOf(ac.getPassPin()));
			ps2.setString(5, "passw0rdv1n0th");

			ps2.execute();

			connection.commit();
			logger.info("Query Execute successfully");
			return true;
		} catch (Exception e) {
			logger.error("Customer ID: "+c.getCustomerId()+"\n"+e.getMessage());
			if (connection != null) {
				try {
					connection.rollback();
				} catch (SQLException e1) {
					logger.error("Customer ID: "+c.getCustomerId()+"\n"+e1.getMessage());
				}
			}
		}
		return false;
	}

	boolean checkAadarAlreadyExists(String aadar) {
		try {
			PreparedStatement ps = connection.prepareStatement(Queries.GET_AADAR_EXISTS);
			ps.setString(1, aadar);

			ResultSet rs = ps.executeQuery();
			logger.info("Query Execute successfully");
			if (rs.next())
				return true;

		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		return false;
	}

	boolean checkAccount(String accountNum, String pass) {
		try {
			PreparedStatement ps = connection.prepareStatement(Queries.GET_ACCOUNT_AND_PASS_EXISTS);
			ps.setString(1, accountNum);
			ps.setString(2, pass);
			ps.setString(3, "passw0rdv1n0th");

			ResultSet rs = ps.executeQuery();
			logger.info("Query Execute successfully");
			if (rs.next())
				return true;

		} catch (Exception e) {
			logger.error("Account Number: "+accountNum+"\n"+e.getMessage());
		}
		return false;
	}

	boolean checkAccountNum(String accountNum) {
		try {
			PreparedStatement ps = connection.prepareStatement(Queries.GET_ACCOUNT_EXISTS);
			ps.setString(1, accountNum);

			ResultSet rs = ps.executeQuery();
			logger.info("Query Execute successfully");
			if (rs.next())
				return true;

		} catch (Exception e) {
			logger.error("Account Number: "+accountNum+"\n"+e.getMessage());
		}
		return false;
	}

	Account getAccount(String accountNum, String pass) {
		try {
			PreparedStatement ps = connection.prepareStatement(Queries.GET_ACCOUNT_AND_PASS_EXISTS);
			ps.setString(1, accountNum);
			ps.setString(2, pass);
			ps.setString(3, "passw0rdv1n0th");

			ResultSet rs = ps.executeQuery();
			logger.info("Query Execute successfully");
			if (rs.next()) {
				String accountNumber = rs.getString("AccountNumber");
				double balance = rs.getDouble("Balance");
				String password = rs.getString("Pin");
				return new Account(accountNumber, balance, password);
			}

		} catch (Exception e) {
			logger.error("Account Number: "+accountNum+"\n"+e.getMessage());
		}
		return null;
	}

	boolean deposit(int mode, double amount, Account account) {
		Transaction transaction = new Transaction(1, LocalDateTime.now(), amount, mode);
		if (amount > 0) {
			try {
				connection.setAutoCommit(false);

				PreparedStatement ps = connection.prepareStatement(Queries.DEPOSIT);
				ps.setDouble(1, amount);
				ps.setString(2, account.showAccountNumber());
				ps.execute();

				PreparedStatement ps2 = connection.prepareStatement(Queries.TRANSACTION,
						Statement.RETURN_GENERATED_KEYS);
				ps2.setTimestamp(1, Timestamp.valueOf(transaction.getTime()));
				ps2.setDouble(2, transaction.getMoney());
				ps2.setInt(3, mode);
				ps2.setInt(4, transaction.getOperationID());
				ps2.execute();

				int transactionID = 0;
				ResultSet rs = ps2.getGeneratedKeys();
				if (rs.next()) {
					transactionID = rs.getInt(1);
				}

				PreparedStatement ps3 = connection.prepareStatement(Queries.ENTRY);
				ps3.setString(1, account.showAccountNumber());
				ps3.setInt(2, 2);
				ps3.setInt(3, transactionID);
				ps3.execute();

				connection.commit();
				logger.info("Query Execute successfully");
				return true;
			} catch (Exception e) {
				if (connection != null) {
					try {
						connection.rollback();
					} catch (SQLException e1) {
						logger.error("Account Number: "+account.showAccountNumber()+"\n"+e1.getMessage());
					}
				}
				logger.error("Account Number: "+account.showAccountNumber()+"\n"+e.getMessage());
			}
		}
		return false;
	}

	boolean withdraw(int mode, double amount, Account account) {
		Transaction transaction = new Transaction(2, LocalDateTime.now(), amount, mode);
		if (amount > 0 && amount <= account.amount) {
			try {
				connection.setAutoCommit(false);

				PreparedStatement ps = connection.prepareStatement(Queries.WITHDRAW);
				ps.setDouble(1, amount);
				ps.setString(2, account.showAccountNumber());
				ps.execute();

				PreparedStatement ps2 = connection.prepareStatement(Queries.TRANSACTION,
						Statement.RETURN_GENERATED_KEYS);
				ps2.setTimestamp(1, Timestamp.valueOf(transaction.getTime()));
				ps2.setDouble(2, transaction.getMoney());
				ps2.setInt(3, mode);
				ps2.setInt(4, transaction.getOperationID());
				ps2.execute();

				int transactionID = 0;
				ResultSet rs = ps2.getGeneratedKeys();
				if (rs.next()) {
					transactionID = rs.getInt(1);
				}

				PreparedStatement ps3 = connection.prepareStatement(Queries.ENTRY);
				ps3.setString(1, account.showAccountNumber());
				ps3.setInt(2, 1);
				ps3.setInt(3, transactionID);
				ps3.execute();

				connection.commit();
				logger.info("Query Execute successfully");
				return true;
			} catch (Exception e) {
				logger.error("Account Number: "+account.showAccountNumber()+"\n"+e.getMessage());
				if (connection != null) {
					try {
						connection.rollback();
					} catch (SQLException e1) {
						logger.error("Account Number: "+account.showAccountNumber()+"\n"+e1.getMessage());
					}
				}
			}
		}
		return false;
	}

	boolean transferAmount(int mode, String sender, String receiver, double amount, Bank bank) {
		Transaction transaction = new Transaction(3, LocalDateTime.now(), amount, mode);
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.WITHDRAW);
			ps.setDouble(1, amount);
			ps.setString(2, sender);
			ps.execute();

			PreparedStatement ps2 = connection.prepareStatement(Queries.DEPOSIT);
			ps2.setDouble(1, amount);
			ps2.setString(2, receiver);
			ps2.execute();

			PreparedStatement ps3 = connection.prepareStatement(Queries.TRANSACTION, Statement.RETURN_GENERATED_KEYS);
			ps3.setTimestamp(1, Timestamp.valueOf(transaction.getTime()));
			ps3.setDouble(2, transaction.getMoney());
			ps3.setInt(3, mode);
			ps3.setInt(4, transaction.getOperationID());
			ps3.execute();

			int transactionID = 0;
			ResultSet rs = ps3.getGeneratedKeys();
			if (rs.next()) {
				transactionID = rs.getInt(1);
			}

			PreparedStatement ps4 = connection.prepareStatement(Queries.ENTRY);
			ps4.setString(1, sender);
			ps4.setInt(2, 1);
			ps4.setInt(3, transactionID);
			ps4.execute();

			PreparedStatement ps5 = connection.prepareStatement(Queries.ENTRY);
			ps5.setString(1, receiver);
			ps5.setInt(2, 2);
			ps5.setInt(3, transactionID);
			ps5.execute();

			connection.commit();
			logger.info("Query Execute successfully");
			return true;
		} catch (Exception e) {
			logger.error("Sender: "+sender+"\nReceiver: "+receiver+"\n"+e.getMessage());
			if (connection != null) {
				try {
					connection.rollback();
				} catch (SQLException e1) {
					logger.error("Sender: "+sender+"\nReceiver: "+receiver+"\n"+e1.getMessage());
				}
			}
		}
		return false;

	}

	String showAllTransactions(Account account) {
		StringBuffer str = new StringBuffer();
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps1 = connection.prepareStatement(Queries.GET_ALL_ENTRIES);
			ps1.setString(1, account.showAccountNumber());
			ps1.execute();

			ResultSet rs = ps1.getResultSet();
			int transactionID = 0;
			String type = "";
			LocalDateTime time = null;
			double amount = 0;
			String mode = "";
			String operation = "";
			Transaction t = null;

			while (rs.next()) {
				transactionID = rs.getInt("TransactionID");
				int entryID = rs.getInt("EntryID");
				PreparedStatement ps = connection.prepareStatement(Queries.GET_ENTRY_NAME);
				ps.setInt(1, entryID);
				ps.execute();

				ResultSet rs1 = ps.getResultSet();
				if (rs1.next()) {
					type = rs1.getString("EntryName");
				}

				ps = connection.prepareStatement(Queries.GET_ALL_TRANSACTIONS);
				ps.setInt(1, transactionID);
				ps.execute();

				ResultSet rs2 = ps.getResultSet();
				if (rs2.next()) {
					time = rs2.getTimestamp("Time").toLocalDateTime();
					amount = rs2.getDouble("Amount");
					int modeID = rs2.getInt("ModeID");
					int operationID = rs2.getInt("OperationID");

					ps = connection.prepareStatement(Queries.GET_MODE_NAME);
					ps.setInt(1, modeID);
					ps.execute();

					ResultSet rs3 = ps.getResultSet();
					if (rs3.next()) {
						mode = rs3.getString("ModeName");
					}

					ps = connection.prepareStatement(Queries.GET_OPERATION_NAME);
					ps.setInt(1, operationID);
					ps.execute();

					connection.commit();
					ResultSet rs4 = ps.getResultSet();
					if (rs4.next()) {
						operation = rs4.getString("OperationName");
					}

					t = new Transaction(operationID, time, amount, modeID);
				}
				str.append("TransactionID: " + transactionID + "\nMode: " + mode + "\nType: " + type + "\nOperation: "
						+ operation + "\n" + t + "\n======================================\n\n");
			}
			logger.info("Query Execute successfully");
		} catch (Exception e) {
			if (connection != null) {
				try {
					connection.rollback();
				} catch (SQLException e1) {
					logger.error("Account Number: "+account.showAccountNumber()+"\n"+e1.getMessage());
				}
			}
			logger.error("Account Number: "+account.showAccountNumber()+"\n"+e.getMessage());
		}
		return str.toString();

	}

	String showAllCustomers() {
		StringBuffer str = new StringBuffer();
		try {
			Statement stmt = connection.createStatement();
			stmt.execute(Queries.GET_ALL_CUSTOMERS);

			ResultSet rs = stmt.getResultSet();
			while (rs.next()) {
				int customerID = rs.getInt("CustomerID");
				String customerName = rs.getString("CustomerName");
				int birthYear = rs.getInt("BirthYear");
				String email = rs.getString("Email");
				String phoneNumber = rs.getString("PhoneNumber");
				String address = rs.getString("Address");
				String aadar = rs.getString("AadarNumber");

				str.append(new Customer(customerID, customerName, aadar, birthYear, email, phoneNumber, address));
			}
			logger.info("Query Execute successfully");
		} catch (Exception e) {
			logger.error(e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error(e1.getMessage());
			}
		}
		return str.toString();
	}

	boolean checkCustomerById(String customerId) {
		try {
			PreparedStatement ps = connection.prepareStatement(Queries.CHECK_CUSTOMER_BY_ID);
			ps.setInt(1, Integer.parseInt(customerId.replace("zs", "")));

			ResultSet rs = ps.executeQuery();
			logger.info("Query Execute successfully");
			if (rs.next()) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			logger.error("Customer ID: "+customerId+"\n"+e.getMessage());
			if (connection != null) {
				try {
					connection.rollback();
				} catch (SQLException e1) {
					logger.error("Customer ID: "+customerId+"\n"+e1.getMessage());
				}
			}

		}
		return false;
	}

	Customer getCustomerById(String customerId) {
		Customer customer = null;
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.CHECK_CUSTOMER_BY_ID);
			ps.setInt(1, Integer.parseInt(customerId.replaceAll("zs", "")));
			ps.execute();

			connection.commit();
			ResultSet rs = ps.getResultSet();
			if (rs.next()) {
				int customerID = rs.getInt("CustomerID");
				String customerName = rs.getString("CustomerName");
				int birthYear = rs.getInt("BirthYear");
				String email = rs.getString("Email");
				String phoneNumber = rs.getString("PhoneNumber");
				String address = rs.getString("Address");
				String aadar = rs.getString("AadarNumber");

				customer = new Customer(customerID, customerName, aadar, birthYear, email, phoneNumber, address);
			}
			logger.info("Query Execute successfully");
		} catch (Exception e) {
			logger.error("Customer ID: "+customerId+"\n"+e.getMessage());
			if (connection != null) {
				try {
					connection.rollback();
				} catch (SQLException e1) {
					logger.error("Customer ID: "+customerId+"\n"+e1.getMessage());
				}
			}
		}
		return customer;
	}

	boolean setCustomerName(String name, Customer c) {
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.CHANGE_CUSTOMER_NAME);
			ps.setString(1, name);
			ps.setString(2, c.getAadarNumber());
			ps.execute();

			connection.commit();
			logger.info("Query Execute successfully");
			int affected = ps.executeUpdate();
			if (affected > 0) {
				return true;
			}
		} catch (Exception e) {
			logger.error("Customer ID: "+c.getCustomerId()+"\n"+e.getMessage());
			if (connection != null) {
				try {
					connection.rollback();
				} catch (SQLException e1) {
					logger.error("Customer ID: "+c.getCustomerId()+"\n"+e1.getMessage());
				}
			}
		}
		return false;
	}

	String showPrfile(Account account) {
		try {
			PreparedStatement ps = connection.prepareStatement(Queries.GET_ACCOUNT_EXISTS);
			ps.setString(1, account.showAccountNumber());

			ResultSet rs = ps.executeQuery();
			String customerID = "";
			if (rs.next()) {
				customerID = rs.getString("CustomerID");
			}
			logger.info("Query Execute successfully");
			return (getCustomerById(customerID).toString());

		} catch (Exception e) {
			logger.error("Account Number: "+account.showAccountNumber()+"\n"+e.getMessage());
		}
		return "";
	}

	boolean close() {
		logger.trace("Connection closed");
		if (connection != null) {
			try {
				connection.close();
			} catch (SQLException e) {
				logger.error(e.getMessage());
			}
		}
		return true;
	}

	boolean setCustomerAddress(String address, Customer c) {
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.CHANGE_CUSTOMER_ADDRESS);
			ps.setString(1, address);
			ps.setString(2, c.getAadarNumber());
			ps.execute();

			connection.commit();
			int affected = ps.executeUpdate();
			logger.info("Query Execute successfully");
			if (affected > 0) {
				return true;
			}
		} catch (Exception e) {
			logger.error("Customer ID: "+c.getCustomerId()+"\n"+e.getMessage());
			if (connection != null) {
				try {
					connection.rollback();
				} catch (SQLException e1) {
					logger.error(e1.getMessage());

				}
			}
		}
		return false;
	}

	boolean closeAccount(String customerID) {
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.CLOSE_ACCOUNT);
			ps.setInt(1, Integer.parseInt(customerID.replaceAll("zs", "")));
			ps.execute();

			connection.commit();
			logger.info("Query Execute successfully");
			return true;
		} catch (Exception e) {
			logger.error("Customer ID: "+customerID+"\n"+e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error("Customer ID: "+customerID+"\n"+e1.getMessage());
			}
		}
		return false;
	}

	boolean addSms(Sms sms, String type) {
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.ADD_SMS);
			ps.setString(1, sms.getTitle());
			ps.setTimestamp(2, Timestamp.valueOf(sms.getTime()));
			ps.setString(3, sms.getDiscription());
			ps.setString(4, type);
			ps.setString(5, sms.getAccountNum());
			ps.execute();

			connection.commit();
		} catch (Exception e) {
			logger.error(e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error(e1.getMessage());
			}
		}
		logger.info("Query Excute Successfully");
		return true;
	}

	Customer getCustomerByAccount(Account account) {
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.GET_CUSTOMER_ID);
			ps.setString(1, account.showAccountNumber());
			ps.execute();

			connection.commit();
			ResultSet rs = ps.getResultSet();
			logger.info("Query Execute successfully");
			if (rs.next()) {
				return getCustomerById("zs" + (rs.getInt("CustomerID")));
			}

		} catch (Exception e) {
			logger.error("Account Number: "+account.showAccountNumber()+"\n"+e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error("Account Number: "+account.showAccountNumber()+"\n"+e1.getMessage());
			}
		}
		return null;
	}

	boolean setAccountPin(String newPin, Account account) {
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.CHANGE_PIN);
			ps.setString(1, newPin);
			ps.setString(2, account.showAccountNumber());
			ps.execute();

			connection.commit();
			logger.info("Query Execute successfully");
			return true;
		} catch (Exception e) {
			logger.error("Account Number: "+account.showAccountNumber()+"\n"+e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error("Account Number: "+account.showAccountNumber()+"\n"+e1.getMessage());
			}
		}
		return false;
	}

	boolean setCustomerMobileNumber(String newMobileNumber, Customer c) {
		Connection connection = null;
		try {

			connection = dbConnection.getConnection();
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.CHANGE_CUSTOMER_MOBILE_NUMBER);
			ps.setString(1, newMobileNumber);
			ps.setString(2, c.getAadarNumber());
			ps.execute();

			connection.commit();
			logger.info("Query Execute successfully");
			int affected = ps.executeUpdate();
			if (affected > 0) {
				return true;
			}
		} catch (Exception e) {
			logger.error("Customer ID: "+c.getCustomerId()+"\n"+e.getMessage());
			if (connection != null) {
				try {
					connection.rollback();
				} catch (SQLException e1) {
					logger.error("Customer ID: "+c.getCustomerId()+"\n"+e1.getMessage());
				}
			}
		}
		return false;
	}

	boolean setCustomerEmail(String email, Customer c) {
		Connection connection = null;

		try {
			connection = dbConnection.getConnection();
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.CHANGE_CUSTOMER_EMAIL);
			ps.setString(1, email);
			ps.setInt(2, c.customerID);
			ps.execute();

			connection.commit();
			logger.info("Query Execute successfully");
			return true;
		} catch (Exception e) {
			logger.error("Customer ID: "+c.getCustomerId()+"\n"+e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error("Customer ID: "+c.getCustomerId()+"\n"+e1.getMessage());
			}
		}
		return false;
	}

	String showCustomerSms(Account account, String type) {
		StringBuffer str = new StringBuffer();
		Connection connection = null;

		try {
			connection = dbConnection.getConnection();
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.GET_CUSTOMER_SMS);
			ps.setString(1, account.showAccountNumber());
			ps.setString(2, type);
			ps.execute();

			connection.commit();
			ResultSet rs = ps.getResultSet();

			while (rs.next()) {
				int smsID = rs.getInt("SmsID");
				String title = rs.getString("Title");
				LocalDateTime time = rs.getTimestamp("Time").toLocalDateTime();
				String discription = rs.getString("Discription");
				str.append("SMS ID: " + smsID + "\n" + new Sms(account, title, time, discription)
						+ "=============================\n\n");
			}
			logger.info("Query Execute successfully");
		} catch (Exception e) {
			logger.error("Account Number: "+account.showAccountNumber()+"\n"+e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error("Account Number: "+account.showAccountNumber()+"\n"+e1.getMessage());
			}
		}
		return str.toString();
	}

	boolean deleteSmsByID(Account account, int smsID, String type) {
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.DELETE_CUSTOMER_SMS);
			ps.setString(1, account.showAccountNumber());
			ps.setString(2, type);
			ps.setInt(3, smsID);
			ps.execute();

			connection.commit();
			logger.info("Query Execute successfully");
			return true;
		} catch (Exception e) {
			logger.error("Account Number: "+account.showAccountNumber()+"\n"+e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error("Account Number: "+account.showAccountNumber()+"\n"+e1.getMessage());
			}
		}
		return false;
	}

	boolean deleteAllMessages(Account account, String type) {

		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.DELETE_ALL_CUSTOMER_SMS);
			ps.setString(1, account.showAccountNumber());
			ps.setString(2, type);
			ps.execute();

			connection.commit();
			ResultSet rs = ps.getResultSet();
			logger.info("Query Execute successfully");
			return true;
		} catch (Exception e) {
			logger.error("Account Number: "+account.showAccountNumber()+"\n"+e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error("Account Number: "+account.showAccountNumber()+"\n"+e1.getMessage());
			}
		}
		return false;
	}

	String showManagerMsg(String type) {
		StringBuffer str = new StringBuffer();
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.GET_MANAGER_SMS);
			ps.setString(1, type);
			ps.execute();

			connection.commit();
			ResultSet rs = ps.getResultSet();

			while (rs.next()) {
				int smsID = rs.getInt("SmsID");
				String title = rs.getString("Title");
				LocalDateTime time = rs.getTimestamp("Time").toLocalDateTime();
				String discription = rs.getString("Discription");
				String accountNumber = rs.getString("AccountNumber");
				str.append("Sms ID: " + smsID + "\nAccount Number: " + accountNumber + "\nTitle: " + title + "\nTime: "
						+ time + "\nDiscription: " + discription + "\n===================\n\n");
			}
			logger.info("Query Execute successfully");

		} catch (Exception e) {
			logger.error(e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error(e1.getMessage());
			}
		}
		return str.toString();

	}

	boolean deleteSmsByID(int smsID, String type) {
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.DELETE_CUSTOMER_SMS);
			ps.setInt(1, smsID);
			ps.setString(2, type);
			ps.execute();

			connection.commit();
			logger.info("Query Execute successfully");
			return true;
		} catch (Exception e) {
			logger.error(e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error(e1.getMessage());
			}
		}
		return false;
	}

	Account getAccountByCustomerID(String customerID) {
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.GET_ACCOUNT_BY_CUSTOMERID);
			ps.setInt(1, Integer.parseInt(customerID.replaceAll("zs", "")));
			ps.execute();

			connection.commit();
			ResultSet rs = ps.getResultSet();
			logger.info("Query Execute successfully");
			if (rs.next()) {
				String accountNumber = rs.getString("AccountNumber");
				Double balance = rs.getDouble("Balance");
				String pin = rs.getString("Pin");
				return new Account(accountNumber, balance, pin);
			}

		} catch (Exception e) {
			logger.error("Customer ID: "+customerID+"\n"+e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error("Customer ID: "+customerID+"\n"+e1.getMessage());
			}
		}
		return null;

	}

	Double getBalance(Account account) {
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps = connection.prepareStatement(Queries.GET_BALANCE);
			ps.setString(1, account.showAccountNumber());
			ps.execute();

			connection.commit();

			ResultSet rs = ps.getResultSet();
			logger.info("Query Execute successfully");
			if (rs.next()) {
				return rs.getDouble("Balance");
			}
		} catch (Exception e) {
			logger.error("Account Number: "+account.showAccountNumber()+"\n"+e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error("Account Number: "+account.showAccountNumber()+"\n"+e1.getMessage());
			}
		}
		return null;
	}

	boolean checkBalance(int mode, Account account) {
		Transaction transaction = new Transaction(4, LocalDateTime.now(), account.amount, mode);
		try {
			connection.setAutoCommit(false);

			PreparedStatement ps1 = connection.prepareStatement(Queries.TRANSACTION, Statement.RETURN_GENERATED_KEYS);
			ps1.setTimestamp(1, Timestamp.valueOf(transaction.getTime()));
			ps1.setDouble(2, transaction.getMoney());
			ps1.setInt(3, mode);
			ps1.setInt(4, transaction.getOperationID());
			ps1.execute();

			int transactionID = 0;
			ResultSet rs = ps1.getGeneratedKeys();
			if (rs.next()) {
				transactionID = rs.getInt(1);
			}

			PreparedStatement ps2 = connection.prepareStatement(Queries.ENTRY);
			ps2.setString(1, account.showAccountNumber());
			ps2.setInt(2, 3);
			ps2.setInt(3, transactionID);
			ps2.execute();

			connection.commit();
		} catch (Exception e) {
			logger.error("Account Number: "+account.showAccountNumber()+"\n"+e.getMessage());
			try {
				connection.rollback();
			} catch (SQLException e1) {
				logger.error("Account Number: "+account.showAccountNumber()+"\n"+e1.getMessage());
			}
		}
		return true;

	}
}
