/* $Id: TrapExample.java,v 1.4 2009/08/26 04:29:17 babji Exp $ */
/* Copyright (c)  2009  ZOHO Corp. All Rights Reserved.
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

// Package Name (Don't Delete this comment)
package examples.snmp.traps;

import com.adventnet.snmp.snmp2.SnmpAPI;
import com.adventnet.snmp.snmp2.SnmpInt;
import com.adventnet.snmp.snmp2.SnmpOID;
import com.adventnet.snmp.snmp2.SnmpVarBind;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.AgentRuntimeException;
import com.adventnet.snmp.snmp2.agent.AgentSnmpGroup;
import com.adventnet.snmp.snmp2.agent.AgentUtil;
import com.adventnet.snmp.snmp2.agent.PduRequestHandler;
import com.adventnet.snmp.snmp2.agent.SnmpAgent;
import com.adventnet.snmp.snmp2.agent.SnmpTrapService;
import com.adventnet.snmp.snmp2.agent.SystemGroupInstrument;
import com.adventnet.snmp.snmp2.agent.TrapRequestEvent;
import com.adventnet.snmp.snmp2.agent.TrapRequestListener;
import com.adventnet.utils.agent.RegistrationListenerException;

// SnmpV3 Imports
import com.adventnet.snmp.snmp2.agent.usm.UsmUserRequestHandler;
import com.adventnet.snmp.snmp2.agent.usm.UsmUserTableRequestHandler;

import com.adventnet.snmp.snmp2.agent.vacm.VacmMIBViewsRequestHandler;
import com.adventnet.snmp.snmp2.agent.vacm.VacmAccessTableRequestHandler;
import com.adventnet.snmp.snmp2.agent.vacm.VacmContextTableRequestHandler;
import com.adventnet.snmp.snmp2.agent.vacm.VacmSecurityToGroupTableRequestHandler;
import com.adventnet.snmp.snmp2.agent.vacm.VacmViewTreeFamilyTableRequestHandler;

// Agent Utility API Imports
import com.adventnet.utils.agent.AgentParamOptions;
import com.adventnet.utils.agent.DynamicRegistration;
import com.adventnet.utils.agent.TableEntry;
import com.adventnet.utilities.common.CommonUtils;

// Java Imports
//import java.util.TooManyListenersException;
import java.util.Vector;

/**
* Agent for MIB module TrapExample
* <p>
* This is the main file which extends the <code> SnmpAgent</code> and instantiates
* <code>PduRequestHandler</code> which handles the registration of the Agent SubTrees.
* It includes methods to send traps/notifications on Set and checking external Index
* availability
* <p>
*/

public class TrapExample extends SnmpAgent  implements Runnable  {

	public static String agentDir = ".";

	/**
	 * Primary constructor of the Agent
	 * @see #TrapExample(AgentParamOptions agentOptions)
	 * @see #TrapExample(String[] args)
	 */
	public TrapExample(){
		this(new AgentParamOptions());
	}

	/**
	 * Constructor with AgentParamOptions
	 * @see #TrapExample()
	 * @see #TrapExample(String[] args)
	 * @param agentOptions The Agent configuration options while starting.
	 */
	public TrapExample(AgentParamOptions agentOptions){
		this.agentOptions = agentOptions;
		Thread th = new Thread(this);
		th.start();
	}

	/**
	 * Constructor with commandline argument options
	 * @see #TrapExample()
	 * @see #TrapExample(AgentParamOptions agentOptions)
	 * @param args The Agent configuration options while starting.
	 */
	public TrapExample(String[] args){
		//this takes care of the options
		this(new AgentParamOptions( args));

	}

	/**
	 * Agent thread's run method. This thread starts the agent.
	 * @see #init
	 * @see #initTrapExample
	 */
	public void run(){
		try{
			init();
		}
		catch(AgentRuntimeException e){
			System.out.println("Bind Exception :: Port " + super.getPort() + " is in use");
		}
		catch(RegistrationListenerException te){
			System.out.println("Registration Listener Exception :: SnmpAgent is a Unicast Bean");
		}
	}

