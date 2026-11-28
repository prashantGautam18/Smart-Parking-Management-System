package parking.system;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.*;

public class ParkingSystem 
{
	ArrayList< ParkingSlot> slots=new ArrayList<>();
	
  	 ParkingSystem(int totalSlots)
	 {
		 
		 for(int i=1;i<=totalSlots;i++)
		 {
			 slots.add(new ParkingSlot(i));
		 }
	}
	 
  public void parkingVehicle(String number,String type)
  {  
	  try {
      Connection con = DBConnection.connect();

	    String query = "INSERT INTO parking VALUES (?, ?, NOW())";
	       PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, number);
	          ps.setString(2, type);

	        ps.executeUpdate();

	       System.out.println("Vehicle Parked Successfully");

	      } 
	  catch (Exception e) 
	  {
	      System.out.println("Error: " + e.getMessage());
    }
}
	  
	 
	 
	 //remove vehicle method
	 void removeVehicle(String number)
	 {
        try {
          Connection con = DBConnection.connect();

		     String selectQuery = "SELECT entry_time FROM parking WHERE vehicle_number=?";
		     PreparedStatement ps = con.prepareStatement(selectQuery);
		     ps.setString(1, number);

		     ResultSet rs = ps.executeQuery();

	    if (rs.next())
	     {
		 Timestamp entryTime = rs.getTimestamp("entry_time");
	     Timestamp exitTime = new Timestamp(System.currentTimeMillis());

		  long diff = exitTime.getTime() - entryTime.getTime();
		   long minutes = diff / (1000 * 60);

		    double hours = Math.ceil(minutes / 60.0);
		     double fee = hours * 20;

		  System.out.println("Parking Time: " + minutes + " minutes");
		   System.out.println("Total Fee: ₹" + fee);

		    // Delete record
		      String deleteQuery = "DELETE FROM parking WHERE vehicle_number=?";
		       PreparedStatement ps2 = con.prepareStatement(deleteQuery);
		      ps2.setString(1, number);
		    ps2.executeUpdate();

		     } 
	    else
	    {
		     System.out.println("Vehicle not found!");
	    }

		    } catch (Exception e) {
		        System.out.println("Error: " + e.getMessage());
		    }
		}
	 
	 void displayStatus()
	 {
		    try
		    {
		        Connection con = DBConnection.connect();

		        String query = "SELECT * FROM parking";
		        Statement st = con.createStatement();

		        ResultSet rs = st.executeQuery(query);

		        boolean found = false;

		        while (rs.next()) {
		            found = true;
		            System.out.println(
		                "Vehicle: " + rs.getString("vehicle_number") +
		                " Type: " + rs.getString("vehicle_type")
		            );
		        }

		        if (!found) {
		            System.out.println("Parking is Empty");
		        }

		    } catch (Exception e) {
		        System.out.println("Error: " + e.getMessage());
		    }
		}
	 
	
	 
 
}
