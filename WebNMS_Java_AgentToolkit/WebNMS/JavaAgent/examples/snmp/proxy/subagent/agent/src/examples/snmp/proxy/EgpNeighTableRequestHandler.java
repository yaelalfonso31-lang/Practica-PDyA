/* $Id: EgpNeighTableRequestHandler.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
import com.adventnet.snmp.snmp2.SnmpCounter;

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
 * egpNeighTable group
 */

public class EgpNeighTableRequestHandler extends BaseTableRequestHandler{

	final static int EGPNEIGHSTATE = 1;
	final static int EGPNEIGHADDR = 2;
	final static int EGPNEIGHAS = 3;
	final static int EGPNEIGHINMSGS = 4;
	final static int EGPNEIGHINERRS = 5;
	final static int EGPNEIGHOUTMSGS = 6;
	final static int EGPNEIGHOUTERRS = 7;
	final static int EGPNEIGHINERRMSGS = 8;
	final static int EGPNEIGHOUTERRMSGS = 9;
	final static int EGPNEIGHSTATEUPS = 10;
	final static int EGPNEIGHSTATEDOWNS = 11;
	final static int EGPNEIGHINTERVALHELLO = 12;
	final static int EGPNEIGHINTERVALPOLL = 13;
	final static int EGPNEIGHMODE = 14;
	final static int EGPNEIGHEVENTTRIGGER = 15;


	private final static int[]egpNeighTableOidRep = {1,3,6,1,2,1,8,5,1};

