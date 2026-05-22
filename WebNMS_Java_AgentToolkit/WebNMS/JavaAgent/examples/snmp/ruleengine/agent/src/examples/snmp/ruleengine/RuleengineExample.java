/*$Id: RuleengineExample.java,v 1.2 2009/08/13 08:34:22 tjyothi Exp $*/
/* Copyright (c)  1996 - 2004   Adventnet, Inc. All Rights Reserved.
 * PLEASE READ THE ASSOCIATED COPYRIGHTS FILE FOR MORE DETAILS.
 * ADVENTNET, INC. MAKES NO REPRESENTATIONS OR WARRANTIES  ABOUT THE
 * SUITABILITY OF THE SOFTWARE, EITHER EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE IMPLIED WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE, OR NON-INFRINGEMENT.
 * ADVENTNET, INC. SHALL NOT BE LIABLE FOR ANY DAMAGES SUFFERED BY LICENSEE
 * AS A RESULT OF USING, MODIFYING OR DISTRIBUTING THIS SOFTWARE
 * OR ITS DERIVATIVES.
 */

/**
 * @Version : 6.0.0 Thu Dec 09 16:13:01 GMT+05:30 2004
 * @Author  : AdventNet Agent Toolkit Java Edition
 */

// Any changes made to this file will be lost, if regenerated.
// User code should be added within user tags for code merging support, if regenerated.

// Package Name (Don't Delete this comment)
package examples.snmp.ruleengine;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.AgentRuntimeException;
import com.adventnet.snmp.snmp2.agent.AgentUtil;
import com.adventnet.snmp.snmp2.agent.PduRequestHandler;
import com.adventnet.snmp.snmp2.agent.SnmpAgent;
import com.adventnet.snmp.snmp2.agent.SnmpTrapService;
import com.adventnet.snmp.snmp2.agent.TrapRequestListener;
import com.adventnet.snmp.snmp2.agent.BaseTableEntry;
import com.adventnet.agent.snmp.configuration.AgentConfigInitializer;
import com.adventnet.snmp.snmp2.agent.SnmpAgentInitializer;

// SnmpV3 Imports
import com.adventnet.snmp.snmp2.agent.SnmpTargetAddrTableRequestHandler;
import com.adventnet.snmp.snmp2.agent.SnmpTargetAddrExtTableRequestHandler;
import com.adventnet.snmp.snmp2.agent.SnmpTargetObjectsRequestHandler;
import com.adventnet.snmp.snmp2.agent.SnmpTargetParamsTableRequestHandler;

import com.adventnet.snmp.snmp2.agent.community.SnmpCommunityTableRequestHandler;

import com.adventnet.snmp.snmp2.agent.notification.SnmpNotifyTableRequestHandler;
import com.adventnet.snmp.snmp2.agent.notification.SnmpNotifyFilterTableRequestHandler;
import com.adventnet.snmp.snmp2.agent.notification.SnmpNotifyFilterProfileTableRequestHandler;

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

// Rule Engine Imports
import com.adventnet.ruleengine.framework.RuleEngine;
import com.adventnet.ruleengine.framework.RuleEngineFactory;
import com.adventnet.ruleengine.framework.RuleEngineScheduler;
import com.adventnet.ruleengine.snmp.impl.SnmpSetActionImpl;
import com.adventnet.ruleengine.snmp.impl.SnmpTrapActionImpl;
// Java Imports
import com.adventnet.utils.agent.RegistrationListenerException;
import java.util.Vector;
import java.util.Hashtable;
import java.io.File;


/**
 * RuleengineExample Main Class
 * <p>
 * This is the main file which extends the <code> SnmpAgent</code>
 * and instantiates <code>PduRequestHandler</code> which handles
 * the registration of the Agent SubTrees.
 * This includes methods for checking external Index availability.
 * <p>
 */

public class RuleengineExample extends SnmpAgent implements Runnable{

	public static String agentDir = ".";
	private static String ipAddress="127.0.0.1";

	static {
		AgentUtil.setAgentDir(agentDir);
	}

	private RuleengineExampleTrap trapRef = null;

	/**
	 * Primary constructor of the Agent
	 * @see #RuleengineExample(AgentParamOptions agentOptions)
	 * @see #RuleengineExample(String[] args)
	 */
	public RuleengineExample(){
		this(new AgentParamOptions());
	}

