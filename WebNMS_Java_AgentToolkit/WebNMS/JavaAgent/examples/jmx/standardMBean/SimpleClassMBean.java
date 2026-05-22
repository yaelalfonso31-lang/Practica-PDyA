/* $Id: SimpleClassMBean.java,v 1.2 2009/08/26 04:29:03 babji Exp $ */
/*
 * Copyright (c) 2009  ZOHO Corp. All Rights Reserved.
 * Please read the associated COPYRIGHTS file for more details.
 *
 * ZOHO CORPORATION MAKES NO REPRESENTATIONS OR WARRANTIES  ABOUT THE
 * SUITABILITY OF THE SOFTWARE, EITHER EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE IMPLIED WARRANTIES OF MERCHANTABILITY, FITNESS
 * FOR A PARTICULAR PURPOSE, OR NON-INFRINGEMENT. ZOHO CORPORATION SHALL
 * NOT BE LIABLE FOR ANY DAMAGES SUFFERED BY LICENSEE AS A RESULT OF
 * USING, MODIFYING OR DISTRIBUTING THIS SOFTWARE  OR ITS DERIVATIVES.
 */
 
 package examples.jmx.standardmbean;
  
 /**
  *	This class defines a interface that needs to be exposed for management.
  *	The methods in this interface will be introspected by the MBeanServer
  *	and exposed for management.This interface tries to expose two attributes 
  *	and one operation.	 
  *	<pre>                 Attributes : ServiceName
  *									   State
  *						  Operation	 : changeValues 		
  *	</pre>
  *
  *	@author <a href="mailto:agent-support@webnms.com">Agent Team</a>
  *	@version 1.0
  */

public abstract interface SimpleClassMBean
{

	/**
	 *	Getter for the attribute ServiceName 
	 */
	public String  getServiceName();
	
	/** 
	 *	Setter for the attribute ServiceName 
	 */
	public void setServiceName(String serviceName);

	/**
	 *	Getter for the attribute State 
	 */
	public Integer getState();

	/**
	 *	Setter for the attribute State 
	 */
	public void setState(Integer state);

	/**
	 *	The operation on the attributes 
	 */
	public void changeValues(String serviceName, Integer state);	
}
