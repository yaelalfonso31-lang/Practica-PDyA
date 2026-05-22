/* $Id: IpRouteTableRequestHandler.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
 * ipRouteTable group
 */

public class IpRouteTableRequestHandler extends BaseTableRequestHandler{

	final static int IPROUTEDEST = 1;
	final static int IPROUTEIFINDEX = 2;
	final static int IPROUTEMETRIC1 = 3;
	final static int IPROUTEMETRIC2 = 4;
	final static int IPROUTEMETRIC3 = 5;
	final static int IPROUTEMETRIC4 = 6;
	final static int IPROUTENEXTHOP = 7;
	final static int IPROUTETYPE = 8;
	final static int IPROUTEPROTO = 9;
	final static int IPROUTEAGE = 10;
	final static int IPROUTEMASK = 11;
	final static int IPROUTEMETRIC5 = 12;
	final static int IPROUTEINFO = 13;


	private final static int[]ipRouteTableOidRep = {1,3,6,1,2,1,4,21,1};

	public static int[] getIpRouteTableOidRep(){
		return ipRouteTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getIpRouteTableOidRep();
	}
	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2,3,4,5,6,7,8,9,10,11,12,13};
		return subidList;
	}


	public IpRouteTableRequestHandler(SubAgent agentRef){

		tModelComplete =  new AgentTableModel();
		agentName = agentRef;

		IpRouteTableXMLToVector xmlToVector = new IpRouteTableXMLToVector(SubAgent.agentDir + File.separator + "xmlFiles" + File.separator +  "RFC1213-MIB", "IpRouteTable.xml", agentName);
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
			mibVarHash.put("IPROUTEDEST",new Integer(1));
			mibVarHash.put("IPROUTEIFINDEX",new Integer(2));
			mibVarHash.put("IPROUTEMETRIC1",new Integer(3));
			mibVarHash.put("IPROUTEMETRIC2",new Integer(4));
			mibVarHash.put("IPROUTEMETRIC3",new Integer(5));
			mibVarHash.put("IPROUTEMETRIC4",new Integer(6));
			mibVarHash.put("IPROUTENEXTHOP",new Integer(7));
			mibVarHash.put("IPROUTETYPE",new Integer(8));
			mibVarHash.put("IPROUTEPROTO",new Integer(9));
			mibVarHash.put("IPROUTEAGE",new Integer(10));
			mibVarHash.put("IPROUTEMASK",new Integer(11));
			mibVarHash.put("IPROUTEMETRIC5",new Integer(12));
			mibVarHash.put("IPROUTEINFO",new Integer(13));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		IpRouteEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < ipRouteTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,ipRouteTableOidRep.length + 1);
		entry = (IpRouteEntry )tModelComplete.get(inst);

		int req = oid[ipRouteTableOidRep.length];
		if(entry == null){
			// For Atomic SET handling
			varb.setVariable(new SnmpInt(REMOVE_ENTRY));
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		processGetRequest(varb,req,pe,entry);
		// Set the instance
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(ipRouteTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, IpRouteEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			switch(req){
				case IPROUTEDEST:
					toReturn = entry.getIpRouteDest();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpIpAddress var0 = new SnmpIpAddress((String )toReturn);
					varb.setVariable(var0);
					break;

				case IPROUTEIFINDEX:
					toReturn = entry.getIpRouteIfIndex();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var1 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var1);
					break;

				case IPROUTEMETRIC1:
					toReturn = entry.getIpRouteMetric1();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var2);
					break;

				case IPROUTEMETRIC2:
					toReturn = entry.getIpRouteMetric2();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var3);
					break;

				case IPROUTEMETRIC3:
					toReturn = entry.getIpRouteMetric3();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var4 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var4);
					break;

				case IPROUTEMETRIC4:
					toReturn = entry.getIpRouteMetric4();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var5 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var5);
					break;

				case IPROUTENEXTHOP:
					toReturn = entry.getIpRouteNextHop();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpIpAddress var6 = new SnmpIpAddress((String )toReturn);
					varb.setVariable(var6);
					break;

				case IPROUTETYPE:
					toReturn = entry.getIpRouteType();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var7 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var7);
					break;

				case IPROUTEPROTO:
					toReturn = entry.getIpRouteProto();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var8 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var8);
					break;

				case IPROUTEAGE:
					toReturn = entry.getIpRouteAge();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var9 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var9);
					break;

				case IPROUTEMASK:
					toReturn = entry.getIpRouteMask();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpIpAddress var10 = new SnmpIpAddress((String )toReturn);
					varb.setVariable(var10);
					break;

				case IPROUTEMETRIC5:
					toReturn = entry.getIpRouteMetric5();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var11 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var11);
					break;

				case IPROUTEINFO:
					toReturn = entry.getIpRouteInfo();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpOID var12 = new SnmpOID((String )toReturn);
					varb.setVariable(var12);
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
				= AgentUtil.getColumnarOid(ipRouteTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		IpRouteEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < ipRouteTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,ipRouteTableOidRep.length + 1);
		entry = (IpRouteEntry )tModelComplete.get(inst);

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
				entry =  agentName.getIpRouteEntryInstance();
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
				case IPROUTEDEST:
					// Check for the proper instance
					if(!(var instanceof SnmpIpAddress)){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String ipRouteDestStr = (String )var.getVarObject();
				entry.setIpRouteDest(ipRouteDestStr);
					break;

				case IPROUTEIFINDEX:

					// Setting the Index Column
					entry.setIpRouteDest((String )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer ipRouteIfIndexStr = (Integer )var.getVarObject();
				entry.setIpRouteIfIndex(ipRouteIfIndexStr);
					break;

				case IPROUTEMETRIC1:

					// Setting the Index Column
					entry.setIpRouteDest((String )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer ipRouteMetric1Str = (Integer )var.getVarObject();
				entry.setIpRouteMetric1(ipRouteMetric1Str);
					break;

				case IPROUTEMETRIC2:

					// Setting the Index Column
					entry.setIpRouteDest((String )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer ipRouteMetric2Str = (Integer )var.getVarObject();
				entry.setIpRouteMetric2(ipRouteMetric2Str);
					break;

				case IPROUTEMETRIC3:

					// Setting the Index Column
					entry.setIpRouteDest((String )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer ipRouteMetric3Str = (Integer )var.getVarObject();
				entry.setIpRouteMetric3(ipRouteMetric3Str);
					break;

				case IPROUTEMETRIC4:

					// Setting the Index Column
					entry.setIpRouteDest((String )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer ipRouteMetric4Str = (Integer )var.getVarObject();
				entry.setIpRouteMetric4(ipRouteMetric4Str);
					break;

				case IPROUTENEXTHOP:

					// Setting the Index Column
					entry.setIpRouteDest((String )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpIpAddress)){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String ipRouteNextHopStr = (String )var.getVarObject();
				entry.setIpRouteNextHop(ipRouteNextHopStr);
					break;

				case IPROUTETYPE:

					// Setting the Index Column
					entry.setIpRouteDest((String )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer ipRouteTypeStr = (Integer )var.getVarObject();
				entry.setIpRouteType(ipRouteTypeStr);
					break;

				case IPROUTEPROTO:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case IPROUTEAGE:

					// Setting the Index Column
					entry.setIpRouteDest((String )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer ipRouteAgeStr = (Integer )var.getVarObject();
				entry.setIpRouteAge(ipRouteAgeStr);
					break;

				case IPROUTEMASK:

					// Setting the Index Column
					entry.setIpRouteDest((String )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpIpAddress)){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					String ipRouteMaskStr = (String )var.getVarObject();
				entry.setIpRouteMask(ipRouteMaskStr);
					break;

				case IPROUTEMETRIC5:

					// Setting the Index Column
					entry.setIpRouteDest((String )indexVar[0].getVarObject());

					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer ipRouteMetric5Str = (Integer )var.getVarObject();
				entry.setIpRouteMetric5(ipRouteMetric5Str);
					break;

				case IPROUTEINFO:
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
		IpRouteEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < ipRouteTableOidRep.length + 2){
			// Get the first Entry.
			entry = (IpRouteEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,ipRouteTableOidRep.length + 1);
			entry = (IpRouteEntry )tModelComplete.getNext(inst);
		}

		while(entry != null){
			try{
				processGetRequest(varb, node.getSubId(), pe, entry);
				return;
			}
			catch(AgentSnmpException ae){
				entry = (IpRouteEntry )tModelComplete.getNextEntry(entry);
				continue;
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	private void remove(IpRouteEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewIpRouteEntry(
					String valueForIpRouteDest,
					Integer valueForIpRouteIfIndex,
					Integer valueForIpRouteMetric1,
					Integer valueForIpRouteMetric2,
					Integer valueForIpRouteMetric3,
					Integer valueForIpRouteMetric4,
					String valueForIpRouteNextHop,
					Integer valueForIpRouteType,
					Integer valueForIpRouteProto,
					Integer valueForIpRouteAge,
					String valueForIpRouteMask,
					Integer valueForIpRouteMetric5,
					String valueForIpRouteInfo){

		String instString = createInstanceForIpRouteEntry(
						valueForIpRouteDest);
		return createAndAddIpRouteEntry(instString,
 					valueForIpRouteDest,
 					valueForIpRouteIfIndex,
 					valueForIpRouteMetric1,
 					valueForIpRouteMetric2,
 					valueForIpRouteMetric3,
 					valueForIpRouteMetric4,
 					valueForIpRouteNextHop,
 					valueForIpRouteType,
 					valueForIpRouteProto,
 					valueForIpRouteAge,
 					valueForIpRouteMask,
 					valueForIpRouteMetric5,
 					valueForIpRouteInfo);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForIpRouteEntry(
					String valueForIpRouteDest){

		int[] inst = null;
		int[] ins = null;
		ins = null;
		ins = utils.stringToIntegerArray(valueForIpRouteDest);
		ins = utils.addIntArrays(new int[]{ins.length}, ins);
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddIpRouteEntry(String instString,
					String valueForIpRouteDest,
					Integer valueForIpRouteIfIndex,
					Integer valueForIpRouteMetric1,
					Integer valueForIpRouteMetric2,
					Integer valueForIpRouteMetric3,
					Integer valueForIpRouteMetric4,
					String valueForIpRouteNextHop,
					Integer valueForIpRouteType,
					Integer valueForIpRouteProto,
					Integer valueForIpRouteAge,
					String valueForIpRouteMask,
					Integer valueForIpRouteMetric5,
					String valueForIpRouteInfo){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		IpRouteEntry entry = agentName.getIpRouteEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setIpRouteDest(valueForIpRouteDest);
			entry.setIpRouteIfIndex(valueForIpRouteIfIndex);
			entry.setIpRouteMetric1(valueForIpRouteMetric1);
			entry.setIpRouteMetric2(valueForIpRouteMetric2);
			entry.setIpRouteMetric3(valueForIpRouteMetric3);
			entry.setIpRouteMetric4(valueForIpRouteMetric4);
			entry.setIpRouteNextHop(valueForIpRouteNextHop);
			entry.setIpRouteType(valueForIpRouteType);
			entry.setIpRouteProto(valueForIpRouteProto);
			entry.setIpRouteAge(valueForIpRouteAge);
			entry.setIpRouteMask(valueForIpRouteMask);
			entry.setIpRouteMetric5(valueForIpRouteMetric5);
			entry.setIpRouteInfo(valueForIpRouteInfo);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
