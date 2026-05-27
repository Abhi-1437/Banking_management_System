package account;

public class Account {
	
	protected int accountNumber;
	protected double balance;

	public Account(int accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
		// TODO Auto-generated constructor stub
	}
	
	public void deposit(double amount) {
		balance = balance + amount;
		System.out.print(amount+" Deposite");
	}
	
	public void withdraw(double amount) {
		if(balance >= amount) {
			balance = balance - amount;
			System.out.println(amount+" withdraw");
		}else {
			System.out.println("insufficent Balance");
		}
	}
	public void checkBalance() {
		System.out.println("Current Balance: "+balance);
	}

}
