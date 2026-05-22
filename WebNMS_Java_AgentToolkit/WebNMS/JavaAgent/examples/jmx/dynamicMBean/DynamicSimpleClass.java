/* $Id: DynamicSimpleClass.java,v 1.2 2009/08/26 04:29:02 babji Exp $ */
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
 

package examples.jmx.dynamicmbean;

///////////////////////////Importing the JAVA API Packages//////////////////////

import java.util.Iterator;

///////////////////////////Importing the JMX API Packages///////////////////////

import javax.management.*;

/**
 *	This class is an implementation of the DynamicMBean interface.
 *	By implementing this interface, this class becomes a DynamicMBean. 
 *
 *	@author <a href="mailto:agent-support@webnms.com">Agent Team</a>
 *	@version 1.0
 */

public class DynamicSimpleClass implements DynamicMBean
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
	 *	Variable exposing the complete MBean details.
	 */
	private MBeanInfo mbeanInfo = null;	
	
	/**
	 *	Default Constructor.
	 */
	public DynamicSimpleClass()
	{
		serviceName = "SNMP";
		state = new Integer(1);
		makeMBeanInfo();
	}
	
	///////////////////Implementation of Dynamic MBean interface////////////////
	
	/**
	 *	Getter method for the value of specified attribute of the Dynamic MBean.
	 */
	public Object getAttribute(String attribute) 
		throws javax.management.AttributeNotFoundException,
				javax.management.MBeanException,
				javax.management.ReflectionException
	{		
		
		if(attribute == null)
			throw new RuntimeOperationsException(
				new IllegalArgumentException("Attribute cannot be null!!!"));
				
		if(attribute.equals("ServiceName"))
			return getServiceName();
		
		else if(attribute.equals("State"))
			return getState();
			
		else
			throw new AttributeNotFoundException("No Such attribute "+attribute +" not found ");
	}

	/**
	 *	Getter method for the values of specified attributes of the Dynamic 
	 *	MBean.
	 */
	public AttributeList getAttributes(String[] attributes) 	
	{	
		AttributeList returnList = new AttributeList();
		
		if(attributes == null)
			throw new RuntimeOperationsException(
				new IllegalArgumentException("Attributes cannot be null!!!"));		
		
		if(attributes.length == 0)
			return returnList;
		
		for(int i=0;i<attributes.length;i++)
		{
			try
			{
				Object value = getAttribute((String) attributes[i]);     
                returnList.add(new Attribute(attributes[i],value));
			}catch(Exception e)
			{
				e.printStackTrace();
			}
			
		}
		return returnList;		
	}
	
	/**
	 *	Setter method for the value of specified attribute of the Dynamic MBean.
	 */
	public void setAttribute(Attribute attribute)		
		throws javax.management.AttributeNotFoundException,
				javax.management.InvalidAttributeValueException,
				javax.management.MBeanException,
				javax.management.ReflectionException
	{
		if(attribute == null)
			throw new RuntimeOperationsException(
				new IllegalArgumentException("Attribute cannot be null!!!"));
				
		
		String name = attribute.getName();
        Object value = attribute.getValue();
        
        try{
			if(name.equals("ServiceName"))
			{
				setServiceName((String)value);
			}

			else if(name.equals("State"))
			{
				setState((Integer)value);
			}

			else
				throw new AttributeNotFoundException("No Such attribute "+attribute +" not found ");
		}catch(Exception e)
		{
			throw new MBeanException(e);
		}
	}

	/**
	 *	Setter method for the values of specified attributes of the Dynamic 
	 *	MBean.
	 */
	public AttributeList setAttributes(AttributeList attributes)		
	{
		if(attributes == null)
			throw new RuntimeOperationsException(
				new IllegalArgumentException("Attributes cannot be null!!!"));
		
		AttributeList returnList = new AttributeList();
		if(attributes.isEmpty())
			return returnList;
		
		for (Iterator i = attributes.iterator(); i.hasNext();) 
		{
			Attribute attribute = (Attribute) i.next();
			try {
				setAttribute(attribute);
				String name = attribute.getName();
				Object value = getAttribute(name); 
				returnList.add(new Attribute(name,value));
			} catch(Exception e) {
				e.printStackTrace();
			}
        }
        return returnList;
				
	}
	
	/**
	 *	Invokes an operation on the Dynamic MBean.
	 */
	public Object invoke(String actionName, Object[] params, String[] signature)	
		throws javax.management.MBeanException,
				javax.management.ReflectionException
	{
		if (actionName == null) 		
			throw new RuntimeOperationsException(new IllegalArgumentException("Operation name cannot be null")); 
		try
		{			
			if(actionName.equals("changeValues"))
				changeValues((String)params[0],(Integer)params[1]);
		}catch(Exception e)
		{
			throw new MBeanException(e);
		}
		
		return null;
		      
	}
	
	
	
	/**
	 *	This method returns the MBeanInfo.
	 */
	public MBeanInfo getMBeanInfo()
	{
		return mbeanInfo;
	}
	
	/**
	 *	This method creates the MBeanInfo exposing the attributes and operations
	 *	of the Dynamic MBean.
	 */	
	protected void makeMBeanInfo()
	{		
		String className = this.getClass().getName();
		String description = "A sample Dynamic MBean";		

		mbeanInfo = new MBeanInfo(className,
								  description,								  
								  getAttributes(),								  
								  getConstructors(),
								  getOperations(),
								  getNotifications());
	}

	/**
	 *	Method that creates the Attribute Info.
	 */
	private MBeanAttributeInfo[] getAttributes()
	{
		MBeanAttributeInfo[] toRet = new MBeanAttributeInfo[2];
		toRet[0] = new MBeanAttributeInfo("ServiceName","java.lang.String","represents the ServiceName",true,true,false);
		toRet[1] = new MBeanAttributeInfo("State","java.lang.Integer","representst the State of the Service",true,true,
											false);
		
		return toRet;
	}

	/**
	 *	Method that creates the Constructor Info.
	 */
	public MBeanConstructorInfo[] getConstructors()
	{
		MBeanConstructorInfo[] toRet = new MBeanConstructorInfo[1];

		toRet[0] = new MBeanConstructorInfo(this.getClass().getName(),
										     null,
											 null);
		return toRet;

	}

	/**
	 *	Method that creates the Operation Info.
	 */
	public MBeanOperationInfo[] getOperations()
	{
		MBeanOperationInfo[] toRet = new MBeanOperationInfo[1];

		MBeanParameterInfo[] signature = new MBeanParameterInfo[2];
		signature[0] = new MBeanParameterInfo("ServiceName","java.lang.String",
							"represents the ServiceName");
		signature[1] = new MBeanParameterInfo("State","java.lang.Integer",
							"represents the State");
		
		toRet[0] = new MBeanOperationInfo("changeValues",										     
							"Changes the value of both the Attributes",											 signature,"void",MBeanOperationInfo.ACTION);
		return toRet;

	}

	/**
	 *	Method that creates the Notification Info.
	 */
	public MBeanNotificationInfo[] getNotifications()
	{		
		return new MBeanNotificationInfo[0];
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