	/**
	 * This method is called by the Agent run method.
	 * @see #initTrapExample
	 * @exception AgentRuntimeException on inavailability of port to bind.
	 * @exception RegistrationListenerException if the registration tree is already registered.
	 */
	public void init() throws AgentRuntimeException, RegistrationListenerException{
		try{
			initTrapExample();
		}
		catch(AgentRuntimeException e){
			throw e;
		}
		catch(RegistrationListenerException te){
			throw te;
		}
	}

	/**
	 * Sets the Agent with the configuration options and restarts the SNMP Agent.
	 * @see #initSnmpExtensionNodes
	 * @exception AgentRuntimeException on inavailability of port to bind.
	 * @exception RegistrationListenerException if the registration tree is already registered.
	 */
	public void initTrapExample() throws AgentRuntimeException, RegistrationListenerException {

		String version = "V3";
		int debugLevel =  com.adventnet.utilities.logging.Level.DEBUG;

		AgentUtil.setAgentDir(agentDir);

		if(agentOptions.getVersion() != null){
			version = agentOptions.getVersion();
		}

		if(agentOptions.getDebugLevel() != -1){
			debugLevel = agentOptions.getDebugLevel();
		}
		super.setDebugLevel(debugLevel);

		int port = 8001;
		if(agentOptions.getPort() != -1){
			port = agentOptions.getPort();
		}
		super.setPort(port, false);
		super.setSnmpVersion(version, false);

		int trapSendingPort = 8002;
		if (agentOptions.getTrapSendingPort() != -1){
			trapSendingPort = agentOptions.getTrapSendingPort();
		}

		trapListener = new SnmpTrapService(trapSendingPort);

		super.setAsyncMode(true);
		super.setMaxThreads(1);

		if(version.equalsIgnoreCase("V3")){
			// V3 Compliance
			super.setSnmpV3Compliance(true);
			// Initilaize the V3 Settings.
			super.setV3Configuration(true);
			initializeV3Settings();
		}

		forwardingTable = new com.adventnet.snmp.snmp2.agent.V3ForwardingTable(trapListener,"V3TrapForwardingTable.xml","xml");
		trapListener.setTrapForwardingTable(forwardingTable);

		forTable = new com.adventnet.snmp.snmp2.agent.V3SimpleTrapForwardingTable(forwardingTable);
		trapListener.setHandler(forTable);
		forTable.addRegistrationListener(hdlr);

		try{
			super.addSnmpPduRequestListener(hdlr);
			super.addTrapRequestListener((TrapRequestListener)trapListener);
		}
		catch(RegistrationListenerException e){
			throw e;
		}

		super.setDefaultTrap(false);

		try{
			super.restartSnmpAgent();

			/* User code starts here */

			SendTraps sendTraps = new SendTraps(this);

			/* User code ends here */

		}
 		catch(AgentRuntimeException ee){
			// Here add appropriate code to handle session
			throw ee;
		}

		//Setting the agent reference in CommonUtils, so that
		//this can be used in xxxInstrument and xxxEntries
		CommonUtils.setAgentReference(this);
		initSnmpExtensionNodes ();
	}


