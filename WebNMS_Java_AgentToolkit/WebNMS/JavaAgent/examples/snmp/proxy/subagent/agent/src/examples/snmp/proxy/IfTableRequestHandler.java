/* $Id: IfTableRequestHandler.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
import com.adventnet.snmp.snmp2.SnmpString;
import com.adventnet.snmp.snmp2.SnmpGauge;
import com.adventnet.snmp.snmp2.SnmpTimeticks;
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
 * ifTable group
 */

public class IfTableRequestHandler extends BaseTableRequestHandler{

	final static int IFINDEX = 1;
	final static int IFDESCR = 2;
	final static int IFTYPE = 3;
	final static int IFMTU = 4;
	final static int IFSPEED = 5;
	final static int IFPHYSADDRESS = 6;
	final static int IFADMINSTATUS = 7;
	final static int IFOPERSTATUS = 8;
	final static int IFLASTCHANGE = 9;
	final static int IFINOCTETS = 10;
	final static int IFINUCASTPKTS = 11;
	final static int IFINNUCASTPKTS = 12;
	final static int IFINDISCARDS = 13;
	final static int IFINERRORS = 14;
	final static int IFINUNKNOWNPROTOS = 15;
	final static int IFOUTOCTETS = 16;
	final static int IFOUTUCASTPKTS = 17;
	final static int IFOUTNUCASTPKTS = 18;
	final static int IFOUTDISCARDS = 19;
	final static int IFOUTERRORS = 20;
	final static int IFOUTQLEN = 21;
	final static int IFSPECIFIC = 22;


	private final static int[]ifTableOidRep = {1,3,6,1,2,1,2,2,1};

