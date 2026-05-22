/* $Id: ShoppingCartAgent.java,v 1.4 2009/08/26 06:15:40 babji Exp $ */
// Package Name (Dont Delete this comment)
package refimpl.shoppingcart.jmx ;

////////////////////////////Importing the JAVA Packages////////////////////////
import java.util.Hashtable;
import java.util.Vector;
import java.util.Enumeration;
import java.util.Properties;
import java.util.Date;
import java.io.File;
import java.io.InputStream;
import java.net.URL;

///////////////////////////Importing the JMX API Packages///////////////////////
import javax.management.MBeanServer;
import javax.management.MBeanServerFactory;
import javax.management.ObjectName;
import javax.management.modelmbean.RequiredModelMBean;
import javax.management.modelmbean.ModelMBeanNotificationBroadcaster;
import javax.management.Notification;
import javax.management.loading.MLet;
import javax.jmx.openmbean.TabularData;
import javax.jmx.openmbean.CompositeData;

/////////////////////////Importing the WebNMS Packages///////////////////////
import com.adventnet.adaptors.rmi.RMIAdaptor;
import com.adventnet.adaptors.html.HtmlAdaptor;
import com.adventnet.adaptors.html.HtmlAdaptorServerImpl;
import com.adventnet.adaptors.corba.CorbaAdaptor;
import com.adventnet.adaptors.http.HttpConnector;
import com.adventnet.adaptors.http.HttpConnectorServerImpl;
import com.adventnet.adaptors.tl1.*;
import com.adventnet.adaptors.tl1.security.*;
import com.adventnet.utils.jmx.*;
import com.adventnet.utilities.common.*;
// importing WebNMS Snmp package
import com.adventnet.adaptors.snmp.*;
import com.adventnet.snmp.snmp2.*;
import com.adventnet.snmp.snmp2.agent.*;

import com.adventnet.utilities.logging.*;
import com.adventnet.services.logger.*;

import com.adventnet.agent.application.shoppingcart.*;

/**
 * This class is the main JMXAgent application.
 */
