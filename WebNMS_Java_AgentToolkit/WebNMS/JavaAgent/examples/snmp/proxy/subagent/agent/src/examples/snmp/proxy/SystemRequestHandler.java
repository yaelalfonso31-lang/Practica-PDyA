/* $Id: SystemRequestHandler.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
import com.adventnet.snmp.snmp2.SnmpString;
import com.adventnet.snmp.snmp2.SnmpOID;
import com.adventnet.snmp.snmp2.SnmpTimeticks;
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
 * system group
 */ 

public class SystemRequestHandler extends SimpleRequestHandler{

	final static int SYSDESCR = 1;
	final static int SYSOBJECTID = 2;
	final static int SYSUPTIME = 3;
	final static int SYSCONTACT = 4;
	final static int SYSNAME = 5;
	final static int SYSLOCATION = 6;
	final static int SYSSERVICES = 7;

	private final static int[]systemOidRep = {1,3,6,1,2,1,1};

	public static int[] getSystemOidRep(){
		return systemOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getSystemOidRep();
	}
	public SubAgent agentName;

	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){
		int[] subidList = {1,2,3,4,5,6,7};
		return subidList;
	}

	SystemInstrument instrument = null;

	public void setSystemInstrument(SystemInstrument instrument){
		this.instrument = instrument;
	}
	public SystemRequestHandler(SubAgent agentRef){

		 agentName = agentRef;
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("SYSDESCR",new Integer(1));
			mibVarHash.put("SYSOBJECTID",new Integer(2));
			mibVarHash.put("SYSUPTIME",new Integer(3));
			mibVarHash.put("SYSCONTACT",new Integer(4));
			mibVarHash.put("SYSNAME",new Integer(5));
			mibVarHash.put("SYSLOCATION",new Integer(6));
			mibVarHash.put("SYSSERVICES",new Integer(7));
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

			if(oid.length != systemOidRep.length + 2){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,systemOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			Object toReturn  = null;
			switch(node.getSubId()){
				case SYSDESCR:	  
					toReturn = instrument.getSysDescr();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var0 = new SnmpString((String )toReturn);
					varb.setVariable(var0);
					break;

				case SYSOBJECTID:	  
					toReturn = instrument.getSysObjectID();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpOID var1 = new SnmpOID((String )toReturn);
					varb.setVariable(var1);
					break;

				case SYSUPTIME:	  
					toReturn = instrument.getSysUpTime();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpTimeticks var2 = new SnmpTimeticks(((Long )toReturn).longValue());
					varb.setVariable(var2);
					break;

				case SYSCONTACT:	  
					toReturn = instrument.getSysContact();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var3 = new SnmpString((String )toReturn);
					varb.setVariable(var3);
					break;

				case SYSNAME:	  
					toReturn = instrument.getSysName();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var4 = new SnmpString((String )toReturn);
					varb.setVariable(var4);
					break;

				case SYSLOCATION:	  
					toReturn = instrument.getSysLocation();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var5 = new SnmpString((String )toReturn);
					varb.setVariable(var5);
					break;

				case SYSSERVICES:	  
					toReturn = instrument.getSysServices();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var6 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var6);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(systemOidRep, node.getSubId()));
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

			if(oid.length != systemOidRep.length + 2){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,systemOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			// For adding trap varbinds ...
			Vector varbindVector = new Vector();

			SnmpVar var =  varb.getVariable();
			switch(node.getSubId()){
				case SYSDESCR:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SYSOBJECTID:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SYSUPTIME:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SYSCONTACT:	  
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String sysContactStr = (String )var.getVarObject();
					instrument.setSysContact(sysContactStr);
					break;

				case SYSNAME:	  
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String sysNameStr = (String )var.getVarObject();
					instrument.setSysName(sysNameStr);
					break;

				case SYSLOCATION:	  
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String sysLocationStr = (String )var.getVarObject();
					instrument.setSysLocation(sysLocationStr);
					break;

				case SYSSERVICES:	  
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
			if(oid.length >= systemOidRep.length + 2 ){
				// Get the next Node in the Sub Tree
				AgentUtil.throwNoNextObject();
			}

			node = node.getNearestLeafCell(oid);


			switch(node.getSubId()){
				case SYSDESCR:	  
					toReturn = instrument.getSysDescr();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var0 = new SnmpString((String )toReturn);
					varb.setVariable(var0);
					break;

				case SYSOBJECTID:	  
					toReturn = instrument.getSysObjectID();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpOID var1 = new SnmpOID((String )toReturn);
					varb.setVariable(var1);
					break;

				case SYSUPTIME:	  
					toReturn = instrument.getSysUpTime();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpTimeticks var2 = new SnmpTimeticks(((Long )toReturn).longValue());
					varb.setVariable(var2);
					break;

				case SYSCONTACT:	  
					toReturn = instrument.getSysContact();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var3 = new SnmpString((String )toReturn);
					varb.setVariable(var3);
					break;

				case SYSNAME:	  
					toReturn = instrument.getSysName();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var4 = new SnmpString((String )toReturn);
					varb.setVariable(var4);
					break;

				case SYSLOCATION:	  
					toReturn = instrument.getSysLocation();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					// Generating for other TC
					SnmpString var5 = new SnmpString((String )toReturn);
					varb.setVariable(var5);
					break;

				case SYSSERVICES:	  
					toReturn = instrument.getSysServices();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpInt var6 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var6);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(systemOidRep, node.getSubId()));
	}

}
