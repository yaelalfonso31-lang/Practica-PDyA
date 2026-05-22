/* $Id: RemoteV3Initialiser.java,v 1.4 2009/08/26 04:29:13 babji Exp $ */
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
package examples.snmp.snmpv3;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.AgentRuntimeException;
import com.adventnet.snmp.snmp2.agent.AgentSnmpGroup;
import com.adventnet.snmp.snmp2.agent.AgentUtil;
import com.adventnet.snmp.snmp2.agent.PduRequestHandler;
import com.adventnet.snmp.snmp2.agent.SnmpAgent;
import com.adventnet.snmp.snmp2.agent.SnmpTrapService;
import com.adventnet.snmp.snmp2.agent.SystemGroupInstrument;
import com.adventnet.snmp.snmp2.agent.TrapRequestListener;
import com.adventnet.snmp.snmp2.agent.V3Initialiser;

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
import com.adventnet.utils.agent.RegistrationListenerException;
import com.adventnet.utilities.common.CommonUtils;

// Java Imports
//import java.util.TooManyListenersException;
import java.util.Vector;


/**
 * RemoteV3Initialiser Main Class
 * <p>
 * This is the main file which extends the <code> SnmpAgent</code>
 * and instantiates <code>PduRequestHandler</code> which handles
 * the registration of the Agent SubTrees.
 * This includes methods for checking external Index availability.
 * <p>
 */

public class RemoteV3Initialiser extends SnmpAgent implements Runnable{

	public static String agentDir = ".";

	private RemoteV3InitialiserTrap trapRef = null;

	/**
	 * Primary constructor of the Agent
	 * @see #RemoteV3Initialiser(AgentParamOptions agentOptions)
	 * @see #RemoteV3Initialiser(String[] args)
	 */
	public RemoteV3Initialiser(){
		this(new AgentParamOptions());
	}

	/**
	 * Constructor with AgentParamOptions
	 * @see #RemoteV3Initialiser()
	 * @see #RemoteV3Initialiser(String[] args)
	 * @param agentOptions The Agent configuration options while starting.
	 */
	public RemoteV3Initialiser(AgentParamOptions agentOptions){
		this.agentOptions = agentOptions;
		Thread th = new Thread(this);
		th.start();
	}

	/**
	 * Constructor with commandline argument options
	 * @see #RemoteV3Initialiser()
	 * @see #RemoteV3Initialiser(AgentParamOptions agentOptions)
	 * @param args The Agent configuration options while starting.
	 */
	public RemoteV3Initialiser(String[] args){
		// This takes care of the options
		this(new AgentParamOptions( args));
	}

	/**
	 * This Starts the Agent
	 * @see #init
	 * @see #initRemoteV3Initialiser
	 */
	public void run(){
		try{
			init();
		}
		catch(AgentRuntimeException e){
			System.out.println("Bind Exception :: Port " + super.getPort() + " is in use");
		}
		catch(RegistrationListenerException te){
			System.out.println("Too Many Listeners Exception :: SnmpAgent is a Unicast Bean");
		}
	}

