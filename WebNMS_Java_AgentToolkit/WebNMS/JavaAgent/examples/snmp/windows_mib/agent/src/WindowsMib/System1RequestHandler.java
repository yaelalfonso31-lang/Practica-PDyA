/* $Id: System1RequestHandler.java,v 1.3 2009/08/26 04:29:19 babji Exp $ */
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
package WindowsMib;

// SNMP API Imports
import com.adventnet.snmp.snmp2.SnmpVar;
import com.adventnet.snmp.snmp2.SnmpVarBind;
import com.adventnet.snmp.snmp2.SnmpString;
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
 * system1 group
 */

public class System1RequestHandler extends SimpleRequestHandler{

	final static int USERNAME = 1;
	final static int COMPUTERNAME = 2;
	final static int NUMOFPROCESSORS = 3;
	final static int PROCESSORTYPE = 4;
	final static int OS = 5;
	final static int VARIABLEREFERCE = 6;
	final static int SYSDATE = 7;
	final static int SYSTIME = 8;

	private final static int[]system1OidRep = {1,3,6,1,4,1,2162,1};

	public static int[] getSystem1OidRep(){
		return system1OidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getSystem1OidRep();
	}
	public Windows_System_Mib agentName;

	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){
		int[] subidList = {1,2,3,4,5,6,7,8};
		return subidList;
	}

	System1Instrument instrument = null;

	public void setSystem1Instrument(System1Instrument instrument){
		this.instrument = instrument;
	}
	public System1RequestHandler(Windows_System_Mib agentRef){

		 agentName = agentRef;
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("USERNAME",new Integer(1));
			mibVarHash.put("COMPUTERNAME",new Integer(2));
			mibVarHash.put("NUMOFPROCESSORS",new Integer(3));
			mibVarHash.put("PROCESSORTYPE",new Integer(4));
			mibVarHash.put("OS",new Integer(5));
			mibVarHash.put("VARIABLEREFERCE",new Integer(6));
			mibVarHash.put("SYSDATE",new Integer(7));
			mibVarHash.put("SYSTIME",new Integer(8));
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

			if(oid.length != system1OidRep.length + 2){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,system1OidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			Object toReturn  = null;
			switch(node.getSubId()){
				case USERNAME:
					toReturn = instrument.getUserName();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var0 = new SnmpString((String )toReturn);
					varb.setVariable(var0);
					break;

				case COMPUTERNAME:
					toReturn = instrument.getComputerName();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case NUMOFPROCESSORS:
					toReturn = instrument.getNumOfProcessors();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var2);
					break;

				case PROCESSORTYPE:
					toReturn = instrument.getProcessorType();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var3 = new SnmpString((String )toReturn);
					varb.setVariable(var3);
					break;

				case OS:
					toReturn = instrument.getOS();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var4 = new SnmpString((String )toReturn);
					varb.setVariable(var4);
					break;

				case VARIABLEREFERCE:
					toReturn = instrument.getVariableReferce();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var5 = new SnmpString((String )toReturn);
					varb.setVariable(var5);
					break;

				case SYSDATE:
					toReturn = instrument.getSysDate();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var6 = new SnmpString((String )toReturn);
					varb.setVariable(var6);
					break;

				case SYSTIME:
					toReturn = instrument.getSysTime();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var7 = new SnmpString((String )toReturn);
					varb.setVariable(var7);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(system1OidRep, node.getSubId()));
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

			if(oid.length != system1OidRep.length + 2){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,system1OidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			// For adding trap varbinds ...
			Vector varbindVector = new Vector();

			SnmpVar var =  varb.getVariable();
			switch(node.getSubId()){
				case USERNAME:
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String userNameStr = (String )var.getVarObject();
					instrument.setUserName(userNameStr);
					break;

				case COMPUTERNAME:
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String computerNameStr = (String )var.getVarObject();
					instrument.setComputerName(computerNameStr);
					break;

				case NUMOFPROCESSORS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case PROCESSORTYPE:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case OS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case VARIABLEREFERCE:
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String variableReferceStr = (String )var.getVarObject();
					instrument.setVariableReferce(variableReferceStr);
					break;

				case SYSDATE:
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String sysDateStr = (String )var.getVarObject();
					instrument.setSysDate(sysDateStr);
					break;

				case SYSTIME:
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String sysTimeStr = (String )var.getVarObject();
					instrument.setSysTime(sysTimeStr);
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
			if(oid.length >= system1OidRep.length + 2 ){
				// Get the next Node in the Sub Tree
				AgentUtil.throwNoNextObject();
			}

			node = node.getNearestLeafCell(oid);


			switch(node.getSubId()){
				case USERNAME:
					toReturn = instrument.getUserName();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var0 = new SnmpString((String )toReturn);
					varb.setVariable(var0);
					break;

				case COMPUTERNAME:
					toReturn = instrument.getComputerName();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case NUMOFPROCESSORS:
					toReturn = instrument.getNumOfProcessors();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var2);
					break;

				case PROCESSORTYPE:
					toReturn = instrument.getProcessorType();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var3 = new SnmpString((String )toReturn);
					varb.setVariable(var3);
					break;

				case OS:
					toReturn = instrument.getOS();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var4 = new SnmpString((String )toReturn);
					varb.setVariable(var4);
					break;

				case VARIABLEREFERCE:
					toReturn = instrument.getVariableReferce();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var5 = new SnmpString((String )toReturn);
					varb.setVariable(var5);
					break;

				case SYSDATE:
					toReturn = instrument.getSysDate();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var6 = new SnmpString((String )toReturn);
					varb.setVariable(var6);
					break;

				case SYSTIME:
					toReturn = instrument.getSysTime();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var7 = new SnmpString((String )toReturn);
					varb.setVariable(var7);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(system1OidRep, node.getSubId()));
	}

}
