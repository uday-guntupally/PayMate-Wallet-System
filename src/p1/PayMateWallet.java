package p1;

class PayMate {
    	private String username;
    	private String email;
    	private String password;
	private long phoneNumber;
    	private Wallet wallet;

    	public PayMate(String username, String email, long phoneNumber, String password) {
        	this.username = username;
        	this.email = email.toLowerCase();
        	this.password = password;
		    this.phoneNumber = phoneNumber;
        	this.wallet = new Wallet(); 
    	}


    	public String getUsername(){ 
		return username; 
	}
    	public void setUsername(String username){
		 this.username = username; 
	}


    	public String getEmail(){ 
		return email; 
	}
    	public void setEmail(String email){
		 this.email = email.toLowerCase(); 
	}


    	public String getPassword(){
		 return password; 
	}
    	public void setPassword(String password){
		 this.password = password; 
	}


	public long getPhoneNumber(){
		return phoneNumber; 
	}
	public void setPhoneNumber(long phoneNumber) {
        	this.phoneNumber = phoneNumber;
    	}


    	public Wallet getWallet(){
		 return wallet; 
	}
}


