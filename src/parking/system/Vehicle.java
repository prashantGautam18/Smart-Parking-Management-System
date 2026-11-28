package parking.system;

import java.time.LocalDateTime;

public class Vehicle
{ 
	    String vehicleNumber;
	    String vehicleType;
        LocalDateTime  entryTime;
	    Vehicle(String vehicleNumber, String vehicleType) {
	        this.vehicleNumber = vehicleNumber;
	        this.vehicleType = vehicleType;
	        this.entryTime = LocalDateTime.now();
	    }
	}

 









