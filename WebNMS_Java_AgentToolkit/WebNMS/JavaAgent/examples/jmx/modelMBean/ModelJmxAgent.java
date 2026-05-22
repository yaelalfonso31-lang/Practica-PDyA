/* $Id: ModelJmxAgent.java,v 1.3 2009/08/26 04:29:03 babji Exp $ */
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

package examples.jmx.modelmbean;

///////////////////////////Importing the JMX API Packages///////////////////////
import javax.management.MBeanServer;
import javax.management.MBeanServerFactory;
import javax.management.ObjectName;
import javax.management.modelmbean.RequiredModelMBean;

/////////////////////////Importing the WebNMS Packages///////////////////////
import com.adventnet.adaptors.rmi.RMIAdaptor;
import com.adventnet.adaptors.snmp.SnmpAdaptor;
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

public class ModelJmxAgent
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

	private SnmpAdaptor snmpadaptor = null;
	private int snmpPort = 8001;

	private HtmlAdaptor htmladaptor= null;
	private int htmlPort = 8030;

	/**
	 *	Variables to indicate if SSL support is needed for the HtmlAdaptor.
	 */
	private boolean isHtmlSSL = false;

	///////////////////////Model MBean Declaration./////////////////////////
	/**
	 *	Variable on whose behalf the ModelMBean is formed
	 */
	AgentSystemInstrument agentSys = null;
	///////////////////////////////////////////////////////////////////////////

	/**
	 *	Constructor with a String array as parameter.
	 *	@param args
	 */
	public ModelJmxAgent(String args[])
	{
		//Creating the MBeanServer repository.
		server = MBeanServerFactory.createMBeanServer();

		registerAdaptors();
		registerModelMBean();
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
			//registering the SNMPAdaptor.

			snmpadaptor = new SnmpAdaptor();
			name = "Adaptors:type=SnmpAdaptor";
			snmpadaptor.setPort(snmpPort);
			server.registerMBean(snmpadaptor, new ObjectName(name));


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
	 *	This method creates and registers the ModelMBean with the
	 *	MBeanServer.
	 */
	private void registerModelMBean()
	{
		try
		{
			agentSys = new AgentSystemInstrument();

			ObjectName name =
					new ObjectName("ModelDomain:type=AgentSystemInstrument,name=agentSys");

			RequiredModelMBean rmm = new RequiredModelMBean(
				Utilities.convertXmlToModelMBeanInfo("./examples/jmx/modelMBean/AgentSystemInstrument.xml"));

			rmm.setManagedResource(agentSys,"objectReference");

			server.registerMBean(rmm,name);
		}catch(Exception e)
		{
			System.out.println("Exception occured while registering the DynamicMBean!!!"+
				e.getMessage());
		}
	}

	/**
	 *	The main method to start the JMXAgent.
	 */
	public static void main(String args[])
	{
		new ModelJmxAgent(args);
	}
}

