/* $Id: DynamicJmxClient.java,v 1.2 2009/08/26 04:29:02 babji Exp $ */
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

package examples.jmx.client;

///////////////////////////Importing the JAVA API Packages//////////////////////

import java.io.*;
import java.util.*;

///////////////////////////Importing the JMX API Packages///////////////////////

import javax.management.*;

//////////////////////////Importing the WebNMS Packages//////////////////////

import com.adventnet.adaptors.*;
import com.adventnet.adaptors.clients.*;


/**
 *	This class is en example for a JMX Client based on the WebNMS Client API.
 *	This class creates the appropriate clients as selected in the command line.
 *	Apart from this it also helps to highlight the HeartBeat Feature available
 *	with the clients.It also highlight the RemoteNotification Listener feature
 *	of the WebNMS Client API.
 *
 *	@author <a href="mailto:agent-support@webnms.com">Agent Team</a>
 *	@version 1.0
 */
public class DynamicJmxClient
{
	/** **/
	Client client = null;

	/** **/
	String protocol = null;

	/** **/
	String host = "localhost";

	/** **/
	int port = 1099;

	/** **/
	String mbeanName = "*:*";

	/** **/
	private int handback = 1;

	/** **/
	private NotificationListenerImpl notifImpl = null;

	/** **/
	private HeartBeatListenerImpl heartBeatListener = null;

	/**
	 *	Default Constructor.
	 */
	public DynamicJmxClient(String[] args)
	{
		initialize(args);
	}

	/**
	 *
	 */
	private void initialize(String[] args)
	{
		validateCommandLineOptions(args);

		notifImpl = new NotificationListenerImpl();

		heartBeatListener = new HeartBeatListenerImpl();

		client = ClientFactory.createClient(protocol);

		if(client != null)
			System.out.println("Created the Client with the "+protocol+" Protocol");

		System.out.println("Trying to connect to the Host "+host +" at port "
								+port);


		try{
			client.connect(host, port, null);
			System.out.println("Client is connected at the specified port ");

			System.out.println("Registering the Client as an HeartBeat Listener ");

			client.addHeartBeatListener(heartBeatListener);
			client.setHeartBeatRate(3000);
			client.enableHeartBeat(true);

			//This will register the Client as RemoteNotificationListener to all the possible NotificationBroadCaster MBeans in the Server.
			System.out.println("Registering the Client as Remote Notification Listener ");
			registerForNotification();


			System.out.println("Querying the MBeanServer with the ObjectName \"*:*\" ");
			QueryExp query = null;
			Set names = client.queryNames(new ObjectName(mbeanName), query);

			Object[] mbeans = names.toArray();

			if(mbeans != null && mbeans.length > 0)
				processMBean((ObjectName)mbeans[0]);
			else
			{
				System.out.println("No mbeans returned.");
			}

		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	/**
	 *	This method registers the Client as a RemoteNotificationListener to all
	 *	the MBeans that are capable of emitting Notifications.
	 */
	private void registerForNotification() throws Exception
	{
		Set set = client.queryMBeans(new ObjectName("*:*"),null);

		Object[] objArray = set.toArray();

		for(int i=0;i<objArray.length;i++)
		{
			try
			{
				ObjectName name = ((ObjectInstance)objArray[i]).getObjectName();
				client.addNotificationListener(name, notifImpl,null,Integer.toString(handback++));
			}catch(Exception e){

				//ClassCastException can be thrown if the Mbean is not an NotificationBroadCaster.
				if(!(e instanceof ClassCastException))
					e.printStackTrace();
			}
		}
	}

	/**
	 *	This method will print all the details of the MBeans queried from the
	 *	Server.
	 */
	void processMBean(ObjectName objectName) throws Exception
	{
		System.out.println("\n\nMBean name = "+objectName);

		MBeanInfo info = client.getMBeanInfo(objectName);

		System.out.println("Class Name == "+info.getClassName());
		try{

			MBeanAttributeInfo[] attInfo = info.getAttributes();

			System.out.println("**************************************");
			System.out.println("\n\nThe attributes value are :\n");
			for(int i=0;i<attInfo.length;i++)
			{
				System.out.println(attInfo[i].getName()+" = " +
								   client.getAttribute(objectName,attInfo[i].getName()));
			}
			System.out.println("\n**************************************");

			MBeanOperationInfo[] meths = info.getOperations();

			//consider only the first operation and invoke it.
			if(meths != null && meths.length > 0)
			{
				String methName = meths[0].getName();
				MBeanParameterInfo[] args = meths[0].getSignature();

				if(args == null)
					args = new MBeanParameterInfo[0];

				System.out.println("\n\nOperation "+methName+" has "+args.length+" parameters");

				Object[] obj = new Object[args.length];
				String[] signature = new String[args.length];

				for(int i=0; i<args.length; i++)
				{
					signature[i] = args[i].getType();

					if(signature[i].equals("java.lang.String"))
						obj[i] = new String("Hello world !");
					else
					{
						Class type_class = Class.forName(signature[i]);
						obj[i] = type_class.newInstance();
					}
				}
				System.out.println("\nInvoking the method  "+methName+" ...");
				client.invoke(objectName, methName, obj, signature);
			}
			System.out.println("\n\nAfter invoke the attributes value are :\n");
			for(int i=0;i<attInfo.length;i++)
			{
				System.out.println(attInfo[i].getName()+" = " +
								   client.getAttribute(objectName,attInfo[i].getName()));
			}
			System.out.println("**************************************\n");

			String setValue = "WebNMS JMX";

			//Set the attribute
			System.out.println("\nBefore setAttribute : "+attInfo[0].getName()+ " = "+
							   client.getAttribute(objectName,attInfo[0].getName()));
			client.setAttribute(objectName, new Attribute(attInfo[0].getName(), setValue));

			//Get the attribute
			setValue = (String)client.getAttribute(objectName, attInfo[0].getName());
			System.out.println("\nAfter setAttribute : "+attInfo[0].getName()+ " = "+setValue);

			System.out.println("\n**************************************");

			while(true)
			{
				Thread.sleep(5000);
			}

		}catch(Exception e){

		}

	}

	/**
	 *
	 */
	private void validateCommandLineOptions(String [] args)
	{
		if(args.length == 0 || args.length > 2)
		{
			System.out.println("[Usage : -P Protocol( RMI/IIOP ) ]");
			System.exit(0);
		}

		else
		{
			if(args[1].equals("RMI"))
			{
				protocol = Protocol.RMI;
				port = 1099;
			}
			else if(args[1].equals("IIOP"))
			{
				protocol = Protocol.IIOP;
				port = 1050;
			}
			else
			{
				System.out.println("Unknown Protocol!!! ");
				System.exit(0);
			}
		}
	}

	/**
	 *	The main method which starts off the Client.
	 */
	public static void main(String[] args)
	{
		new DynamicJmxClient(args);

	}
}
