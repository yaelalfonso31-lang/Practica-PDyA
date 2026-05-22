/* $Id: StandardJmxAgent.java,v 1.3 2009/08/26 04:29:03 babji Exp $ */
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

package examples.jmx.timer; 

///////////////////////////Importing the JAVA API Packages//////////////////////
import java.util.Date;

///////////////////////////Importing the JMX API Packages/////////////////////// 
import javax.management.MBeanServer;
import javax.management.MBeanServerFactory;
import javax.management.ObjectName;

/////////////////////////Importing the WebNMS Packages/////////////////////// 
import com.adventnet.adaptors.rmi.RMIAdaptor;
import com.adventnet.adaptors.corba.CorbaAdaptor;
import com.adventnet.utils.jmx.*;
import com.adventnet.utilities.common.*;

/**
 *	This class is the main JMXAgent application. This takes care of creating and
 *	registering the various protocol interfaces (Adaptors) to expose the MBeans.
 *	This JMXAgent provides two Adaptors namely
 *	<pre>
 				RMI
				CORBA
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
	
	private CorbaAdaptor corbaAdaptor = null;
	private int corbaPort = 1050;
	

	/**
	 *	Variables to indicate if SSL support is needed for the HtmlAdaptor. 
	 */ 
	//private boolean isHtmlSSL = false; 

	/**
	 *	Variable representing the Local instance of the NotificationListener .
	 *	This variable will be used to listen for notifications on the Agent 
	 *	side.
	 */
	private NotificationListenerImpl notifImpl = null; 
	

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
		
		//creating the local Notification listener 
		notifImpl = new NotificationListenerImpl();
		
		registerAdaptors();
		registerStandardMBean();
		registerTimerCode();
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

			//registering the CORBAAdaptor
			
			corbaAdaptor= new CorbaAdaptor();
			corbaAdaptor.setPort(corbaPort);
			name = "Adaptors:type=CORBAAdaptor"; 
			server.registerMBean(corbaAdaptor, new ObjectName(name));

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
	 *	This method registers the Timer code
	 */
	private void registerTimerCode()
	{
		try
		{
			//Timer code
			javax.management.timer.Timer timer = new javax.management.timer.Timer();
			server.registerMBean(timer,new ObjectName("Services:type=Timer"));
			
			server.addNotificationListener(new ObjectName("Services:type=Timer"),notifImpl,null,(new Object()));
			
			timer.addNotification("jmx.timer.testing","Timer Testing",
					new String(),new Date(new Date().getTime()+ 6000),5000,3);
						
			timer.setSendPastNotifications(true);
			timer.start();
			//End Timer code.
		}catch(Exception e)
		{
			System.out.println("Exception occured during the registration or configuration of the Timer");
			e.printStackTrace();	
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
 
 
