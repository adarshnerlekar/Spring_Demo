package com.looselyCoupled;


public class upiservise {
	phonePay p; 
	googlePay gp;
	
	//setter Level Injection
//public void setpayment(phonePay p,googlePay gp)
//{
//	this.p=p;
//	this.gp=gp;
//	
//}
	
	
	
	
	
	//*Constructer Intejection
	public upiservise(phonePay p,googlePay gp)
	{
	    this.p=p;
		this.gp=gp;
}
	
	
	// *field Level injection
//	public void dopayment(double amount)
//	{
//		//p.ProcessPayment(amount);
//		
//	}

}
