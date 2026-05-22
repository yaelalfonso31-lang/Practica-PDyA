/* $Id: TcpConnTableRequestHandler.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
 * tcpConnTable group
 */

public class TcpConnTableRequestHandler extends BaseTableRequestHandler{

	final static int TCPCONNSTATE = 1;
	final static int TCPCONNLOCALADDRESS = 2;
	final static int TCPCONNLOCALPORT = 3;
	final static int TCPCONNREMADDRESS = 4;
	final static int TCPCONNREMPORT = 5;


	private final static int[]tcpConnTableOidRep = {1,3,6,1,2,1,6,13,1};

	public static int[] getTcpConnTableOidRep(){
		return tcpConnTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getTcpConnTableOidRep();
	}
	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2,3,4,5};
		return subidList;
	}


	public TcpConnTableRequestHandler(SubAgent agentRef){

		tModelComplete =  new AgentTableModel();
		agentName = agentRef;

		TcpConnTableXMLToVector xmlToVector = new TcpConnTableXMLToVector(SubAgent.agentDir + File.separator + "xmlFiles" + File.separator +  "RFC1213-MIB", "TcpConnTable.xml", agentName);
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
			mibVarHash.put("TCPCONNSTATE",new Integer(1));
			mibVarHash.put("TCPCONNLOCALADDRESS",new Integer(2));
			mibVarHash.put("TCPCONNLOCALPORT",new Integer(3));
			mibVarHash.put("TCPCONNREMADDRESS",new Integer(4));
			mibVarHash.put("TCPCONNREMPORT",new Integer(5));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		TcpConnEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < tcpConnTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,tcpConnTableOidRep.length + 1);
		entry = (TcpConnEntry )tModelComplete.get(inst);

		int req = oid[tcpConnTableOidRep.length];
		if(entry == null){
			// For Atomic SET handling
			varb.setVariable(new SnmpInt(REMOVE_ENTRY));
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		processGetRequest(varb,req,pe,entry);
		// Set the instance
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(tcpConnTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, TcpConnEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			switch(req){
				case TCPCONNSTATE:
					toReturn = entry.getTcpConnState();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var0 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var0);
					break;

				case TCPCONNLOCALADDRESS:
					toReturn = entry.getTcpConnLocalAddress();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpIpAddress var1 = new SnmpIpAddress((String )toReturn);
					varb.setVariable(var1);
					break;

				case TCPCONNLOCALPORT:
					toReturn = entry.getTcpConnLocalPort();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var2);
					break;

				case TCPCONNREMADDRESS:
					toReturn = entry.getTcpConnRemAddress();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpIpAddress var3 = new SnmpIpAddress((String )toReturn);
					varb.setVariable(var3);
					break;

				case TCPCONNREMPORT:
					toReturn = entry.getTcpConnRemPort();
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
				= AgentUtil.getColumnarOid(tcpConnTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		TcpConnEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < tcpConnTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,tcpConnTableOidRep.length + 1);
		entry = (TcpConnEntry )tModelComplete.get(inst);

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

			SnmpVar[] indexVar = new SnmpVar[4];
			byte[] type = {
				SnmpAPI.IPADDRESS,
				SnmpAPI.INTEGER,
				SnmpAPI.IPADDRESS,
				SnmpAPI.INTEGER
			};

			// Resolving the Index
			indexVar = AgentUtil.resolveIndex(inst, type);
			if(indexVar == null){
				AgentUtil.throwWrongValue(pe.getVersion());

			}
			if(entry == null){
				entry =  agentName.getTcpConnEntryInstance();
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
				case TCPCONNSTATE:

					// Setting the Index Column
					entry.setTcpConnLocalAddress((String )indexVar[0].getVarObject());
					// Setting the Index Column
					entry.setTcpConnLocalPort((Integer )indexVar[1].getVarObject());
					// Setting the Index Column
					entry.setTcpConnRemAddress((String )indexVar[2].getVarObject());
					// Setting the Index Column
					entry.setTcpConnRemPort((Integer )indexVar[3].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer tcpConnStateStr = (Integer )var.getVarObject();
				entry.setTcpConnState(tcpConnStateStr);
					break;

				case TCPCONNLOCALADDRESS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPCONNLOCALPORT:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPCONNREMADDRESS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPCONNREMPORT:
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
		TcpConnEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < tcpConnTableOidRep.length + 2){
			// Get the first Entry.
			entry = (TcpConnEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,tcpConnTableOidRep.length + 1);
			entry = (TcpConnEntry )tModelComplete.getNext(inst);
		}

		while(entry != null){
			try{
				processGetRequest(varb, node.getSubId(), pe, entry);
				return;
			}
			catch(AgentSnmpException ae){
				entry = (TcpConnEntry )tModelComplete.getNextEntry(entry);
				continue;
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	private void remove(TcpConnEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewTcpConnEntry(
					Integer valueForTcpConnState,
					String valueForTcpConnLocalAddress,
					Integer valueForTcpConnLocalPort,
					String valueForTcpConnRemAddress,
					Integer valueForTcpConnRemPort){

		String instString = createInstanceForTcpConnEntry(
						valueForTcpConnLocalAddress,
						valueForTcpConnLocalPort,
						valueForTcpConnRemAddress,
						valueForTcpConnRemPort);
		return createAndAddTcpConnEntry(instString,
 					valueForTcpConnState,
 					valueForTcpConnLocalAddress,
 					valueForTcpConnLocalPort,
 					valueForTcpConnRemAddress,
 					valueForTcpConnRemPort);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForTcpConnEntry(
					String valueForTcpConnLocalAddress,
					Integer valueForTcpConnLocalPort,
					String valueForTcpConnRemAddress,
					Integer valueForTcpConnRemPort){

		int[] inst = null;
		int[] ins = null;
		ins = null;
		ins = utils.stringToIntegerArray(valueForTcpConnLocalAddress);
		ins = utils.addIntArrays(new int[]{ins.length}, ins);
		inst = utils.addIntArrays(inst, ins);
		int insInt = valueForTcpConnLocalPort.intValue();
		ins = new int[]{insInt};
		inst = utils.addIntArrays(inst, ins);
		ins = null;
		ins = utils.stringToIntegerArray(valueForTcpConnRemAddress);
		ins = utils.addIntArrays(new int[]{ins.length}, ins);
		inst = utils.addIntArrays(inst, ins);
		insInt = valueForTcpConnRemPort.intValue();
		ins = new int[]{insInt};
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddTcpConnEntry(String instString,
					Integer valueForTcpConnState,
					String valueForTcpConnLocalAddress,
					Integer valueForTcpConnLocalPort,
					String valueForTcpConnRemAddress,
					Integer valueForTcpConnRemPort){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		TcpConnEntry entry = agentName.getTcpConnEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setTcpConnState(valueForTcpConnState);
			entry.setTcpConnLocalAddress(valueForTcpConnLocalAddress);
			entry.setTcpConnLocalPort(valueForTcpConnLocalPort);
			entry.setTcpConnRemAddress(valueForTcpConnRemAddress);
			entry.setTcpConnRemPort(valueForTcpConnRemPort);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
