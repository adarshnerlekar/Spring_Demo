package com.looselyCoupled;

public class paymet {

	public static void main(String[] args) 
	{
	 //  upiservise pay=new upiservise();
		//pay.dopayment(1000);
		
		//Constructed Injection
		upiservise upi=new upiservise(new phonePay(),new googlePay());
		
//		upiservise upi=new upiservise();
//		
//		upi.setpayment(new phonePay(),new googlePay());
	}

}
