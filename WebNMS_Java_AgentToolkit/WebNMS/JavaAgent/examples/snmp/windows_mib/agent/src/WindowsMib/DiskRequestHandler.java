/* $Id: DiskRequestHandler.java,v 1.3 2009/08/26 04:29:19 babji Exp $ */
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
 * disk group
 */

public class DiskRequestHandler extends SimpleRequestHandler{

	final static int TOTALFREESPACEINBYTES = 2;
	final static int TOTALSPACEINBYTES = 3;
	final static int TOTALOCCUPIEDSPACEINBYTES = 4;

	private final static int[]diskOidRep = {1,3,6,1,4,1,2162,2};

	public static int[] getDiskOidRep(){
		return diskOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getDiskOidRep();
	}
	public Windows_System_Mib agentName;

	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){
		int[] subidList = {2,3,4};
		return subidList;
	}

	DiskInstrument instrument = null;

	public void setDiskInstrument(DiskInstrument instrument){
		this.instrument = instrument;
	}
	public DiskRequestHandler(Windows_System_Mib agentRef){

		 agentName = agentRef;
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("TOTALFREESPACEINBYTES",new Integer(2));
			mibVarHash.put("TOTALSPACEINBYTES",new Integer(3));
			mibVarHash.put("TOTALOCCUPIEDSPACEINBYTES",new Integer(4));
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

			if(oid.length != diskOidRep.length + 2){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,diskOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			Object toReturn  = null;
			switch(node.getSubId()){
				case TOTALFREESPACEINBYTES:
					toReturn = instrument.getTotalFreeSpaceInBytes();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var1 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var1);
					break;

				case TOTALSPACEINBYTES:
					toReturn = instrument.getTotalSpaceInBytes();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var2 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var2);
					break;

				case TOTALOCCUPIEDSPACEINBYTES:
					toReturn = instrument.getTotalOccupiedSpaceInBytes();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var3 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var3);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(diskOidRep, node.getSubId()));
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

			if(oid.length != diskOidRep.length + 2){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,diskOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			// For adding trap varbinds ...
			Vector varbindVector = new Vector();

			SnmpVar var =  varb.getVariable();
			switch(node.getSubId()){
				case TOTALFREESPACEINBYTES:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TOTALSPACEINBYTES:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TOTALOCCUPIEDSPACEINBYTES:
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
			if(oid.length >= diskOidRep.length + 2 ){
				// Get the next Node in the Sub Tree
				AgentUtil.throwNoNextObject();
			}

			node = node.getNearestLeafCell(oid);


			switch(node.getSubId()){
				case TOTALFREESPACEINBYTES:
					toReturn = instrument.getTotalFreeSpaceInBytes();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var1 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var1);
					break;

				case TOTALSPACEINBYTES:
					toReturn = instrument.getTotalSpaceInBytes();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var2 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var2);
					break;

				case TOTALOCCUPIEDSPACEINBYTES:
					toReturn = instrument.getTotalOccupiedSpaceInBytes();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var3 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var3);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(diskOidRep, node.getSubId()));
	}

}
