/* $Id: AaplicationUserTableRequestHandler.java,v 1.3 2009/08/26 04:29:12 babji Exp $ */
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
 * aaplicationUserTable group
 */

public class AaplicationUserTableRequestHandler extends BaseTableRequestHandler{

	final static int AAPLICATIONUSERID = 1;
	final static int AAPLICATIONUSERNAME = 2;
	final static int AAPLICTIONUSERTABLESTATUS = 3;
	final static int COLUMNCOUNT = 2;


	private final static int[]aaplicationUserTableOidRep = {1,3,6,1,4,1,2162,4,3,2,1};

	public static int[] getAaplicationUserTableOidRep(){
		return aaplicationUserTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getAaplicationUserTableOidRep();
	}
	// For Atomic SET handling
	private Hashtable virtualEntries = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2,3};
		return subidList;
	}


	public AaplicationUserTableRequestHandler(RemoteV3Initialiser agentRef){

		tModelComplete =  new AgentTableModel();
		virtualEntries = new Hashtable();
		agentName = agentRef;

		AaplicationUserTableXMLToVector xmlToVector = new AaplicationUserTableXMLToVector(RemoteV3Initialiser.agentDir + File.separator + "xmlFiles" + File.separator +  "AGENT-SAMPLE-MIB", "AaplicationUserTable.xml", agentName);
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
			mibVarHash.put("AAPLICATIONUSERID",new Integer(1));
			mibVarHash.put("AAPLICATIONUSERNAME",new Integer(2));
			mibVarHash.put("AAPLICTIONUSERTABLESTATUS",new Integer(3));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		AaplicationUserEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < aaplicationUserTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,aaplicationUserTableOidRep.length + 1);
		entry = (AaplicationUserEntry )tModelComplete.get(inst);

		int req = oid[aaplicationUserTableOidRep.length];
		if(entry == null){
			if(req == AAPLICTIONUSERTABLESTATUS){
				if(varb.getVariable().getType() == SnmpAPI.INTEGER){
					// This takes care of deleting the created entry when rollbacked.
					varb.setVariable(new SnmpInt(6));
				}
			}
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		else{
			if(req == AAPLICTIONUSERTABLESTATUS){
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
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(aaplicationUserTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, AaplicationUserEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			if(entry == null){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}
			if(!checkForRowStatus(entry)){
				if(req != AAPLICTIONUSERTABLESTATUS){
					if(pe.getVarBindList().size() > 1){
						varb.setVariable(new SnmpNull());
						SnmpOID oid1
							= AgentUtil.getColumnarOid(aaplicationUserTableOidRep,req,entry.getInstanceOID());
						varb.setObjectID(oid1);
						return;
					}
					else{
						AgentUtil.throwNoAccess(pe.getVersion());
					}
				}
			}

			switch(req){
				case AAPLICATIONUSERID:
					toReturn = entry.getAaplicationUserId();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var0 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var0);
					break;

				case AAPLICATIONUSERNAME:
					toReturn = entry.getAaplicationUserName();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case AAPLICTIONUSERTABLESTATUS:
					toReturn = entry.getAaplictionUserTableStatus();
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
				= AgentUtil.getColumnarOid(aaplicationUserTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		if(varb == pe.getVarBindList().elementAt(0)){
			entryToAdd = null;
		}
		AaplicationUserEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < aaplicationUserTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,aaplicationUserTableOidRep.length + 1);
		entry = (AaplicationUserEntry )tModelComplete.get(inst);

		boolean newEntry = false;
		try{
			SnmpVar var =  varb.getVariable();

			SnmpVar[] indexVar = new SnmpVar[2];
			byte[] type = {
				SnmpAPI.INTEGER,
				SnmpAPI.INTEGER
			};

			// Resolving the Index
			indexVar = AgentUtil.resolveIndex(inst, type);
			if(indexVar == null){
				AgentUtil.throwWrongValue(pe.getVersion());

			}
			if((entry == null) && (!agentName.checkExternalAaplicationID((Integer  )indexVar[0].getVarObject()))){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int req = node.getSubId();
			switch(req){
				case AAPLICATIONUSERID:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case AAPLICATIONUSERNAME:
					// Check for the proper instance
					if(!(var instanceof SnmpString )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String aaplicationUserNameStr = (String )var.getVarObject();
					if(entry == null){
						AgentUtil.throwNoCreation(pe.getVersion());
					}
					else{
						if(checkForRowStatus(entry))
							entry.setAaplicationUserName(aaplicationUserNameStr);
						else{
							changeToNotInService(entry,entry.getAaplicationUserName());
							entry.setAaplicationUserName(aaplicationUserNameStr);
						}
					}
				//Send trap
				agentName.getRemoteV3InitialiserTrap().sendtableNotifications(null);

					break;

				case AAPLICTIONUSERTABLESTATUS:
					SnmpInt varInt = (SnmpInt) var;
					int nRowStatus = varInt.intValue();

					if(entry == null && entryToAdd == null){
						entryToAdd = agentName.getAaplicationUserEntryInstance();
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
											"AaplicationUserTableRequestHandler");

					if(forGoAndWait){
						if(entry == null){
							entry = entryToAdd;
						}

						entry.setAaplicationID((Integer )indexVar[0].getVarObject());
						// Setting the Index Column
						entry.setAaplicationUserId((Integer )indexVar[1].getVarObject());

						if(nRowStatus == CREATE_AND_WAIT){
							changeToNotInService( entry,entry.getAaplictionUserTableStatus());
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
		AaplicationUserEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < aaplicationUserTableOidRep.length + 2){
			// Get the first Entry.
			entry = (AaplicationUserEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,aaplicationUserTableOidRep.length + 1);
			entry = (AaplicationUserEntry )tModelComplete.getNext(inst);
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
				entry = (AaplicationUserEntry )tModelComplete.getNextEntry(entry);
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	boolean checkForRowStatus(AaplicationUserEntry entry)
			throws AgentException{

		if(entry.getAaplictionUserTableStatus().intValue() == ACTIVE){
			return true;
		}
		else{
			return false;
		}
	}

	private AaplicationUserEntry entryToAdd = null;

	private static final int ACTIVE = 1;
	private static final int NOT_IN_SERVICE = 2;
	private static final int NOT_READY = 3;
	private static final int CREATE_AND_GO = 4;
	private static final int CREATE_AND_WAIT = 5;
	private static final int DESTROY = 6;
	private static final int VIRTUAL = 7;

	private void changeToNotInService(AaplicationUserEntry ent, Object obj)
					throws AgentException{

		if(obj == null){
			ent.decrementCount();
		}
		if(ent.getCount() == 0){
			ent.setAaplictionUserTableStatus(new Integer(NOT_IN_SERVICE));
		}
		else{
			ent.setAaplictionUserTableStatus(new Integer(NOT_READY));
		}
	}

	private void remove(AaplicationUserEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	private void addRow(AaplicationUserEntry entry)
				throws AgentSnmpException{

		tModelComplete.addRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewAaplicationUserEntry(
					Integer valueForAaplicationID,
					Integer valueForAaplicationUserId,
					String valueForAaplicationUserName,
					Integer valueForAaplictionUserTableStatus){

		String instString = createInstanceForAaplicationUserEntry(
						valueForAaplicationID,
						valueForAaplicationUserId);
		return createAndAddAaplicationUserEntry(instString,
 					valueForAaplicationUserId,
 					valueForAaplicationUserName,
 					valueForAaplictionUserTableStatus);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForAaplicationUserEntry(
					Integer valueForAaplicationID,
					Integer valueForAaplicationUserId){

		int[] inst = null;
		int[] ins = null;
		int insInt = valueForAaplicationID.intValue();
		ins = new int[]{insInt};
		inst = utils.addIntArrays(inst, ins);
		insInt = valueForAaplicationUserId.intValue();
		ins = new int[]{insInt};
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddAaplicationUserEntry(String instString,
					Integer valueForAaplicationUserId,
					String valueForAaplicationUserName,
					Integer valueForAaplictionUserTableStatus){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		AaplicationUserEntry entry = agentName.getAaplicationUserEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setAaplicationUserId(valueForAaplicationUserId);
			entry.setAaplicationUserName(valueForAaplicationUserName);
			entry.setAaplictionUserTableStatus(valueForAaplictionUserTableStatus);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
