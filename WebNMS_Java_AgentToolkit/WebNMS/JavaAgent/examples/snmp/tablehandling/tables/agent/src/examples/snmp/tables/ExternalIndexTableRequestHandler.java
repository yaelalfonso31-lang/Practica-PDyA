/* $Id: ExternalIndexTableRequestHandler.java,v 1.3 2009/08/26 04:29:15 babji Exp $ */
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
 * externalIndexTable group
 */

public class ExternalIndexTableRequestHandler extends BaseTableRequestHandler{

	final static int EXTERNALCOLUMN = 1;
	final static int EXTERNALSTATUS = 2;
	final static int COLUMNCOUNT = 2;


	private final static int[]externalIndexTableOidRep = {1,3,6,1,4,1,1,4,1};

	public static int[] getExternalIndexTableOidRep(){
		return externalIndexTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getExternalIndexTableOidRep();
	}
	// For Atomic SET handling
	private Hashtable virtualEntries = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2};
		return subidList;
	}


	public ExternalIndexTableRequestHandler(TableExample agentRef){

		tModelComplete =  new AgentTableModel();
		virtualEntries = new Hashtable();
		agentName = agentRef;

		ExternalIndexTableXMLToVector xmlToVector = new ExternalIndexTableXMLToVector(TableExample.agentDir + File.separator + "xmlFiles" + File.separator +  "TABLE", "ExternalIndexTable.xml", agentName);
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
			mibVarHash.put("EXTERNALCOLUMN",new Integer(1));
			mibVarHash.put("EXTERNALSTATUS",new Integer(2));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		ExternalIndexEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < externalIndexTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,externalIndexTableOidRep.length + 1);
		entry = (ExternalIndexEntry )tModelComplete.get(inst);

		int req = oid[externalIndexTableOidRep.length];
		if(entry == null){
			if(req == EXTERNALSTATUS){
				if(varb.getVariable().getType() == SnmpAPI.INTEGER){
					// This takes care of deleting the created entry when rollbacked.
					varb.setVariable(new SnmpInt(6));
				}
			}
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		else{
			if(req == EXTERNALSTATUS){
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
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(externalIndexTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, ExternalIndexEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			if(entry == null){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}
			if(!checkForRowStatus(entry)){
				if(req != EXTERNALSTATUS){
					if(pe.getVarBindList().size() > 1){
						varb.setVariable(new SnmpNull());
						SnmpOID oid1
							= AgentUtil.getColumnarOid(externalIndexTableOidRep,req,entry.getInstanceOID());
						varb.setObjectID(oid1);
						return;
					}
					else{
						AgentUtil.throwNoAccess(pe.getVersion());
					}
				}
			}

			switch(req){
				case EXTERNALCOLUMN:
					toReturn = entry.getExternalcolumn();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var0 = new SnmpString((String )toReturn);
					varb.setVariable(var0);
					break;

				case EXTERNALSTATUS:
					toReturn = entry.getExternalstatus();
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
				= AgentUtil.getColumnarOid(externalIndexTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		if(varb == pe.getVarBindList().elementAt(0)){
			entryToAdd = null;
		}
		ExternalIndexEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < externalIndexTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,externalIndexTableOidRep.length + 1);
		entry = (ExternalIndexEntry )tModelComplete.get(inst);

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
			if((entry == null) && (!agentName.checkExternalIntindex((Integer  )indexVar[0].getVarObject()))){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int req = node.getSubId();
			switch(req){
				case EXTERNALCOLUMN:
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String externalcolumnStr = (String )var.getVarObject();
					if(entry == null){
						AgentUtil.throwNoCreation(pe.getVersion());
					}
					else{
						if(checkForRowStatus(entry))
							entry.setExternalcolumn(externalcolumnStr);
						else{
							changeToNotInService(entry,entry.getExternalcolumn());
							entry.setExternalcolumn(externalcolumnStr);
						}
					}
					break;

				case EXTERNALSTATUS:
					SnmpInt varInt = (SnmpInt) var;
					int nRowStatus = varInt.intValue();

					if(entry == null && entryToAdd == null){
						entryToAdd = agentName.getExternalIndexEntryInstance();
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
											"ExternalIndexTableRequestHandler");

					if(forGoAndWait){
						if(entry == null){
							entry = entryToAdd;
						}

						entry.setIntindex((Integer )indexVar[0].getVarObject());

						if(nRowStatus == CREATE_AND_WAIT){
							changeToNotInService( entry,entry.getExternalstatus());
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
		ExternalIndexEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < externalIndexTableOidRep.length + 2){
			// Get the first Entry.
			entry = (ExternalIndexEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,externalIndexTableOidRep.length + 1);
			entry = (ExternalIndexEntry )tModelComplete.getNext(inst);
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
				entry = (ExternalIndexEntry )tModelComplete.getNextEntry(entry);
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	boolean checkForRowStatus(ExternalIndexEntry entry)
			throws AgentException{

		if(entry.getExternalstatus().intValue() == ACTIVE){
			return true;
		}
		else{
			return false;
		}
	}

	private ExternalIndexEntry entryToAdd = null;

	private static final int ACTIVE = 1;
	private static final int NOT_IN_SERVICE = 2;
	private static final int NOT_READY = 3;
	private static final int CREATE_AND_GO = 4;
	private static final int CREATE_AND_WAIT = 5;
	private static final int DESTROY = 6;
	private static final int VIRTUAL = 7;

	private void changeToNotInService(ExternalIndexEntry ent, Object obj)
					throws AgentException{

		if(obj == null){
			ent.decrementCount();
		}
		if(ent.getCount() == 0){
			ent.setExternalstatus(new Integer(NOT_IN_SERVICE));
		}
		else{
			ent.setExternalstatus(new Integer(NOT_READY));
		}
	}

	private void remove(ExternalIndexEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	private void addRow(ExternalIndexEntry entry)
				throws AgentSnmpException{

		tModelComplete.addRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewExternalIndexEntry(
					Integer valueForIntindex,
					String valueForExternalcolumn,
					Integer valueForExternalstatus){

		String instString = createInstanceForExternalIndexEntry(
						valueForIntindex);
		return createAndAddExternalIndexEntry(instString,
 					valueForExternalcolumn,
 					valueForExternalstatus);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForExternalIndexEntry(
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
	public boolean createAndAddExternalIndexEntry(String instString,
					String valueForExternalcolumn,
					Integer valueForExternalstatus){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		ExternalIndexEntry entry = agentName.getExternalIndexEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setExternalcolumn(valueForExternalcolumn);
			entry.setExternalstatus(valueForExternalstatus);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