	/**
	 * This method is called by the Agent run method.
	 * @see #initRemoteV3Initialiser
	 * @exception AgentRuntimeException on inavailability of port to bind.
	 * @exception RegistrationListenerException if the registration tree is already registered.
	 */
	public void init() throws AgentRuntimeException, RegistrationListenerException{
		try{
			initRemoteV3Initialiser();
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
	public void initRemoteV3Initialiser() throws AgentRuntimeException, RegistrationListenerException{

		String version = "V3";
		int debugLevel =  com.adventnet.utilities.logging.Level.WARN;

		AgentUtil.setAgentDir(agentDir);

		if(agentOptions.getVersion() != null){
			version = agentOptions.getVersion();
		}
		super.setSnmpVersion(version, false);

		if(agentOptions.getDebugLevel() != -1){
			debugLevel = agentOptions.getDebugLevel();
		}
		super.setDebugLevel(debugLevel);

		int port = 8001;
		if(agentOptions.getPort() != -1){
			port = agentOptions.getPort();
		}
		super.setPort(port, false);

		int trapSendingPort =8002;
		if(agentOptions.getTrapSendingPort() != -1){
			trapSendingPort = agentOptions.getTrapSendingPort();
		}

		// This Agent's SnmpTrapService Instantiated here.
		trapListener = new SnmpTrapService(trapSendingPort);

		super.setAsyncMode(true);
		super.setMaxThreads(2);

		if(version.equalsIgnoreCase("V3")){
			// V3 Compliance
			super.setSnmpV3Compliance(true);
			// Initilaize the V3 Settings.

			/* User code starts here */

			// Comment out the following lines of code.
			//super.setV3Configuration(true);
			//initializeV3Settings();

			/* User code ends here */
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

		/* User code starts here */

		/* This will add own v3 intialiser to the agent */

		super.addV3Initialiser((V3Initialiser)(new V3InitialiserImpl((SnmpAgent)this)));

		/* User code ends here */

		try{
			super.restartSnmpAgent();
		}
 		catch(AgentRuntimeException ee){
			// Here add appropriate code to handle session.
			throw ee;
		}

		// Setting the agent reference in CommonUtils, so that
		// this can be used in xxxInstrument and xxxEntries
		CommonUtils.setAgentReference(this);
		initSnmpExtensionNodes ();
	}

	/**
	 * Adds VarBindRequestListeners to SnmpAgent.
	 * Registers the Agent SubTrees to the <code>PduRequestHandler</code>
	 */
	public void initSnmpExtensionNodes(){

		agentSystemListener =  new AgentSystemRequestHandler(this);
		agentSystemListener.setAgentSystemInstrument(getAgentSystemInstance());
		agentSystemListener.addRegistrationListener(hdlr);

		utilitiesListener =  new UtilitiesRequestHandler(this);
		utilitiesListener.setUtilitiesInstrument(getUtilitiesInstance());
		utilitiesListener.addRegistrationListener(hdlr);

		tftpModuleListener =  new TftpModuleRequestHandler(this);
		tftpModuleListener.setTftpModuleInstrument(getTftpModuleInstance());
		tftpModuleListener.addRegistrationListener(hdlr);

		adiskTableListener =  new AdiskTableRequestHandler(this);
		adiskTableListener.addRegistrationListener(hdlr);

		aaplicationTableListener =  new AaplicationTableRequestHandler(this);
		aaplicationTableListener.addRegistrationListener(hdlr);

		aaplicationUserTableListener =  new AaplicationUserTableRequestHandler(this);
		aaplicationUserTableListener.addRegistrationListener(hdlr);

		trapRef = new RemoteV3InitialiserTrap(this, trapListener);

		aclTable = new com.adventnet.snmp.snmp2.agent.AclTable((SnmpAgent)this,"AccessControlTable.xml","xml");

		// For Snmp Group counters support
		AgentSnmpGroup grp = new AgentSnmpGroup(this);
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

		// For Acl Table Remote Configuration
		acl = new com.adventnet.snmp.snmp2.agent.AclTableRequestHandler((SnmpAgent)this, aclTable);
		acl.addRegistrationListener(hdlr);

		// SnmpAgentInfo support.
		agentInfo = new com.adventnet.snmp.snmp2.agent.SnmpAgentInfoRequestHandler((SnmpAgent )this);
		agentInfo.addRegistrationListener(hdlr);

	}

	/**
	 * Geter for RemoteV3InitialiserTrap
	 * @return RemoteV3InitialiserTrap reference.
	 */
	public RemoteV3InitialiserTrap getRemoteV3InitialiserTrap(){
		return this.trapRef = trapRef;
	}

	/**
	 * This Method is called to check external index availability.
	 * @param value - value of AaplicationID from aaplicationTable.
	 */
	public boolean checkExternalAaplicationID(Integer value){
		Vector vec = aaplicationTableListener.getTableVector();
		return checkExternalIndex(vec, value);
	}

	/**
	 * This Method checks whether external index is available or not.
	 * @param tableVector the Vector of TableEntries.
	 * @param value the Value to be checked.
	 * @return true if the External Index exists.
	 */
	public boolean checkExternalIndex(Vector tableVector, Object value){

		int size = tableVector.size();

		if(size == 0){
			return false;
		}

		String stringValue = null;
		int intValue = 0;
		long longValue = 0;

		if(value instanceof String){
			stringValue = value.toString();
		}
		else if(value instanceof Integer){
			stringValue = value.toString();
			intValue = Integer.parseInt(stringValue);
		}
		else if(value instanceof Long){
			stringValue = value.toString();
			longValue = Long.parseLong(stringValue);
		}

		int lastElement = 0;
		if(size == 1){
			lastElement = size;
		}
		else{
			lastElement = size - 1;
		}

		int firstElement = 0;
		while(true){
			int diff = (lastElement - firstElement);
			if(diff == 1){
				TableEntry entryIns1 = (TableEntry )tableVector.elementAt(firstElement);
				boolean toRet = isExternalIndexAvailable(entryIns1, stringValue, intValue, longValue);
				if(size == 1){
					return toRet;
				}
				if(toRet){
					return toRet;
				}
				else{
					TableEntry entryIns2 = (TableEntry )tableVector.elementAt(lastElement);
					return isExternalIndexAvailable(entryIns2, stringValue, intValue, longValue);
				}
			}

			int currentElement = (firstElement + (diff >> 1) + (diff % 2));
			TableEntry currentEntry = (TableEntry )tableVector.elementAt(currentElement);

			if(currentEntry instanceof AaplicationEntry){
				AaplicationEntry entry = (AaplicationEntry )currentEntry;

				Integer entryInteger = null;
				try{
					entryInteger = entry.getAaplicationID();
				}
				catch(Exception ex){
					//ex.printStackTrace();
					return false;
				}
				int entryInt = entryInteger.intValue();
				if(entryInt < intValue){
					firstElement = currentElement;
				}
				else if (entryInt > intValue){
					lastElement = currentElement;
				}
				else{
					return true;
				}
			}
		}
	}

	/**
	 * This Method will be called by the above method
	 * if the difference value reaches one.
	 * @param stringValue value of the index, if it is a String.
	 * @param intValue value of the index, if it is a Integer.
	 * @param longValue value of the index, if it is a Long.
	 * @return true if the External Index exists.
	 */
	public boolean isExternalIndexAvailable(TableEntry tableEntry, String stringValue, int intValue, long longValue){

		try{
			if(tableEntry instanceof AaplicationEntry){
				AaplicationEntry entry = (AaplicationEntry )tableEntry;
				Integer entryInteger = entry.getAaplicationID();
				int entryInt = entryInteger.intValue();
				if(entryInt == intValue){
					return true;
				}
			}
		}
		catch(Exception ex){
			//ex.printStackTrace();
			return false;
		}
		return false;
	}

	/**
	 * Getter for AgentSystemRequestHandler
	 * @return Object of AgentSystemRequestHandler
	 */
	public AgentSystemRequestHandler getAgentSystem(){
		return agentSystemListener;
	}

	/**
	 * Getter for UtilitiesRequestHandler
	 * @return Object of UtilitiesRequestHandler
	 */
	public UtilitiesRequestHandler getUtilities(){
		return utilitiesListener;
	}

	/**
	 * Getter for TftpModuleRequestHandler
	 * @return Object of TftpModuleRequestHandler
	 */
	public TftpModuleRequestHandler getTftpModule(){
		return tftpModuleListener;
	}

	/**
	 * Getter for AdiskTableRequestHandler
	 * @return Object of AdiskTableRequestHandler
	 */
	public AdiskTableRequestHandler getAdiskTable(){
		return adiskTableListener;
	}

	/**
	 * Getter for AaplicationTableRequestHandler
	 * @return Object of AaplicationTableRequestHandler
	 */
	public AaplicationTableRequestHandler getAaplicationTable(){
		return aaplicationTableListener;
	}

	/**
	 * Getter for AaplicationUserTableRequestHandler
	 * @return Object of AaplicationUserTableRequestHandler
	 */
	public AaplicationUserTableRequestHandler getAaplicationUserTable(){
		return aaplicationUserTableListener;
	}

	/**
	 * Getter for AgentSystemInstrument
	 * @return Object of AgentSystemInstrument
	 */
	public AgentSystemInstrument getAgentSystemInstance(){
		return new AgentSystemInstrument();
	}

	/**
	 * Getter for UtilitiesInstrument
	 * @return Object of UtilitiesInstrument
	 */
	public UtilitiesInstrument getUtilitiesInstance(){
		return new UtilitiesInstrument();
	}

	/**
	 * Getter for TftpModuleInstrument
	 * @return Object of TftpModuleInstrument
	 */
	public TftpModuleInstrument getTftpModuleInstance(){
		return new TftpModuleInstrument();
	}

	/**
	 * Getter for AdiskEntry
	 * @return Object of AdiskEntry
	 */
	public AdiskEntry getAdiskEntryInstance(){
		return  new AdiskEntry();
	}

	/**
	 * Getter for AaplicationEntry
	 * @return Object of AaplicationEntry
	 */
	public AaplicationEntry getAaplicationEntryInstance(){
		return  new AaplicationEntry();
	}

	/**
	 * Getter for AaplicationUserEntry
	 * @return Object of AaplicationUserEntry
	 */
	public AaplicationUserEntry getAaplicationUserEntryInstance(){
		return  new AaplicationUserEntry();
	}


	// Variable Declarations
	protected AgentParamOptions agentOptions = null;

	// The Registration Listener
	protected PduRequestHandler hdlr = new PduRequestHandler ();

	//  The Snmp Trap Service to send traps
	protected  SnmpTrapService trapListener = null;

	// SysORTable handler for SNMP V2 compliance
	private com.adventnet.snmp.snmp2.agent.SysORTableRequestHandler sysORTable = null;

	// SnmpSetGroupListener for SnmpV2 Compliance
	private com.adventnet.snmp.snmp2.agent.SnmpSetRequestHandler snmpSetGroupListener = null;

	// Acl Table Support
	private com.adventnet.snmp.snmp2.agent.AclTable aclTable = null;

	private com.adventnet.snmp.snmp2.agent.AclTableRequestHandler acl = null;

	// SnmpAgentInfo Support.
	private com.adventnet.snmp.snmp2.agent.SnmpAgentInfoRequestHandler agentInfo = null;

	// V3Trap Forwarding Table Support.
	private com.adventnet.snmp.snmp2.agent.V3ForwardingTable forwardingTable = null;

	private com.adventnet.snmp.snmp2.agent.V3SimpleTrapForwardingTable forTable = null;

	// V3 Support.
	private com.adventnet.snmp.snmp2.agent.usm.UsmUserRequestHandler usmUserListener = null;

	private com.adventnet.snmp.snmp2.agent.usm.UsmUserTableRequestHandler usmUserTableListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmMIBViewsRequestHandler vacmMIBViewsListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmContextTableRequestHandler vacmContextTableListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmSecurityToGroupTableRequestHandler vacmSecurityToGroupTableListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmAccessTableRequestHandler vacmAccessTableListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmViewTreeFamilyTableRequestHandler vacmviewTreeFamilyTableListener = null;

	private AgentSystemRequestHandler agentSystemListener = null;

	private UtilitiesRequestHandler utilitiesListener = null;

	private TftpModuleRequestHandler tftpModuleListener = null;

	private AdiskTableRequestHandler adiskTableListener = null;

	private AaplicationTableRequestHandler aaplicationTableListener = null;

	private AaplicationUserTableRequestHandler aaplicationUserTableListener = null;

	/**
	 * Used to run Agent as a stand-alone application.
	 * @param args The Agent configuration parameters passed from commandline.
	 */
	public static void main(String[] args){
		RemoteV3Initialiser agent_sim = new RemoteV3Initialiser (args);
	}

	/**
	 * This method stops this Snmp Agent
	 */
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

		usmUserTableListener =  new UsmUserTableRequestHandler(this);
		usmUserTableListener.createAndAddUSMUserEntry("noAuthUser", new Integer(0), "0.0", new Integer(com.adventnet.snmp.snmp2.usm.USMUserEntry.NO_AUTH), new Integer(com.adventnet.snmp.snmp2.usm.USMUserEntry.NO_PRIV), "userPublic", " ", " ", new Integer(3), new Integer(1));
		usmUserTableListener.createAndAddUSMUserEntry("authUser", new Integer(1), "0.0", new Integer(com.adventnet.snmp.snmp2.usm.USMUserEntry.MD5_AUTH), new Integer(com.adventnet.snmp.snmp2.usm.USMUserEntry.NO_PRIV), "userPublic", "authUser", " ", new Integer(3), new Integer(1));
		usmUserTableListener.createAndAddUSMUserEntry("privUser", new Integer(3), "0.0", new Integer(com.adventnet.snmp.snmp2.usm.USMUserEntry.MD5_AUTH), new Integer(com.adventnet.snmp.snmp2.usm.USMUserEntry.CBC_DES), "userPublic", "privUser", "privUser", new Integer(3), new Integer(1));
		usmUserTableListener.addRegistrationListener(hdlr);

		vacmMIBViewsListener = new VacmMIBViewsRequestHandler(this);
		vacmMIBViewsListener.addRegistrationListener(hdlr);

		vacmContextTableListener =  new VacmContextTableRequestHandler(this);
		vacmContextTableListener.createAndAddVacmContextEntry("noAuth");
		vacmContextTableListener.createAndAddVacmContextEntry("auth");
		vacmContextTableListener.createAndAddVacmContextEntry("priv");
		vacmContextTableListener.addRegistrationListener(hdlr);

		vacmSecurityToGroupTableListener =  new VacmSecurityToGroupTableRequestHandler(this);
		vacmSecurityToGroupTableListener.createAndAddVacmGroupEntry(new Integer(1), "noAuthUser", "noAuthGrp", new Integer(3), new Integer(1));
		vacmSecurityToGroupTableListener.createAndAddVacmGroupEntry(new Integer(2), "noAuthUser", "noAuthGrp", new Integer(3), new Integer(1));
		vacmSecurityToGroupTableListener.createAndAddVacmGroupEntry(new Integer(3), "noAuthUser", "noAuthGrp", new Integer(3), new Integer(1));
		vacmSecurityToGroupTableListener.createAndAddVacmGroupEntry(new Integer(3), "authUser", "authGrp", new Integer(3), new Integer(1));
		vacmSecurityToGroupTableListener.createAndAddVacmGroupEntry(new Integer(3), "privUser", "privGrp", new Integer(3), new Integer(1));
		vacmSecurityToGroupTableListener.addRegistrationListener(hdlr);

		vacmAccessTableListener = new VacmAccessTableRequestHandler(this);
		vacmAccessTableListener.createAndAddVacmAccessEntry("noAuthGrp", "noAuth", new Integer(1), new Integer(0), new Integer(1), "noAuthView", "noAuthView", "noAuthView", new Integer(3), new Integer(1));
		vacmAccessTableListener.createAndAddVacmAccessEntry("noAuthGrp", "noAuth", new Integer(2), new Integer(0), new Integer(1), "noAuthView", "noAuthView", "noAuthView", new Integer(3), new Integer(1));
		vacmAccessTableListener.createAndAddVacmAccessEntry("noAuthGrp", "noAuth", new Integer(3), new Integer(0), new Integer(1), "noAuthView", "noAuthView", "noAuthView", new Integer(3), new Integer(1));
		vacmAccessTableListener.createAndAddVacmAccessEntry("authGrp", "auth", new Integer(3), new Integer(1), new Integer(1), "authView", "authView", "authView", new Integer(3), new Integer(1));
		vacmAccessTableListener.createAndAddVacmAccessEntry("privGrp", "priv", new Integer(3), new Integer(3), new Integer(1), "privView", "privView", "privView", new Integer(3), new Integer(1));
		vacmAccessTableListener.addRegistrationListener(hdlr);

		vacmviewTreeFamilyTableListener = new VacmViewTreeFamilyTableRequestHandler(this);
		vacmviewTreeFamilyTableListener.createAndAddVacmFamilyEntry("noAuthView", ".1.3.6", "ff", new Integer(1), new Integer(3), new Integer(1));
		vacmviewTreeFamilyTableListener.createAndAddVacmFamilyEntry("authView", ".1.3.6", "ff", new Integer(1), new Integer(3), new Integer(1));
		vacmviewTreeFamilyTableListener.createAndAddVacmFamilyEntry("privView", ".1.3.6", "ff", new Integer(1), new Integer(3), new Integer(1));
		vacmviewTreeFamilyTableListener.addRegistrationListener(hdlr);

	}


}
