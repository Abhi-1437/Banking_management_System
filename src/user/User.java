package user;

public class User {
	private int userID;
	private String name;

	public User(int userID, String name) {
		this.userID = userID;
		this.name = name;
		// TODO Auto-generated constructor stub
	}
	
	public void displayUser() {
		System.out.println("User ID: "+userID);
		System.out.println("Name: "+name);
	}
	public String getName() {
		return name;
	}

}
