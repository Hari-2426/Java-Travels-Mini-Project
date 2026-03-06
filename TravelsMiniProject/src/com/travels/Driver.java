package com.travels;

public class Driver {
	
	private String category;
	private int driverId;
	private String driverName;
	private double distanceTravelled;
	
	public void setCategory(String category)
	{
		this.category=category;
	}
	public void setDriverId(int id)
	{
		this.driverId=id;
	}
	public void setDriverName(String name)
	{
		this.driverName=name;
	}
	public void setDistanceTravelled(double distance)
	{
		this.distanceTravelled=distance;
	}
	public String getCategory()
	{
		return category;
	}
	public int getDriverId()
	{
		return driverId;
	}
	public String getDriverName()
	{
		return driverName;
	}
	public double getDistance()
	{
		return distanceTravelled;
	}
	
	public Driver(int id,String name,String category,double distance)
	{
		this.driverId=id;
		this.driverName=name;
		this.category=category;
		this.distanceTravelled=distance;
	}
	public Driver()
	{
		this.driverId=0;
		this.driverName="Unknown";
		this.category="General";
		this.distanceTravelled=0.0d;
	}
	public String toString()
	{
		return "Driver is "+driverName+" belongs to "+category+" distancce trvalled "+distanceTravelled;
	}

}
