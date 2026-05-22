/* $Id: SimpleClass.java,v 1.2 2009/08/26 04:29:03 babji Exp $ */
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
  *	This class is an implementation of the SimpleClassMBean interface.
  *	By implementing this interface, this class follows the StandardMBean design 
  *	patterns and acts as a StandardMBean.
  *
  *	@author <a href="mailto:agent-support@webnms.com">Agent Team</a>
  *	@version 1.0
  */

public class SimpleClass implements SimpleClassMBean
{

	/**
	 *	Variable representing the ServiceName.
	 */
	private String serviceName = null;
	
	/**
	 *	Variable representing the State.
	 */
	private Integer state = null;
	
	
	/**
	 *	Default Constructor.
	 */
	public SimpleClass()
	{
		serviceName = "SNMP";
		state = new Integer(1);
	}

	/**
	 *	Getter for the attribute ServiceName 
	 */	
	public String  getServiceName()
	{
		return serviceName;
	}
		
	/** 
	 *	Setter for the attribute ServiceName 
	 */	
	public void setServiceName(String serviceName)
	{
		this.serviceName = serviceName;
	}

	/**
	 *	Getter for the attribute State 
	 */
	public Integer getState()
	{
		return state;
	}

	/**
	 *	Setter for the attribute State 
	 */
	public void setState(Integer state)
	{
		this.state = state;	
	}

	/**
	 *	The operation on the attributes 
	 */
	public void changeValues(String serviceName, Integer state)
	{
		this.serviceName = serviceName;
		this.state = state;	
	}

}
