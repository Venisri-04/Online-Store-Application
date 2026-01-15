package com.venisri.orderservice.comparators;

import java.util.Comparator;
import java.util.UUID;

import com.venisri.orderservice.responses.InventoryLocationResponse;

public class NearestInventoryComparator implements Comparator<InventoryLocationResponse>{
    public double userXCoordinate;
    public double userYCoordinate;
    public NearestInventoryComparator(double userXCoordinate,double userYCoordinate)
    {
    	this.userXCoordinate=userXCoordinate;
    	this.userYCoordinate=userYCoordinate;
    }
    @Override
	public int compare(InventoryLocationResponse u1, InventoryLocationResponse u2) {
		// TODO Auto-generated method stub
    	double d1=Math.sqrt(((userXCoordinate-u1.getXCoordinate())*(userXCoordinate-u1.getXCoordinate()))+((userYCoordinate-u1.getYCoordinate())*(userYCoordinate-u1.getYCoordinate())));
    	double d2=Math.sqrt(((userXCoordinate-u2.getXCoordinate())*(userXCoordinate-u2.getXCoordinate()))+((userYCoordinate-u2.getYCoordinate())*(userYCoordinate-u2.getYCoordinate())));
    	if(d1<d2)
    	{
    		return -1;
    	}
    	else if(d1==d2)
    	{
    		return 0;
    	}
    	return 1;
	}

}