	/**
	 * Constructor with AgentParamOptions
	 * @see #RuleengineExample()
	 * @see #RuleengineExample(String[] args)
	 * @param agentOptions The Agent configuration options while starting.
	 */
	public RuleengineExample(AgentParamOptions agentOptions){
		this.agentOptions = agentOptions;
		if(!agentOptions.getAgentDir().equals(".")){
			AgentUtil.setAgentDir(agentOptions.getAgentDir());
		}
		Thread th = new Thread(this);
		th.start();
	}

	/**
	 * Constructor with commandline argument options
	 * @see #RuleengineExample()
	 * @see #RuleengineExample(AgentParamOptions agentOptions)
	 * @param args The Agent configuration options while starting.
	 */
	public RuleengineExample(String[] args){
		// This takes care of the options
		this(new AgentParamOptions( args));
	}

	/**
	 * This Starts the Agent
	 * @see #init
	 * @see #initRuleengineExample
	 */
	public void run(){
		try{
			init();
		}
		catch(AgentRuntimeException e){
			System.out.println("Bind Exception :: Port " + super.getPort() + " is in use");
		}
		catch(RegistrationListenerException te){
			System.out.println("RegistrationListenerException :: SnmpAgent is a Unicast Bean");
		}
	}

	/**
	 * This method is called by the Agent run method.
	 * @see #initRuleengineExample
	 * @exception AgentRuntimeException on inavailability of port to bind.
	 * @exception RegistrationListenerException if the registration tree is already registered.
	 */
	public void init() throws AgentRuntimeException, RegistrationListenerException{
		try{
			initRuleengineExample();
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
	public void initRuleengineExample() throws AgentRuntimeException, RegistrationListenerException{

		// Setting Agent parameters from Startup XML file
		Hashtable agentConf = null;
		try{
			agentConf = AgentConfigInitializer.parseInitializerProperties(agentDir+File.separator+"conf"+File.separator+"rule2AgentStartup.xml");
		}catch(Exception e)
		{
		System.out.println("Exception while initializing agent details from XML file: rule2AgentStartup.xml.");
		}
		SnmpAgentInitializer.setAgentReference((SnmpAgent) this);
		SnmpAgentInitializer.initializeAgentDetails(agentConf, agentOptions);

		String version = super.getSnmpVersion();
		trapListener = SnmpAgentInitializer.getTrapListener();

		 // Initializing V3 Compliance Tables
		SnmpAgentInitializer.initializeV3ComplianceTables();
		if(version.equalsIgnoreCase("V3")){
			initializeV3Settings();
		}

		// Initializing the Trap Forwarding Table
		SnmpAgentInitializer.initializeForwardingTables(hdlr);
		Hashtable configTableInstances = SnmpAgentInitializer.getConfigurationTables();
		forwardingTable = (com.adventnet.snmp.snmp2.agent.ForwardingTable)configTableInstances.get("V1V2TfTable");
		v3ForwardingTable = (com.adventnet.snmp.snmp2.agent.V3ForwardingTable)configTableInstances.get("V3TfTable");

		if(version.equalsIgnoreCase("V2"))
		forwardingTable.addForwardingEntry(com.adventnet.snmp.snmp2.agent.SimpleTrapForwardingTable.createForwardingEntry("127.0.0.1", new Integer(8003), new Integer(2), "public", new Long(5000), new Long(0)));
		else if(version.equalsIgnoreCase("V1"))
		forwardingTable.addForwardingEntry(com.adventnet.snmp.snmp2.agent.SimpleTrapForwardingTable.createForwardingEntry("127.0.0.1", new Integer(8003), new Integer(1), "public", new Long(5000), new Long(0)));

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
		}
 		catch(AgentRuntimeException ee){
			// Here add appropriate code to handle session.
			throw ee;
		}

		// Setting the agent reference in CommonUtils, so that
		// this can be used in xxxInstrument and xxxEntries
		CommonUtils.setAgentReference(this);

		// Initializing tables for Group Counters and V2 Compliance
		SnmpAgentInitializer.initializeV1V2ComplianceTables(hdlr);

		// Initializing authentication tables
		SnmpAgentInitializer.initializeAccessControlTables(hdlr);
		aclTable = (com.adventnet.snmp.snmp2.agent.AclTable)configTableInstances.get("AclTable");

		// Setting the Transport Protocol
		SnmpAgentInitializer.initializeTransportProvider();
		initSnmpExtensionNodes ();
		initRuleEngine();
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

		trapRef = new RuleengineExampleTrap(this, trapListener);
	}


	/**
	 * Create RuleEngine and Starts the RuleEngine.
	 */
	public void initRuleEngine(){
		try{
			snmpLog.trace("Initializing Rule Engine");
			RuleEngineFactory.setAgentDetailFile("rule/AgentDetails.xml");
			RuleEngineFactory.setRuleDir("rule/");
			if(agentOptions.getDebugLevel() != -1){
				RuleEngineFactory.setLoggingLevel(agentOptions.getDebugLevel());
			}
			RuleEngineFactory.setSnmpAgent(this);
			RuleEngine ruleEngine = RuleEngineFactory.createRuleEngine(1,"conf/ruleenginefactory.xml");

			RuleEngineFactory.setResource("SnmpSetAction",new SnmpSetActionImpl());
			RuleEngineFactory.setResource("SnmpTrapAction",new SnmpTrapActionImpl());

			/*  --------- To start the RuleEngine in SCHEDULER mode -----------

			RuleEngineScheduler scheduler = new RuleEngineScheduler(ruleEngine);
			scheduler.setRefreshTime(1000);
			scheduler.start();
			System.out.println("Started Scheduler");*/
		}
		catch(Exception ex){
			System.out.println("Error in creating the RuleEngine");
		}
	}

	/**
	 * To get the SnmpTrapService instance associated with the Snmp Agent.
	 */
	public SnmpTrapService getTrapListener(){
		return trapListener;
	}

	/**
	 * Geter for RuleengineExampleTrap
	 * @return RuleengineExampleTrap reference.
	 */
	public RuleengineExampleTrap getRuleengineExampleTrap(){
		return trapRef;
	}

	/**
	 * This Method is called to check external index availability.
	 * @param value - value of AaplicationID from aaplicationTable.
	*/

	public boolean checkExternalAaplicationID(Integer value){
		Vector vec = aaplicationTableListener.getTableVector();
		return checkExternalIndex(vec, value,1);
	}

	/**
	* This Method checks whether external index is available or not
	* @param rows List of all the rows present in the parent Table
	* @param value the Value to be checked
	* @param subId subId of the external-Index coloumn
	* @return true, if the index value exists, false otherwise
	*/

	public boolean checkExternalIndex(Vector rows, Object value, int subId) {

		int size = rows.size();
		if (size == 0) {
			return false;
		}

		int first = 0;
		int last = size - 1;
		while (last >= first) {
			int middle = (last + first) / 2;
			try {
				BaseTableEntry entry = (BaseTableEntry) rows.elementAt(middle);
				if (entry == null) {
					return false;
				}
				int status = computeStatus(entry, value, subId);
				if (status == 0) {
					return true;
				}
				else if (status < 0) {
					first = middle + 1;
				}
				else {
					last = middle - 1;
				}
			} catch (Exception exp) {
				return false;
			}
		}
		return false;
	}

	/**
	* This method is used by checkExternalIndex(), to determine whether the external index is available or not
	* @param entry a row objevt in the parent table
	* @param value the value to be checked
	* @param subId subId of the external-Index coloumn
	* @return 0, if the value is equal to the value of this row, negative int, if value in this row is less than value,
	* positive int, if the value in this row is greater than the value
	* @throws Exception if any problem arises while computing the status
	*/

	public int computeStatus(BaseTableEntry entry, Object value,int subId) throws Exception {

		Object middleValue = null;
		Vector temp = new Vector();
		temp.addElement(new Integer(subId));

		Hashtable hash = entry.getAttributes(temp.elements());
		middleValue = hash.get(new Integer(subId));

		String middleStr = middleValue.toString();

		if(middleValue instanceof Integer) {
			int middleInt = Integer.parseInt(middleStr);
			int actualInt = Integer.parseInt(value.toString());

			if(middleInt == actualInt) {
				return 0;
			}
			else if(middleInt < actualInt) {
				return -1;
			}
			else {
				return 1;
			}
		}

		throw new Exception();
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

	// Acl Table Support
	private com.adventnet.snmp.snmp2.agent.AclTable aclTable = null;

	// V3Trap Forwarding Table Support.
	private com.adventnet.snmp.snmp2.agent.V3ForwardingTable v3ForwardingTable = null;

	// V1V2Trap Forwarding Table Support.
	private com.adventnet.snmp.snmp2.agent.ForwardingTable forwardingTable = null;


	// V3 Support.
	private com.adventnet.snmp.snmp2.agent.usm.UsmUserRequestHandler usmUserListener = null;

	private com.adventnet.snmp.snmp2.agent.usm.UsmUserTableRequestHandler usmUserTableListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmMIBViewsRequestHandler vacmMIBViewsListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmContextTableRequestHandler vacmContextTableListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmSecurityToGroupTableRequestHandler vacmSecurityToGroupTableListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmAccessTableRequestHandler vacmAccessTableListener = null;

	private com.adventnet.snmp.snmp2.agent.vacm.VacmViewTreeFamilyTableRequestHandler vacmviewTreeFamilyTableListener = null;

	private com.adventnet.snmp.snmp2.agent.community.SnmpCommunityTableRequestHandler snmpCommunityTableListener = null;

	private com.adventnet.snmp.snmp2.agent.SnmpTargetObjectsRequestHandler snmpTargetObjectsListener = null;

	private com.adventnet.snmp.snmp2.agent.SnmpTargetParamsTableRequestHandler snmpTargetParamsTableListener = null;

	private com.adventnet.snmp.snmp2.agent.SnmpTargetAddrTableRequestHandler snmpTargetAddrTableListener = null;

	private com.adventnet.snmp.snmp2.agent.SnmpTargetAddrExtTableRequestHandler snmpTargetAddrExtTableListener = null;

	private com.adventnet.snmp.snmp2.agent.notification.SnmpNotifyTableRequestHandler snmpNotifyTableListener = null;

	private com.adventnet.snmp.snmp2.agent.notification.SnmpNotifyFilterTableRequestHandler snmpNotifyFilterTableListener = null;

	private com.adventnet.snmp.snmp2.agent.notification.SnmpNotifyFilterProfileTableRequestHandler snmpNotifyFilterProfileTableListener = null;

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
		RuleengineExample agent_sim = new RuleengineExample (args);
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

		boolean targetComNotifSupport =SnmpAgentInitializer.getTargetComNotifSupport();
		byte[] engineID = AgentUtil.genEngineID(ipAddress, super.getPort());
		super.getSnmpAPI().setSnmpEngineID(engineID);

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

		if (targetComNotifSupport){
			snmpCommunityTableListener = new SnmpCommunityTableRequestHandler(this, "conf", "SnmpCommunityTable.xml", "xml");
			snmpCommunityTableListener.addRegistrationListener(hdlr);

			snmpTargetObjectsListener = new SnmpTargetObjectsRequestHandler(this);
			snmpTargetObjectsListener.addRegistrationListener(hdlr);

			snmpTargetParamsTableListener = new SnmpTargetParamsTableRequestHandler(this, "conf", "SnmpTargetParamsTable.xml", "xml");
			snmpTargetParamsTableListener.addRegistrationListener(hdlr);

			snmpTargetAddrTableListener = new SnmpTargetAddrTableRequestHandler(this, "conf", "SnmpTargetAddrTable.xml", "xml");
			snmpTargetAddrTableListener.addRegistrationListener(hdlr);

			snmpTargetAddrExtTableListener = new SnmpTargetAddrExtTableRequestHandler(this, "conf", "SnmpTargetAddrExtTable.xml", "xml");
			snmpTargetAddrExtTableListener.addRegistrationListener(hdlr);

			snmpNotifyTableListener = new SnmpNotifyTableRequestHandler(this, "conf", "SnmpNotifyTable.xml", "xml");
			snmpNotifyTableListener.addRegistrationListener(hdlr);

			snmpNotifyFilterTableListener = new SnmpNotifyFilterTableRequestHandler(this, "conf", "SnmpNotifyFilterTable.xml", "xml");
			snmpNotifyFilterTableListener.addRegistrationListener(hdlr);

			snmpNotifyFilterProfileTableListener = new SnmpNotifyFilterProfileTableRequestHandler(this, "conf", "SnmpNotifyFilterProfileTable.xml", "xml");
			snmpNotifyFilterProfileTableListener.addRegistrationListener(hdlr);

		}
	}
}
