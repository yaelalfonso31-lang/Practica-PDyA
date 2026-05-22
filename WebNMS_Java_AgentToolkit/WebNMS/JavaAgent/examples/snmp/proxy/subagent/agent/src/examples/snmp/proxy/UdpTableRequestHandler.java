/* $Id: UdpTableRequestHandler.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
import com.adventnet.snmp.snmp2.SnmpAPI;
import com.adventnet.snmp.snmp2.SnmpInt;
import com.adventnet.snmp.snmp2.SnmpNull;
import com.adventnet.snmp.snmp2.SnmpOID;
import com.adventnet.snmp.snmp2.SnmpVar;
import com.adventnet.snmp.snmp2.SnmpVarBind;
import com.adventnet.snmp.snmp2.SnmpIpAddress;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.AgentNode;
import com.adventnet.snmp.snmp2.agent.AgentSnmpException;
import com.adventnet.snmp.snmp2.agent.AgentUtil;
import com.adventnet.snmp.snmp2.agent.ChangeEvent;
import com.adventnet.snmp.snmp2.agent.VarBindRequestEvent;

// Agent Utility API Imports
import com.adventnet.utils.agent.AgentTableModel;
import com.adventnet.utils.agent.RowStatusHandlerInterface;
import com.adventnet.utils.agent.utils;
import com.adventnet.utilities.common.AgentException;

// Java Imports
import java.io.File;
import java.util.Hashtable;
import java.util.Vector;


/**
 * Handles all requests under
 * udpTable group
 */

public class UdpTableRequestHandler extends BaseTableRequestHandler{

	final static int UDPLOCALADDRESS = 1;
	final static int UDPLOCALPORT = 2;


	private final static int[]udpTableOidRep = {1,3,6,1,2,1,7,5,1};

	public static int[] getUdpTableOidRep(){
		return udpTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getUdpTableOidRep();
	}
	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2};
		return subidList;
	}


	public UdpTableRequestHandler(SubAgent agentRef){

		tModelComplete =  new AgentTableModel();
		agentName = agentRef;

		UdpTableXMLToVector xmlToVector = new UdpTableXMLToVector(SubAgent.agentDir + File.separator + "xmlFiles" + File.separator +  "RFC1213-MIB", "UdpTable.xml", agentName);
		try{
			xmlToVector.readFromFile();
		}catch(Exception e){
			//e.printStackTrace();
		}

		this.addUpdateListener(xmlToVector);
		xmlToVector.setTableRequestHandler(this);
		super.setWriteEachTime(false);
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("UDPLOCALADDRESS",new Integer(1));
			mibVarHash.put("UDPLOCALPORT",new Integer(2));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		UdpEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < udpTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,udpTableOidRep.length + 1);
		entry = (UdpEntry )tModelComplete.get(inst);

		int req = oid[udpTableOidRep.length];
		if(entry == null){
			// For Atomic SET handling
			varb.setVariable(new SnmpInt(REMOVE_ENTRY));
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		processGetRequest(varb,req,pe,entry);
		// Set the instance
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(udpTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, UdpEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			switch(req){
				case UDPLOCALADDRESS:
					toReturn = entry.getUdpLocalAddress();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpIpAddress var0 = new SnmpIpAddress((String )toReturn);
					varb.setVariable(var0);
					break;

				case UDPLOCALPORT:
					toReturn = entry.getUdpLocalPort();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var1 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var1);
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
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		SnmpOID oid1
				= AgentUtil.getColumnarOid(udpTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		UdpEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < udpTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,udpTableOidRep.length + 1);
		entry = (UdpEntry )tModelComplete.get(inst);

		boolean newEntry = false;
		try{
			SnmpVar var =  varb.getVariable();

			// For Atomic SET handling
			if(var instanceof SnmpInt)
			{
				Integer value = (Integer )var.getVarObject();
				if(value.intValue() == REMOVE_ENTRY)
				{
					if(entry != null && pe.isRollback() && atomicTable.get(entry) != null && pe.isRemoveEntry()){
						remove(entry);
						atomicTable.remove(entry);
						return;
					}
				}
			}

			SnmpVar[] indexVar = new SnmpVar[2];
			byte[] type = {
				SnmpAPI.IPADDRESS,
				SnmpAPI.INTEGER
			};

			// Resolving the Index
			indexVar = AgentUtil.resolveIndex(inst, type);
			if(indexVar == null){
				AgentUtil.throwWrongValue(pe.getVersion());

			}
			if(entry == null){
				entry =  agentName.getUdpEntryInstance();
				entry.setAgentRef(agentName);
				entry.setInstanceOID(inst);
				tModelComplete.addRow(entry);
				if(!pe.isRollback())
				{
					atomicTable = new Hashtable();
					atomicTable.put(entry, new Object());
				}
				newEntry = true;
			}
			int req = node.getSubId();
			switch(req){
				case UDPLOCALADDRESS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case UDPLOCALPORT:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				default:
					AgentUtil.throwNoCreation(pe.getVersion());
			} //end of switch
		}catch(Exception exp){

			if(newEntry){
				remove(entry);
			}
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
			AgentUtil.throwGenErr();
		}
	}


	protected void processGetNextRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{
		UdpEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < udpTableOidRep.length + 2){
			// Get the first Entry.
			entry = (UdpEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,udpTableOidRep.length + 1);
			entry = (UdpEntry )tModelComplete.getNext(inst);
		}

		while(entry != null){
			try{
				processGetRequest(varb, node.getSubId(), pe, entry);
				return;
			}
			catch(AgentSnmpException ae){
				entry = (UdpEntry )tModelComplete.getNextEntry(entry);
				continue;
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	private void remove(UdpEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewUdpEntry(
					String valueForUdpLocalAddress,
					Integer valueForUdpLocalPort){

		String instString = createInstanceForUdpEntry(
						valueForUdpLocalAddress,
						valueForUdpLocalPort);
		return createAndAddUdpEntry(instString,
 					valueForUdpLocalAddress,
 					valueForUdpLocalPort);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForUdpEntry(
					String valueForUdpLocalAddress,
					Integer valueForUdpLocalPort){

		int[] inst = null;
		int[] ins = null;
		ins = null;
		ins = utils.stringToIntegerArray(valueForUdpLocalAddress);
		ins = utils.addIntArrays(new int[]{ins.length}, ins);
		inst = utils.addIntArrays(inst, ins);
		int insInt = valueForUdpLocalPort.intValue();
		ins = new int[]{insInt};
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddUdpEntry(String instString,
					String valueForUdpLocalAddress,
					Integer valueForUdpLocalPort){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		UdpEntry entry = agentName.getUdpEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setUdpLocalAddress(valueForUdpLocalAddress);
			entry.setUdpLocalPort(valueForUdpLocalPort);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
