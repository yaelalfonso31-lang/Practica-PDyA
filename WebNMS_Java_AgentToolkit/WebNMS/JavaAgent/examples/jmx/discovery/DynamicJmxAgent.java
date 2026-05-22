/* $Id: DynamicJmxAgent.java,v 1.2 2009/08/26 04:29:02 babji Exp $ */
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

package examples.jmx.discovery;

///////////////////////////Importing the JAVA API Packages//////////////////////
import java.util.Properties;

///////////////////////////Importing the JMX API Packages///////////////////////
import javax.management.MBeanServer;
import javax.management.MBeanServerFactory;
import javax.management.ObjectName;

/////////////////////////Importing the WebNMS Packages///////////////////////
import com.adventnet.adaptors.rmi.RMIAdaptor;
import com.adventnet.adaptors.html.HtmlAdaptor;
import com.adventnet.adaptors.html.HtmlAdaptorServerImpl;
import com.adventnet.utils.jmx.*;
import com.adventnet.services.discovery.*;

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

public class DynamicJmxAgent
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

	///////////////////////Dynamic MBean Declaration./////////////////////////
	/**
	 *	Variable representing the DynamicMBean
	 */
	DynamicSimpleClass dsc = null;
	///////////////////////////////////////////////////////////////////////////

	/**
	 *	Variable representing the Discovery Service.
	 */
	private DiscoveryService discoveryservice = null;

	/**
	 *	Constructor with a String array as parameter.
	 *	@param args
	 */
	public DynamicJmxAgent(String args[])
	{
		//Creating the MBeanServer repository.
		server = MBeanServerFactory.createMBeanServer();

		registerAdaptors();
		registerDynamicMBean();
		registerDiscoveryService();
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
	 *	This method creates and registers the DynamicMBean with the
	 *	MBeanServer.
	 */
	private void registerDynamicMBean()
	{
		try
		{
			dsc = new DynamicSimpleClass();

			ObjectName name =
					new ObjectName("DynamicDomain:type=DynamicSimpleClass,name=dsc");

			server.registerMBean(dsc,name);
		}catch(Exception e)
		{
			System.out.println("Exception occured while registering the DynamicMBean!!!"+
				e.getMessage());
		}
	}


	/**
	 *	This method creates the DiscoveryService and registers it with the
	 *	MBeanServer.
	 */
	private void registerDiscoveryService()
	{
		//register the Discovery Service
		String name = null;
		try
		{
			discoveryservice = new DiscoveryService();
			name = "Services:type=DiscoveryService";
			discoveryservice.setMulticastGroup("225.225.225.225");
			discoveryservice.setMulticastPort(8222);
			discoveryservice.setTimeToLive(5);
			server.registerMBean(discoveryservice, new ObjectName(name));
			discoveryservice.startService();

			Properties userData = new Properties();
			userData.put("company", "AdventNet");
			userData.put("team", "agent-team");
			userData.put("contact", "agent-support@adventnet.com");

			discoveryservice.setUserData(userData);

		}catch(Exception e)
		{
			System.out.println("Exception while registering the DiscoveryService ");
			e.printStackTrace();
		}
	}

	/**
	 *	The main method to start the JMXAgent.
	 */
	public static void main(String args[])
	{
		new DynamicJmxAgent(args);
	}
}

