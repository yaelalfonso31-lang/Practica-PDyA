/* $Id: TableExample.java,v 1.4 2009/08/26 04:29:15 babji Exp $ */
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
package examples.snmp.tables;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.AgentRuntimeException;
import com.adventnet.snmp.snmp2.agent.AgentSnmpGroup;
import com.adventnet.snmp.snmp2.agent.AgentUtil;
import com.adventnet.snmp.snmp2.agent.PduRequestHandler;
import com.adventnet.snmp.snmp2.agent.SnmpAgent;
import com.adventnet.snmp.snmp2.agent.SnmpTrapService;
import com.adventnet.snmp.snmp2.agent.SystemGroupInstrument;
import com.adventnet.snmp.snmp2.agent.TrapRequestListener;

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
 * TableExample Main Class
 * <p>
 * This is the main file which extends the <code> SnmpAgent</code>
 * and instantiates <code>PduRequestHandler</code> which handles
 * the registration of the Agent SubTrees.
 * This includes methods for checking external Index availability.
 * <p> 
 */

public class TableExample extends SnmpAgent implements Runnable{

	public static String agentDir = ".";

	/**
	 * Primary constructor of the Agent
	 * @see #TableExample(AgentParamOptions agentOptions)
	 * @see #TableExample(String[] args)
	 */
	public TableExample(){
		this(new AgentParamOptions());
	}

	/**
	 * Constructor with AgentParamOptions
	 * @see #TableExample()
	 * @see #TableExample(String[] args)
	 * @param agentOptions The Agent configuration options while starting.
	 */
	public TableExample(AgentParamOptions agentOptions){
		this.agentOptions = agentOptions;
		Thread th = new Thread(this);
		th.start();
	}

	/**
	 * Constructor with commandline argument options
	 * @see #TableExample()
	 * @see #TableExample(AgentParamOptions agentOptions)
	 * @param args The Agent configuration options while starting.
	 */
	public TableExample(String[] args){
		// This takes care of the options
		this(new AgentParamOptions( args));
	}

	/**
	 * This Starts the Agent
	 * @see #init
	 * @see #initTableExample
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
	 * @see #initTableExample
	 * @exception AgentRuntimeException on inavailability of port to bind.
	 * @exception RegistrationListenerException if the registration tree is already registered.
	 */
	public void init() throws AgentRuntimeException, RegistrationListenerException{
		try{
			initTableExample();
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
	public void initTableExample() throws AgentRuntimeException, RegistrationListenerException{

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

		integerIndexTableListener =  new IntegerIndexTableRequestHandler(this);
		integerIndexTableListener.addRegistrationListener(hdlr);

		multipleIndexTableListener =  new MultipleIndexTableRequestHandler(this);
		multipleIndexTableListener.addRegistrationListener(hdlr);

		impliedIndexTableListener =  new ImpliedIndexTableRequestHandler(this);
		impliedIndexTableListener.addRegistrationListener(hdlr);

		externalIndexTableListener =  new ExternalIndexTableRequestHandler(this);
		externalIndexTableListener.addRegistrationListener(hdlr);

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
	 * This Method is called to check external index availability.
	 * @param value - value of Intindex from integerIndexTable.
	 */
	public boolean checkExternalIntindex(Integer value){
		Vector vec = integerIndexTableListener.getTableVector();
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

			if(currentEntry instanceof IntegerIndexEntry){
				IntegerIndexEntry entry = (IntegerIndexEntry )currentEntry;

				Integer entryInteger = null;
				try{
					entryInteger = entry.getIntindex();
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
			if(tableEntry instanceof IntegerIndexEntry){
				IntegerIndexEntry entry = (IntegerIndexEntry )tableEntry;
				Integer entryInteger = entry.getIntindex();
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
	 * Getter for IntegerIndexTableRequestHandler 
	 * @return Object of IntegerIndexTableRequestHandler
	 */
	public IntegerIndexTableRequestHandler getIntegerIndexTable(){
		return integerIndexTableListener;
	}

	/**
	 * Getter for MultipleIndexTableRequestHandler 
	 * @return Object of MultipleIndexTableRequestHandler
	 */
	public MultipleIndexTableRequestHandler getMultipleIndexTable(){
		return multipleIndexTableListener;
	}

	/**
	 * Getter for ImpliedIndexTableRequestHandler 
	 * @return Object of ImpliedIndexTableRequestHandler
	 */
	public ImpliedIndexTableRequestHandler getImpliedIndexTable(){
		return impliedIndexTableListener;
	}

	/**
	 * Getter for ExternalIndexTableRequestHandler 
	 * @return Object of ExternalIndexTableRequestHandler
	 */
	public ExternalIndexTableRequestHandler getExternalIndexTable(){
		return externalIndexTableListener;
	}

	/**
	 * Getter for IntegerIndexEntry 
	 * @return Object of IntegerIndexEntry 
	 */
	public IntegerIndexEntry getIntegerIndexEntryInstance(){
		return  new IntegerIndexEntry();
	}

	/**
	 * Getter for MultipleIndexEntry 
	 * @return Object of MultipleIndexEntry 
	 */
	public MultipleIndexEntry getMultipleIndexEntryInstance(){
		return  new MultipleIndexEntry();
	}

	/**
	 * Getter for ImpliedIndexEntry 
	 * @return Object of ImpliedIndexEntry 
	 */
	public ImpliedIndexEntry getImpliedIndexEntryInstance(){
		return  new ImpliedIndexEntry();
	}

	/**
	 * Getter for ExternalIndexEntry 
	 * @return Object of ExternalIndexEntry 
	 */
	public ExternalIndexEntry getExternalIndexEntryInstance(){
		return  new ExternalIndexEntry();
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

	private IntegerIndexTableRequestHandler integerIndexTableListener = null;

	private MultipleIndexTableRequestHandler multipleIndexTableListener = null;

	private ImpliedIndexTableRequestHandler impliedIndexTableListener = null;

	private ExternalIndexTableRequestHandler externalIndexTableListener = null;

	/**
	 * Used to run Agent as a stand-alone application.
	 * @param args The Agent configuration parameters passed from commandline.
	 */
	public static void main(String[] args){
		TableExample agent_sim = new TableExample (args);
	}

	/**
	 * This method stops this Snmp Agent
	 */
	public void shutDownSNMPAgent(){
		killSnmpAgent();
	}

}
