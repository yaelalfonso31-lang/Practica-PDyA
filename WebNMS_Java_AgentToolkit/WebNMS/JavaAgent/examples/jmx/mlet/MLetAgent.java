/* $Id: MLetAgent.java,v 1.3 2009/08/26 04:29:02 babji Exp $ */
/* MLetAgent.java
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

package examples.jmx.mlet;

///////////////////////////Importing the JMX API Packages///////////////////////
import java.net.URL;

import javax.management.MBeanServer;
import javax.management.MBeanServerFactory;
import javax.management.ObjectName;
import javax.management.loading.MLet;
import javax.management.ServiceNotFoundException;


/////////////////////////Importing the WebNMS Packages///////////////////////
import com.adventnet.adaptors.rmi.RMIAdaptor;
import com.adventnet.adaptors.html.HtmlAdaptor;
import com.adventnet.adaptors.html.HtmlAdaptorServerImpl;
import com.adventnet.utils.jmx.*;
import com.adventnet.utilities.common.*;
import com.adventnet.adaptors.*;


public class MLetAgent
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
	 *	Constructor with a String array as parameter.
	 *	@param args
	 */
	public MLetAgent(String args[])
	{
		//Creating the MBeanServer repository.
		server = MBeanServerFactory.createMBeanServer();

		registerAdaptors();
		registerMLetService();

	}

	/**
	 *	This method
	 */
	public void registerMLetService()
	{
		MLet mlet = new MLet();
		String name = "Services:type=MLet,name=mlet";

/*		try
		{
			mlet.addURL("http://localhost:8080/sample-mlet.txt");
		}catch(ServiceNotFoundException ser)
		{
			System.out.println("Exception occured while adding the URL to mlet ");
			ser.printStackTrace();
		}*/
		try
		{
			server.registerMBean(mlet,new ObjectName(name));
		}catch(Exception e)
		{
			System.out.println("Exception occured during registering the "+
			"MLet ");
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
	 *	The main method to start the JMXAgent.
	 */
	public static void main(String args[])
	{
		new MLetAgent(args);
	}
}
