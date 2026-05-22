/* $Id: SubAgent.java,v 1.4 2009/08/26 04:29:09 babji Exp $ */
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
package examples.snmp.proxy;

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
 * SubAgent Main Class
 * <p>
 * This is the main file which extends the <code> SnmpAgent</code>
 * and instantiates <code>PduRequestHandler</code> which handles
 * the registration of the Agent SubTrees.
 * This includes methods for checking external Index availability.
 * <p> 
 */

public class SubAgent extends SnmpAgent implements Runnable{

	public static String agentDir = ".";

	private SubAgentTrap trapRef = null;

	/**
	 * Primary constructor of the Agent
	 * @see #SubAgent(AgentParamOptions agentOptions)
	 * @see #SubAgent(String[] args)
	 */
	public SubAgent(){
		this(new AgentParamOptions());
	}

	/**
	 * Constructor with AgentParamOptions
	 * @see #SubAgent()
	 * @see #SubAgent(String[] args)
	 * @param agentOptions The Agent configuration options while starting.
	 */
	public SubAgent(AgentParamOptions agentOptions){
		this.agentOptions = agentOptions;
		Thread th = new Thread(this);
		th.start();
	}

	/**
	 * Constructor with commandline argument options
	 * @see #SubAgent()
	 * @see #SubAgent(AgentParamOptions agentOptions)
	 * @param args The Agent configuration options while starting.
	 */
	public SubAgent(String[] args){
		// This takes care of the options
		this(new AgentParamOptions( args));
	}

