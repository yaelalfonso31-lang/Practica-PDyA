/* $Id: TableInfo.java,v 1.2 2009/08/26 04:29:20 babji Exp $ */
package com.myCompany.myPackage;

import java.util.Vector;
import java.util.Hashtable;
import java.util.Enumeration;
class TableInfo{
	
	static Hashtable infoTable = new Hashtable();
	static{
		GatewayTable table = new GatewayTable();
		table.setTid("NE2");
		table.setPortnum(new Integer(9090));
		table.setIpaddress("192.168.1.1");
		
		infoTable.put(table.getTid(),table);

		table = new GatewayTable();
		table.setTid("NE3");
		table.setPortnum(new Integer(9091));
		table.setIpaddress("192.168.1.2");

		infoTable.put(table.getTid(),table);
		
	}
	

	static Object getColumnValue(String key, String columnName){

		if( ! infoTable.containsKey(key)){
			return null;
		}

		GatewayTable gneTable = (GatewayTable)infoTable.get(key);

		if( gneTable == null){
			return null;
		}

		Object value = null;
		if(columnName.equals("portnum"))
			value = gneTable.getPortnum();
		if(columnName.equals("ipaddress"))	
			value = gneTable.getIpaddress();
		return value;	
		
	}

	static Object[] getColumnValues(String key){
		
		if( ! infoTable.containsKey(key)){
			return null;
		}
		GatewayTable gneTable = (GatewayTable)infoTable.get(key);
		
		if( gneTable == null){
			return null;
		}
		Object[] details = {gneTable.getTid(),gneTable.getIpaddress(),gneTable.getPortnum()};
		return details;
	}

	static void setColumnValues(String key, Hashtable table){//String[] columns,Object value[]){
		GatewayTable gneTable = (GatewayTable)infoTable.get(key);
		System.out.println(" the GNE table is "+gneTable);

		Enumeration values = table.keys();

		while(values.hasMoreElements()){

			String column = values.nextElement().toString();
			System.out.println("THE COLUMN IS "+column);

			if(column.equals("portnum"))
				gneTable.setPortnum(new Integer(table.get(column).toString()));

			if(column.equals("ipaddress"))
				gneTable.setIpaddress((String)table.get(column));
		}	
	}			
		
}
	
