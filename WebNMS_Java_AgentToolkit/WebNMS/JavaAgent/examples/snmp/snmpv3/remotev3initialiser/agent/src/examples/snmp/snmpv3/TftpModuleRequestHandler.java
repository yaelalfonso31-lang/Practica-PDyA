/* $Id: TftpModuleRequestHandler.java,v 1.3 2009/08/26 04:29:13 babji Exp $ */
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
 * tftpModule group
 */ 

public class TftpModuleRequestHandler extends SimpleRequestHandler{

	final static int TFTPSERVERNAME = 1;
	final static int TFTPSOURCEFILENAME = 2;
	final static int TFTPDESTFILENAME = 3;
	final static int TFTPREQUEST = 4;

	private final static int[]tftpModuleOidRep = {1,3,6,1,4,1,2162,1,2,2};

	public static int[] getTftpModuleOidRep(){
		return tftpModuleOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getTftpModuleOidRep();
	}
	public RemoteV3Initialiser agentName;

	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){
		int[] subidList = {1,2,3,4};
		return subidList;
	}

	TftpModuleInstrument instrument = null;

	public void setTftpModuleInstrument(TftpModuleInstrument instrument){
		this.instrument = instrument;
	}
	public TftpModuleRequestHandler(RemoteV3Initialiser agentRef){

		 agentName = agentRef;
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("TFTPSERVERNAME",new Integer(1));
			mibVarHash.put("TFTPSOURCEFILENAME",new Integer(2));
			mibVarHash.put("TFTPDESTFILENAME",new Integer(3));
			mibVarHash.put("TFTPREQUEST",new Integer(4));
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

			if(oid.length != tftpModuleOidRep.length + 2){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,tftpModuleOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			Object toReturn  = null;
			switch(node.getSubId()){
				case TFTPSERVERNAME:	  
					toReturn = instrument.getTftpServerName();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var0 = new SnmpString((String )toReturn);
					varb.setVariable(var0);
					break;

				case TFTPSOURCEFILENAME:	  
					toReturn = instrument.getTftpSourceFileName();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case TFTPDESTFILENAME:	  
					toReturn = instrument.getTftpDestFileName();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var2 = new SnmpString((String )toReturn);
					varb.setVariable(var2);
					break;

				case TFTPREQUEST:	  
					toReturn = instrument.getTftpRequest();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(tftpModuleOidRep, node.getSubId()));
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

			if(oid.length != tftpModuleOidRep.length + 2){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,tftpModuleOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			// For adding trap varbinds ...
			Vector varbindVector = new Vector();

			SnmpVar var =  varb.getVariable();
			switch(node.getSubId()){
				case TFTPSERVERNAME:	  
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String tftpServerNameStr = (String )var.getVarObject();
					instrument.setTftpServerName(tftpServerNameStr);
					break;

				case TFTPSOURCEFILENAME:	  
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String tftpSourceFileNameStr = (String )var.getVarObject();
					instrument.setTftpSourceFileName(tftpSourceFileNameStr);
					break;

				case TFTPDESTFILENAME:	  
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String tftpDestFileNameStr = (String )var.getVarObject();
					instrument.setTftpDestFileName(tftpDestFileNameStr);
					break;

				case TFTPREQUEST:	  
					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer tftpRequestStr = (Integer )var.getVarObject();
					instrument.setTftpRequest(tftpRequestStr);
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
			if(oid.length >= tftpModuleOidRep.length + 2 ){
				// Get the next Node in the Sub Tree
				AgentUtil.throwNoNextObject();
			}

			node = node.getNearestLeafCell(oid);


			switch(node.getSubId()){
				case TFTPSERVERNAME:	  
					toReturn = instrument.getTftpServerName();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var0 = new SnmpString((String )toReturn);
					varb.setVariable(var0);
					break;

				case TFTPSOURCEFILENAME:	  
					toReturn = instrument.getTftpSourceFileName();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case TFTPDESTFILENAME:	  
					toReturn = instrument.getTftpDestFileName();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var2 = new SnmpString((String )toReturn);
					varb.setVariable(var2);
					break;

				case TFTPREQUEST:	  
					toReturn = instrument.getTftpRequest();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(tftpModuleOidRep, node.getSubId()));
	}

}
