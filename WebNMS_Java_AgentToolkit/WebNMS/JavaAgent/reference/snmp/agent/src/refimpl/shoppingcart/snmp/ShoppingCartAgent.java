/* $Id: ShoppingCartAgent.java,v 1.5 2009/08/26 06:15:41 babji Exp $ */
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

// Package Name (Dont Delete this comment)
package refimpl.shoppingcart.snmp ;

// SNMP API Imports
import com.adventnet.snmp.snmp2.*;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.*;

// Agent Utility API Imports
import com.adventnet.utils.agent.*;
import com.adventnet.utilities.common.*;
import com.adventnet.utils.*;

// Java Imports
import java.io.*;
import java.util.*;

//Logging Module imports

import com.adventnet.utilities.logging.*;
// This is required if we are going to use SnmpDBAdaptor.
import com.adventnet.snmp.mibs.agent.*;

import com.adventnet.agent.application.shoppingcart.*;

/**
* Agent for MIB module ShoppingCartAgent
* <p>
* This is the main file which extends the <code> SnmpAgent</code> and instantiates
* <code>PduRequestHandler</code> which handles the registration of the Agent SubTrees.
* It includes methods to send traps/notifications on Set and checking external Index
* availability
* <p>
*/

public class ShoppingCartAgent extends SnmpAgent  implements Runnable  {

	public static String agentDir = ".";

	private ShoppingCartAgentTrap trapRef = null;

	/**
	 * Primary constructor of the Agent
	 * @see #ShoppingCartAgent(AgentParamOptions agentOptions)
	 * @see #ShoppingCartAgent(String[] args)
	 */
	public ShoppingCartAgent(){
		this(new AgentParamOptions());
	}

	/**
	 * Constructor with AgentParamOptions
	 * @see #ShoppingCartAgent()
	 * @see #ShoppingCartAgent(String[] args)
	 * @param agentOptions The Agent configuration options while starting.
	 */
	public ShoppingCartAgent(AgentParamOptions agentOptions){
		this.agentOptions = agentOptions;
		Thread th = new Thread(this);
		th.start();
	}

	/**
	 * Constructor with commandline argument options
	 * @see #ShoppingCartAgent()
	 * @see #ShoppingCartAgent(AgentParamOptions agentOptions)
	 * @param args The Agent configuration options while starting.
	 */
	public ShoppingCartAgent(String[] args){
		//this takes care of the options
		this(new AgentParamOptions( args));

	}

