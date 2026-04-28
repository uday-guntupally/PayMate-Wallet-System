package p1;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class Transaction{
	private double amount;
    	private String description;
    	private String timestamp;

    	public Transaction(double amount, String description){
        	this.amount = amount;
        	this.description = description;
        	this.timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    	}

    	@Override
    	public String toString(){
        	DecimalFormatSymbols symbols = new DecimalFormatSymbols();
    		symbols.setGroupingSeparator(',');
    		DecimalFormat indianFormat = new DecimalFormat("##,##,##,##,##,##0.00", symbols);
    		return String.format("[%s] %s: Rs %s", timestamp, description, indianFormat.format(amount));
    	}

    	public double getAmount(){
		return amount; 
	}
    	public String getDescription(){
		return description; 
	}
    	public String getTimestamp(){
	 	return timestamp; 
	}
}