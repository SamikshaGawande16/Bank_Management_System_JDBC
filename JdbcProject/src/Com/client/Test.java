package Com.client;

import java.util.Scanner;

import Com.servicei.RBI;
import Com.serviceiImp.SBI;

public class Test 
{
public static void main(String[]args)
{
	Scanner sc=new Scanner(System.in);
	RBI r=new SBI();
	System.out.println("1.CREATE AMMOUNT");
	System.out.println("2.VIEW ACCOUNT");
	System.out.println("3.DEPOSITE ACCOUNT");
	System.out.println("4.CREATE ACCOUNT");
	System.out.println("5.CHECK ACCOUNT BALANCE");
	System.out.println("ENTER YOUR CHOICE");
	while(true){
	int ch=sc.nextInt();
	
	if(ch==1)
	{
		r.createAccount();
	}
	else if(ch==2)
	{
		r.viewAccount();
	}
	else if(ch==3)
	{
	r.DepositeAccount();
	}
	else if(ch==4)
	{
		r.CheckAccount();
	}
	else if(ch==5)
	{
		r.CheckAccountBlance();
	}

}}}
