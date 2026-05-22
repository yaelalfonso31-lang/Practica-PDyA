/* $Id: ProcessTableRequestHandler.java,v 1.3 2009/08/26 04:29:19 babji Exp $ */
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
import com.adventnet.snmp.snmp2.SnmpAPI;
import com.adventnet.snmp.snmp2.SnmpInt;
import com.adventnet.snmp.snmp2.SnmpNull;
import com.adventnet.snmp.snmp2.SnmpOID;
import com.adventnet.snmp.snmp2.SnmpVar;
import com.adventnet.snmp.snmp2.SnmpVarBind;
import com.adventnet.snmp.snmp2.SnmpString;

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
 * processTable group
 */

public class ProcessTableRequestHandler extends WinNative{

	final static int PROCESSID = 1;
	final static int PROCESSMODULENAME = 2;
	final static int PROCESSPRIORITY = 3;
	final static int PROCESSBASEPRIORITY = 4;
	final static int PROCESSNUMOFTHREADS = 5;
	final static int PROCESSAPPTYPE = 6;
	final static int PROCESSFULLPATH = 7;
	final static int PROCESSKILL = 8;


	private final static int[]processTableOidRep = {1,3,6,1,4,1,2162,3,1,1};

	public static int[] getProcessTableOidRep(){
		return processTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getProcessTableOidRep();
	}
	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2,3,4,5,6,7,8};
		return subidList;
	}


	public ProcessTableRequestHandler(Windows_System_Mib agentRef){

		tModelComplete =  new AgentTableModel();
		agentName = agentRef;

		/* User code starts here */

		ProcessThread st = new ProcessThread("process",this);
		st.start();

		/* User code ends here */

		ProcessTableXMLToVector xmlToVector = new ProcessTableXMLToVector(Windows_System_Mib.agentDir + File.separator + "xmlFiles" + File.separator +  "Windows-System-Mib", "ProcessTable.xml", agentName);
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
			mibVarHash.put("PROCESSID",new Integer(1));
			mibVarHash.put("PROCESSMODULENAME",new Integer(2));
			mibVarHash.put("PROCESSPRIORITY",new Integer(3));
			mibVarHash.put("PROCESSBASEPRIORITY",new Integer(4));
			mibVarHash.put("PROCESSNUMOFTHREADS",new Integer(5));
			mibVarHash.put("PROCESSAPPTYPE",new Integer(6));
			mibVarHash.put("PROCESSFULLPATH",new Integer(7));
			mibVarHash.put("PROCESSKILL",new Integer(8));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		ProcessEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < processTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,processTableOidRep.length + 1);
		entry = (ProcessEntry )tModelComplete.get(inst);

		int req = oid[processTableOidRep.length];
		if(entry == null){
			// For Atomic SET handling
			varb.setVariable(new SnmpInt(REMOVE_ENTRY));
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		processGetRequest(varb,req,pe,entry);
		// Set the instance
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(processTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, ProcessEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			switch(req){
				case PROCESSID:
					toReturn = entry.getProcessID();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var0 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var0);
					break;

				case PROCESSMODULENAME:
					toReturn = entry.getProcessModuleName();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case PROCESSPRIORITY:
					toReturn = entry.getProcessPriority();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var2);
					break;

				case PROCESSBASEPRIORITY:
					toReturn = entry.getProcessBasePriority();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var3);
					break;

				case PROCESSNUMOFTHREADS:
					toReturn = entry.getProcessNumOfThreads();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var4 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var4);
					break;

				case PROCESSAPPTYPE:
					toReturn = entry.getProcessAppType();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var5 = new SnmpString((String )toReturn);
					varb.setVariable(var5);
					break;

				case PROCESSFULLPATH:
					toReturn = entry.getProcessFullPath();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var6 = new SnmpString((String )toReturn);
					varb.setVariable(var6);
					break;

				case PROCESSKILL:
					toReturn = entry.getProcessKill();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var7 = new SnmpInt(((Integer )toReturn).intValue());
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
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		SnmpOID oid1
				= AgentUtil.getColumnarOid(processTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		ProcessEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < processTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,processTableOidRep.length + 1);
		entry = (ProcessEntry )tModelComplete.get(inst);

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
				SnmpAPI.INTEGER
			};

			// Resolving the Index
			indexVar = AgentUtil.resolveIndex(inst, type);
			if(indexVar == null){
				AgentUtil.throwWrongValue(pe.getVersion());

			}
			if(entry == null){
				entry =  agentName.getProcessEntryInstance();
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
				case PROCESSID:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case PROCESSMODULENAME:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case PROCESSPRIORITY:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case PROCESSBASEPRIORITY:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case PROCESSNUMOFTHREADS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case PROCESSAPPTYPE:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case PROCESSFULLPATH:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case PROCESSKILL:

					// Setting the Index Column
					entry.setProcessID((Integer )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer processKillStr = (Integer )var.getVarObject();
				entry.setProcessKill(processKillStr);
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
		ProcessEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < processTableOidRep.length + 2){
			// Get the first Entry.
			entry = (ProcessEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,processTableOidRep.length + 1);
			entry = (ProcessEntry )tModelComplete.getNext(inst);
		}

		while(entry != null){
			try{
				processGetRequest(varb, node.getSubId(), pe, entry);
				return;
			}
			catch(AgentSnmpException ae){
				entry = (ProcessEntry )tModelComplete.getNextEntry(entry);
				continue;
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	private void remove(ProcessEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewProcessEntry(
					Integer valueForProcessID,
					String valueForProcessModuleName,
					Integer valueForProcessPriority,
					Integer valueForProcessBasePriority,
					Integer valueForProcessNumOfThreads,
					String valueForProcessAppType,
					String valueForProcessFullPath,
					Integer valueForProcessKill){

		String instString = createInstanceForProcessEntry(
						valueForProcessID);
		return createAndAddProcessEntry(instString,
 					valueForProcessID,
 					valueForProcessModuleName,
 					valueForProcessPriority,
 					valueForProcessBasePriority,
 					valueForProcessNumOfThreads,
 					valueForProcessAppType,
 					valueForProcessFullPath,
 					valueForProcessKill);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForProcessEntry(
					Integer valueForProcessID){

		int[] inst = null;
		int[] ins = null;
		int insInt = valueForProcessID.intValue();
		ins = new int[]{insInt};
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddProcessEntry(String instString,
					Integer valueForProcessID,
					String valueForProcessModuleName,
					Integer valueForProcessPriority,
					Integer valueForProcessBasePriority,
					Integer valueForProcessNumOfThreads,
					String valueForProcessAppType,
					String valueForProcessFullPath,
					Integer valueForProcessKill){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		ProcessEntry entry = agentName.getProcessEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setProcessID(valueForProcessID);
			entry.setProcessModuleName(valueForProcessModuleName);
			entry.setProcessPriority(valueForProcessPriority);
			entry.setProcessBasePriority(valueForProcessBasePriority);
			entry.setProcessNumOfThreads(valueForProcessNumOfThreads);
			entry.setProcessAppType(valueForProcessAppType);
			entry.setProcessFullPath(valueForProcessFullPath);
			entry.setProcessKill(valueForProcessKill);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

	/* User code starts here */

	public synchronized void setAgentTableModel(AgentTableModel tModel){

		utils.println("Calling setAgentTableModel() ");
		this.tModelComplete = tModel ;
	}
	/* User code ends here */

}
