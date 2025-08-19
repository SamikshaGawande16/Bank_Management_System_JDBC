package Com.serviceiImp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.mysql.cj.x.protobuf.MysqlxPrepare.Execute;

import Com.model.Account;
import Com.servicei.RBI;

public  class SBI implements RBI
{
	Scanner sc=new Scanner(System.in);

	@Override
	public void createAccount()
{
		Account a=new Account();
		System.out.println("enter accountnumber");
		a.setAccountNumber(sc.nextInt());
		System.out.println("enter account holder name");
		a.setAccountHolderName(sc.next());
		System.out.println("enter age");
		a.setAge(sc.nextInt());
		System.out.println("enter amount");
		a.setAmmount(sc.nextDouble());
		System.out.println("enter gender");
		a.setGender(sc.next());
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bank","root","root");
			String sql="insert into Account(accountnumber,accountHolderName,age,ammount,gender)values(?,?,?,?,?)";
			
			PreparedStatement ps=con.prepareStatement(sql);
			
		ps.setInt(1, a.getAccountNumber());
			ps.setString(2,a.getAccountHolderName());
			ps.setInt(3,a.getAge());
			ps.setDouble(4,a.getAmmount());
			ps.setString(5,a.getGender());
		ps.executeUpdate();
			//ps.execute(sql);
			con.close();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
}

	@Override
	public void viewAccount()
	{
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bank","root","root");

		String sql="select*from  account";
		
		PreparedStatement ps=con.prepareStatement(sql);
		
		ResultSet rs=ps.executeQuery();
		
		while(rs.next())
		{
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getInt(3));
			System.out.println(rs.getDouble(4));
			System.out.println(rs.getString(5));
		
			//ps.execute();
			//con.close();
		}}
	 catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
			
			}

	@Override
	public void DepositeAccount()
	{
try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bank","root","root");

	String sql="update account set AccountHolderName='Radhika' Where AccountNumber=111";
	
	PreparedStatement ps=con.prepareStatement(sql);
	
	          ps.executeUpdate(sql);
	           
	          // con.close();
	          // ps.execute();
} catch (Exception e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
		
		
	}
@Override
	public void CheckAccount()
{
try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	
	
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bank","root","root");

    String sql="select * from account";
    
    PreparedStatement ps=con.prepareStatement(sql);
    
    ResultSet rs=ps.executeQuery();
    
    while(rs.next())
    {
    	System.out.println(rs.getInt(1));
		System.out.println(rs.getString(2));
		System.out.println(rs.getInt(3));
		System.out.println(rs.getDouble(4));
		System.out.println(rs.getString(5));
    }
} catch (Exception e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
	

	}

@Override
public void CheckAccountBlance() 
{
try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bank","root","root");

	
    String sql="select ammount from account";
    
    PreparedStatement ps=con.prepareStatement(sql);
    
 ResultSet rs=ps.executeQuery();
    
    while(rs.next())
    {
    	System.out.println(rs.getInt(1));
		System.out.println(rs.getString(2));
		System.out.println(rs.getInt(3));
		System.out.println(rs.getDouble(4));
		System.out.println(rs.getString(5));
    }

} catch (Exception e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
	
	

}

}