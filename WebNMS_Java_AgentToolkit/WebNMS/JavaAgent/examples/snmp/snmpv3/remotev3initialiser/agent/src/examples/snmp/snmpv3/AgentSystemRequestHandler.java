/* $Id: AgentSystemRequestHandler.java,v 1.3 2009/08/26 04:29:12 babji Exp $ */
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
package examples.snmp.snmpv3;

// SNMP API Imports
import com.adventnet.snmp.snmp2.SnmpVar;
import com.adventnet.snmp.snmp2.SnmpVarBind;
import com.adventnet.snmp.snmp2.SnmpString;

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
 * agentSystem group
 */ 

public class AgentSystemRequestHandler extends SimpleRequestHandler{

	final static int AGENTDESCR = 1;
	final static int AGENTSUPPORTCONTACT = 3;
	final static int AGENTLOCATION = 4;
	final static int AGENTAVAILMEMORY = 5;
	final static int AGENTPLATFORMNAME = 6;

	private final static int[]agentSystemOidRep = {1,3,6,1,4,1,2162,4,1};

	public static int[] getAgentSystemOidRep(){
		return agentSystemOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getAgentSystemOidRep();
	}
	public RemoteV3Initialiser agentName;

	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){
		int[] subidList = {1,3,4,5,6};
		return subidList;
	}

	AgentSystemInstrument instrument = null;

	public void setAgentSystemInstrument(AgentSystemInstrument instrument){
		this.instrument = instrument;
	}
	public AgentSystemRequestHandler(RemoteV3Initialiser agentRef){

		 agentName = agentRef;
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("AGENTDESCR",new Integer(1));
			mibVarHash.put("AGENTSUPPORTCONTACT",new Integer(3));
			mibVarHash.put("AGENTLOCATION",new Integer(4));
			mibVarHash.put("AGENTAVAILMEMORY",new Integer(5));
			mibVarHash.put("AGENTPLATFORMNAME",new Integer(6));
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

			if(oid.length != agentSystemOidRep.length + 2){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,agentSystemOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			Object toReturn  = null;
			switch(node.getSubId()){
				case AGENTDESCR:	  
					toReturn = instrument.getAgentDescr();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var0 = new SnmpString((String )toReturn);
					varb.setVariable(var0);
					break;

				case AGENTSUPPORTCONTACT:	  
					toReturn = instrument.getAgentSupportContact();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case AGENTLOCATION:	  
					toReturn = instrument.getAgentLocation();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var2 = new SnmpString((String )toReturn);
					varb.setVariable(var2);
					break;

				case AGENTAVAILMEMORY:	  
					toReturn = instrument.getAgentAvailMemory();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var3 = new SnmpString((String )toReturn);
					varb.setVariable(var3);
					break;

				case AGENTPLATFORMNAME:	  
					toReturn = instrument.getAgentPlatformName();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var4 = new SnmpString((String )toReturn);
					varb.setVariable(var4);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(agentSystemOidRep, node.getSubId()));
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

			if(oid.length != agentSystemOidRep.length + 2){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,agentSystemOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			// For adding trap varbinds ...
			Vector varbindVector = new Vector();

			SnmpVar var =  varb.getVariable();
			switch(node.getSubId()){
				case AGENTDESCR:	  
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String agentDescrStr = (String )var.getVarObject();
					instrument.setAgentDescr(agentDescrStr);
					break;

				case AGENTSUPPORTCONTACT:	  
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String agentSupportContactStr = (String )var.getVarObject();
					instrument.setAgentSupportContact(agentSupportContactStr);
					break;

				case AGENTLOCATION:	  
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String agentLocationStr = (String )var.getVarObject();
					instrument.setAgentLocation(agentLocationStr);
					//Send trap
					agentName.getRemoteV3InitialiserTrap().sendscalarNotifications(null);

					break;

				case AGENTAVAILMEMORY:	  
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String agentAvailMemoryStr = (String )var.getVarObject();
					instrument.setAgentAvailMemory(agentAvailMemoryStr);
					//Send trap
					agentName.getRemoteV3InitialiserTrap().sendscalarNotifications(null);

					break;

				case AGENTPLATFORMNAME:	  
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
			if(oid.length >= agentSystemOidRep.length + 2 ){
				// Get the next Node in the Sub Tree
				AgentUtil.throwNoNextObject();
			}

			node = node.getNearestLeafCell(oid);


			switch(node.getSubId()){
				case AGENTDESCR:	  
					toReturn = instrument.getAgentDescr();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var0 = new SnmpString((String )toReturn);
					varb.setVariable(var0);
					break;

				case AGENTSUPPORTCONTACT:	  
					toReturn = instrument.getAgentSupportContact();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case AGENTLOCATION:	  
					toReturn = instrument.getAgentLocation();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var2 = new SnmpString((String )toReturn);
					varb.setVariable(var2);
					break;

				case AGENTAVAILMEMORY:	  
					toReturn = instrument.getAgentAvailMemory();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var3 = new SnmpString((String )toReturn);
					varb.setVariable(var3);
					break;

				case AGENTPLATFORMNAME:	  
					toReturn = instrument.getAgentPlatformName();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var4 = new SnmpString((String )toReturn);
					varb.setVariable(var4);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(agentSystemOidRep, node.getSubId()));
	}

}
