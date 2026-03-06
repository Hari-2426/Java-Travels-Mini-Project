package com.travels;

import java.util.Arrays;

public class Travel {
	
	boolean isCarDriver(Driver d)
	{
			if(d.getCategory().equalsIgnoreCase("Car"))
				return true;
			return false;
	}
	String retriveByDriverId(Driver dri[],int driverId)
	{
		for(int i=0;i<dri.length;i++)
		{
			if(dri[i].getDriverId()==driverId)
				return "Driver Name "+dri[i].getDriverName()+" Belonging to the category of "+dri[i].getCategory()+" travelled "+dri[i].getDistance()+" KM travelled so far";
		}
		return null;
	}
	
	int countDrivers(Driver dri[],String category)
	{
		int countingDrivers=0;
		for(int i=0;i<dri.length;i++)
		{
			if(dri[i].getCategory().equalsIgnoreCase(category))
				countingDrivers++;
		}
		return countingDrivers;
	}
	
	Driver retrivingMaxDistance(Driver dri[])
	{
//		Driver maxDriver=dri[0];
//		double maxDistance=dri[0].getDistance();
		double maxArray[]=new double[dri.length];
		for(int i=0;i<dri.length;i++)
		{
			maxArray[i]=dri[i].getDistance();
		}
		Arrays.sort(maxArray);
		double maxDriverValue=maxArray[maxArray.length-1];
		Driver maxDriver=null;
		for(int i=0;i<dri.length;i++)
		{
			if(dri[i].getDistance()==maxDriverValue)
			{
				maxDriver=dri[i];
			}
		}
		
		return maxDriver;
	}

	Driver[] retiverDrivers(Driver dri[],String category)
	{

		int countOfDrivers=countDrivers(dri, category);
		Driver driver[]=new Driver[countOfDrivers];
		int index=0;
		for(int i=0;i<dri.length;i++)
		{
			if(dri[i].getCategory().equalsIgnoreCase(category))
			{
				driver[index++]=dri[i];
			}
		}
		return driver;
		
	}
	

}