	/**
	 * Agent thread's run method. This thread starts the agent.
	 * @see #init
	 * @see #initShoppingCartAgent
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
	 * @see #initShoppingCartAgent
	 * @exception AgentRuntimeException on inavailability of port to bind.
	 * @exception RegistrationListenerException if the registration tree is already registered.
	 */
	public void init() throws AgentRuntimeException, RegistrationListenerException{
		try{
			initShoppingCartAgent();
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
	public void initShoppingCartAgent() throws AgentRuntimeException, RegistrationListenerException {

		String version = "V2";
		int debugLevel =  com.adventnet.utilities.logging.Level.WARN;

		AgentUtil.setAgentDir(agentDir);

		if(agentOptions.getVersion() != null)
			 version = agentOptions.getVersion();

		if(agentOptions.getDebugLevel() != -1)
			 debugLevel = agentOptions.getDebugLevel();
		super.setDebugLevel(debugLevel);

		int port = 8001;
		if(agentOptions.getPort() != -1)
			port = agentOptions.getPort();
		super.setPort(port, false);
		super.setSnmpVersion(version, false);

		int trapSendingPort =8002;
		if (agentOptions.getTrapSendingPort() != -1){
			trapSendingPort = agentOptions.getTrapSendingPort();
		}

		trapListener = new SnmpTrapService(trapSendingPort);

		super.setAsyncMode(true);
		super.setMaxThreads(2);
		if(version.equalsIgnoreCase("V3")) {
			super.setSnmpV3Compliance(true);
		}

		forwardingTable = new com.adventnet.snmp.snmp2.agent.ForwardingTable(trapListener,"V1V2TrapForwardingTable.xml","xml");
		trapListener.setTrapForwardingTable(forwardingTable);

		forTable = new com.adventnet.snmp.snmp2.agent.SimpleTrapForwardingTable(forwardingTable);
		forTable.addRegistrationListener(hdlr);

		trapListener.setHandler(forTable);
		super.setTrapSourceDefault(false);
		try{
			super.addSnmpPduRequestListener(hdlr);
			super.addTrapRequestListener((TrapRequestListener)trapListener);
		}
		catch(RegistrationListenerException e){
			throw e;
		}

		try{
			super.restartSnmpAgent();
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



	/** Geter for ShoppingCartAgentTrap
	 *  @return ShoppingCartAgentTrap reference.
	 */
	public ShoppingCartAgentTrap getShoppingCartAgentTrap() {
		return this.trapRef = trapRef;
	}


	/**
	 * Adds VarBindRequestListeners to SnmpAgent.
	 *Registers the Agent SubTrees to the <code>PduRequestHandler</code>
	 */
	public void initSnmpExtensionNodes(){

		shoppingCartTableListener =  new ShoppingCartTableRequestHandler (this);
		shoppingCartTableListener.addRegistrationListener(hdlr);

		shoppingCartSummaryListener =  new ShoppingCartSummaryRequestHandler (this);
		shoppingCartSummaryListener.setShoppingCartSummaryInstrument(getShoppingCartSummaryInstance());
		shoppingCartSummaryListener.addRegistrationListener(hdlr);

		trapRef = new ShoppingCartAgentTrap(this, trapListener);

		aclTable = new com.adventnet.snmp.snmp2.agent.AclTable((SnmpAgent)this,"AccessControlTable.xml","xml");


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

		/* User code starts here */

		Thread trapThread = new Thread(trapRef.getTrapThread());

		trapThread.start();

		/* User code ends here */

	}



	 /**
	 * Getter for ShoppingCartTableRequestHandler
	 @return Object of ShoppingCartTableRequestHandler
	 */
	public ShoppingCartTableRequestHandler getShoppingCartTable(){
		return shoppingCartTableListener;
	}

	 /**
	 * Getter for ShoppingCartSummaryRequestHandler
	 @return Object of ShoppingCartSummaryRequestHandler
	 */
	public ShoppingCartSummaryRequestHandler getShoppingCartSummary(){
		return shoppingCartSummaryListener;
	}

	 /**
	 * Getter for ShoppingCartEntry
	 @return Object of ShoppingCartEntry
	 */
	public ShoppingCartEntry getShoppingCartEntryInstance(){
		return  new ShoppingCartEntry();
	}

	 /**
	 * Getter for ShoppingCartSummaryInstrument
	 @return Object of ShoppingCartSummaryInstrument
	 */
	public ShoppingCartSummaryInstrument getShoppingCartSummaryInstance(){
		return new ShoppingCartSummaryInstrument();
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
	protected  SnmpTrapService trapListener = null;

	/**
	 * SysORTable handler for SNMP V2 compliance
	 */
	private com.adventnet.snmp.snmp2.agent.SysORTableRequestHandler sysORTable = null;

	/**
	 * SnmpSetGroupListener for SnmpV2 Compliance
	 */
	private com.adventnet.snmp.snmp2.agent.SnmpSetRequestHandler snmpSetGroupListener = null;

	/**
	 * Acl Handler for Community based access Control
	 */
	private com.adventnet.snmp.snmp2.agent.AclTableRequestHandler acl = null;

	private com.adventnet.snmp.snmp2.agent.AclTable aclTable = null;

	/**
	 * SnmpAgentInfo Support.
	 */
	private com.adventnet.snmp.snmp2.agent.SnmpAgentInfoRequestHandler agentInfo = null;

	private com.adventnet.snmp.snmp2.agent.ForwardingTable forwardingTable = null;
	private com.adventnet.snmp.snmp2.agent.SimpleTrapForwardingTable forTable = null;
	private ShoppingCartTableRequestHandler shoppingCartTableListener = null;

	private ShoppingCartSummaryRequestHandler shoppingCartSummaryListener = null;

	 /**
	 * Used to run Agent as a stand-alone application.
	 *@param args The Agent configuration parameters passed from commandline.
	 */
	public static void main(String [] args){


		/* User code starts here */
		 // Starting shopping cart application

		ApplicationStarter appl = new ApplicationStarter();

		Thread appThread = new Thread(appl);

		appThread.start();

		/* User code ends here */

		ShoppingCartAgent agent_sim = new ShoppingCartAgent (args);
	}

	// For stopping SNMP agent

	public void shutDownSNMPAgent(){
		killSnmpAgent();
	}
}

/* User code starts here */
class ApplicationStarter implements Runnable{

        public void run()
                {
                        ShoppingCartApplication frame = new ShoppingCartApplication("../../../shoppingcart/images");

                        ReferenceProvider.setShoppingCart(frame);

                       frame.setVisible(true);
                }
}
/* User code ends here */