	/**
	 * Adds VarBindRequestListeners to SnmpAgent.
	 *Registers the Agent SubTrees to the <code>PduRequestHandler</code>
	 */
	 public void initSnmpExtensionNodes(){

		aclTable = new com.adventnet.snmp.snmp2.agent.AclTable((SnmpAgent)this);
		aclTable.addAclEntry(com.adventnet.snmp.snmp2.agent.AclTableRequestHandler.createAclEntry("public", 3, "0:0:0:0"));

		// For Snmp Group counters support
		AgentSnmpGroup grp = new AgentSnmpGroup();
		grp.addRegistrationListener(hdlr);
		super.addAuthenticationListener(grp.getAuthenticationListener());

		// SysORTable support for SnmpV2 Compliance
		sysORTable = new com.adventnet.snmp.snmp2.agent.SysORTableRequestHandler((SnmpAgent)this, "conf", "SysORTable.xml", false);
		sysORTable.addRegistrationListener(hdlr);

		// System Group support for SnmpV2 Compliance
		SystemGroupInstrument instru = new SystemGroupInstrument();
		super.addSystemGroupListener(instru);

		// SnmpSet Group support for SnmpV2 Compliance
		snmpSetGroupListener = new com.adventnet.snmp.snmp2.agent.SnmpSetRequestHandler((SnmpAgent)this);
		super.addSnmpSetGroupListener(snmpSetGroupListener);

		// For Community Based Access Control Implementation
		acl = new com.adventnet.snmp.snmp2.agent.AclTableRequestHandler((SnmpAgent)this, aclTable);
		acl.addRegistrationListener(hdlr);

		// SnmpAgentInfo support.
		agentInfo = new com.adventnet.snmp.snmp2.agent.SnmpAgentInfoRequestHandler((SnmpAgent )this);
		agentInfo.addRegistrationListener(hdlr);

	}

	// Variable Declarations
	protected AgentParamOptions agentOptions = null;

	/**
	 * The Registration Listener
	 */
	protected PduRequestHandler hdlr = new PduRequestHandler ();

	/**
	 * The Trap service to send traps
	 */
	public  SnmpTrapService trapListener = null;

	/**
	 * SysORTable handler for SNMP V2 compliance
	 */
	public com.adventnet.snmp.snmp2.agent.SysORTableRequestHandler sysORTable = null;

	/**
	 * SnmpSetGroupListener for SnmpV2 Compliance
	 */
	protected com.adventnet.snmp.snmp2.agent.SnmpSetRequestHandler snmpSetGroupListener = null;

	/**
	 * Acl Handler for Community based access Control
	 */
	public com.adventnet.snmp.snmp2.agent.AclTableRequestHandler acl = null;

	/**
	 * Vacl Handler for View based access Control
	 */
	public com.adventnet.snmp.snmp2.agent.VaclTableRequestHandler vacl = null;

	private com.adventnet.snmp.snmp2.agent.AclTable aclTable = null;

	private com.adventnet.snmp.snmp2.agent.VaclTable vaclTable = null;

	// V3 Support.
	private com.adventnet.snmp.snmp2.agent.usm.UsmUserRequestHandler usmUserListener = null;

	private com.adventnet.snmp.snmp2.agent.usm.UsmUserTableRequestHandler usmUserTableListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmMIBViewsRequestHandler vacmMIBViewsListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmContextTableRequestHandler vacmContextTableListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmSecurityToGroupTableRequestHandler vacmSecurityToGroupTableListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmAccessTableRequestHandler vacmAccessTableListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmViewTreeFamilyTableRequestHandler vacmviewTreeFamilyTableListener = null;

	/**
	 * SnmpAgentInfo Support.
	 */
	public com.adventnet.snmp.snmp2.agent.SnmpAgentInfoRequestHandler agentInfo = null;

	private com.adventnet.snmp.snmp2.agent.V3ForwardingTable forwardingTable = null;

	private com.adventnet.snmp.snmp2.agent.V3SimpleTrapForwardingTable forTable = null;

	 /**
	 * Used to run Agent as a stand-alone application.
	 *@param args The Agent configuration parameters passed from commandline.
	 */

	public static void main(String [] args){
		TrapExample agent_sim = new TrapExample (args);
	}

	// For stopping SNMP agent

	public void shutDownSNMPAgent(){
		killSnmpAgent();
	}