public class ShoppingCartAgent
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

	/* Variables representing the different configurations for different adaptors.*/
	private RMIAdaptor rmiadaptor = null;
	private int rmiPort = 1099;

	private SnmpAdaptor snmpadaptor = null;
	private int snmpPort = 8001;
	/* Variable to initiate traps from the Snmp interface of the JMXAgent */
	private SnmpTrapService trapListener = new SnmpTrapService ();

	private HtmlAdaptor htmladaptor= null;
	private int htmlPort = 8030;
	/* Variables to indicate if SSL support and authentication is needed for the HtmlAdaptor */
	private boolean isHtmlSSL = false;
	private boolean authentication  = true;

	private CorbaAdaptor corbaadaptor = null;
	private int corbaPort = 1050;

	private HttpConnector httpconnector= null;
	private int httpPort = 8050;
	private boolean isHttpSSL = false;

	private TL1Adaptor tl1adaptor = null;
	private int tl1Port = 9099;

	int debugLevel = Level.ERROR;
	/* Variable to parse the Command line options while starting the Agent */
	private JmxParamOptions agentOptions = null;

	// Declaring all Generated MBeans and the getter methods to refer from the Agent application.
	private ShoppingCartTable ShoppingCartTable = null;
	public ShoppingCartTable getShoppingCartTable()
	{
		return ShoppingCartTable;
	}

	private ShoppingCartSummaryInstrument shoppingCartSummaryInstrument = null;
	public ShoppingCartSummaryInstrument getShoppingCartSummaryInstrument()
	{
		return shoppingCartSummaryInstrument;
	}

	/**
	 *	Constructor with commandline options.
	 *	@param args String[] representing the Commandline  options selected
	 *	while starting the Agent.
	 */
	public ShoppingCartAgent(String[] args)
	{
		agentOptions = new JmxParamOptions(args);
		initialize();
	}

	/**
	 *	Constructor with the Commandline options.
	 *	@param agentOptions JMXParamOptions representing the CommandLine
	 *	options selected while starting the Agent.
	 */
	public ShoppingCartAgent(JmxParamOptions agentOptions)
	{
		this.agentOptions = agentOptions;
		initialize();
	}

	/**
	 *	Main method for the Agent .This acts as the entry point for the
	 *	JMXAgent.
	 */
	public static void main(String[] args)
	{

		// Starting shopping cart application
		ApplicationStarter appl = new ApplicationStarter();
		Thread appThread = new Thread(appl);

		appThread.start();

		// Starting the agent
		ShoppingCartAgent agent = new ShoppingCartAgent(args);
	}

	/**
	 *	This method will be used to shutdown the JMXAgent.
	 *	All the Adaptors will be stopped and the resources cleaned .
	 */
	public void shutDownJmxAgent()
	{
		rmiadaptor.stopService();
		snmpadaptor.stopService();
		htmladaptor.stopService();
		corbaadaptor.stopService();
		httpconnector.stopService();
		tl1adaptor.stopService();
		MBeanServerFactory.releaseMBeanServer(server);
	}

	/**
	 *	This method will be called by the Constructor and responsible for
	 *	initializing the Agent and registering the Adaptors and services
	 */
	public void initialize()
	{

		//Setting the agent reference in CommonUtils, so that
		//this can be used in xxxInstrument and xxxEntries
		CommonUtils.setAgentReference(this);

		initAdaptorSettings();
		//setting classloader
		Utilities.setClassLoader(this.getClass().getClassLoader());
		server = MBeanServerFactory.createMBeanServer();
		try
		{
			registerAdventNetAdaptors();
			registerMBeans();
			registerJMXServices();
		}catch(Exception e)
		{
			System.out.println("Exception occured while Registration");
			e.printStackTrace();
		}
	}

	/**
	 *	This method initialises the Adaptor Setting values.
	 */
	private void initAdaptorSettings()
	{
		if(agentOptions.getHttpPort() != -1)
			httpPort = agentOptions.getHttpPort();
		if(agentOptions.getSnmpPort() != -1)
			snmpPort = agentOptions.getSnmpPort();
		if(agentOptions.getHttpAuthentication())
			authentication  = agentOptions.getHttpAuthentication();
		if(agentOptions.getHtmlPort() != -1)
			htmlPort = agentOptions.getHtmlPort();
		if(agentOptions.getRmiPort() != -1)
			rmiPort = agentOptions.getRmiPort();
		if(agentOptions.getCorbaPort() != -1)
			corbaPort = agentOptions.getCorbaPort();
		if(agentOptions.getTL1Port() != -1)
			tl1Port = agentOptions.getTL1Port();
		if(agentOptions.getDebugLevel() != -1)
		debugLevel = agentOptions.getDebugLevel();

		LogFactory.setLoggingLevel(debugLevel);
	}

	/**
	 *	This method registers all the services used by the Agent.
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
		mlet.addURL(new URL("http://localhost:8080/sample-mlet.txt"));

		//Registering the Log Controller MBean.
		LogFactoryController logFactoryController= new LogFactoryController();
		name = "Service:type=logging";
		server.registerMBean(logFactoryController,new ObjectName(name));
		AclTable aclTable = new AclTable(snmpadaptor.getSnmpAgent());
		aclTable.addAclEntry(AclTableRequestHandler.createAclEntry(
							"public", 3, "0:0:0:0"));
		aclTable.addAclEntry(AclTableRequestHandler.createAclEntry(
							"private", 1, "0:0:0:0"));
		AclTableMBean aclMbean = new com.adventnet.adaptors.snmp.AclTableMBean(aclTable);
		xmlLocation ="conf" + File.separator + "apiTablesxml" + File.separator + "AclTable.xml";
		rmm = new RequiredModelMBean(com.adventnet.utils.jmx.Utilities.convertXmlToModelMBeanInfo(xmlLocation));
		rmm.setManagedResource(aclMbean, "objectReference");
		String nameAcl = "Adaptors:type=SNMPAdaptor,name=AclTable";
		server.registerMBean(rmm, new ObjectName(nameAcl));

		InventoryMonitor inventoryMonitor = new InventoryMonitor(this, ShoppingCartTable);
		Thread invThread = new Thread(inventoryMonitor);
		invThread.start();

	}

	/**
	 *	This method registers all the Adaptors used by the Agent.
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

		AgentUtil.setAgentDir(agentDir);


		ForwardingTable forwardingTable = new ForwardingTable(trapListener);
		forwardingTable.addForwardingEntry(SimpleTrapForwardingTable.createForwardingEntry("127.0.0.1", new Integer(8003), new Integer(2), "public", new Long(5000), new Long(0)));
		ForwardingTableMBean forMbean = new com.adventnet.adaptors.snmp.ForwardingTableMBean(forwardingTable);
		xmlLocation ="conf" + File.separator + "apiTablesxml" + File.separator + "ForwardingTable.xml";
		rmm = new RequiredModelMBean(com.adventnet.utils.jmx.Utilities.convertXmlToModelMBeanInfo(xmlLocation));
		rmm.setManagedResource(forMbean, "objectReference");
		String nameFor = "Adaptors:type=SNMPAdaptor,name=V1V2ForwardingTable";
		server.registerMBean(rmm, new ObjectName(nameFor));

		snmpadaptor = new SnmpAdaptor(snmpPort);
		name = "Adaptors:type=SNMPAdaptor";
		snmpadaptor.setSnmpDebugLevel(new Integer(debugLevel));
		snmpadaptor.setSnmpVersion("V2c");
		snmpadaptor.setAsynchronousMode(new Boolean(false));
		snmpadaptor.addTrapRequestListener(trapListener);
		snmpadaptor.getSnmpAgent().setDefaultTrap(false);
		trapListener.setTrapForwardingTable(forwardingTable);
		server.registerMBean(snmpadaptor, new ObjectName(name));
		//added for handling traps...
		snmpadaptor.setTrapHandler(this);		
		
		htmladaptor= new HtmlAdaptor();
		htmladaptor.setPort(htmlPort);
		htmladaptor.setParentDir(agentDir);

		//htmladaptor.registerAuthentication();
		htmladaptor.addHttpServerInterface(new HtmlAdaptorServerImpl());
		name = "Adaptors:type=HTMLAdaptor";
		server.registerMBean(htmladaptor, new ObjectName(name));
		htmladaptor.setLogFile("./HtmlNotif.ser");
		httpconnector= new HttpConnector();
		httpconnector.setPort(httpPort);
		httpconnector.setParentDir(agentDir);

		httpconnector.addHttpServerInterface(new HttpConnectorServerImpl(httpPort,server,isHttpSSL));
		name = "Adaptors:type=HTTPConnector";
		server.registerMBean(httpconnector, new ObjectName(name));

		corbaadaptor= new CorbaAdaptor();
		name = "Adaptors:type=CORBAAdaptor";
		corbaadaptor.setPort(corbaPort);
		server.registerMBean(corbaadaptor, new ObjectName(name));

		tl1adaptor= new TL1Adaptor();
		tl1adaptor.setDebugLevel(debugLevel);
		tl1adaptor.setStandAlone(false);
		name = "Adaptors:type=TL1Adaptor";
		tl1adaptor.setPort(tl1Port);
		server.registerMBean(tl1adaptor, new ObjectName(name));
		tl1adaptor.enableBuiltInCommands(true);
		tl1adaptor.enableSelfMonitorSupport(true);
		tl1adaptor.setSessionTimeOutInSeconds(900);
		tl1adaptor.enableCraftInterface(false);

		TL1AdaptorInfo tl1Info = new TL1AdaptorInfo();
		name = "Adaptors:type=TL1Adaptor,name=TL1AdaptorInfo";
		xmlLocation = "conf/apiTablesxml/TL1AdaptorInfo.xml";
		rmm = new RequiredModelMBean(com.adventnet.utils.jmx.Utilities.convertXmlToModelMBeanInfo(xmlLocation));
		rmm.setManagedResource(tl1Info,"objectReference");
		server.registerMBean(rmm,new ObjectName(name));

		Tl1TcpTable tl1TcpTable = new Tl1TcpTable(tl1adaptor);
		name = "Adaptors:type=TL1Adaptor,name=Tl1TcpTable";
		xmlLocation = "conf/apiTablesxml/Tl1TcpTable.xml";
		rmm = new RequiredModelMBean(com.adventnet.utils.jmx.Utilities.convertXmlToModelMBeanInfo(xmlLocation));
		rmm.setManagedResource(tl1TcpTable,"objectReference");
		server.registerMBean(rmm,new ObjectName(name));

		Tl1CommIfcTable tl1CommIfcTable = new Tl1CommIfcTable(tl1adaptor);
		name = "Adaptors:type=TL1Adaptor,name=Tl1CommIfcTable";
		xmlLocation = "conf/apiTablesxml/Tl1CommIfcTable.xml";
		rmm = new RequiredModelMBean(com.adventnet.utils.jmx.Utilities.convertXmlToModelMBeanInfo(xmlLocation));
		rmm.setManagedResource(tl1CommIfcTable,"objectReference");
		server.registerMBean(rmm,new ObjectName(name));
		tl1adaptor.setSecurityEnabled(true);
		tl1adaptor.setSecurityLogFile("./conf/SecurityLog.txt");
		tl1adaptor.setSecurityLogSize(60);
		tl1adaptor.setSecurityFlags(true,false,false,false,false);
		tl1adaptor.setUserSecurityFile("./conf/UserSecurity.txt");

		Tl1UserSecurityTable tl1UserSecTable = new Tl1UserSecurityTable(tl1adaptor);
		name = "Adaptors:type=TL1Adaptor,name=Tl1UserSecurityTable";
		xmlLocation = "conf/apiTablesxml/Tl1UserSecurityTable.xml";
		rmm = new RequiredModelMBean(com.adventnet.utils.jmx.Utilities.convertXmlToModelMBeanInfo(xmlLocation));
		rmm.setManagedResource(tl1UserSecTable,"objectReference");
		server.registerMBean(rmm,new ObjectName(name));
	}

	/**
	 *	This method registers all the MBeans .
	 */
	private void registerMBeans() throws Exception
	{
		String name = null;
		InputStream xmlLocation = null;
		RequiredModelMBean rmm = null;

		ShoppingCartTable= new ShoppingCartTable();
		ShoppingCartTable.setAgentReference(this);
		xmlLocation = this.getClass().getResourceAsStream("/conf/xml/mbeans/ShoppingCartTable.xml");
		rmm = new RequiredModelMBean(com.adventnet.utils.jmx.Utilities.convertXmlToModelMBeanInfo(xmlLocation));
		rmm.setManagedResource(ShoppingCartTable, "objectReference");
		name = "ShoppingCartAgent:type=ShoppingCartTable";
		server.registerMBean(rmm, new ObjectName(name));
		notifTable.put(ShoppingCartTable, rmm);
		rmm.load();

		shoppingCartSummaryInstrument= new ShoppingCartSummaryInstrument();
		xmlLocation = this.getClass().getResourceAsStream("/conf/xml/mbeans/ShoppingCartSummaryInstrument.xml");
		rmm = new RequiredModelMBean(com.adventnet.utils.jmx.Utilities.convertXmlToModelMBeanInfo(xmlLocation));
		rmm.setManagedResource(shoppingCartSummaryInstrument, "objectReference");
		name = "ShoppingCartAgent:type=ShoppingCartSummaryInstrument";
		server.registerMBean(rmm, new ObjectName(name));
		rmm.load();

	}

	/** Getter method for the NotificationBroadcaster object
	 * used by the MBeans.
	 */
	public static ModelMBeanNotificationBroadcaster getNotifHandler(Object source)
	{
		return (ModelMBeanNotificationBroadcaster)notifTable.get(source);
	}


	private boolean checkExternal(TabularData tab, String name, Object value) {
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
	 *	This method returns the reference of the MBeanServer to the interested MBeans
	*/
		public MBeanServer getServer()
		{
			return server;
		}


	/**
	 * This method will be invoked from the SnmpAdaptor
	 * for sending defaultNotification traps
	 */
	public void outOfStockNotification(Vector varbindVector)
	{
		TrapRequestEvent te =  new TrapRequestEvent(this,
				varbindVector,
				TrapRequestEvent.TFTABLE,
				".1.3.6.1.4.1.2162.571.1",
				3);

		te.setTimeTicks(snmpadaptor.getUpTime().longValue());

		if(trapListener != null){
			trapListener.sendTrap(te);
		}
	}

	/**
	 * This method will be invoked from the SnmpAdaptor
	 * for sending valuableCustomer traps
	 */
	public void valuableCustomer (Vector varbindVector)
	{
		TrapRequestEvent te =  new TrapRequestEvent(this,
				varbindVector,
				TrapRequestEvent.TFTABLE,
				".1.3.6.1.4.1.2162.571.1",
				1);

		te.setTimeTicks(snmpadaptor.getUpTime().longValue());

		if(trapListener != null){
			trapListener.sendTrap(te);
		}
	}

}


