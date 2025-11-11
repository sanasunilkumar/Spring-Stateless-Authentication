package com.sana.Client.Model;

public class loginmodel {

	private String username;
	private String password;
	@Override
	public String toString() {
		return "loginmodel [username=" + username + ", password=" + password + "]";
	}
	public loginmodel(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
}
