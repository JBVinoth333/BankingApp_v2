package projectBank;

import java.time.LocalDateTime;

class Transaction implements ShowDate{
	final int operationID;
	final LocalDateTime date;
	final double money;
	final int modeID;

	Transaction(int operationID, LocalDateTime date, double money, int modeID) {
		this.operationID = operationID;
		this.date = date;
		this.money = money;
		this.modeID = modeID;
	}

	static String showModes() {
		return "1.Digital Wallets\n2.Card Payments\n3.Bank Transfers\n4.Mobile Banking";
	}

	int getOperationID() {
		return operationID;
	}

	public LocalDateTime getTime() {
		return date;
	}

	double getMoney() {
		return money;
	}

	public String toString() {
		return "Time: "+getTime()+
				"\nMoney: "+getMoney();
	}
}