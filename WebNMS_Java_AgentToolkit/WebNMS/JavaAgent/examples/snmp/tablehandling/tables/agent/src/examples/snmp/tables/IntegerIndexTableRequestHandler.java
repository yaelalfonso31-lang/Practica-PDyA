/* $Id: IntegerIndexTableRequestHandler.java,v 1.3 2009/08/26 04:29:15 babji Exp $ */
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
 * integerIndexTable group
 */

public class IntegerIndexTableRequestHandler extends BaseTableRequestHandler{

	final static int INTINDEX = 1;
	final static int INTCOLUMN = 2;
	final static int INTSTATUS = 3;
	final static int COLUMNCOUNT = 2;


	private final static int[]integerIndexTableOidRep = {1,3,6,1,4,1,1,1,1};

	public static int[] getIntegerIndexTableOidRep(){
		return integerIndexTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getIntegerIndexTableOidRep();
	}
	// For Atomic SET handling
	private Hashtable virtualEntries = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2,3};
		return subidList;
	}


	public IntegerIndexTableRequestHandler(TableExample agentRef){

		tModelComplete =  new AgentTableModel();
		virtualEntries = new Hashtable();
		agentName = agentRef;

		IntegerIndexTableXMLToVector xmlToVector = new IntegerIndexTableXMLToVector(TableExample.agentDir + File.separator + "xmlFiles" + File.separator +  "TABLE", "IntegerIndexTable.xml", agentName);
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
			mibVarHash.put("INTINDEX",new Integer(1));
			mibVarHash.put("INTCOLUMN",new Integer(2));
			mibVarHash.put("INTSTATUS",new Integer(3));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		IntegerIndexEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < integerIndexTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,integerIndexTableOidRep.length + 1);
		entry = (IntegerIndexEntry )tModelComplete.get(inst);

		int req = oid[integerIndexTableOidRep.length];
		if(entry == null){
			if(req == INTSTATUS){
				if(varb.getVariable().getType() == SnmpAPI.INTEGER){
					// This takes care of deleting the created entry when rollbacked.
					varb.setVariable(new SnmpInt(6));
				}
			}
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		else{
			if(req == INTSTATUS){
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
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(integerIndexTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, IntegerIndexEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			if(entry == null){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}
			if(!checkForRowStatus(entry)){
				if(req != INTSTATUS){
					if(pe.getVarBindList().size() > 1){
						varb.setVariable(new SnmpNull());
						SnmpOID oid1
							= AgentUtil.getColumnarOid(integerIndexTableOidRep,req,entry.getInstanceOID());
						varb.setObjectID(oid1);
						return;
					}
					else{
						AgentUtil.throwNoAccess(pe.getVersion());
					}
				}
			}

			switch(req){
				case INTINDEX:
					AgentUtil.throwNoSuchInstance(pe.getVersion());
					break;

				case INTCOLUMN:
					toReturn = entry.getIntcolumn();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var1 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var1);
					break;

				case INTSTATUS:
					toReturn = entry.getIntstatus();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var2);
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
				= AgentUtil.getColumnarOid(integerIndexTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		if(varb == pe.getVarBindList().elementAt(0)){
			entryToAdd = null;
		}
		IntegerIndexEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < integerIndexTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,integerIndexTableOidRep.length + 1);
		entry = (IntegerIndexEntry )tModelComplete.get(inst);

		boolean newEntry = false;
		try{
			SnmpVar var =  varb.getVariable();

			SnmpVar[] indexVar = new SnmpVar[1];
			byte[] type = {
				SnmpAPI.INTEGER
			};

			// Resolving the Index
			indexVar = AgentUtil.resolveIndex(inst, type);
			if(indexVar == null){
				AgentUtil.throwWrongValue(pe.getVersion());

			}
			int req = node.getSubId();
			switch(req){
				case INTINDEX:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case INTCOLUMN:
					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer intcolumnStr = (Integer )var.getVarObject();
					if(entry == null){
						AgentUtil.throwNoCreation(pe.getVersion());
					}
					else{
						if(checkForRowStatus(entry))
							entry.setIntcolumn(intcolumnStr);
						else{
							changeToNotInService(entry,entry.getIntcolumn());
							entry.setIntcolumn(intcolumnStr);
						}
					}
					break;

				case INTSTATUS:
					SnmpInt varInt = (SnmpInt) var;
					int nRowStatus = varInt.intValue();

					if(entry == null && entryToAdd == null){
						entryToAdd = agentName.getIntegerIndexEntryInstance();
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
											"IntegerIndexTableRequestHandler");

					if(forGoAndWait){
						if(entry == null){
							entry = entryToAdd;
						}

						// Setting the Index Column
						entry.setIntindex((Integer )indexVar[0].getVarObject());

						if(nRowStatus == CREATE_AND_WAIT){
							changeToNotInService( entry,entry.getIntstatus());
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
		IntegerIndexEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < integerIndexTableOidRep.length + 2){
			// Get the first Entry.
			entry = (IntegerIndexEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,integerIndexTableOidRep.length + 1);
			entry = (IntegerIndexEntry )tModelComplete.getNext(inst);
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
				entry = (IntegerIndexEntry )tModelComplete.getNextEntry(entry);
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	boolean checkForRowStatus(IntegerIndexEntry entry)
			throws AgentException{

		if(entry.getIntstatus().intValue() == ACTIVE){
			return true;
		}
		else{
			return false;
		}
	}

	private IntegerIndexEntry entryToAdd = null;

	private static final int ACTIVE = 1;
	private static final int NOT_IN_SERVICE = 2;
	private static final int NOT_READY = 3;
	private static final int CREATE_AND_GO = 4;
	private static final int CREATE_AND_WAIT = 5;
	private static final int DESTROY = 6;
	private static final int VIRTUAL = 7;

	private void changeToNotInService(IntegerIndexEntry ent, Object obj)
					throws AgentException{

		if(obj == null){
			ent.decrementCount();
		}
		if(ent.getCount() == 0){
			ent.setIntstatus(new Integer(NOT_IN_SERVICE));
		}
		else{
			ent.setIntstatus(new Integer(NOT_READY));
		}
	}

	private void remove(IntegerIndexEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	private void addRow(IntegerIndexEntry entry)
				throws AgentSnmpException{

		tModelComplete.addRow(entry);
	}


	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewIntegerIndexEntry(
					Integer valueForIntindex,
					Integer valueForIntcolumn,
					Integer valueForIntstatus){

		String instString = createInstanceForIntegerIndexEntry(
						valueForIntindex);
		return createAndAddIntegerIndexEntry(instString,
 					valueForIntindex,
 					valueForIntcolumn,
 					valueForIntstatus);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForIntegerIndexEntry(
					Integer valueForIntindex){

		int[] inst = null;
		int[] ins = null;
		int insInt = valueForIntindex.intValue();
		ins = new int[]{insInt};
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddIntegerIndexEntry(String instString,
					Integer valueForIntindex,
					Integer valueForIntcolumn,
					Integer valueForIntstatus){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		IntegerIndexEntry entry = agentName.getIntegerIndexEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setIntindex(valueForIntindex);
			entry.setIntcolumn(valueForIntcolumn);
			entry.setIntstatus(valueForIntstatus);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
