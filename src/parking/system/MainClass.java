package parking.system;

import java.util.Scanner;

public class MainClass 
{
    public static void main(String[] args)
    {
		Scanner sc=new Scanner(System.in);
		
		ParkingSystem system=new ParkingSystem(5);
		
		while(true)
		{
			try
			{
				System.out.println("1. Park Vehicle");
				System.out.println("2.Remove Vehicle");
				System.out.println("3.Display Status");
				System.out.println("4.Exit");
				int choice=sc.nextInt();
				sc.nextLine();
				
				switch(choice)
				{
				case 1:
					System.out.println("Enter Vehicle number :");
				   String num = sc.nextLine();
				   System.out.println("Enter vehicle type: ");
				   String type= sc.nextLine();
				   system.parkingVehicle(num,type);
				 break;
				 
				case 2:
					System.out.println("Enter vehicle number: ");
					String removeNum= sc.nextLine();
					system.removeVehicle(removeNum);
				  break;
				  
				  
				case 3:
					system.displayStatus();
					break;
					
				case 4:
					System.exit(0);
				  
			   default :
				   System.out.println("Invalid choice! ");
					
				}
			}
			catch(Exception e)
			{
				System.out.println("Invalid input ! try again.");
				sc.nextLine();
			}
			 
		}  	
	}
}
