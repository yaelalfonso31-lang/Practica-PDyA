/* $Id: AgentSystemInstrument.java,v 1.2 2009/08/26 04:29:02 babji Exp $ */
/* Copyright (c) 2009  ZOHO Corp. All Rights Reserved.
 * Please read the associated COPYRIGHTS file for more details.
 *
 * ZOHO CORPORATION MAKES NO REPRESENTATIONS OR WARRANTIES  ABOUT THE
 * SUITABILITY OF THE SOFTWARE, EITHER EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE IMPLIED WARRANTIES OF MERCHANTABILITY, FITNESS
 * FOR A PARTICULAR PURPOSE, OR NON-INFRINGEMENT. ZOHO CORPORATION SHALL
 * NOT BE LIABLE FOR ANY DAMAGES SUFFERED BY LICENSEE AS A RESULT OF
 * USING, MODIFYING OR DISTRIBUTING THIS SOFTWARE  OR ITS DERIVATIVES.
 */         

package examples.jmx.discovery;

import javax.management.*;

import java.io.*; 
import java.util.*; 
import java.lang.reflect.*;

import com.adventnet.utils.jmx.*;

public class AgentSystemInstrument implements DynamicMBean{


protected String agentDescr = "agentDescr" ;
protected String agentSupportContact = "agentSupportContact" ;
protected String agentLocation = "agentLocation" ;
protected String agentAvailMemory = "agentAvailMemory" ;
protected String agentPlatform = "agentPlatform" ;
protected Integer agentSetPacketCounts = new Integer(0);


MBeanInfo mbeanInfo = null;	
public AgentSystemInstrument() 
{		
	makeMBeanInfo();
}		


  public String  getAgentDescr() 
  {
	return agentDescr;
  }


	public void setAgentDescr(String value)
	{
		agentDescr = value;
	}
 



  public String  getAgentSupportContact() 
  {

	return agentSupportContact;
  }



	public void setAgentSupportContact(String value)
	{
		agentSupportContact = value;
	}


  public String  getAgentLocation() 
  {
	return agentLocation;
  }

  public void setAgentLocation(String value)
  {
	  agentLocation = value;
  }


  public String  getAgentAvailMemory() 
  {
	return agentAvailMemory;
  }


	public void setAgentAvailMemory(String value)
	{
		agentAvailMemory = value;
	}


  public String  getAgentPlatform() 
  {
	return agentPlatform;
  }


  public Integer getAgentSetPacketCounts() 
  {
	return agentSetPacketCounts;
  }

  //test operation
	public void resetAgentSetPacketCounts()
	{
		agentSetPacketCounts = new Integer(0);
	}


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

	private MBeanAttributeInfo[] getAttributes()
	{
		MBeanAttributeInfo[] toRet = new MBeanAttributeInfo[6];
		toRet[0] = new MBeanAttributeInfo("AgentDescr","java.lang.String","Test Attribute",true,true,false);
		toRet[1] = new MBeanAttributeInfo("AgentSupportContact","java.lang.String","Test Attribute",true,true,false);
		toRet[2] = new MBeanAttributeInfo("AgentLocation","java.lang.String","Test Attribute",true,true,false);
		toRet[3] = new MBeanAttributeInfo("AgentAvailMemory","java.lang.String","Test Attribute",true,true,false);
		toRet[4] = new MBeanAttributeInfo("AgentPlatform","java.lang.String","Test Attribute",true,false,false);
		toRet[5] = new MBeanAttributeInfo("AgentSetPacketCounts","java.lang.Integer","Test Attribute",true,false,false);

		return toRet;
	}

	
	public MBeanConstructorInfo[] getConstructors()
	{
		MBeanConstructorInfo[] toRet = new MBeanConstructorInfo[1];

		toRet[0] = new MBeanConstructorInfo(this.getClass().getName(),
										     null,
											 null);
		return toRet;

	}

	public MBeanOperationInfo[] getOperations()
	{
		MBeanOperationInfo[] toRet = new MBeanOperationInfo[1];

		MBeanParameterInfo[] signature = new MBeanParameterInfo[0];
		
		toRet[0] = new MBeanOperationInfo("resetAgentSetPacketCounts",
										     null,
											 signature,
											 "void",
											 MBeanOperationInfo.ACTION);
		return toRet;

	}


	public MBeanNotificationInfo[] getNotifications()
	{		
		return new MBeanNotificationInfo[0];
	}


	public MBeanInfo getMBeanInfo() 
	{
		return mbeanInfo;
	}


	public Object getAttribute(String attribute) 
		throws javax.management.AttributeNotFoundException,
				javax.management.MBeanException,
				javax.management.ReflectionException
	{		
		return Utilities.getAttribute(this, attribute);
	}

	public AttributeList getAttributes(String[] attributes) 	
	{		
		return Utilities.getAttributes(this, attributes);
	}

	public Object invoke(String actionName, Object[] params, String[] signature)		
		throws javax.management.MBeanException,
				javax.management.ReflectionException
	{
		return Utilities.invoke(this, actionName, params, signature);
	}


	public void setAttribute(Attribute attribute)		
		throws javax.management.AttributeNotFoundException,
				javax.management.InvalidAttributeValueException,
				javax.management.MBeanException,
				javax.management.ReflectionException
	{
		agentSetPacketCounts = new Integer(agentSetPacketCounts.intValue() + 1);
		Utilities.setAttribute(this, attribute);
	}

	public AttributeList setAttributes(AttributeList attributes)		
	{
		agentSetPacketCounts = new Integer(agentSetPacketCounts.intValue() + 1);
		return Utilities.setAttributes(this, attributes);
	}



}