class ApplicationStarter implements Runnable{

	public void run()
		{
			ShoppingCartApplication frame = new ShoppingCartApplication("reference/shoppingcart/images");

			ReferenceProvider.setShoppingCart(frame);

			frame.setVisible(true);


		}
}

// This class is for monitoring the Invenetory levels of each Pet available.
// This will send Notification when the Inventry Level reduces less than 5.
class InventoryMonitor implements Runnable{

	MBeanServer server = null;
	ShoppingCartAgent agent = null;
	ShoppingCartTable ShoppingCartTable = null;
	public InventoryMonitor (MBeanServer server){
		this.server = server;
	}

	public InventoryMonitor (ShoppingCartAgent agent, ShoppingCartTable ShoppingCartTable){
		this.agent = agent;
		this.ShoppingCartTable = ShoppingCartTable;
	}


	public void run(){
		while(true){
			monitorAndSendNotif();
			try{
				Thread.sleep(10000);
			}catch(InterruptedException e){
				//e.printStackTrace();
			}
		}
	}

	public void monitorAndSendNotif(){
		int parrotInv = Store.getInventoryLevel("Parrot").intValue();
		int fishInv = Store.getInventoryLevel("Fish").intValue();
		int catInv = Store.getInventoryLevel("Cat").intValue();
		int dogInv = Store.getInventoryLevel("Dog").intValue();
		try{
			if (parrotInv < 5) {
				sendNotification("Parrot", new Integer(parrotInv));
				// Uncommenting the following code snippet will increase
				// the stock Level by 10.
				/*if (parrotInv <= 2){
					Store.increaseStock("Parrot", new Integer(10));
				}*/
			}
			if (fishInv < 5) {
				sendNotification("Fish", new Integer(fishInv));
				/*if (fishInv <= 2){
					Store.increaseStock("Fish", new Integer(10));
				}*/
			}
			if (catInv < 5) {
				sendNotification("Cat", new Integer(catInv));
				/*if (catInv <= 2){
					Store.increaseStock("Cat", new Integer(10));
				}*/
			}
			if (dogInv < 5) {
				sendNotification("Dog", new Integer(dogInv));
				/*if (dogInv <= 2){
					Store.increaseStock("Dog", new Integer(10));
				}*/
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}

	int sequenceNumber = 0;

	public void sendNotification(String petName, Integer level)
				 throws AgentException {
		Notification notification = new Notification("outOfStockNotification", ShoppingCartTable.getClass().getName(), ++sequenceNumber, new Date().getTime(), new String(petName + " Inventory Level Went down to " + level));
		try{
			ModelMBeanNotificationBroadcaster notifBC= (ModelMBeanNotificationBroadcaster )agent.getNotifHandler(ShoppingCartTable);
			setUserDataForNotification(notification);
			notifBC.sendNotification(notification);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
  	}

  	public void setUserDataForNotification(Notification notification){

		Hashtable userData = new Hashtable();
	  	userData.put("source", ShoppingCartTable.getClass().getName());
	  	Object[] indexArr = (Object[] )ShoppingCartTable.getIndexNames();
	  	userData.put("indexObjects", indexArr);
	  	String[] columnNames = ShoppingCartTable.getColumnNames();
	  	Vector columnNameVector = new Vector();
	  	for (int i = 0; i < columnNames.length; i ++){
			columnNameVector.addElement(columnNames[i]);
	  	}
		userData.put("columnNames", columnNameVector);
	  	notification.setUserData(userData);
  }


}