	public static int[] getEgpNeighTableOidRep(){
		return egpNeighTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getEgpNeighTableOidRep();
	}
	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
		return subidList;
	}


	public EgpNeighTableRequestHandler(SubAgent agentRef){

		tModelComplete =  new AgentTableModel();
		agentName = agentRef;

		EgpNeighTableXMLToVector xmlToVector = new EgpNeighTableXMLToVector(SubAgent.agentDir + File.separator + "xmlFiles" + File.separator +  "RFC1213-MIB", "EgpNeighTable.xml", agentName);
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
			mibVarHash.put("EGPNEIGHSTATE",new Integer(1));
			mibVarHash.put("EGPNEIGHADDR",new Integer(2));
			mibVarHash.put("EGPNEIGHAS",new Integer(3));
			mibVarHash.put("EGPNEIGHINMSGS",new Integer(4));
			mibVarHash.put("EGPNEIGHINERRS",new Integer(5));
			mibVarHash.put("EGPNEIGHOUTMSGS",new Integer(6));
			mibVarHash.put("EGPNEIGHOUTERRS",new Integer(7));
			mibVarHash.put("EGPNEIGHINERRMSGS",new Integer(8));
			mibVarHash.put("EGPNEIGHOUTERRMSGS",new Integer(9));
			mibVarHash.put("EGPNEIGHSTATEUPS",new Integer(10));
			mibVarHash.put("EGPNEIGHSTATEDOWNS",new Integer(11));
			mibVarHash.put("EGPNEIGHINTERVALHELLO",new Integer(12));
			mibVarHash.put("EGPNEIGHINTERVALPOLL",new Integer(13));
			mibVarHash.put("EGPNEIGHMODE",new Integer(14));
			mibVarHash.put("EGPNEIGHEVENTTRIGGER",new Integer(15));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		EgpNeighEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < egpNeighTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,egpNeighTableOidRep.length + 1);
		entry = (EgpNeighEntry )tModelComplete.get(inst);

		int req = oid[egpNeighTableOidRep.length];
		if(entry == null){
			// For Atomic SET handling
			varb.setVariable(new SnmpInt(REMOVE_ENTRY));
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		processGetRequest(varb,req,pe,entry);
		// Set the instance
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(egpNeighTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, EgpNeighEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			switch(req){
				case EGPNEIGHSTATE:
					toReturn = entry.getEgpNeighState();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var0 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var0);
					break;

				case EGPNEIGHADDR:
					toReturn = entry.getEgpNeighAddr();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpIpAddress var1 = new SnmpIpAddress((String )toReturn);
					varb.setVariable(var1);
					break;

				case EGPNEIGHAS:
					toReturn = entry.getEgpNeighAs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var2);
					break;

				case EGPNEIGHINMSGS:
					toReturn = entry.getEgpNeighInMsgs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var3 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var3);
					break;

				case EGPNEIGHINERRS:
					toReturn = entry.getEgpNeighInErrs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var4 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var4);
					break;

				case EGPNEIGHOUTMSGS:
					toReturn = entry.getEgpNeighOutMsgs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var5 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var5);
					break;

				case EGPNEIGHOUTERRS:
					toReturn = entry.getEgpNeighOutErrs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var6 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var6);
					break;

				case EGPNEIGHINERRMSGS:
					toReturn = entry.getEgpNeighInErrMsgs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var7 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var7);
					break;

				case EGPNEIGHOUTERRMSGS:
					toReturn = entry.getEgpNeighOutErrMsgs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var8 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var8);
					break;

				case EGPNEIGHSTATEUPS:
					toReturn = entry.getEgpNeighStateUps();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var9 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var9);
					break;

				case EGPNEIGHSTATEDOWNS:
					toReturn = entry.getEgpNeighStateDowns();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var10 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var10);
					break;

				case EGPNEIGHINTERVALHELLO:
					toReturn = entry.getEgpNeighIntervalHello();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var11 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var11);
					break;

				case EGPNEIGHINTERVALPOLL:
					toReturn = entry.getEgpNeighIntervalPoll();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var12 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var12);
					break;

				case EGPNEIGHMODE:
					toReturn = entry.getEgpNeighMode();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var13 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var13);
					break;

				case EGPNEIGHEVENTTRIGGER:
					toReturn = entry.getEgpNeighEventTrigger();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var14 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var14);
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
				= AgentUtil.getColumnarOid(egpNeighTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		EgpNeighEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < egpNeighTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,egpNeighTableOidRep.length + 1);
		entry = (EgpNeighEntry )tModelComplete.get(inst);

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
				entry =  agentName.getEgpNeighEntryInstance();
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
				case EGPNEIGHSTATE:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHADDR:
					AgentUtil.throwNotWritable(pe.getVersion());
				//Send trap
				agentName.getSubAgentTrap().sendegpNeighborLoss(null);

					break;

				case EGPNEIGHAS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHINMSGS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHINERRS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHOUTMSGS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHOUTERRS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHINERRMSGS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHOUTERRMSGS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHSTATEUPS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHSTATEDOWNS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHINTERVALHELLO:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHINTERVALPOLL:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHMODE:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case EGPNEIGHEVENTTRIGGER:

					// Setting the Index Column
					entry.setEgpNeighAddr((String )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer egpNeighEventTriggerStr = (Integer )var.getVarObject();
				entry.setEgpNeighEventTrigger(egpNeighEventTriggerStr);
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
		EgpNeighEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < egpNeighTableOidRep.length + 2){
			// Get the first Entry.
			entry = (EgpNeighEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,egpNeighTableOidRep.length + 1);
			entry = (EgpNeighEntry )tModelComplete.getNext(inst);
		}

		while(entry != null){
			try{
				processGetRequest(varb, node.getSubId(), pe, entry);
				return;
			}
			catch(AgentSnmpException ae){
				entry = (EgpNeighEntry )tModelComplete.getNextEntry(entry);
				continue;
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	private void remove(EgpNeighEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewEgpNeighEntry(
					Integer valueForEgpNeighState,
					String valueForEgpNeighAddr,
					Integer valueForEgpNeighAs,
					Long valueForEgpNeighInMsgs,
					Long valueForEgpNeighInErrs,
					Long valueForEgpNeighOutMsgs,
					Long valueForEgpNeighOutErrs,
					Long valueForEgpNeighInErrMsgs,
					Long valueForEgpNeighOutErrMsgs,
					Long valueForEgpNeighStateUps,
					Long valueForEgpNeighStateDowns,
					Integer valueForEgpNeighIntervalHello,
					Integer valueForEgpNeighIntervalPoll,
					Integer valueForEgpNeighMode,
					Integer valueForEgpNeighEventTrigger){

		String instString = createInstanceForEgpNeighEntry(
						valueForEgpNeighAddr);
		return createAndAddEgpNeighEntry(instString,
 					valueForEgpNeighState,
 					valueForEgpNeighAddr,
 					valueForEgpNeighAs,
 					valueForEgpNeighInMsgs,
 					valueForEgpNeighInErrs,
 					valueForEgpNeighOutMsgs,
 					valueForEgpNeighOutErrs,
 					valueForEgpNeighInErrMsgs,
 					valueForEgpNeighOutErrMsgs,
 					valueForEgpNeighStateUps,
 					valueForEgpNeighStateDowns,
 					valueForEgpNeighIntervalHello,
 					valueForEgpNeighIntervalPoll,
 					valueForEgpNeighMode,
 					valueForEgpNeighEventTrigger);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForEgpNeighEntry(
					String valueForEgpNeighAddr){

		int[] inst = null;
		int[] ins = null;
		ins = null;
		ins = utils.stringToIntegerArray(valueForEgpNeighAddr);
		ins = utils.addIntArrays(new int[]{ins.length}, ins);
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddEgpNeighEntry(String instString,
					Integer valueForEgpNeighState,
					String valueForEgpNeighAddr,
					Integer valueForEgpNeighAs,
					Long valueForEgpNeighInMsgs,
					Long valueForEgpNeighInErrs,
					Long valueForEgpNeighOutMsgs,
					Long valueForEgpNeighOutErrs,
					Long valueForEgpNeighInErrMsgs,
					Long valueForEgpNeighOutErrMsgs,
					Long valueForEgpNeighStateUps,
					Long valueForEgpNeighStateDowns,
					Integer valueForEgpNeighIntervalHello,
					Integer valueForEgpNeighIntervalPoll,
					Integer valueForEgpNeighMode,
					Integer valueForEgpNeighEventTrigger){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		EgpNeighEntry entry = agentName.getEgpNeighEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setEgpNeighState(valueForEgpNeighState);
			entry.setEgpNeighAddr(valueForEgpNeighAddr);
			entry.setEgpNeighAs(valueForEgpNeighAs);
			entry.setEgpNeighInMsgs(valueForEgpNeighInMsgs);
			entry.setEgpNeighInErrs(valueForEgpNeighInErrs);
			entry.setEgpNeighOutMsgs(valueForEgpNeighOutMsgs);
			entry.setEgpNeighOutErrs(valueForEgpNeighOutErrs);
			entry.setEgpNeighInErrMsgs(valueForEgpNeighInErrMsgs);
			entry.setEgpNeighOutErrMsgs(valueForEgpNeighOutErrMsgs);
			entry.setEgpNeighStateUps(valueForEgpNeighStateUps);
			entry.setEgpNeighStateDowns(valueForEgpNeighStateDowns);
			entry.setEgpNeighIntervalHello(valueForEgpNeighIntervalHello);
			entry.setEgpNeighIntervalPoll(valueForEgpNeighIntervalPoll);
			entry.setEgpNeighMode(valueForEgpNeighMode);
			entry.setEgpNeighEventTrigger(valueForEgpNeighEventTrigger);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
