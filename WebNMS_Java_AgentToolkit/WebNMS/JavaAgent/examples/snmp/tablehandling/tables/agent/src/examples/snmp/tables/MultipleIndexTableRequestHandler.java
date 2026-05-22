/* $Id: MultipleIndexTableRequestHandler.java,v 1.3 2009/08/26 04:29:15 babji Exp $ */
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
package examples.snmp.tables;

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
 * multipleIndexTable group
 */

public class MultipleIndexTableRequestHandler extends BaseTableRequestHandler{

	final static int MULINTINDEX = 1;
	final static int MULSTRINDEX = 2;
	final static int MULSTRCOLUMN = 3;
	final static int MULSTATUS = 4;
	final static int COLUMNCOUNT = 2;


	private final static int[]multipleIndexTableOidRep = {1,3,6,1,4,1,1,2,1};

	public static int[] getMultipleIndexTableOidRep(){
		return multipleIndexTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getMultipleIndexTableOidRep();
	}
	// For Atomic SET handling
	private Hashtable virtualEntries = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2,3,4};
		return subidList;
	}


	public MultipleIndexTableRequestHandler(TableExample agentRef){

		tModelComplete =  new AgentTableModel();
		virtualEntries = new Hashtable();
		agentName = agentRef;

		MultipleIndexTableXMLToVector xmlToVector = new MultipleIndexTableXMLToVector(TableExample.agentDir + File.separator + "xmlFiles" + File.separator +  "TABLE", "MultipleIndexTable.xml", agentName);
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
			mibVarHash.put("MULINTINDEX",new Integer(1));
			mibVarHash.put("MULSTRINDEX",new Integer(2));
			mibVarHash.put("MULSTRCOLUMN",new Integer(3));
			mibVarHash.put("MULSTATUS",new Integer(4));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		MultipleIndexEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < multipleIndexTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,multipleIndexTableOidRep.length + 1);
		entry = (MultipleIndexEntry )tModelComplete.get(inst);

		int req = oid[multipleIndexTableOidRep.length];
		if(entry == null){
			if(req == MULSTATUS){
				if(varb.getVariable().getType() == SnmpAPI.INTEGER){
					// This takes care of deleting the created entry when rollbacked.
					varb.setVariable(new SnmpInt(6));
				}
			}
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		else{
			if(req == MULSTATUS){
				SnmpVar var = varb.getVariable();
				if(var.getType() == SnmpAPI.INTEGER &&
							((Integer)var.getVarObject()).intValue() == DESTROY){
					// This takes care of deleting the created entry when rollbacked.
					varb.setVariable(new SnmpInt(VIRTUAL));
					return;
				}
			}
		}
		processGetRequest(varb,req,pe,entry);
		// Set the instance
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(multipleIndexTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, MultipleIndexEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			if(entry == null){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}
			if(!checkForRowStatus(entry)){
				if(req != MULSTATUS){
					if(pe.getVarBindList().size() > 1){
						varb.setVariable(new SnmpNull());
						SnmpOID oid1
							= AgentUtil.getColumnarOid(multipleIndexTableOidRep,req,entry.getInstanceOID());
						varb.setObjectID(oid1);
						return;
					}
					else{
						AgentUtil.throwNoAccess(pe.getVersion());
					}
				}
			}

			switch(req){
				case MULINTINDEX:
					AgentUtil.throwNoSuchInstance(pe.getVersion());
					break;

				case MULSTRINDEX:
					AgentUtil.throwNoSuchInstance(pe.getVersion());
					break;

				case MULSTRCOLUMN:
					toReturn = entry.getMulstrcolumn();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var2 = new SnmpString((String )toReturn);
					varb.setVariable(var2);
					break;

				case MULSTATUS:
					toReturn = entry.getMulstatus();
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
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		SnmpOID oid1
				= AgentUtil.getColumnarOid(multipleIndexTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		if(varb == pe.getVarBindList().elementAt(0)){
			entryToAdd = null;
		}
		MultipleIndexEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < multipleIndexTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,multipleIndexTableOidRep.length + 1);
		entry = (MultipleIndexEntry )tModelComplete.get(inst);

		boolean newEntry = false;
		try{
			SnmpVar var =  varb.getVariable();

			SnmpVar[] indexVar = new SnmpVar[2];
			byte[] type = {
				SnmpAPI.INTEGER,
				SnmpAPI.STRING
			};

			// Resolving the Index
			indexVar = AgentUtil.resolveIndex(inst, type);
			if(indexVar == null){
				AgentUtil.throwWrongValue(pe.getVersion());

			}
			int req = node.getSubId();
			switch(req){
				case MULINTINDEX:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case MULSTRINDEX:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case MULSTRCOLUMN:
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String mulstrcolumnStr = (String )var.getVarObject();
					if(entry == null){
						AgentUtil.throwNoCreation(pe.getVersion());
					}
					else{
						if(checkForRowStatus(entry))
							entry.setMulstrcolumn(mulstrcolumnStr);
						else{
							changeToNotInService(entry,entry.getMulstrcolumn());
							entry.setMulstrcolumn(mulstrcolumnStr);
						}
					}
					break;

				case MULSTATUS:
					SnmpInt varInt = (SnmpInt) var;
					int nRowStatus = varInt.intValue();

					if(entry == null && entryToAdd == null){
						entryToAdd = agentName.getMultipleIndexEntryInstance();
					}

					RowStatusHandlerInterface rowEntry = (RowStatusHandlerInterface )entry;
					RowStatusHandlerInterface rowEntryToAdd = (RowStatusHandlerInterface )entryToAdd;
					boolean forGoAndWait = AgentUtil.validateAndSetRowStatus(var,
											pe,
											virtualEntries,
											rowEntry,
											rowEntryToAdd,
											inst,
											tModelComplete,
											COLUMNCOUNT,
											agentName,
											"MultipleIndexTableRequestHandler");

					if(forGoAndWait){
						if(entry == null){
							entry = entryToAdd;
						}

						// Setting the Index Column
						entry.setMulintIndex((Integer )indexVar[0].getVarObject());
						// Setting the Index Column
						entry.setMulstrIndex((String )indexVar[1].getVarObject());

						if(nRowStatus == CREATE_AND_WAIT){
							changeToNotInService( entry,entry.getMulstatus());
						}
					}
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
		MultipleIndexEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < multipleIndexTableOidRep.length + 2){
			// Get the first Entry.
			entry = (MultipleIndexEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,multipleIndexTableOidRep.length + 1);
			entry = (MultipleIndexEntry )tModelComplete.getNext(inst);
		}

		while(entry != null){
			try{
				processGetRequest(varb, node.getSubId(), pe, entry);
				return;
			}
			catch(AgentSnmpException ae){
				if(pe.getVarBindList().size() > 1){
					utils.handleWarning(ae);
					throw ae;
				}
				entry = (MultipleIndexEntry )tModelComplete.getNextEntry(entry);
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	boolean checkForRowStatus(MultipleIndexEntry entry)
			throws AgentException{

		if(entry.getMulstatus().intValue() == ACTIVE){
			return true;
		}
		else{
			return false;
		}
	}

	private MultipleIndexEntry entryToAdd = null;

	private static final int ACTIVE = 1;
	private static final int NOT_IN_SERVICE = 2;
	private static final int NOT_READY = 3;
	private static final int CREATE_AND_GO = 4;
	private static final int CREATE_AND_WAIT = 5;
	private static final int DESTROY = 6;
	private static final int VIRTUAL = 7;

	private void changeToNotInService(MultipleIndexEntry ent, Object obj)
					throws AgentException{

		if(obj == null){
			ent.decrementCount();
		}
		if(ent.getCount() == 0){
			ent.setMulstatus(new Integer(NOT_IN_SERVICE));
		}
		else{
			ent.setMulstatus(new Integer(NOT_READY));
		}
	}

	private void remove(MultipleIndexEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	private void addRow(MultipleIndexEntry entry)
				throws AgentSnmpException{

		tModelComplete.addRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewMultipleIndexEntry(
					Integer valueForMulintIndex,
					String valueForMulstrIndex,
					String valueForMulstrcolumn,
					Integer valueForMulstatus){

		String instString = createInstanceForMultipleIndexEntry(
						valueForMulintIndex,
						valueForMulstrIndex);
		return createAndAddMultipleIndexEntry(instString,
 					valueForMulintIndex,
 					valueForMulstrIndex,
 					valueForMulstrcolumn,
 					valueForMulstatus);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForMultipleIndexEntry(
					Integer valueForMulintIndex,
					String valueForMulstrIndex){

		int[] inst = null;
		int[] ins = null;
		int insInt = valueForMulintIndex.intValue();
		ins = new int[]{insInt};
		inst = utils.addIntArrays(inst, ins);
		ins = null;
		ins = utils.stringToIntegerArray(valueForMulstrIndex);
		ins = utils.addIntArrays(new int[]{ins.length}, ins);
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddMultipleIndexEntry(String instString,
					Integer valueForMulintIndex,
					String valueForMulstrIndex,
					String valueForMulstrcolumn,
					Integer valueForMulstatus){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		MultipleIndexEntry entry = agentName.getMultipleIndexEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setMulintIndex(valueForMulintIndex);
			entry.setMulstrIndex(valueForMulstrIndex);
			entry.setMulstrcolumn(valueForMulstrcolumn);
			entry.setMulstatus(valueForMulstatus);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