	public static int[] getIfTableOidRep(){
		return ifTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getIfTableOidRep();
	}
	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22};
		return subidList;
	}


	public IfTableRequestHandler(SubAgent agentRef){

		tModelComplete =  new AgentTableModel();
		agentName = agentRef;

		IfTableXMLToVector xmlToVector = new IfTableXMLToVector(SubAgent.agentDir + File.separator + "xmlFiles" + File.separator +  "RFC1213-MIB", "IfTable.xml", agentName);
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
			mibVarHash.put("IFINDEX",new Integer(1));
			mibVarHash.put("IFDESCR",new Integer(2));
			mibVarHash.put("IFTYPE",new Integer(3));
			mibVarHash.put("IFMTU",new Integer(4));
			mibVarHash.put("IFSPEED",new Integer(5));
			mibVarHash.put("IFPHYSADDRESS",new Integer(6));
			mibVarHash.put("IFADMINSTATUS",new Integer(7));
			mibVarHash.put("IFOPERSTATUS",new Integer(8));
			mibVarHash.put("IFLASTCHANGE",new Integer(9));
			mibVarHash.put("IFINOCTETS",new Integer(10));
			mibVarHash.put("IFINUCASTPKTS",new Integer(11));
			mibVarHash.put("IFINNUCASTPKTS",new Integer(12));
			mibVarHash.put("IFINDISCARDS",new Integer(13));
			mibVarHash.put("IFINERRORS",new Integer(14));
			mibVarHash.put("IFINUNKNOWNPROTOS",new Integer(15));
			mibVarHash.put("IFOUTOCTETS",new Integer(16));
			mibVarHash.put("IFOUTUCASTPKTS",new Integer(17));
			mibVarHash.put("IFOUTNUCASTPKTS",new Integer(18));
			mibVarHash.put("IFOUTDISCARDS",new Integer(19));
			mibVarHash.put("IFOUTERRORS",new Integer(20));
			mibVarHash.put("IFOUTQLEN",new Integer(21));
			mibVarHash.put("IFSPECIFIC",new Integer(22));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		IfEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < ifTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,ifTableOidRep.length + 1);
		entry = (IfEntry )tModelComplete.get(inst);

		int req = oid[ifTableOidRep.length];
		if(entry == null){
			// For Atomic SET handling
			varb.setVariable(new SnmpInt(REMOVE_ENTRY));
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		processGetRequest(varb,req,pe,entry);
		// Set the instance
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(ifTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, IfEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			switch(req){
				case IFINDEX:
					toReturn = entry.getIfIndex();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var0 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var0);
					break;

				case IFDESCR:
					toReturn = entry.getIfDescr();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case IFTYPE:
					toReturn = entry.getIfType();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var2);
					break;

				case IFMTU:
					toReturn = entry.getIfMtu();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var3);
					break;

				case IFSPEED:
					toReturn = entry.getIfSpeed();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpGauge var4 = new SnmpGauge(((Long )toReturn).longValue());
					varb.setVariable(var4);
					break;

				case IFPHYSADDRESS:
					toReturn = entry.getIfPhysAddress();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var5 = new SnmpString((String )toReturn);
					varb.setVariable(var5);
					break;

				case IFADMINSTATUS:
					toReturn = entry.getIfAdminStatus();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var6 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var6);
					break;

				case IFOPERSTATUS:
					toReturn = entry.getIfOperStatus();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var7 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var7);
					break;

				case IFLASTCHANGE:
					toReturn = entry.getIfLastChange();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpTimeticks var8 = new SnmpTimeticks(((Long )toReturn).longValue());
					varb.setVariable(var8);
					break;

				case IFINOCTETS:
					toReturn = entry.getIfInOctets();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var9 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var9);
					break;

				case IFINUCASTPKTS:
					toReturn = entry.getIfInUcastPkts();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var10 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var10);
					break;

				case IFINNUCASTPKTS:
					toReturn = entry.getIfInNUcastPkts();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var11 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var11);
					break;

				case IFINDISCARDS:
					toReturn = entry.getIfInDiscards();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var12 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var12);
					break;

				case IFINERRORS:
					toReturn = entry.getIfInErrors();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var13 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var13);
					break;

				case IFINUNKNOWNPROTOS:
					toReturn = entry.getIfInUnknownProtos();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var14 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var14);
					break;

				case IFOUTOCTETS:
					toReturn = entry.getIfOutOctets();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var15 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var15);
					break;

				case IFOUTUCASTPKTS:
					toReturn = entry.getIfOutUcastPkts();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var16 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var16);
					break;

				case IFOUTNUCASTPKTS:
					toReturn = entry.getIfOutNUcastPkts();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var17 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var17);
					break;

				case IFOUTDISCARDS:
					toReturn = entry.getIfOutDiscards();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var18 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var18);
					break;

				case IFOUTERRORS:
					toReturn = entry.getIfOutErrors();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var19 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var19);
					break;

				case IFOUTQLEN:
					toReturn = entry.getIfOutQLen();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpGauge var20 = new SnmpGauge(((Long )toReturn).longValue());
					varb.setVariable(var20);
					break;

				case IFSPECIFIC:
					toReturn = entry.getIfSpecific();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpOID var21 = new SnmpOID((String )toReturn);
					varb.setVariable(var21);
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
				= AgentUtil.getColumnarOid(ifTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		IfEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < ifTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,ifTableOidRep.length + 1);
		entry = (IfEntry )tModelComplete.get(inst);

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
				entry =  agentName.getIfEntryInstance();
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
				case IFINDEX:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFDESCR:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFTYPE:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFMTU:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFSPEED:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFPHYSADDRESS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFADMINSTATUS:

					// Setting the Index Column
					entry.setIfIndex((Integer )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer ifAdminStatusStr = (Integer )var.getVarObject();
				entry.setIfAdminStatus(ifAdminStatusStr);
					break;

				case IFOPERSTATUS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFLASTCHANGE:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFINOCTETS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFINUCASTPKTS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFINNUCASTPKTS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFINDISCARDS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFINERRORS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFINUNKNOWNPROTOS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFOUTOCTETS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFOUTUCASTPKTS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFOUTNUCASTPKTS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFOUTDISCARDS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFOUTERRORS:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFOUTQLEN:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IFSPECIFIC:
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
		IfEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < ifTableOidRep.length + 2){
			// Get the first Entry.
			entry = (IfEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,ifTableOidRep.length + 1);
			entry = (IfEntry )tModelComplete.getNext(inst);
		}

		while(entry != null){
			try{
				processGetRequest(varb, node.getSubId(), pe, entry);
				return;
			}
			catch(AgentSnmpException ae){
				entry = (IfEntry )tModelComplete.getNextEntry(entry);
				continue;
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	private void remove(IfEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewIfEntry(
					Integer valueForIfIndex,
					String valueForIfDescr,
					Integer valueForIfType,
					Integer valueForIfMtu,
					Long valueForIfSpeed,
					String valueForIfPhysAddress,
					Integer valueForIfAdminStatus,
					Integer valueForIfOperStatus,
					Long valueForIfLastChange,
					Long valueForIfInOctets,
					Long valueForIfInUcastPkts,
					Long valueForIfInNUcastPkts,
					Long valueForIfInDiscards,
					Long valueForIfInErrors,
					Long valueForIfInUnknownProtos,
					Long valueForIfOutOctets,
					Long valueForIfOutUcastPkts,
					Long valueForIfOutNUcastPkts,
					Long valueForIfOutDiscards,
					Long valueForIfOutErrors,
					Long valueForIfOutQLen,
					String valueForIfSpecific){

		String instString = createInstanceForIfEntry(
						valueForIfIndex);
		return createAndAddIfEntry(instString,
 					valueForIfIndex,
 					valueForIfDescr,
 					valueForIfType,
 					valueForIfMtu,
 					valueForIfSpeed,
 					valueForIfPhysAddress,
 					valueForIfAdminStatus,
 					valueForIfOperStatus,
 					valueForIfLastChange,
 					valueForIfInOctets,
 					valueForIfInUcastPkts,
 					valueForIfInNUcastPkts,
 					valueForIfInDiscards,
 					valueForIfInErrors,
 					valueForIfInUnknownProtos,
 					valueForIfOutOctets,
 					valueForIfOutUcastPkts,
 					valueForIfOutNUcastPkts,
 					valueForIfOutDiscards,
 					valueForIfOutErrors,
 					valueForIfOutQLen,
 					valueForIfSpecific);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForIfEntry(
					Integer valueForIfIndex){

		int[] inst = null;
		int[] ins = null;
		int insInt = valueForIfIndex.intValue();
		ins = new int[]{insInt};
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddIfEntry(String instString,
					Integer valueForIfIndex,
					String valueForIfDescr,
					Integer valueForIfType,
					Integer valueForIfMtu,
					Long valueForIfSpeed,
					String valueForIfPhysAddress,
					Integer valueForIfAdminStatus,
					Integer valueForIfOperStatus,
					Long valueForIfLastChange,
					Long valueForIfInOctets,
					Long valueForIfInUcastPkts,
					Long valueForIfInNUcastPkts,
					Long valueForIfInDiscards,
					Long valueForIfInErrors,
					Long valueForIfInUnknownProtos,
					Long valueForIfOutOctets,
					Long valueForIfOutUcastPkts,
					Long valueForIfOutNUcastPkts,
					Long valueForIfOutDiscards,
					Long valueForIfOutErrors,
					Long valueForIfOutQLen,
					String valueForIfSpecific){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		IfEntry entry = agentName.getIfEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setIfIndex(valueForIfIndex);
			entry.setIfDescr(valueForIfDescr);
			entry.setIfType(valueForIfType);
			entry.setIfMtu(valueForIfMtu);
			entry.setIfSpeed(valueForIfSpeed);
			entry.setIfPhysAddress(valueForIfPhysAddress);
			entry.setIfAdminStatus(valueForIfAdminStatus);
			entry.setIfOperStatus(valueForIfOperStatus);
			entry.setIfLastChange(valueForIfLastChange);
			entry.setIfInOctets(valueForIfInOctets);
			entry.setIfInUcastPkts(valueForIfInUcastPkts);
			entry.setIfInNUcastPkts(valueForIfInNUcastPkts);
			entry.setIfInDiscards(valueForIfInDiscards);
			entry.setIfInErrors(valueForIfInErrors);
			entry.setIfInUnknownProtos(valueForIfInUnknownProtos);
			entry.setIfOutOctets(valueForIfOutOctets);
			entry.setIfOutUcastPkts(valueForIfOutUcastPkts);
			entry.setIfOutNUcastPkts(valueForIfOutNUcastPkts);
			entry.setIfOutDiscards(valueForIfOutDiscards);
			entry.setIfOutErrors(valueForIfOutErrors);
			entry.setIfOutQLen(valueForIfOutQLen);
			entry.setIfSpecific(valueForIfSpecific);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
