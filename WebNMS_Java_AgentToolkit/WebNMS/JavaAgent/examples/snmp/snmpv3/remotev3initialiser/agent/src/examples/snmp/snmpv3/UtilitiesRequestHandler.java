/* $Id: UtilitiesRequestHandler.java,v 1.3 2009/08/26 04:29:13 babji Exp $ */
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
 * utilities group
 */ 

public class UtilitiesRequestHandler extends SimpleRequestHandler{

	final static int AGENTDATE = 1;
	final static int AGENTNETSTAT = 2;
	final static int AGENTPING = 3;

	private final static int[]utilitiesOidRep = {1,3,6,1,4,1,2162,4,6};

	public static int[] getUtilitiesOidRep(){
		return utilitiesOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getUtilitiesOidRep();
	}
	public RemoteV3Initialiser agentName;

	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){
		int[] subidList = {1,2,3};
		return subidList;
	}

	UtilitiesInstrument instrument = null;

	public void setUtilitiesInstrument(UtilitiesInstrument instrument){
		this.instrument = instrument;
	}
	public UtilitiesRequestHandler(RemoteV3Initialiser agentRef){

		 agentName = agentRef;
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("AGENTDATE",new Integer(1));
			mibVarHash.put("AGENTNETSTAT",new Integer(2));
			mibVarHash.put("AGENTPING",new Integer(3));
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

			if(oid.length != utilitiesOidRep.length + 2){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,utilitiesOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			Object toReturn  = null;
			switch(node.getSubId()){
				case AGENTDATE:	  
					toReturn = instrument.getAgentDate();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var0 = new SnmpString((String )toReturn);
					varb.setVariable(var0);
					break;

				case AGENTNETSTAT:	  
					toReturn = instrument.getAgentNetstat();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case AGENTPING:	  
					toReturn = instrument.getAgentPing();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var2 = new SnmpString((String )toReturn);
					varb.setVariable(var2);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(utilitiesOidRep, node.getSubId()));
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

			if(oid.length != utilitiesOidRep.length + 2){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,utilitiesOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			// For adding trap varbinds ...
			Vector varbindVector = new Vector();

			SnmpVar var =  varb.getVariable();
			switch(node.getSubId()){
				case AGENTDATE:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case AGENTNETSTAT:	  
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String agentNetstatStr = (String )var.getVarObject();
					instrument.setAgentNetstat(agentNetstatStr);
					//Send trap
					agentName.getRemoteV3InitialiserTrap().sendscalarNotifications(null);

					break;

				case AGENTPING:	  
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String agentPingStr = (String )var.getVarObject();
					instrument.setAgentPing(agentPingStr);
					//Send trap
					agentName.getRemoteV3InitialiserTrap().sendscalarNotifications(null);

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
			if(oid.length >= utilitiesOidRep.length + 2 ){
				// Get the next Node in the Sub Tree
				AgentUtil.throwNoNextObject();
			}

			node = node.getNearestLeafCell(oid);


			switch(node.getSubId()){
				case AGENTDATE:	  
					toReturn = instrument.getAgentDate();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var0 = new SnmpString((String )toReturn);
					varb.setVariable(var0);
					break;

				case AGENTNETSTAT:	  
					toReturn = instrument.getAgentNetstat();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case AGENTPING:	  
					toReturn = instrument.getAgentPing();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var2 = new SnmpString((String )toReturn);
					varb.setVariable(var2);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(utilitiesOidRep, node.getSubId()));
	}

}
