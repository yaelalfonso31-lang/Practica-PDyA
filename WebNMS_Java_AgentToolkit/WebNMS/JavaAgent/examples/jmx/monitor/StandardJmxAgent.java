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

package examples.jmx.monitor;

///////////////////////////Importing the JMX API Packages///////////////////////
import javax.management.MBeanServer;
import javax.management.MBeanServerFactory;
import javax.management.ObjectName;
import javax.management.monitor.StringMonitor;

/////////////////////////Importing the WebNMS Packages///////////////////////
import com.adventnet.adaptors.rmi.RMIAdaptor;
import com.adventnet.adaptors.html.HtmlAdaptor;
import com.adventnet.adaptors.html.HtmlAdaptorServerImpl;
import com.adventnet.utils.jmx.*;
import com.adventnet.utilities.common.*;

/**
 *	This class is the main JMXAgent application. This takes care of creating and
 *	registering the various protocol interfaces (Adaptors) to expose the MBeans.
 *	This JMXAgent provides two Adaptors namely
 *	<pre>
 				RMI
 				HTML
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

	private HtmlAdaptor htmladaptor= null;
	private int htmlPort = 8030;

	/**
	 *	Variables to indicate if SSL support is needed for the HtmlAdaptor.
	 */
	private boolean isHtmlSSL = false;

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
	private SimpleClass sc = null;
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
		registerJmxServices();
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

			//registering the HTMLAdaptor.

			htmladaptor= new HtmlAdaptor();
			htmladaptor.setPort(htmlPort);
			htmladaptor.addHttpServerInterface(new HtmlAdaptorServerImpl());
			name = "Adaptors:type=HTMLAdaptor";
			server.registerMBean(htmladaptor, new ObjectName(name));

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
	 *	This method registers the StringMonitor with the MBeanServer and
	 *	configures it to monitor the Attribute ServiceName of the SimpleClass
	 *	StandardMBean.
	 */
	private void registerJmxServices()
	{
		try
		{
			//Registering the String monitor with the MBeanServer.
			StringMonitor sm = new StringMonitor();
			sm.setObservedObject(
					new ObjectName("StandardDomain:type=SimpleClass,name=sc"));

			sm.setObservedAttribute("ServiceName");

			sm.setNotifyMatch(true);
			sm.setNotifyDiffer(true);
			sm.setStringToCompare("Test");

			server.registerMBean(sm,
							new ObjectName("Services:type=StringMonitor,name=sm"));

			//adding the Notification Listener to the Monitor.
			sm.addNotificationListener(notifImpl,null,new Object());

			System.out.println("Press any key to Start the monitor ");
			System.in.read();
			//Starting the monitor.
			sm.start();

		}catch(Exception e)
		{
			System.out.println("Exception occured while registering or configuring the String Monitor ");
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

