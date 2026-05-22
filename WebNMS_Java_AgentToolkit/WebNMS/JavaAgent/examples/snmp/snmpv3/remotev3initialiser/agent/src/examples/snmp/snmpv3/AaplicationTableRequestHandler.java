/* $Id: AaplicationTableRequestHandler.java,v 1.3 2009/08/26 04:29:12 babji Exp $ */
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
 * aaplicationTable group
 */

public class AaplicationTableRequestHandler extends BaseTableRequestHandler{

	final static int AAPLICATIONID = 1;
	final static int AAPLICATIONNAME = 2;
	final static int AAPLICATIONVERSION = 3;
	final static int AAPLICATIONINSTALLDATE = 4;
	final static int AAPLICTIONTABLESTATUS = 5;
	final static int COLUMNCOUNT = 4;


	private final static int[]aaplicationTableOidRep = {1,3,6,1,4,1,2162,4,3,1,1};

	public static int[] getAaplicationTableOidRep(){
		return aaplicationTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getAaplicationTableOidRep();
	}
	// For Atomic SET handling
	private Hashtable virtualEntries = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2,3,4,5};
		return subidList;
	}


	public AaplicationTableRequestHandler(RemoteV3Initialiser agentRef){

		tModelComplete =  new AgentTableModel();
		virtualEntries = new Hashtable();
		agentName = agentRef;

		AaplicationTableXMLToVector xmlToVector = new AaplicationTableXMLToVector(RemoteV3Initialiser.agentDir + File.separator + "xmlFiles" + File.separator +  "AGENT-SAMPLE-MIB", "AaplicationTable.xml", agentName);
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
			mibVarHash.put("AAPLICATIONID",new Integer(1));
			mibVarHash.put("AAPLICATIONNAME",new Integer(2));
			mibVarHash.put("AAPLICATIONVERSION",new Integer(3));
			mibVarHash.put("AAPLICATIONINSTALLDATE",new Integer(4));
			mibVarHash.put("AAPLICTIONTABLESTATUS",new Integer(5));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		AaplicationEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < aaplicationTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,aaplicationTableOidRep.length + 1);
		entry = (AaplicationEntry )tModelComplete.get(inst);

		int req = oid[aaplicationTableOidRep.length];
		if(entry == null){
			if(req == AAPLICTIONTABLESTATUS){
				if(varb.getVariable().getType() == SnmpAPI.INTEGER){
					// This takes care of deleting the created entry when rollbacked.
					varb.setVariable(new SnmpInt(6));
				}
			}
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		else{
			if(req == AAPLICTIONTABLESTATUS){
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
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(aaplicationTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, AaplicationEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			if(entry == null){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}
			if(!checkForRowStatus(entry)){
				if(req != AAPLICTIONTABLESTATUS){
					if(pe.getVarBindList().size() > 1){
						varb.setVariable(new SnmpNull());
						SnmpOID oid1
							= AgentUtil.getColumnarOid(aaplicationTableOidRep,req,entry.getInstanceOID());
						varb.setObjectID(oid1);
						return;
					}
					else{
						AgentUtil.throwNoAccess(pe.getVersion());
					}
				}
			}

			switch(req){
				case AAPLICATIONID:
					toReturn = entry.getAaplicationID();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var0 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var0);
					break;

				case AAPLICATIONNAME:
					toReturn = entry.getAaplicationName();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case AAPLICATIONVERSION:
					toReturn = entry.getAaplicationVersion();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var2 = new SnmpString((String )toReturn);
					varb.setVariable(var2);
					break;

				case AAPLICATIONINSTALLDATE:
					toReturn = entry.getAaplicationInstallDate();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var3 = new SnmpString((String )toReturn);
					varb.setVariable(var3);
					break;

				case AAPLICTIONTABLESTATUS:
					toReturn = entry.getAaplictionTablestatus();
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
				= AgentUtil.getColumnarOid(aaplicationTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		if(varb == pe.getVarBindList().elementAt(0)){
			entryToAdd = null;
		}
		AaplicationEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < aaplicationTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,aaplicationTableOidRep.length + 1);
		entry = (AaplicationEntry )tModelComplete.get(inst);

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
				case AAPLICATIONID:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case AAPLICATIONNAME:
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String aaplicationNameStr = (String )var.getVarObject();
					if(entry == null){
						AgentUtil.throwNoCreation(pe.getVersion());
					}
					else{
						if(checkForRowStatus(entry))
							entry.setAaplicationName(aaplicationNameStr);
						else{
							changeToNotInService(entry,entry.getAaplicationName());
							entry.setAaplicationName(aaplicationNameStr);
						}
					}
					break;

				case AAPLICATIONVERSION:
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String aaplicationVersionStr = (String )var.getVarObject();
					if(entry == null){
						AgentUtil.throwNoCreation(pe.getVersion());
					}
					else{
						if(checkForRowStatus(entry))
							entry.setAaplicationVersion(aaplicationVersionStr);
						else{
							changeToNotInService(entry,entry.getAaplicationVersion());
							entry.setAaplicationVersion(aaplicationVersionStr);
						}
					}
					break;

				case AAPLICATIONINSTALLDATE:
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String aaplicationInstallDateStr = (String )var.getVarObject();
					if(entry == null){
						AgentUtil.throwNoCreation(pe.getVersion());
					}
					else{
						if(checkForRowStatus(entry))
							entry.setAaplicationInstallDate(aaplicationInstallDateStr);
						else{
							changeToNotInService(entry,entry.getAaplicationInstallDate());
							entry.setAaplicationInstallDate(aaplicationInstallDateStr);
						}
					}
					break;

				case AAPLICTIONTABLESTATUS:
					SnmpInt varInt = (SnmpInt) var;
					int nRowStatus = varInt.intValue();

					if(entry == null && entryToAdd == null){
						entryToAdd = agentName.getAaplicationEntryInstance();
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
											"AaplicationTableRequestHandler");

					if(forGoAndWait){
						if(entry == null){
							entry = entryToAdd;
						}

						// Setting the Index Column
						entry.setAaplicationID((Integer )indexVar[0].getVarObject());

						if(nRowStatus == CREATE_AND_WAIT){
							changeToNotInService( entry,entry.getAaplictionTablestatus());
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
		AaplicationEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < aaplicationTableOidRep.length + 2){
			// Get the first Entry.
			entry = (AaplicationEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,aaplicationTableOidRep.length + 1);
			entry = (AaplicationEntry )tModelComplete.getNext(inst);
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
				entry = (AaplicationEntry )tModelComplete.getNextEntry(entry);
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	boolean checkForRowStatus(AaplicationEntry entry)
			throws AgentException{

		if(entry.getAaplictionTablestatus().intValue() == ACTIVE){
			return true;
		}
		else{
			return false;
		}
	}

	private AaplicationEntry entryToAdd = null;

	private static final int ACTIVE = 1;
	private static final int NOT_IN_SERVICE = 2;
	private static final int NOT_READY = 3;
	private static final int CREATE_AND_GO = 4;
	private static final int CREATE_AND_WAIT = 5;
	private static final int DESTROY = 6;
	private static final int VIRTUAL = 7;

	private void changeToNotInService(AaplicationEntry ent, Object obj)
					throws AgentException{

		if(obj == null){
			ent.decrementCount();
		}
		if(ent.getCount() == 0){
			ent.setAaplictionTablestatus(new Integer(NOT_IN_SERVICE));
		}
		else{
			ent.setAaplictionTablestatus(new Integer(NOT_READY));
		}
	}

	private void remove(AaplicationEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	private void addRow(AaplicationEntry entry)
				throws AgentSnmpException{

		tModelComplete.addRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewAaplicationEntry(
					Integer valueForAaplicationID,
					String valueForAaplicationName,
					String valueForAaplicationVersion,
					String valueForAaplicationInstallDate,
					Integer valueForAaplictionTablestatus){

		String instString = createInstanceForAaplicationEntry(
						valueForAaplicationID);
		return createAndAddAaplicationEntry(instString,
 					valueForAaplicationID,
 					valueForAaplicationName,
 					valueForAaplicationVersion,
 					valueForAaplicationInstallDate,
 					valueForAaplictionTablestatus);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForAaplicationEntry(
					Integer valueForAaplicationID){

		int[] inst = null;
		int[] ins = null;
		int insInt = valueForAaplicationID.intValue();
		ins = new int[]{insInt};
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddAaplicationEntry(String instString,
					Integer valueForAaplicationID,
					String valueForAaplicationName,
					String valueForAaplicationVersion,
					String valueForAaplicationInstallDate,
					Integer valueForAaplictionTablestatus){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		AaplicationEntry entry = agentName.getAaplicationEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setAaplicationID(valueForAaplicationID);
			entry.setAaplicationName(valueForAaplicationName);
			entry.setAaplicationVersion(valueForAaplicationVersion);
			entry.setAaplicationInstallDate(valueForAaplicationInstallDate);
			entry.setAaplictionTablestatus(valueForAaplictionTablestatus);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
