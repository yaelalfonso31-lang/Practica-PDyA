/* $Id: IpRequestHandler.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
package examples.snmp.proxy;

// SNMP API Imports
import com.adventnet.snmp.snmp2.SnmpVar;
import com.adventnet.snmp.snmp2.SnmpVarBind;
import com.adventnet.snmp.snmp2.SnmpInt;
import com.adventnet.snmp.snmp2.SnmpCounter;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.AgentNode;
import com.adventnet.snmp.snmp2.agent.AgentSnmpException;
import com.adventnet.snmp.snmp2.agent.AgentUtil;
import com.adventnet.snmp.snmp2.agent.SimpleRequestHandler;
import com.adventnet.snmp.snmp2.agent.VarBindRequestEvent;

// Agent Utility API Imports
import com.adventnet.utils.agent.utils;
import com.adventnet.utilities.common.AgentException;

// Java Imports
import java.util.Hashtable;
import java.util.Vector;


/** 
 * Handles all requests under
 * ip group
 */ 

public class IpRequestHandler extends SimpleRequestHandler{

	final static int IPFORWARDING = 1;
	final static int IPDEFAULTTTL = 2;
	final static int IPINRECEIVES = 3;
	final static int IPINHDRERRORS = 4;
	final static int IPINADDRERRORS = 5;
	final static int IPFORWDATAGRAMS = 6;
	final static int IPINUNKNOWNPROTOS = 7;
	final static int IPINDISCARDS = 8;
	final static int IPINDELIVERS = 9;
	final static int IPOUTREQUESTS = 10;
	final static int IPOUTDISCARDS = 11;
	final static int IPOUTNOROUTES = 12;
	final static int IPREASMTIMEOUT = 13;
	final static int IPREASMREQDS = 14;
	final static int IPREASMOKS = 15;
	final static int IPREASMFAILS = 16;
	final static int IPFRAGOKS = 17;
	final static int IPFRAGFAILS = 18;
	final static int IPFRAGCREATES = 19;
	final static int IPROUTINGDISCARDS = 23;

	private final static int[]ipOidRep = {1,3,6,1,2,1,4};

