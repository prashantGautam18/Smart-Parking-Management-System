package parking.system;

public class ParkingSlot
{
	int slotNumber;
	boolean isOccupied;
	Vehicle vehicle;
	
	ParkingSlot(int slotnumber)
	{
		this.slotNumber = slotnumber;
		this.isOccupied = false;
		this.vehicle=null;
	}
}
