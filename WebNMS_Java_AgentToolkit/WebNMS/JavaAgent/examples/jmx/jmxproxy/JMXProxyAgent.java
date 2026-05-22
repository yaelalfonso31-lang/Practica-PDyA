/* $Id: JMXProxyAgent.java,v 1.3 2009/08/26 04:29:02 babji Exp $ */
/* Copyright (c) 2009  ZOHO Corp. All Rights Reserved.
 * PLEASE READ THE ASSOCIATED COPYRIGHTS FILE FOR MORE DETAILS.
 * ZOHO CORPORATION MAKES NO REPRESENTATIONS OR WARRANTIES  ABOUT THE
 * SUITABILITY OF THE SOFTWARE, EITHER EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE IMPLIED WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE, OR NON-INFRINGEMENT.
 * ZOHO CORPORATION SHALL NOT BE LIABLE FOR ANY DAMAGES SUFFERED BY LICENSEE
 * AS A RESULT OF USING, MODIFYING OR DISTRIBUTING THIS SOFTWARE
 * OR ITS DERIVATIVES.
 */


// Any changes made to this file will be lost, if regenerated.
// User code should be added within user tags for code merging support, if regenerated.

// Package Name (Dont Delete this comment)
package examples.jmx.jmxproxy ;

////////////////////////////Importing the JAVA Packages////////////////////////
import java.io.File;
import java.io.InputStream;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import java.net.URL;
import java.util.Vector;

///////////////////////////Importing the JMX API Packages///////////////////////
import javax.management.MBeanServer;
import javax.management.MBeanServerFactory;
import javax.management.ObjectName;
import javax.management.modelmbean.RequiredModelMBean;
import javax.management.modelmbean.ModelMBeanNotificationBroadcaster;
import javax.management.loading.MLet;
import javax.jmx.openmbean.TabularData;
import javax.jmx.openmbean.CompositeData;

/////////////////////////Importing the WebNMS Packages///////////////////////
import com.adventnet.adaptors.rmi.RMIAdaptor;
import com.adventnet.utilities.common.CommonUtils;
import com.adventnet.agent.configuration.MBeanInitializer;
import com.adventnet.agent.configuration.MBeanProperties;
import com.adventnet.agent.configuration.MBeansConfiguration;
import com.adventnet.utils.jmx.JmxParamOptions;
import com.adventnet.utils.jmx.Utilities;
import com.adventnet.services.proxy.JmxProxy;
import com.adventnet.services.proxy.JMXSnmpProxyModelMBean;

/////////////////////////Importing the WebNMS Logging Packages///////////////////////
import com.adventnet.utilities.logging.Level;
import com.adventnet.utilities.logging.LogFactory;
import com.adventnet.services.logger.LogFactoryController;
/**
 * This class is the main JMXAgent application.
 */
public class JMXProxyAgent
{

	///////////////////////////Class Level Variables////////////////////////

	/* Variable representing the Agent Working directory */
	public static String agentDir = ".";

	/* Variable to act as a repository for the NotifHandlers.*/
	private static Hashtable notifTable = new Hashtable();

	/* Variable representing the NotificationListener object for various services.*/
	private NotificationListenerImpl notifImpl = null;

	/* The Server Repository for the JMXAgent */
	private MBeanServer server = null;

	/*The JMXSNMPProxy Handler for the MBeans*/
	private JmxProxy jmxProxy = null;

	/* Variables representing the different configurations for different adaptors.*/
	private RMIAdaptor rmiadaptor = null;
	private int rmiPort = 1099;

	int debugLevel = Level.ERROR;
	/* Variable to parse the Command line options while starting the Agent */
	private JmxParamOptions agentOptions = null;

	// Declaring all Generated MBeans and the getter methods to refer from the Agent application.

	/**
	 * Constructor with commandline options.
	 * @param args String[] representing the Commandline  options selected
	 * while starting the Agent.
	 */
	public JMXProxyAgent(String[] args)
	{
		agentOptions = new JmxParamOptions(args);
		initialize();
	}

	/**
	 * Constructor with the Commandline options.
	 * @param agentOptions JMXParamOptions representing the CommandLine
	 * options selected while starting the Agent.
	 */
	public JMXProxyAgent(JmxParamOptions agentOptions)
	{
		this.agentOptions = agentOptions;
		initialize();
	}

	/**
	 * Main method for the Agent .This acts as the entry point for the
	 * JMXAgent.
	 */
	public static void main(String[] args)
	{
		JMXProxyAgent agent = new JMXProxyAgent(args);
	}

	/**
	 * This method will be used to shutdown the JMXAgent.
	 * All the Adaptors will be stopped and the resources cleaned .
	 */
	public void shutDownJmxAgent()
	{
		rmiadaptor.stopService();
		MBeanServerFactory.releaseMBeanServer(server);
	}

	/**
	 * This method will be called by the Constructor and responsible for
	 * initializing the Agent and registering the Adaptors and services
	 */
	public void initialize()
	{

		//Setting the agent reference in CommonUtils, so that
		//this can be used in xxxInstrument and xxxEntries
		CommonUtils.setAgentReference(this);

		//Initialising the Adaptor Settings
		initAdaptorSettings();

		//setting classloader
		Utilities.setClassLoader(this.getClass().getClassLoader());
		server = MBeanServerFactory.createMBeanServer();
		try
		{
			//Registering the WebNMS Adaptors
			registerAdventNetAdaptors();
			//Registering the MBeans
			registerMBeans();
			//Registering the JMX Services
			registerJMXServices();
			//Registering the JMX SNMP Proxy MBeans
			registerJMXSNMPProxyMBeans();
		}catch(Exception e)
		{
			System.out.println("Exception occured while Registration");
			e.printStackTrace();
		}
	}

