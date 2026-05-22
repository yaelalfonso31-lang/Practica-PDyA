/* $Id: IpAddrTableRequestHandler.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
 * ipAddrTable group
 */

public class IpAddrTableRequestHandler extends BaseTableRequestHandler{

	final static int IPADENTADDR = 1;
	final static int IPADENTIFINDEX = 2;
	final static int IPADENTNETMASK = 3;
	final static int IPADENTBCASTADDR = 4;
	final static int IPADENTREASMMAXSIZE = 5;


	private final static int[]ipAddrTableOidRep = {1,3,6,1,2,1,4,20,1};

	public static int[] getIpAddrTableOidRep(){
		return ipAddrTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getIpAddrTableOidRep();
	}
	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2,3,4,5};
		return subidList;
	}


	public IpAddrTableRequestHandler(SubAgent agentRef){

		tModelComplete =  new AgentTableModel();
		agentName = agentRef;

		IpAddrTableXMLToVector xmlToVector = new IpAddrTableXMLToVector(SubAgent.agentDir + File.separator + "xmlFiles" + File.separator +  "RFC1213-MIB", "IpAddrTable.xml", agentName);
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
			mibVarHash.put("IPADENTADDR",new Integer(1));
			mibVarHash.put("IPADENTIFINDEX",new Integer(2));
			mibVarHash.put("IPADENTNETMASK",new Integer(3));
			mibVarHash.put("IPADENTBCASTADDR",new Integer(4));
			mibVarHash.put("IPADENTREASMMAXSIZE",new Integer(5));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		IpAddrEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < ipAddrTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,ipAddrTableOidRep.length + 1);
		entry = (IpAddrEntry )tModelComplete.get(inst);

		int req = oid[ipAddrTableOidRep.length];
		if(entry == null){
			// For Atomic SET handling
			varb.setVariable(new SnmpInt(REMOVE_ENTRY));
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		processGetRequest(varb,req,pe,entry);
		// Set the instance
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(ipAddrTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, IpAddrEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			switch(req){
				case IPADENTADDR:
					toReturn = entry.getIpAdEntAddr();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpIpAddress var0 = new SnmpIpAddress((String )toReturn);
					varb.setVariable(var0);
					break;

				case IPADENTIFINDEX:
					toReturn = entry.getIpAdEntIfIndex();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var1 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var1);
					break;

				case IPADENTNETMASK:
					toReturn = entry.getIpAdEntNetMask();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpIpAddress var2 = new SnmpIpAddress((String )toReturn);
					varb.setVariable(var2);
					break;

				case IPADENTBCASTADDR:
					toReturn = entry.getIpAdEntBcastAddr();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var3);
					break;

				case IPADENTREASMMAXSIZE:
					toReturn = entry.getIpAdEntReasmMaxSize();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var4 = new SnmpInt(((Integer )toReturn).intValue());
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
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		SnmpOID oid1
				= AgentUtil.getColumnarOid(ipAddrTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		IpAddrEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < ipAddrTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,ipAddrTableOidRep.length + 1);
		entry = (IpAddrEntry )tModelComplete.get(inst);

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

			SnmpVar[] indexVar = new SnmpVar[1];
			byte[] type = {
				SnmpAPI.IPADDRESS
			};

			// Resolving the Index
			indexVar = AgentUtil.resolveIndex(inst, type);
			if(indexVar == null){
				AgentUtil.throwWrongValue(pe.getVersion());

			}
			if(entry == null){
				entry =  agentName.getIpAddrEntryInstance();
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
				case IPADENTADDR:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPADENTIFINDEX:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPADENTNETMASK:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPADENTBCASTADDR:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPADENTREASMMAXSIZE:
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
		IpAddrEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < ipAddrTableOidRep.length + 2){
			// Get the first Entry.
			entry = (IpAddrEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,ipAddrTableOidRep.length + 1);
			entry = (IpAddrEntry )tModelComplete.getNext(inst);
		}

		while(entry != null){
			try{
				processGetRequest(varb, node.getSubId(), pe, entry);
				return;
			}
			catch(AgentSnmpException ae){
				entry = (IpAddrEntry )tModelComplete.getNextEntry(entry);
				continue;
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	private void remove(IpAddrEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewIpAddrEntry(
					String valueForIpAdEntAddr,
					Integer valueForIpAdEntIfIndex,
					String valueForIpAdEntNetMask,
					Integer valueForIpAdEntBcastAddr,
					Integer valueForIpAdEntReasmMaxSize){

		String instString = createInstanceForIpAddrEntry(
						valueForIpAdEntAddr);
		return createAndAddIpAddrEntry(instString,
 					valueForIpAdEntAddr,
 					valueForIpAdEntIfIndex,
 					valueForIpAdEntNetMask,
 					valueForIpAdEntBcastAddr,
 					valueForIpAdEntReasmMaxSize);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForIpAddrEntry(
					String valueForIpAdEntAddr){

		int[] inst = null;
		int[] ins = null;
		ins = null;
		ins = utils.stringToIntegerArray(valueForIpAdEntAddr);
		ins = utils.addIntArrays(new int[]{ins.length}, ins);
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddIpAddrEntry(String instString,
					String valueForIpAdEntAddr,
					Integer valueForIpAdEntIfIndex,
					String valueForIpAdEntNetMask,
					Integer valueForIpAdEntBcastAddr,
					Integer valueForIpAdEntReasmMaxSize){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		IpAddrEntry entry = agentName.getIpAddrEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setIpAdEntAddr(valueForIpAdEntAddr);
			entry.setIpAdEntIfIndex(valueForIpAdEntIfIndex);
			entry.setIpAdEntNetMask(valueForIpAdEntNetMask);
			entry.setIpAdEntBcastAddr(valueForIpAdEntBcastAddr);
			entry.setIpAdEntReasmMaxSize(valueForIpAdEntReasmMaxSize);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
