/* $Id: StandardJmxAgent.java,v 1.3 2009/08/26 04:29:01 babji Exp $ */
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

package examples.jmx.cascader; 

///////////////////////////Importing the JMX API Packages/////////////////////// 
import javax.management.MBeanServer;
import javax.management.MBeanServerFactory;
import javax.management.ObjectName;

/////////////////////////Importing the WebNMS Packages/////////////////////// 
import com.adventnet.adaptors.rmi.RMIAdaptor;
import com.adventnet.utils.jmx.*;
import com.adventnet.utilities.common.*;

/**
 *	This class is the main JMXAgent application. This takes care of creating and
 *	registering the various protocol interfaces (Adaptors) to expose the MBeans.
 *	This JMXAgent provides one Adaptor namely
 *	<pre>
 				RMI
 *	</pre>
 *	@author <a href="mailto:agent-support@webnms.com">Agent Team</a>
 *	@version 1.0
 */

public class StandardJmxAgent 
{

	/**
	 *	The Server Repository for the JMXAgent 
	 */ 
	MBeanServer server = null;
	
	/**
	 *	Variables representing the different configurations for different 
	 *	adaptors.
	 */ 
	private RMIAdaptor rmiadaptor = null; 
	private int rmiPort = 1099; 


	///////////////////////Standard MBean Declaration./////////////////////////
	/**
	 *	Variable representing the SimpleClassMBean
	 */
	SimpleClass sc = null;
	///////////////////////////////////////////////////////////////////////////
	
	/**
	 *	Constructor with a String array as parameter.
	 *	@param args
	 */
	public StandardJmxAgent(String args[])
	{
		//Creating the MBeanServer repository.	
		server = MBeanServerFactory.createMBeanServer();
		
		registerAdaptors();
		registerStandardMBean();
	}
	
	/**
	 *	This method registers the RMI Interface and HTML interface for the 
	 *	JMXAgent.
	 */
	private void registerAdaptors()
	{
		String name = null;
		try
		{		
			//registering the RMIAdaptor.

			rmiadaptor = new RMIAdaptor(); 
			name = "Adaptors:type=RMIAdaptor"; 
			rmiadaptor.setPort(rmiPort);
			server.registerMBean(rmiadaptor, new ObjectName(name)); 

			
		}catch(Exception e)
		{
			System.out.println("Exception occured while registering the Adaptors!!!"+
				e.getMessage());
			e.printStackTrace();	
		}
	}
	
	/**
	 *	This method creates and registers the StandardMBean with the 
	 *	MBeanServer.
	 */
	private void registerStandardMBean()
	{
		try
		{
			sc = new SimpleClass();

			ObjectName name = 
					new ObjectName("StandardDomain:type=SimpleClass,name=sc");

			server.registerMBean(sc,name);
		}catch(Exception e)
		{
			System.out.println("Exception occured while registering the StandardMBean!!!"+
				e.getMessage());
		}
	}
	
	/**
	 *	The main method to start the JMXAgent.
	 */
	public static void main(String args[])
	{
		new StandardJmxAgent(args);
	}
}	
 
 