	public static int[] getIpOidRep(){
		return ipOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getIpOidRep();
	}
	public SubAgent agentName;

	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){
		int[] subidList = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,23};
		return subidList;
	}

	IpInstrument instrument = null;

	public void setIpInstrument(IpInstrument instrument){
		this.instrument = instrument;
	}
	public IpRequestHandler(SubAgent agentRef){

		 agentName = agentRef;
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("IPFORWARDING",new Integer(1));
			mibVarHash.put("IPDEFAULTTTL",new Integer(2));
			mibVarHash.put("IPINRECEIVES",new Integer(3));
			mibVarHash.put("IPINHDRERRORS",new Integer(4));
			mibVarHash.put("IPINADDRERRORS",new Integer(5));
			mibVarHash.put("IPFORWDATAGRAMS",new Integer(6));
			mibVarHash.put("IPINUNKNOWNPROTOS",new Integer(7));
			mibVarHash.put("IPINDISCARDS",new Integer(8));
			mibVarHash.put("IPINDELIVERS",new Integer(9));
			mibVarHash.put("IPOUTREQUESTS",new Integer(10));
			mibVarHash.put("IPOUTDISCARDS",new Integer(11));
			mibVarHash.put("IPOUTNOROUTES",new Integer(12));
			mibVarHash.put("IPREASMTIMEOUT",new Integer(13));
			mibVarHash.put("IPREASMREQDS",new Integer(14));
			mibVarHash.put("IPREASMOKS",new Integer(15));
			mibVarHash.put("IPREASMFAILS",new Integer(16));
			mibVarHash.put("IPFRAGOKS",new Integer(17));
			mibVarHash.put("IPFRAGFAILS",new Integer(18));
			mibVarHash.put("IPFRAGCREATES",new Integer(19));
			mibVarHash.put("IPROUTINGDISCARDS",new Integer(23));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		try{
			// This means that the node is outside the perview of the
			// mibs loaded 
			if(node == null){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}
			int[] oid =  (int[] )varb.getObjectID().toValue();

			if(oid.length != ipOidRep.length + 2){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,ipOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			Object toReturn  = null;
			switch(node.getSubId()){
				case IPFORWARDING:	  
					toReturn = instrument.getIpForwarding();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var0 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var0);
					break;

				case IPDEFAULTTTL:	  
					toReturn = instrument.getIpDefaultTTL();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var1 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var1);
					break;

				case IPINRECEIVES:	  
					toReturn = instrument.getIpInReceives();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var2 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var2);
					break;

				case IPINHDRERRORS:	  
					toReturn = instrument.getIpInHdrErrors();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var3 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var3);
					break;

				case IPINADDRERRORS:	  
					toReturn = instrument.getIpInAddrErrors();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var4 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var4);
					break;

				case IPFORWDATAGRAMS:	  
					toReturn = instrument.getIpForwDatagrams();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var5 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var5);
					break;

				case IPINUNKNOWNPROTOS:	  
					toReturn = instrument.getIpInUnknownProtos();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var6 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var6);
					break;

				case IPINDISCARDS:	  
					toReturn = instrument.getIpInDiscards();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var7 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var7);
					break;

				case IPINDELIVERS:	  
					toReturn = instrument.getIpInDelivers();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var8 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var8);
					break;

				case IPOUTREQUESTS:	  
					toReturn = instrument.getIpOutRequests();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var9 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var9);
					break;

				case IPOUTDISCARDS:	  
					toReturn = instrument.getIpOutDiscards();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var10 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var10);
					break;

				case IPOUTNOROUTES:	  
					toReturn = instrument.getIpOutNoRoutes();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var11 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var11);
					break;

				case IPREASMTIMEOUT:	  
					toReturn = instrument.getIpReasmTimeout();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var12 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var12);
					break;

				case IPREASMREQDS:	  
					toReturn = instrument.getIpReasmReqds();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var13 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var13);
					break;

				case IPREASMOKS:	  
					toReturn = instrument.getIpReasmOKs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var14 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var14);
					break;

				case IPREASMFAILS:	  
					toReturn = instrument.getIpReasmFails();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var15 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var15);
					break;

				case IPFRAGOKS:	  
					toReturn = instrument.getIpFragOKs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var16 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var16);
					break;

				case IPFRAGFAILS:	  
					toReturn = instrument.getIpFragFails();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var17 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var17);
					break;

				case IPFRAGCREATES:	  
					toReturn = instrument.getIpFragCreates();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var18 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var18);
					break;

				case IPROUTINGDISCARDS:	  
					toReturn = instrument.getIpRoutingDiscards();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var22 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var22);
					break;

				default:
					AgentUtil.throwNoSuchInstance(pe.getVersion());
			} //end of switch
		}catch(Exception exp){

			if(exp instanceof AgentException){
				AgentException ae = (AgentException )exp;
				AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(), ae);
				utils.handleError(ase);
				throw ase;
			}
			else if(exp instanceof AgentSnmpException){
				utils.handleError((AgentSnmpException )exp);
				throw((AgentSnmpException )exp);
			}
			utils.handleError(exp);
		}
		varb.setObjectID(AgentUtil.getScalarSnmpOID(ipOidRep, node.getSubId()));
	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		try{
			// This means that the node is outside the perview of the
			// mibs loaded 
			if(node == null){
				AgentUtil.throwNoCreation(pe.getVersion());
			}
			int[] oid =  (int[] )varb.getObjectID().toValue();

			if(oid.length != ipOidRep.length + 2){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,ipOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			// For adding trap varbinds ...
			Vector varbindVector = new Vector();

			SnmpVar var =  varb.getVariable();
			switch(node.getSubId()){
				case IPFORWARDING:	  
					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer ipForwardingStr = (Integer )var.getVarObject();
					instrument.setIpForwarding(ipForwardingStr);
					break;

				case IPDEFAULTTTL:	  
					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer ipDefaultTTLStr = (Integer )var.getVarObject();
					instrument.setIpDefaultTTL(ipDefaultTTLStr);
					break;

				case IPINRECEIVES:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPINHDRERRORS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPINADDRERRORS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPFORWDATAGRAMS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPINUNKNOWNPROTOS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPINDISCARDS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPINDELIVERS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPOUTREQUESTS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPOUTDISCARDS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPOUTNOROUTES:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPREASMTIMEOUT:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPREASMREQDS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPREASMOKS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPREASMFAILS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPFRAGOKS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPFRAGFAILS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPFRAGCREATES:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPROUTINGDISCARDS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				default:
					AgentUtil.throwNoSuchInstance(pe.getVersion());
			}
		}catch(Exception exp){

			if(exp instanceof AgentException){
				AgentException ae = (AgentException )exp;
				AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(), ae);
				utils.handleError(ase);
				throw ase;
			}
			else if(exp instanceof AgentSnmpException){
				utils.handleError((AgentSnmpException )exp);
				throw((AgentSnmpException )exp);
			}
			utils.handleError(exp);
		}
	}

	protected void processGetNextRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		try{
			if(node == null){
				AgentUtil.throwNoNextObject();
			}
			Object toReturn = null;

			int[] oid = (int[] )varb.getObjectID().toValue();
			if(oid.length >= ipOidRep.length + 2 ){
				// Get the next Node in the Sub Tree
				AgentUtil.throwNoNextObject();
			}

			node = node.getNearestLeafCell(oid);


			switch(node.getSubId()){
				case IPFORWARDING:	  
					toReturn = instrument.getIpForwarding();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpInt var0 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var0);
					break;

				case IPDEFAULTTTL:	  
					toReturn = instrument.getIpDefaultTTL();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpInt var1 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var1);
					break;

				case IPINRECEIVES:	  
					toReturn = instrument.getIpInReceives();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var2 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var2);
					break;

				case IPINHDRERRORS:	  
					toReturn = instrument.getIpInHdrErrors();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var3 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var3);
					break;

				case IPINADDRERRORS:	  
					toReturn = instrument.getIpInAddrErrors();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var4 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var4);
					break;

				case IPFORWDATAGRAMS:	  
					toReturn = instrument.getIpForwDatagrams();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var5 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var5);
					break;

				case IPINUNKNOWNPROTOS:	  
					toReturn = instrument.getIpInUnknownProtos();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var6 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var6);
					break;

				case IPINDISCARDS:	  
					toReturn = instrument.getIpInDiscards();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var7 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var7);
					break;

				case IPINDELIVERS:	  
					toReturn = instrument.getIpInDelivers();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var8 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var8);
					break;

				case IPOUTREQUESTS:	  
					toReturn = instrument.getIpOutRequests();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var9 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var9);
					break;

				case IPOUTDISCARDS:	  
					toReturn = instrument.getIpOutDiscards();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var10 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var10);
					break;

				case IPOUTNOROUTES:	  
					toReturn = instrument.getIpOutNoRoutes();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var11 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var11);
					break;

				case IPREASMTIMEOUT:	  
					toReturn = instrument.getIpReasmTimeout();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpInt var12 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var12);
					break;

				case IPREASMREQDS:	  
					toReturn = instrument.getIpReasmReqds();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var13 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var13);
					break;

				case IPREASMOKS:	  
					toReturn = instrument.getIpReasmOKs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var14 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var14);
					break;

				case IPREASMFAILS:	  
					toReturn = instrument.getIpReasmFails();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var15 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var15);
					break;

				case IPFRAGOKS:	  
					toReturn = instrument.getIpFragOKs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var16 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var16);
					break;

				case IPFRAGFAILS:	  
					toReturn = instrument.getIpFragFails();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var17 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var17);
					break;

				case IPFRAGCREATES:	  
					toReturn = instrument.getIpFragCreates();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var18 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var18);
					break;

				case IPROUTINGDISCARDS:	  
					toReturn = instrument.getIpRoutingDiscards();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var22 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var22);
					break;

				default:
					AgentUtil.throwNoNextObject();
			} //end of switch
		}catch(Exception exp){

			if(exp instanceof AgentException){
				AgentException ae = (AgentException )exp;
				AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(), ae);
				utils.handleError(ase);
				throw ase;
			}
			else if(exp instanceof AgentSnmpException){
				utils.handleError((AgentSnmpException )exp);
				throw((AgentSnmpException )exp);
			}
			utils.handleError(exp);
		}
		varb.setObjectID(AgentUtil.getScalarSnmpOID(ipOidRep, node.getSubId()));
	}

}
