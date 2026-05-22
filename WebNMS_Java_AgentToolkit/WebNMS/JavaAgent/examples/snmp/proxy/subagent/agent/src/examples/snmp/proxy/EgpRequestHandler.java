/* $Id: EgpRequestHandler.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
import com.adventnet.snmp.snmp2.SnmpCounter;
import com.adventnet.snmp.snmp2.SnmpInt;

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
 * egp group
 */ 

public class EgpRequestHandler extends SimpleRequestHandler{

	final static int EGPINMSGS = 1;
	final static int EGPINERRORS = 2;
	final static int EGPOUTMSGS = 3;
	final static int EGPOUTERRORS = 4;
	final static int EGPAS = 6;

	private final static int[]egpOidRep = {1,3,6,1,2,1,8};

	public static int[] getEgpOidRep(){
		return egpOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getEgpOidRep();
	}
	public SubAgent agentName;

	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){
		int[] subidList = {1,2,3,4,6};
		return subidList;
	}

	EgpInstrument instrument = null;

	public void setEgpInstrument(EgpInstrument instrument){
		this.instrument = instrument;
	}
	public EgpRequestHandler(SubAgent agentRef){

		 agentName = agentRef;
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("EGPINMSGS",new Integer(1));
			mibVarHash.put("EGPINERRORS",new Integer(2));
			mibVarHash.put("EGPOUTMSGS",new Integer(3));
			mibVarHash.put("EGPOUTERRORS",new Integer(4));
			mibVarHash.put("EGPAS",new Integer(6));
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

			if(oid.length != egpOidRep.length + 2){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,egpOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			Object toReturn  = null;
			switch(node.getSubId()){
				case EGPINMSGS:	  
					toReturn = instrument.getEgpInMsgs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var0 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var0);
					break;

				case EGPINERRORS:	  
					toReturn = instrument.getEgpInErrors();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var1 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var1);
					break;

				case EGPOUTMSGS:	  
					toReturn = instrument.getEgpOutMsgs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var2 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var2);
					break;

				case EGPOUTERRORS:	  
					toReturn = instrument.getEgpOutErrors();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var3 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var3);
					break;

				case EGPAS:	  
					toReturn = instrument.getEgpAs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var5 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var5);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(egpOidRep, node.getSubId()));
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

			if(oid.length != egpOidRep.length + 2){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,egpOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			// For adding trap varbinds ...
			Vector varbindVector = new Vector();

			SnmpVar var =  varb.getVariable();
			switch(node.getSubId()){
				case EGPINMSGS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPINERRORS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPOUTMSGS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPOUTERRORS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPAS:	  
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
			if(oid.length >= egpOidRep.length + 2 ){
				// Get the next Node in the Sub Tree
				AgentUtil.throwNoNextObject();
			}

			node = node.getNearestLeafCell(oid);


			switch(node.getSubId()){
				case EGPINMSGS:	  
					toReturn = instrument.getEgpInMsgs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var0 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var0);
					break;

				case EGPINERRORS:	  
					toReturn = instrument.getEgpInErrors();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var1 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var1);
					break;

				case EGPOUTMSGS:	  
					toReturn = instrument.getEgpOutMsgs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var2 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var2);
					break;

				case EGPOUTERRORS:	  
					toReturn = instrument.getEgpOutErrors();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var3 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var3);
					break;

				case EGPAS:	  
					toReturn = instrument.getEgpAs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpInt var5 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var5);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(egpOidRep, node.getSubId()));
	}

}