	/**
	 * This method initialises the Adaptor Setting values.
	 */
	private void initAdaptorSettings()
	{
		if(agentOptions.getRmiPort() != -1)
			rmiPort = agentOptions.getRmiPort();
		if(agentOptions.getDebugLevel() != -1)
		debugLevel = agentOptions.getDebugLevel();

		LogFactory.setLoggingLevel(debugLevel);
	}

	/**
	 * This method registers all the services used by the Agent.
	 */
	private void registerJMXServices() throws Exception
	{
		String name = null;
		notifImpl = new NotificationListenerImpl();
		RequiredModelMBean rmm = null;
		String xmlLocation =  null;
		 //Register all the services here.

		//Registering the MLet Service.
		MLet mlet = new MLet();
		name = "Services:type=MLet";
		server.registerMBean(mlet,new ObjectName(name));

		//Registering the Log Controller MBean.
		LogFactoryController logFactoryController= new LogFactoryController();
		name = "Services:type=logging";
		server.registerMBean(logFactoryController,new ObjectName(name));
	}

	/**
	 * This method registers all the Adaptors used by the Agent.
	 */
	private void registerAdventNetAdaptors() throws Exception
	{
		String name = null;
		String xmlLocation = null;
		RequiredModelMBean rmm = null;
		rmiadaptor = new RMIAdaptor();
		name = "Adaptors:type=RMIAdaptor";
		rmiadaptor.setPort(rmiPort);
		server.registerMBean(rmiadaptor, new ObjectName(name));

	}

	/**
	 * This method registers all the MBeans .
	 */
	private void registerMBeans() throws Exception
	{
		String name = null;
		InputStream xmlLocation = null;
		RequiredModelMBean rmm = null;
	}

	/**
	 * Getter method for the NotificationBroadcaster object
	 * used by the MBeans.
	 */
	public static ModelMBeanNotificationBroadcaster getNotifHandler(Object source)
	{
		return (ModelMBeanNotificationBroadcaster)notifTable.get(source);
	}


	private boolean checkExternal(TabularData tab, String name, Object value)
	{
		if(value == null)
			return false;

		for(Enumeration e = tab.enumerate(); e.hasMoreElements();)
		{
			CompositeData comp = tab.getRow((Object[])e.nextElement());
			if(value.equals(comp.getDataItem(name)))
				return true;
		}
		return false;
	}

	/**
	 * This method registers all the JMX SNMP Proxy MBeans
	 */
	public void registerJMXSNMPProxyMBeans(){

		String jmxSnmpProxyConfigFileName = "./examples/jmx/jmxproxy/conf/JMXSNMPProxyMBeansConf.xml";
		File mbeansConfFile = new File(jmxSnmpProxyConfigFileName);
		if(!mbeansConfFile.exists()){
			return;
		}
		MBeansConfiguration mbeansConf = null;
		try{
			mbeansConf = MBeanInitializer.parseMBeansConfiguration(jmxSnmpProxyConfigFileName);
		}catch(Exception e){
			System.out.println("Invalid XML file");
			e.printStackTrace();
		}

		java.util.List mbeans = mbeansConf.getJMXProxyMBeans();
		int size =  mbeans.size();
		for(int i = 0; i < size; i++){
			MBeanProperties mbean = (MBeanProperties)mbeans.get(i);
			initializeJMXSNMPProxyMBean(mbean);
		}
	}

	/**
	 * Initializing a Single JMX SNMP Proxy MBean
	 * @param mbean MBeanProperties of the MBean to be initialized
	 */
	private void initializeJMXSNMPProxyMBean(MBeanProperties mbean){

		String objectName = mbean.getProperty("ObjectName");
		String type = mbean.getProperty("Type");
		String mbeanXML = null;
		if(type.equals("JMXSNMPProxyMBean")){
			mbeanXML = mbean.getProperty("MBeanInfo");
		}
		else{
			System.out.println("Invalid XML configuration for initializing JMXProxyMBean");
			return;
		}

		try{
			ObjectName name = new ObjectName(objectName);
			java.util.Set mySet = server.queryMBeans(name, null);
			if(!(mySet.isEmpty())){
				return;
			}
			if(jmxProxy == null){
				jmxProxy = new JmxProxy(server);
				jmxProxy.startListenerAndForwarder(new Integer(8005));
			}
			InputStream xmlStream = (getClass().getResourceAsStream(mbeanXML));
			if(xmlStream == null){
				xmlStream = new java.io.FileInputStream(mbeanXML);
			}
			RequiredModelMBean rmm =
					new JMXSnmpProxyModelMBean(mbean.getPropertyList(), jmxProxy);
			rmm.setModelMBeanInfo(Utilities.convertXmlToModelMBeanInfo(xmlStream));
			server.registerMBean(rmm, name);
		}catch(Exception ee){
			System.out.println("Exception while initializing MBean Class "+objectName+": "+ee);
			return;
		}
	}

	/**
	 * This method returns the reference of the MBeanServer to the interested MBeans
	 */
	public MBeanServer getServer()
	{
		return server;
	}


}
