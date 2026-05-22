/* $Id: GatewayTable.java,v 1.2 2009/08/26 04:29:20 babji Exp $ */
/** 
* This class provides the getter and setters for
* the various coloumns in the Gateway table.
*/
package com.myCompany.myPackage;

class GatewayTable{

	private String tid        = null;
	private String ipaddress  = null;
	private Integer portnum   = null;

	/** 
	* Sets the name of the table.
	* @param tid - the TID of the NE and
	* this will be the primary key in the table.
	*/
	public void setTid(String tid){
		this.tid = tid;
	}
	
	/** 
	*Returns the TID.
	*/
	public String getTid(){
		return tid;
	}

	/** 
	* Sets the Port Number .
	*/
	public void setPortnum(Integer port){
		this.portnum = port;
	}
	
	/** 
	* Returns the Port Number.
	*/
	public Integer getPortnum(){
		return portnum;
	}	
	
	/** 
	* Set the IP Address.
	*/
	public void setIpaddress(String ipaddress){
		this.ipaddress = ipaddress;
	}

	/** 
	* Returns the IP Address.
	*/
	public String getIpaddress(){
		return ipaddress;
	}     

}
