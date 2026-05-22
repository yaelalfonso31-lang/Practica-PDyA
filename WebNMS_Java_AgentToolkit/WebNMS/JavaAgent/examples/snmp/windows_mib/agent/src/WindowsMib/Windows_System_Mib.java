/* $Id: Windows_System_Mib.java,v 1.4 2009/08/26 04:29:19 babji Exp $ */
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
package WindowsMib;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.AgentRuntimeException;
import com.adventnet.snmp.snmp2.agent.AgentSnmpGroup;
import com.adventnet.snmp.snmp2.agent.AgentUtil;
import com.adventnet.snmp.snmp2.agent.PduRequestHandler;
import com.adventnet.snmp.snmp2.agent.SnmpAgent;
import com.adventnet.snmp.snmp2.agent.SnmpTrapService;
import com.adventnet.snmp.snmp2.agent.SystemGroupInstrument;
import com.adventnet.snmp.snmp2.agent.TrapRequestListener;
import com.adventnet.utils.agent.RegistrationListenerException;

// Agent Utility API Imports
import com.adventnet.utils.agent.AgentParamOptions;
import com.adventnet.utils.agent.DynamicRegistration;
import com.adventnet.utils.agent.TableEntry;
import com.adventnet.utilities.common.CommonUtils;

// Java Imports
//import java.util.TooManyListenersException;
import java.util.Vector;


/**
 * Windows_System_Mib Main Class
 * <p>
 * This is the main file which extends the <code> SnmpAgent</code>
 * and instantiates <code>PduRequestHandler</code> which handles
 * the registration of the Agent SubTrees.
 * This includes methods for checking external Index availability.
 * <p>
 */

public class Windows_System_Mib extends SnmpAgent implements Runnable{

	public static String agentDir = ".";

	private Windows_System_MibTrap trapRef = null;

	/**
	 * Primary constructor of the Agent
	 * @see #Windows_System_Mib(AgentParamOptions agentOptions)
	 * @see #Windows_System_Mib(String[] args)
	 */
	public Windows_System_Mib(){
		this(new AgentParamOptions());
	}

	/**
	 * Constructor with AgentParamOptions
	 * @see #Windows_System_Mib()
	 * @see #Windows_System_Mib(String[] args)
	 * @param agentOptions The Agent configuration options while starting.
	 */
	public Windows_System_Mib(AgentParamOptions agentOptions){
		this.agentOptions = agentOptions;
		Thread th = new Thread(this);
		th.start();
	}

	/**
	 * Constructor with commandline argument options
	 * @see #Windows_System_Mib()
	 * @see #Windows_System_Mib(AgentParamOptions agentOptions)
	 * @param args The Agent configuration options while starting.
	 */
	public Windows_System_Mib(String[] args){
		// This takes care of the options
		this(new AgentParamOptions( args));
	}

	/**
	 * This Starts the Agent
	 * @see #init
	 * @see #initWindows_System_Mib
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
	 * @see #initWindows_System_Mib
	 * @exception AgentRuntimeException on inavailability of port to bind.
	 * @exception RegistrationListenerException if the registration tree is already registered.
	 */
	public void init() throws AgentRuntimeException, RegistrationListenerException{
		try{
			initWindows_System_Mib();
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
	public void initWindows_System_Mib() throws AgentRuntimeException, RegistrationListenerException{

		String version = "V2";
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

		forwardingTable = new com.adventnet.snmp.snmp2.agent.ForwardingTable(trapListener,"V1V2TrapForwardingTable.xml","xml");
		trapListener.setTrapForwardingTable(forwardingTable);

		forTable = new com.adventnet.snmp.snmp2.agent.SimpleTrapForwardingTable(forwardingTable);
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

		system1Listener =  new System1RequestHandler(this);
		system1Listener.setSystem1Instrument(getSystem1Instance());
		system1Listener.addRegistrationListener(hdlr);

		diskListener =  new DiskRequestHandler(this);
		diskListener.setDiskInstrument(getDiskInstance());
		diskListener.addRegistrationListener(hdlr);

		memoryListener =  new MemoryRequestHandler(this);
		memoryListener.setMemoryInstrument(getMemoryInstance());
		memoryListener.addRegistrationListener(hdlr);

		diskTableListener =  new DiskTableRequestHandler(this);
		diskTableListener.addRegistrationListener(hdlr);

		processTableListener =  new ProcessTableRequestHandler(this);
		processTableListener.addRegistrationListener(hdlr);

		trapRef = new Windows_System_MibTrap(this, trapListener);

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
	 * Geter for Windows_System_MibTrap
	 * @return Windows_System_MibTrap reference.
	 */
	public Windows_System_MibTrap getWindows_System_MibTrap(){
		return this.trapRef = trapRef;
	}


	/**
	 * Getter for System1RequestHandler
	 * @return Object of System1RequestHandler
	 */
	public System1RequestHandler getSystem1(){
		return system1Listener;
	}

	/**
	 * Getter for DiskRequestHandler
	 * @return Object of DiskRequestHandler
	 */
	public DiskRequestHandler getDisk(){
		return diskListener;
	}

	/**
	 * Getter for MemoryRequestHandler
	 * @return Object of MemoryRequestHandler
	 */
	public MemoryRequestHandler getMemory(){
		return memoryListener;
	}

	/**
	 * Getter for DiskTableRequestHandler
	 * @return Object of DiskTableRequestHandler
	 */
	public DiskTableRequestHandler getDiskTable(){
		return diskTableListener;
	}

	/**
	 * Getter for ProcessTableRequestHandler
	 * @return Object of ProcessTableRequestHandler
	 */
	public ProcessTableRequestHandler getProcessTable(){
		return processTableListener;
	}

	/**
	 * Getter for System1Instrument
	 * @return Object of System1Instrument
	 */
	public System1Instrument getSystem1Instance(){
		return new System1Instrument();
	}

	/**
	 * Getter for DiskInstrument
	 * @return Object of DiskInstrument
	 */
	public DiskInstrument getDiskInstance(){
		return new DiskInstrument();
	}

	/**
	 * Getter for MemoryInstrument
	 * @return Object of MemoryInstrument
	 */
	public MemoryInstrument getMemoryInstance(){
		return new MemoryInstrument();
	}

	/**
	 * Getter for DiskEntry
	 * @return Object of DiskEntry
	 */
	public DiskEntry getDiskEntryInstance(){
		return  new DiskEntry();
	}

	/**
	 * Getter for ProcessEntry
	 * @return Object of ProcessEntry
	 */
	public ProcessEntry getProcessEntryInstance(){
		return  new ProcessEntry();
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

	// V1V2Trap Forwarding Table Support.
	private com.adventnet.snmp.snmp2.agent.ForwardingTable forwardingTable = null;

	private com.adventnet.snmp.snmp2.agent.SimpleTrapForwardingTable forTable = null;

	private System1RequestHandler system1Listener = null;

	private DiskRequestHandler diskListener = null;

	private MemoryRequestHandler memoryListener = null;

	private DiskTableRequestHandler diskTableListener = null;

	private ProcessTableRequestHandler processTableListener = null;

	/**
	 * Used to run Agent as a stand-alone application.
	 * @param args The Agent configuration parameters passed from commandline.
	 */
	public static void main(String[] args){
		Windows_System_Mib agent_sim = new Windows_System_Mib (args);
	}

	/**
	 * This method stops this Snmp Agent
	 */
	public void shutDownSNMPAgent(){
		killSnmpAgent();
	}

}
