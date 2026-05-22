/* $Id: DynamicJmxAgent.java,v 1.3 2009/08/26 04:29:01 babji Exp $ */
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
import com.adventnet.adaptors.html.HtmlAdaptor;
import com.adventnet.adaptors.html.HtmlAdaptorServerImpl;
import com.adventnet.utils.jmx.*;
import com.adventnet.utilities.common.*;
import com.adventnet.adaptors.*;
import com.adventnet.services.cascading.*;


/**
 *	This class is the main JMXAgent application. This takes care of creating and
 *	registering the various protocol interfaces (Adaptors) to expose the MBeans.
 *	This JMXAgent provides one Adaptor namely
 *	<pre>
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
	 *	Constructor with a String array as parameter.
	 *	@param args
	 */
	public DynamicJmxAgent(String args[])
	{
		//Creating the MBeanServer repository.
		server = MBeanServerFactory.createMBeanServer();

		registerAdaptors();
		registerDynamicMBean();
		try
		{
			registerCascader();
		}catch(Exception e)
		{
			System.out.println("Problems registering or configuring the Cascader ");
			e.printStackTrace();
		}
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
	 *	This method instantiates and registers the Cascader Code.
	 */
	private void registerCascader() throws Exception
	{
		Cascader cas = new Cascader("localhost",1099,Protocol.RMI);
		server.registerMBean(cas,
						new ObjectName("Services:type=Cascader,name=cas"));
		System.out.println("Registered the Cascader Service with the MBeanServer");

		System.out.println("Press any key to start the Cascader Service !!!");
		System.in.read();
		cas.startService();
		System.out.println("Cascader Service started at "+cas.getHost()+" : port "+cas.getPort()+" with the protocol "+cas.getProtocol());
	}

	/**
	 *	The main method to start the JMXAgent.
	 */
	public static void main(String args[])
	{
		new DynamicJmxAgent(args);
	}
}

