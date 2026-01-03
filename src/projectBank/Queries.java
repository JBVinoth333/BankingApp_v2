package projectBank;

public class Queries {
	//Class.forName();
    public static final String FOR_NAME="com.mysql.cj.jdbc.Driver";

    //Get Bank
    public static final String GET_BANK="SELECT * FROM Bank WHERE BankID=?";
    
    //Get Manager
    public static final String GET_MANAGER="SELECT * FROM BankManager WHERE BankID=?";
    
    //GET Manager ID
    public static final String GET_MANAGER_ID="SELECT SecretNumber FROM BankManager WHERE BankID=?";
    
    //GET MANAGER PIN
    public static final String GET_MANAGER_PIN="SELECT CAST(AES_DECRYPT(Pin,?) AS CHAR) AS Pin FROM BankManager WHERE BankID=?";
    
    //insert Customer
    public static final String INSERT_CUSTOMER="INSERT INTO Customers(CustomerName,BirthYear,Email,PhoneNumber,AadarNumber,Address) VALUES(?,?,?,?,?,?)";

    //insert Account
    public static final String INSERT_ACCOUNT="INSERT INTO Accounts(AccountNumber,CustomerID,Balance,Pin) VALUES(?,?,?,AES_ENCRYPT(?,?))";

    //Check aadar exists
    public static final String GET_AADAR_EXISTS="SELECT * FROM Customers WHERE AadarNumber LIKE ?";

    //Check accountNumber exists
    public static final String GET_ACCOUNT_EXISTS="SELECT * FROM Accounts WHERE AccountNumber LIKE ?";
    
    //Check account and Pass exists
    public static final String GET_ACCOUNT_AND_PASS_EXISTS="SELECT * FROM Accounts WHERE AccountNumber LIKE ? AND Pin LIKE AES_ENCRYPT(?,?)";
 
    //Deposit
    public static final String DEPOSIT="UPDATE Accounts SET Balance=Balance+? WHERE AccountNumber LIKE ?";
    
    //Withdraw
    public static final String WITHDRAW="UPDATE Accounts SET Balance=Balance-? WHERE AccountNumber LIKE ?";
    
    //Add Transactions
    public static final String TRANSACTION="INSERT INTO Transactions(Time,Amount,ModeID,OperationID) VALUES(?,?,?,?)";
    
    //Add Entries
    public static final String ENTRY="INSERT INTO Entries(AccountNumber,EntryID,TransactionID) VALUES(?,?,?)";
    
    //Select all Entries
    public static final String GET_ALL_ENTRIES="SELECT * FROM Entries WHERE AccountNumber LIKE ?";    
    
    //Get Entry Name
    public static final String GET_ENTRY_NAME="SELECT * FROM EntryTypes WHERE EntryID=?";
    
    //Get All TransactionS bY TransactionID
    public static final String GET_ALL_TRANSACTIONS="SELECT * FROM Transactions WHERE TransactionID=?";
    
    //GET Mode Name
    public static final String GET_MODE_NAME="SELECT * FROM Mode WHERE ModeID=?";
    
    //GET Operation Name
    public static final String GET_OPERATION_NAME="SELECT * FROM Operations WHERE OperationID=?";
    
    //GET ALL Customers
    public static final String GET_ALL_CUSTOMERS="SELECT * FROM Customers";
    
    //Check customer by ID
    public static final String CHECK_CUSTOMER_BY_ID="SELECT * FROM Customers WHERE CustomerID LIKE ?";
    
    //Change Customer Name
    public static final String CHANGE_CUSTOMER_NAME="UPDATE Customers SET CustomerName=? WHERE AadarNumber LIKE ?";
    
    //Change Customer Address
    public static final String CHANGE_CUSTOMER_ADDRESS="UPDATE Customers SET Address=? WHERE AadarNumber LIKE ?";

    //GET Customers Count
    public static final String CUSTOMERS_COUNT="SELECT count(*) FROM Customers";
    
    //GET Accounts Count
    public static final String ACCOUNTS_COUNT="SELECT count(*) FROM Accounts";
    
    //Add sms
    public static final String ADD_SMS="INSERT INTO Sms(Title,Time,Discription,Type,AccountNumber) VALUES(?,?,?,?,?)";
    
    //Get customer ID by accountNumber
    public static final String GET_CUSTOMER_ID="SELECT CustomerID FROM Accounts WHERE AccountNumber LIKE ?";
    
    //Change Pin
    public static final String CHANGE_PIN="UPDATE Accounts SET Pin=? WHERE AccountNumber LIKE ?";
    
    //Change mobile number
    public static final String CHANGE_CUSTOMER_MOBILE_NUMBER="UPDATE Customers SET PhoneNumber=? WHERE AadarNumber LIKE ?";
    
    //Change Email Address
    public static final String CHANGE_CUSTOMER_EMAIL="UPDATE Customers SET Email=? WHERE CustomerID LIKE ?";
    
    //Get All Customer's Send messages
    public static final String GET_CUSTOMER_SMS="SELECT * FROM Sms WHERE AccountNumber LIKE ? AND Type LIKE ?";
    
    //Delete Customer Send SMS
    public static final String DELETE_CUSTOMER_SMS="DELETE FROM Sms WHERE AccountNumber LIKE ? AND Type LIKE ? AND SmsID=?";
    
    //Delete All Message
    public static final String DELETE_ALL_CUSTOMER_SMS="DELETE FROM Sms WHERE AccountNumber LIKE ? AND Type LIKE ?";
    
    //GET Customer ID
    public static final String GET_CUSTOMERID_FROM_CUSTOMERS="SELECT CustomerID FROM Customers WHERE AadarNumber LIKE ?";
    
    //Close Account
    public static final String CLOSE_ACCOUNT="DELETE FROM Customers WHERE CustomerID=? ";
    
    //Get Manager Sent Sms
    public static final String GET_MANAGER_SMS="SELECT * FROM Sms WHERE Type LIKE ?";
    
    //Delete Manager sent Sms
    public static final String DELETE_MANAGER_SMS="DELETE FROM Sms WHERE SmsID=? AND Type LIKE ?";
    
    //Get Account by CustomerID
    public static final String GET_ACCOUNT_BY_CUSTOMERID="SELECT * FROM Accounts WHERE CustomerID=?";
    
    //Get Balance
    public static final String GET_BALANCE="SELECT Balance FROM Accounts WHERE AccountNumber LIKE ?";

}
