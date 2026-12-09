package movieBookingSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.Scanner;

public class Opration 
{
	ConnectionDB c = new ConnectionDB();
	Connection con = c.getCon();
	public Scanner sc = new Scanner(System.in);
	public void checkShows()
	{
		try
		{
			System.out.println("Today's Show's");
			System.out.println("---------------------------------\n");
			PreparedStatement pstmt1 = con.prepareStatement("Select * from MovieSeatAvailability");
			ResultSet rs = pstmt1.executeQuery();
			while(rs.next())
			{
				System.out.println("Movie ID :"+rs.getString(1)+" Movie Name :"+rs.getString(2));
			}
			System.out.println("---------------------------------\n");
			System.out.println("Let's Book Your Ticket..");
			
			System.out.print("Enter Movie ID to Check Seat Availability :");
			String movieID = sc.nextLine();
			
			movieID=movieID.toUpperCase();
			checkAvailability(movieID);
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}		
	}
	public void checkAvailability(String movieID)
	{
		try 
		{
			System.out.println("\n---------------------------------\n");
			PreparedStatement pstmt1 = con.prepareStatement("Select * from MovieSeatAvailability where MOVIE_ID =?");
			pstmt1.setString(1, movieID);
			ResultSet rs = pstmt1.executeQuery();
			if(rs.next())
			{
				System.out.println("Movie ID :"+rs.getString(1)+" Movie Name :"+rs.getString(2)+"  Available Seats :"+rs.getInt(3)+"/"+rs.getInt(4)+"\n");
			}
		
			else
			{
				System.out.println("Movie ID Does Not Exits...");
			}	
			System.out.println("---------------------------------\n");
			
			System.err.print("Do You Want Book Ticket ?[y/n] :");
			char yn= sc.nextLine().charAt(0);
			switch(yn)
			{
				case 'y' ,'Y':
				{
					System.out.print("Enter Your ID :");
					String customerID = sc.nextLine();
					System.out.print("Enter seat Number :");
					int seatNumber = Integer.parseInt(sc.nextLine());
					int avlseats = rs.getInt(3);
					bookTicket(movieID, customerID, seatNumber , avlseats);
									
					break;
				}
				case 'n' ,'N':
				{
					System.out.println("Your Booking Failed");
					break;
				}
				default : System.err.println("Invalid Option!!");
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}
	public void bookTicket(String movieID ,String customerID ,int seatNumber , int avlseats)
	{
		try
		{
			PreparedStatement pstmt = con.prepareStatement("Insert into MOVIEBOOKINGDETAILS values(?,?,?,?,?)");
			PreparedStatement pstmt1 = con.prepareStatement("update MOVIESEATAVAILABILITY set AVAILABLE_SEATS = AVAILABLE_SEATS-1 where MOVIE_ID =?");
			PreparedStatement pstmt2 = con.prepareStatement("insert into MOVIEBOOKINGCUSTOMERPAYMENT values(?,?)");
			PreparedStatement pstmt3 = con.prepareStatement("update MOVIEBOOKINGDETAILS set STATUS=? where CUSTOMER_ID=?");
			System.out.println("Enter Booking ID :");
			String bookingdID = sc.nextLine();
			if ( avlseats >0)
			{
				pstmt.setString(1, bookingdID);
				pstmt.setString(2, movieID);
				pstmt.setString(3,customerID);
				pstmt.setInt(4, seatNumber);
				pstmt.setString(5, "Pending");
				int rowcount = pstmt.executeUpdate();
				pstmt1.setString(1, movieID);
				int rowcount1 = pstmt1.executeUpdate();
				System.out.println("\n---------------------------------");
				if(rowcount<1 && rowcount1<1)
				{
					System.out.println("Customer Details Not Inserted!!");
				}
				else
				{
					System.out.println("Customer Details Inserted... \n----Confrim Your Payment Status----");
				}
			}
			else
			{
				System.out.println("Sorry ...Seats Are Not Available");
			}
			Savepoint sp =con.setSavepoint();
			System.out.println("---------------------------------\n");
			
			System.err.print("Confrim Payment [y/n] :");
			char yn1= sc.nextLine().charAt(0);
			switch (yn1)
			{
				case 'y','Y':
				{
					pstmt2.setString(1, customerID);
					pstmt2.setString(2, "Payment Completed");
					int rowcount3 = pstmt2.executeUpdate();
					System.out.println("\n---------------------------------\n");
					if(rowcount3==1)
					{
						pstmt3.setString(1,"Payment Confrim");
						pstmt3.setString(2, customerID);
						int rowcount4 = pstmt3.executeUpdate();
						if(rowcount4==1)
						{
							System.out.println("\nSucessfully Booked Ticket \nNote : Carry Valid ID proof while entering Theater..");
							con.commit();
						}
						else
						{	System.out.println("Ticket Not Booked...");
							con.rollback(sp);
						}
						System.out.println("\n---------------------------------\n");
					}
					break;
				}
				case 'n','N':
				{	pstmt2.setString(1, customerID);
					pstmt2.setString(2, "Payment Pending");
					int rowcount3 = pstmt2.executeUpdate();
					
					System.out.println("\n---------------------------------\n");
					if(rowcount3==1)
					{
						pstmt3.setString(1,"Payment Pending");
						pstmt3.setString(2, customerID);
						int rowcount4 = pstmt3.executeUpdate();
						if(rowcount4==1)
						{
							System.out.println("\nYour Payment on hold please Do Payment ..");
							con.commit();
						}
						else
						{	System.out.println("Ticket Not Booked...");
							con.rollback();
						}
						System.out.println("\n---------------------------------\n");
					}
					System.out.println("Payment Status Not Confrimed ..");
					break;
					
				}
				default :
				{
					System.out.println("Invali choice");
					con.rollback();
					break;
				}
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	public void cancleTicket(String customerID)
	{
		
		try 
		{
			PreparedStatement pstmt1 = con.prepareStatement("select * from MOVIEBOOKINGDETAILS where CUSTOMER_ID=?");
			PreparedStatement pstmt2 = con.prepareStatement("delete moviebookingdetails where CUSTOMER_ID=?");
			PreparedStatement pstmt3 =con.prepareStatement("update moviebookingcustomerpayment set PAYMENT_STATUS =? where CUSTOMER_ID=?");
			PreparedStatement pstmt4 =con.prepareStatement("update MovieSeatAvailability set AVAILABLE_SEATS = AVAILABLE_SEATS+1 where MOVIE_ID=?");
			
			System.out.println("Your Movie-Ticket Details :");
			pstmt1.setString(1, customerID);
			ResultSet rs = pstmt1.executeQuery();
			if(rs.next())
			{
				System.out.println("|Booking ID :"+rs.getString(1)+"| Movie ID :"+rs.getString(2)+"| Customer ID :"+rs.getString(3)+"| Seat Number :"+rs.getInt(4)+"| Status :"+rs.getString(5)+"|");
				
			}
			else{
				System.out.println("Booking Details Not Found!!!");
				System.exit(0);
			}
			Savepoint sp =con.setSavepoint();
			
			String movieID = rs.getString(2);
			System.out.println("Are You sure to Cancle Your Booking ?[y/n]");
			char yn1= sc.nextLine().charAt(0);
			switch (yn1)
			{
				case 'y','Y':
				{
					pstmt2.setString(1, customerID);
					pstmt3.setString(1, "Ticket Cancle");
					pstmt3.setString(2, customerID);
					pstmt4.setString(1, movieID);
					
					int rowcount2= pstmt2.executeUpdate();
					int rowcount3= pstmt3.executeUpdate();
					int rowcount4= pstmt4.executeUpdate();
					
					if ( rowcount2==1 && rowcount3==1 && rowcount4==1)
					{
						System.out.println("Your Booking Cancle \nwithin 24hrs you payment will be back to your account \nThank You!!");
						con.commit();
					}
					else
					{
						System.out.println("Your Booking Not Cancle!!!");
						System.out.println("Operation Rollback");
						con.rollback(sp);
					}
					break;
				}
				case 'n','N':
				{
					System.out.println("Thank You ");					
					break;
				}
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}
	public void chooseOperation()
	{
		System.out.println("---------------------------------\n");
		System.out.println("1) Book Ticket \n2) Cancle Ticket");
		System.out.println("---------------------------------\n");
		System.out.println("Select Your Choice :");
		int choice= Integer.parseInt(sc.nextLine());
		switch (choice)
		{
			case 1 :
			{
				checkShows();
				break;
			}
			case 2 :
			{
				System.out.println("Enter Your ID (customer id) :");
				String custID = sc.nextLine();
				cancleTicket(custID);
				break;
			}
			default :
			{
				System.out.println("Invalid Choice");
				break;
			}
		}
		
	}

}