	/**
	 * This Starts the Agent
	 * @see #init
	 * @see #initSubAgent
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
	 * @see #initSubAgent
	 * @exception AgentRuntimeException on inavailability of port to bind.
	 * @exception RegistrationListenerException if the registration tree is already registered.
	 */
	public void init() throws AgentRuntimeException, RegistrationListenerException{
		try{
			initSubAgent();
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
	public void initSubAgent() throws AgentRuntimeException, RegistrationListenerException{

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

		int port = 8010;
		if(agentOptions.getPort() != -1){
			port = agentOptions.getPort();
		}
		super.setPort(port, false);

		int trapSendingPort =8011;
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

		systemListener =  new SystemRequestHandler(this);
		systemListener.setSystemInstrument(getSystemInstance());
		systemListener.addRegistrationListener(hdlr);

		interfacesListener =  new InterfacesRequestHandler(this);
		interfacesListener.setInterfacesInstrument(getInterfacesInstance());
		interfacesListener.addRegistrationListener(hdlr);

		ipListener =  new IpRequestHandler(this);
		ipListener.setIpInstrument(getIpInstance());
		ipListener.addRegistrationListener(hdlr);

		icmpListener =  new IcmpRequestHandler(this);
		icmpListener.setIcmpInstrument(getIcmpInstance());
		icmpListener.addRegistrationListener(hdlr);

		tcpListener =  new TcpRequestHandler(this);
		tcpListener.setTcpInstrument(getTcpInstance());
		tcpListener.addRegistrationListener(hdlr);

		udpListener =  new UdpRequestHandler(this);
		udpListener.setUdpInstrument(getUdpInstance());
		udpListener.addRegistrationListener(hdlr);

		egpListener =  new EgpRequestHandler(this);
		egpListener.setEgpInstrument(getEgpInstance());
		egpListener.addRegistrationListener(hdlr);

		snmpListener =  new SnmpRequestHandler(this);
		snmpListener.setSnmpInstrument(getSnmpInstance());
		snmpListener.addRegistrationListener(hdlr);

		ifTableListener =  new IfTableRequestHandler(this);
		ifTableListener.addRegistrationListener(hdlr);

		atTableListener =  new AtTableRequestHandler(this);
		atTableListener.addRegistrationListener(hdlr);

		ipAddrTableListener =  new IpAddrTableRequestHandler(this);
		ipAddrTableListener.addRegistrationListener(hdlr);

		ipRouteTableListener =  new IpRouteTableRequestHandler(this);
		ipRouteTableListener.addRegistrationListener(hdlr);

		ipNetToMediaTableListener =  new IpNetToMediaTableRequestHandler(this);
		ipNetToMediaTableListener.addRegistrationListener(hdlr);

		tcpConnTableListener =  new TcpConnTableRequestHandler(this);
		tcpConnTableListener.addRegistrationListener(hdlr);

		udpTableListener =  new UdpTableRequestHandler(this);
		udpTableListener.addRegistrationListener(hdlr);

		egpNeighTableListener =  new EgpNeighTableRequestHandler(this);
		egpNeighTableListener.addRegistrationListener(hdlr);

		trapRef = new SubAgentTrap(this, trapListener);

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
	 * Geter for SubAgentTrap
	 * @return SubAgentTrap reference.
	 */
	public SubAgentTrap getSubAgentTrap(){
		return this.trapRef = trapRef;
	}


	/**
	 * Getter for SystemRequestHandler 
	 * @return Object of SystemRequestHandler
	 */
	public SystemRequestHandler getSystem(){
		return systemListener;
	}

	/**
	 * Getter for InterfacesRequestHandler 
	 * @return Object of InterfacesRequestHandler
	 */
	public InterfacesRequestHandler getInterfaces(){
		return interfacesListener;
	}

	/**
	 * Getter for IpRequestHandler 
	 * @return Object of IpRequestHandler
	 */
	public IpRequestHandler getIp(){
		return ipListener;
	}

	/**
	 * Getter for IcmpRequestHandler 
	 * @return Object of IcmpRequestHandler
	 */
	public IcmpRequestHandler getIcmp(){
		return icmpListener;
	}

	/**
	 * Getter for TcpRequestHandler 
	 * @return Object of TcpRequestHandler
	 */
	public TcpRequestHandler getTcp(){
		return tcpListener;
	}

	/**
	 * Getter for UdpRequestHandler 
	 * @return Object of UdpRequestHandler
	 */
	public UdpRequestHandler getUdp(){
		return udpListener;
	}

	/**
	 * Getter for EgpRequestHandler 
	 * @return Object of EgpRequestHandler
	 */
	public EgpRequestHandler getEgp(){
		return egpListener;
	}

	/**
	 * Getter for SnmpRequestHandler 
	 * @return Object of SnmpRequestHandler
	 */
	public SnmpRequestHandler getSnmp(){
		return snmpListener;
	}

	/**
	 * Getter for IfTableRequestHandler 
	 * @return Object of IfTableRequestHandler
	 */
	public IfTableRequestHandler getIfTable(){
		return ifTableListener;
	}

	/**
	 * Getter for AtTableRequestHandler 
	 * @return Object of AtTableRequestHandler
	 */
	public AtTableRequestHandler getAtTable(){
		return atTableListener;
	}

	/**
	 * Getter for IpAddrTableRequestHandler 
	 * @return Object of IpAddrTableRequestHandler
	 */
	public IpAddrTableRequestHandler getIpAddrTable(){
		return ipAddrTableListener;
	}

	/**
	 * Getter for IpRouteTableRequestHandler 
	 * @return Object of IpRouteTableRequestHandler
	 */
	public IpRouteTableRequestHandler getIpRouteTable(){
		return ipRouteTableListener;
	}

	/**
	 * Getter for IpNetToMediaTableRequestHandler 
	 * @return Object of IpNetToMediaTableRequestHandler
	 */
	public IpNetToMediaTableRequestHandler getIpNetToMediaTable(){
		return ipNetToMediaTableListener;
	}

	/**
	 * Getter for TcpConnTableRequestHandler 
	 * @return Object of TcpConnTableRequestHandler
	 */
	public TcpConnTableRequestHandler getTcpConnTable(){
		return tcpConnTableListener;
	}

	/**
	 * Getter for UdpTableRequestHandler 
	 * @return Object of UdpTableRequestHandler
	 */
	public UdpTableRequestHandler getUdpTable(){
		return udpTableListener;
	}

	/**
	 * Getter for EgpNeighTableRequestHandler 
	 * @return Object of EgpNeighTableRequestHandler
	 */
	public EgpNeighTableRequestHandler getEgpNeighTable(){
		return egpNeighTableListener;
	}

	/**
	 * Getter for SystemInstrument 
	 * @return Object of SystemInstrument 
	 */
	public SystemInstrument getSystemInstance(){
		return new SystemInstrument();
	}

	/**
	 * Getter for InterfacesInstrument 
	 * @return Object of InterfacesInstrument 
	 */
	public InterfacesInstrument getInterfacesInstance(){
		return new InterfacesInstrument();
	}

	/**
	 * Getter for IpInstrument 
	 * @return Object of IpInstrument 
	 */
	public IpInstrument getIpInstance(){
		return new IpInstrument();
	}

	/**
	 * Getter for IcmpInstrument 
	 * @return Object of IcmpInstrument 
	 */
	public IcmpInstrument getIcmpInstance(){
		return new IcmpInstrument();
	}

	/**
	 * Getter for TcpInstrument 
	 * @return Object of TcpInstrument 
	 */
	public TcpInstrument getTcpInstance(){
		return new TcpInstrument();
	}

	/**
	 * Getter for UdpInstrument 
	 * @return Object of UdpInstrument 
	 */
	public UdpInstrument getUdpInstance(){
		return new UdpInstrument();
	}

	/**
	 * Getter for EgpInstrument 
	 * @return Object of EgpInstrument 
	 */
	public EgpInstrument getEgpInstance(){
		return new EgpInstrument();
	}

	/**
	 * Getter for SnmpInstrument 
	 * @return Object of SnmpInstrument 
	 */
	public SnmpInstrument getSnmpInstance(){
		return new SnmpInstrument();
	}

	/**
	 * Getter for IfEntry 
	 * @return Object of IfEntry 
	 */
	public IfEntry getIfEntryInstance(){
		return  new IfEntry();
	}

	/**
	 * Getter for AtEntry 
	 * @return Object of AtEntry 
	 */
	public AtEntry getAtEntryInstance(){
		return  new AtEntry();
	}

	/**
	 * Getter for IpAddrEntry 
	 * @return Object of IpAddrEntry 
	 */
	public IpAddrEntry getIpAddrEntryInstance(){
		return  new IpAddrEntry();
	}

	/**
	 * Getter for IpRouteEntry 
	 * @return Object of IpRouteEntry 
	 */
	public IpRouteEntry getIpRouteEntryInstance(){
		return  new IpRouteEntry();
	}

	/**
	 * Getter for IpNetToMediaEntry 
	 * @return Object of IpNetToMediaEntry 
	 */
	public IpNetToMediaEntry getIpNetToMediaEntryInstance(){
		return  new IpNetToMediaEntry();
	}

	/**
	 * Getter for TcpConnEntry 
	 * @return Object of TcpConnEntry 
	 */
	public TcpConnEntry getTcpConnEntryInstance(){
		return  new TcpConnEntry();
	}

	/**
	 * Getter for UdpEntry 
	 * @return Object of UdpEntry 
	 */
	public UdpEntry getUdpEntryInstance(){
		return  new UdpEntry();
	}

	/**
	 * Getter for EgpNeighEntry 
	 * @return Object of EgpNeighEntry 
	 */
	public EgpNeighEntry getEgpNeighEntryInstance(){
		return  new EgpNeighEntry();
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

	private SystemRequestHandler systemListener = null;

	private InterfacesRequestHandler interfacesListener = null;

	private IpRequestHandler ipListener = null;

	private IcmpRequestHandler icmpListener = null;

	private TcpRequestHandler tcpListener = null;

	private UdpRequestHandler udpListener = null;

	private EgpRequestHandler egpListener = null;

	private SnmpRequestHandler snmpListener = null;

	private IfTableRequestHandler ifTableListener = null;

	private AtTableRequestHandler atTableListener = null;

	private IpAddrTableRequestHandler ipAddrTableListener = null;

	private IpRouteTableRequestHandler ipRouteTableListener = null;

	private IpNetToMediaTableRequestHandler ipNetToMediaTableListener = null;

	private TcpConnTableRequestHandler tcpConnTableListener = null;

	private UdpTableRequestHandler udpTableListener = null;

	private EgpNeighTableRequestHandler egpNeighTableListener = null;

	/**
	 * Used to run Agent as a stand-alone application.
	 * @param args The Agent configuration parameters passed from commandline.
	 */
	public static void main(String[] args){
		SubAgent agent_sim = new SubAgent (args);
	}

	/**
	 * This method stops this Snmp Agent
	 */
	public void shutDownSNMPAgent(){
		killSnmpAgent();
	}

}