	/**
	 * This method initializes all the V3Tables.
	 */
	public void initializeV3Settings(){

		String engineID = "192.168.1.98x8001";
		super.getSnmpAPI().setSnmpEngineID(engineID.getBytes());

		usmUserListener =  new UsmUserRequestHandler(this);
		usmUserListener.addRegistrationListener(hdlr);

		usmUserTableListener =  new UsmUserTableRequestHandler(this, "conf", "UsmUserTable.xml", "xml");
		usmUserTableListener.addRegistrationListener(hdlr);

		vacmMIBViewsListener = new VacmMIBViewsRequestHandler(this);
		vacmMIBViewsListener.addRegistrationListener(hdlr);

		vacmContextTableListener =  new VacmContextTableRequestHandler(this, "conf", "VacmContextTable.xml", "xml");
		vacmContextTableListener.addRegistrationListener(hdlr);

		vacmSecurityToGroupTableListener =  new VacmSecurityToGroupTableRequestHandler(this, "conf", "VacmSecurityToGroupTable.xml", "xml");
		vacmSecurityToGroupTableListener.addRegistrationListener(hdlr);

		vacmAccessTableListener = new VacmAccessTableRequestHandler(this, "conf", "VacmAccessTable.xml", "xml");
		vacmAccessTableListener.addRegistrationListener(hdlr);

		vacmviewTreeFamilyTableListener = new VacmViewTreeFamilyTableRequestHandler(this, "conf", "VacmViewTreeFamilyTable.xml", "xml");
		vacmviewTreeFamilyTableListener.addRegistrationListener(hdlr);

	}

}

/* User code starts here */
class SendTraps implements Runnable {

	Thread thd;

	SnmpTrapService trapListener = null;
	// This will be needed to set the AgentUpTime for the Traps.
	TrapExample agent = null;

	SendTraps(TrapExample agent)
	{
		this.agent  = agent;
		this.trapListener = agent.trapListener;
		Thread thd= new Thread(this);
		thd.start();
	}

	public void run()
	{
		while(true)
		{
			sendTraps();

			/** comment the above line and uncomment the below line to send
			the default traps. **/

			//sendV1Trap();
			//sendV2Trap();
			//sendV3Trap();

			try{
				thd.sleep(1000); // sleep for 1000 milliseconds
			}
			catch ( InterruptedException e)
			{
				e.printStackTrace();
			}
		}
	}

	// The following method will send traps to the managers that were
	// regsitered with the TFTABLE.

	// In this Example Implemetation there were three registered Managers.
	// 1. Host - 127.0.0.1 Port - 8003 SnmpVersion 1 Trap.
	// 1. Host - 127.0.0.1 Port - 8004 SnmpVersion 2 Trap.
	// 1. Host - 127.0.0.1 Port - 8005 SnmpVersion 3 Trap.

	public void sendTraps(){

		/**
		Creating a TrapRequestEvent for the
		trap forwarding table.
		The enterprise oid for the trap
		sent is .1.3.6.1.4.1.2162
		**/

		/**
		You have to populate this vector with the VarBinds that
		you need to send with the Trap to the manager.
		**/

		Vector varbindVector = null;

		TrapRequestEvent te =  new TrapRequestEvent(this,
								varbindVector,
								TrapRequestEvent.TFTABLE,
								".1.3.6.1.4.1.2162",
								5);

		// Setting the agent's up time
		te.setTimeTicks(agent.getUpTime());

		trapListener.sendTrap(te);
	}

	// Call the following method to send SnmpV1 Traps.
	// These traps will be sent to the host and port that were set to
	// the SnmpTrapService and the TFTABLE will not be considered.

