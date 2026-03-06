package com.travels;

public class TestDriver {
	public static void main(String[] args) {
		
		Driver driver[]=new Driver[5];
		driver[0]=new Driver(150,"Raju","Car",658.28d);
		driver[1]=new Driver(151,"Kaja","Auto",158.28d);
		driver[2]=new Driver(152,"Setu","Car",858.28d);
		driver[3]=new Driver(153,"Baatu","Flight",1458.28d);
		driver[4]=new Driver(154,"Konda","Auto",258.28d);
		
		Travel t=new Travel();
		System.out.println("The driver is belongs to Car or not : "+t.isCarDriver(driver[0]));
		int id=driver[2].getDriverId();
		System.out.println(t.retriveByDriverId(driver,id));
		System.out.println("The count of drivers belongs to Car/Auto/Flight : "+t.countDrivers(driver, "Car"));
		System.out.println("The maxiumum distance travelled by the driver : "+t.retrivingMaxDistance(driver).toString());
		System.out.println("The drivers are : "+java.util.Arrays.toString(t.retiverDrivers(driver, "Car")));
				
	}

}