	public void sendV1Trap ()
	{
		// Sending a trap with a varbind
		// (oid .1.3.6.1.4.1.2162.4.1.1.0 &
		// value = 5.

		Vector varbindVector = new Vector();

		SnmpOID oid = new SnmpOID(".1.3.6.1.4.1.2162.4.1.1.0");
		SnmpInt value = new SnmpInt(5);

		SnmpVarBind varb = new SnmpVarBind(oid,value);

		// Adding the varbind to the vector
		varbindVector.addElement(varb);

		/**
		Creating a TrapRequestEvent as DEFAULT
		which means that the manager host and port
		are hardcoded. The enterprise oid for the trap
		sent is .1.3.6.1.4.1.2162
		**/

		TrapRequestEvent te =  new TrapRequestEvent(this,
			varbindVector,
			TrapRequestEvent.DEFAULT,
			".1.3.6.1.4.1.2162",
			5);

		// Setting the agent's up time
		te.setTimeTicks(agent.getUpTime());


		// setting the trap version to SNMP v1
		trapListener.setVersion(SnmpAPI.SNMP_VERSION_1);

		// Setting the manager host to localhost
		trapListener.setManagerHost("localhost");

		// Setting the manager port to 162
		trapListener.setManagerPort(162);

		// Sending trap to localhost, 162
		trapListener.sendTrap(te);

	}

	// Call the following method to send SnmpV2 Traps.
	// These traps will be sent to the host and port that were set to
	// the SnmpTrapService and the TFTABLE will not be considered.

	public void sendV2Trap ()
	{
		// Sending a trap with a varbind
		// (oid .1.3.6.1.4.1.2162.4.1.1.0 &
		// value = 5.

		Vector varbindVector = new Vector();

		SnmpOID oid = new SnmpOID(".1.3.6.1.4.1.2162.4.1.1.0");
		SnmpInt value = new SnmpInt(5);

		SnmpVarBind varb = new SnmpVarBind(oid,value);

		// Adding the varbind to the vector
		varbindVector.addElement(varb);

		/**
		Creating a TrapRequestEvent as DEFAULT
		which means that the manager host and port
		are hardcoded. The enterprise oid for the trap
		sent is .1.3.6.1.4.1.2162
		**/

		TrapRequestEvent te =  new TrapRequestEvent(this,
			varbindVector,
			TrapRequestEvent.DEFAULT,
			".1.3.6.1.4.1.2162",
			1);

		// Setting the agent's up time
		te.setTimeTicks(agent.getUpTime());


		// setting the trap version to SNMP v2
		trapListener.setVersion(SnmpAPI.SNMP_VERSION_2C);

		// Setting the manager host to localhost
		trapListener.setManagerHost("localhost");

		// Setting the manager port to 162
		trapListener.setManagerPort(162);

		// Sending trap to localhost, 162
		trapListener.sendTrap(te);
	}

	// Call the following method to send SnmpV3 Traps.
	// These traps will be sent to the host and port that were set to
	// the SnmpTrapService and the TFTABLE will not be considered.

	public void sendV3Trap ()
	{
		// Sending a trap with a varbind
		// (oid .1.3.6.1.4.1.2162.4.1.1.0 &
		// value = 5.

		Vector varbindVector = new Vector();

		SnmpOID oid = new SnmpOID(".1.3.6.1.4.1.2162.4.1.1.0");
		SnmpInt value = new SnmpInt(5);

		SnmpVarBind varb = new SnmpVarBind(oid,value);

		// Adding the varbind to the vector
		varbindVector.addElement(varb);

		/**
		Creating a TrapRequestEvent as DEFAULT
		which means that the manager host and port
		are hardcoded. The enterprise oid for the trap
		sent is .1.3.6.1.4.1.2162
		**/

		TrapRequestEvent te =  new TrapRequestEvent(this,
			varbindVector,
			TrapRequestEvent.DEFAULT,
			".1.3.6.1.4.1.2162",
			1);

		// Setting the agent's up time
		te.setTimeTicks(agent.getUpTime());

		// setting the trap version to SNMP v2
		trapListener.setVersion(SnmpAPI.SNMP_VERSION_3);

		// Setting the manager host to localhost
		trapListener.setManagerHost("localhost");

		// Setting the manager port to 162
		trapListener.setManagerPort(162);

		trapListener.setUserName("authUser");

		trapListener.setContextName("auth");

		// Sending trap to localhost, 162
		trapListener.sendTrap(te);
	}

}

