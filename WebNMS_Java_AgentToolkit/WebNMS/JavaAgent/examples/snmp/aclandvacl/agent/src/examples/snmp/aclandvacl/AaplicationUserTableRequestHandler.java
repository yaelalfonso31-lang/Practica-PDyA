/* $Id: AaplicationUserTableRequestHandler.java,v 1.6 2009/12/10 05:55:25 tjyothi Exp $ */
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
package examples.snmp.aclandvacl;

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
import com.adventnet.snmp.snmp2.agent.BaseTableRequestHandler;
import com.adventnet.snmp.snmp2.agent.AgentUtil;
import com.adventnet.snmp.snmp2.agent.ChangeEvent;
import com.adventnet.snmp.snmp2.agent.VarBindRequestEvent;
import com.adventnet.snmp.snmp2.agent.VarBindAndFailure;

// Agent Utility API Imports
import com.adventnet.utils.agent.AgentTableModel;
import com.adventnet.utils.agent.RowStatusHandlerInterface;
import com.adventnet.utils.agent.utils;
import com.adventnet.utilities.common.AgentException;

// Java Imports
import java.io.File; 
import java.util.Hashtable;
import java.util.Vector;
import java.util.Enumeration;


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

	/**
	 * To get OID array of this Table Group
	* @return OID array of this Table Group
	*/

	public static int[] getAaplicationUserTableOidRep(){
		return aaplicationUserTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getAaplicationUserTableOidRep();
	}
	AclandVaclTableExample agentName = null;

	// For Atomic SET handling
	private Hashtable virtualEntries = null;

	Hashtable varbindIndexHash = new Hashtable();
	Vector trapVector = new Vector();

	/**
	* Used for retreiving Sub-Ids of the Attributes in this Table Group
	* @return array of Sub-Ids of the Attributes in this Table group
	**/

	protected int[] getSubidList(){
		int[] subidList = {1,2,3};
		return subidList;
	}

	public AaplicationUserTableRequestHandler(AclandVaclTableExample agentRef){

		tModelComplete =  new AgentTableModel();
		virtualEntries = new Hashtable();
		agentName = agentRef;

		AaplicationUserTableXMLToVector xmlToVector = new AaplicationUserTableXMLToVector(AclandVaclTableExample.agentDir + File.separator + "xmlFiles" + File.separator +  "AGENT-SAMPLE-MIB", "AaplicationUserTable.xml", agentName);
		try{
			xmlToVector.readFromFile();
		}catch(Exception e){
			//e.printStackTrace();
		}

		this.addUpdateListener(xmlToVector);
		xmlToVector.setTableRequestHandler(this);
		super.setWriteEachTime(false);
	}

	private Hashtable objectHash;
	private Hashtable objectTypeHash;

	/**
	* Used for retreiving Sub-Ids of the Attributes in this Scalar Group
 	* @return Hashtable having AttributeName(String) - SubId(Integer) pairs
	*/

	public Hashtable getObjectHash(){

		if(objectHash == null){
			objectHash = new Hashtable();
			objectHash.put("AAPLICATIONUSERID",new Integer(1));
			objectHash.put("AAPLICATIONUSERNAME",new Integer(2));
			objectHash.put("AAPLICTIONUSERTABLESTATUS",new Integer(3));
		}
		return objectHash;
	}

	/**
	* Used for retreiving Syntax-Types of the Attributes in this Scalar Group
	* @return Hashtable having AttributeName(String) - Syntax Type(Integer) pairs
	*/

	public Hashtable getObjectTypeHash(){

		if(objectTypeHash == null){
			objectTypeHash = new Hashtable();
			objectTypeHash.put("AAPLICATIONUSERID",new Integer(2));
			objectTypeHash.put("AAPLICATIONUSERNAME",new Integer(4));
			objectTypeHash.put("AAPLICTIONUSERTABLESTATUS",new Integer(2));
		}
		return objectTypeHash;
	}


	/**
	 * This method along with processGetRequest, will be used for processing the incoming GET Requests
	* @param pe VarbindRequestEvent
	* @param entry Entry Object, which contains getter/setter methods for the attributes in this Table Group
	* @param attributesList List of SnmpVarbinds of Attributes for which GET Request is to be perfortmed
	* @return List of Objects, for which GET is failed
	*/

	protected Vector processReadRequest(VarBindRequestEvent pe,
					AaplicationUserEntry entry,
					Vector attributesList){

		SnmpVarBind varb = null;
		AgentNode node = null;

		Vector failedList = new Vector();
		int columnID=0;
		int index = 0;

		for(int i=0;i<attributesList.size();i++){
			varb = (SnmpVarBind)attributesList.elementAt(i);
			int[] oid = (int[]) varb.getObjectID().toValue();

			if (oid.length < aaplicationUserTableOidRep.length + 1){
				columnID =AAPLICATIONUSERID;
			}
			else{
				columnID = oid[aaplicationUserTableOidRep.length];
			}

			if(columnID == AAPLICTIONUSERTABLESTATUS){
				SnmpVar var = varb.getVariable();
				if(var.getType() == SnmpAPI.INTEGER &&
								((Integer)var.getVarObject()).intValue() == DESTROY){
					varb.setVariable(new SnmpInt(VIRTUAL));
					continue;
				}
			}

			try {
				if(! checkForRowStatus(entry)){
					if(columnID != AAPLICTIONUSERTABLESTATUS){
						if(pe.getVarBindList().size() > 1){
							//varb.setVariable(new SnmpNull());
							SnmpOID objectId
								=AgentUtil.getColumnarOid(aaplicationUserTableOidRep,columnID,entry.getInstanceOID());
							varb.setObjectID(objectId);
							continue;
						}
						else{
							AgentUtil.throwNoAccess(pe.getVersion());
						}
					}
				}
				Object toReturn = null;

				switch(columnID){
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
				index =((Integer)varbindIndexHash.get(varb)).intValue();

				if(exp instanceof AgentException){
					AgentException ae = (AgentException )exp;
					AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(), ae);
					utils.handleError(ase);
					failedList.addElement(new VarBindAndFailure(ase,index));
				}
				else if(exp instanceof AgentSnmpException){
					utils.handleError((AgentSnmpException )exp);
					failedList.addElement(new VarBindAndFailure((AgentSnmpException)exp,index));
				}
				utils.handleError(exp);
				failedList.addElement(new VarBindAndFailure(
						new AgentSnmpException("Exception occurred: ", SnmpAPI.SNMP_ERR_GENERR) ,index));
			}
			SnmpOID objectId 
				= AgentUtil.getColumnarOid(aaplicationUserTableOidRep,columnID,entry.getInstanceOID());
			varb.setObjectID(objectId);
		}
		 return failedList;
	}

	/**
	* This method along with the ProcessSetRequest is used for processing the Incoming Set Requests
	* @param instanceString Index of the row in which SET Request is to be performed
	* @param list List of SnmpVarbinds of Attributes for which SET is performed
	* @param pe VarbindRequest Event
	* @return  List of Objects, for which SET is failed
	*/

	public Vector processWriteRequest(String instanceString,
					Vector list,
					VarBindRequestEvent pe){

		SnmpVar[] indexVar = null;
		Hashtable trapHash = new Hashtable();

		Vector columnsList = new Vector();
		AaplicationUserEntry entry = null;
		SnmpVarBind varb = null;
		Hashtable toSendHash = new Hashtable();
		Vector failedList = new Vector();
		Hashtable indexHash = new Hashtable();
		Integer index = new Integer(0);

		int[] instArray = utils.stringToIntArray(instanceString);

		try{
			indexVar = new SnmpVar[2];
			byte[] type = {
				SnmpAPI.INTEGER,
				SnmpAPI.INTEGER
			  };

			// Resolving the Index
			indexVar = AgentUtil.resolveIndex(instArray, type );
			if(indexVar == null){
				AgentUtil.throwWrongValue(pe.getVersion());
			}
			if((entry == null) && (!agentName.checkExternalAaplicationID((Integer  )indexVar[0].getVarObject()))){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

		}catch(Exception ex){
			varb = (SnmpVarBind)list.elementAt(0);
			index =(Integer)varbindIndexHash.get(varb);
			failedList.addElement(new VarBindAndFailure((AgentSnmpException)ex,index.intValue()));
			return failedList;
		}

		entry = (AaplicationUserEntry )tModelComplete.get(instArray);

		if(entry != null ){
			try{
				if(! checkForRowStatus(entry)){
					toSendHash.put(new Integer(AAPLICTIONUSERTABLESTATUS),new Integer(NOT_READY));
				}
			}catch(Exception exp){
				exp.printStackTrace();
			}
		}
		int size = list.size();
		for(int i=0;i<size;i++){
			try{
				varb = (SnmpVarBind)list.elementAt(i);
				SnmpVar var =  varb.getVariable();
				int[] oid = (int[]) varb.getObjectID().toValue();
				int columnID = oid[aaplicationUserTableOidRep.length];
				index =(Integer)varbindIndexHash.get(varb);
				indexHash.put(new Integer(columnID),index);

				switch(columnID){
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
							toSendHash.put(new Integer(AAPLICATIONUSERNAME),aaplicationUserNameStr);
						}

						trapHash.put(new Integer(AAPLICATIONUSERNAME),instArray);
						columnsList.removeElement(new Integer(AAPLICATIONUSERNAME));
						columnsList.addElement(new Integer(AAPLICATIONUSERNAME));
						break;

					case AAPLICTIONUSERTABLESTATUS:
						SnmpInt varInt = (SnmpInt) var;
						int nRowStatus = varInt.intValue();

						if(toSendHash.size() > 0 ){
							toSendHash.remove(new Integer(AAPLICTIONUSERTABLESTATUS));
						}
						if(entry == null){
							entryToAdd = agentName.getAaplicationUserEntryInstance();
						}

						RowStatusHandlerInterface rowEntry = (RowStatusHandlerInterface )entry;
						RowStatusHandlerInterface rowEntryToAdd = (RowStatusHandlerInterface )entryToAdd;
						boolean forGoAndWait = AgentUtil.validateAndSetRowStatus(var,
											pe,
											virtualEntries,
											rowEntry,
											rowEntryToAdd,
											instArray,
											tModelComplete,
											COLUMNCOUNT,
											agentName,
											"AaplicationUserTableRequestHandler");

						if(forGoAndWait){
							if(entry == null){
								entry = entryToAdd;
							}
							entry.setAaplicationID((Integer )indexVar[0].getVarObject());
							entry.setAaplicationUserId((Integer )indexVar[1].getVarObject());
						}
						if(nRowStatus == CREATE_AND_WAIT){
							toSendHash.put(new Integer(AAPLICTIONUSERTABLESTATUS),new Integer(NOT_READY));
						}
						if(nRowStatus == DESTROY){
							entry = null;
							toSendHash.clear();
						}

						columnsList.removeElement(new Integer(AAPLICTIONUSERTABLESTATUS));
						columnsList.addElement(new Integer(AAPLICTIONUSERTABLESTATUS));
						break;

					default:
						AgentUtil.throwNoCreation(pe.getVersion());
				} //end of switch
			}catch(Exception exp){
				if(pe.isRollback()){
					toSendHash.clear();
				}
				if(exp instanceof AgentException){
					AgentException ae = (AgentException )exp;
					AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(), ae);
					failedList.addElement(new VarBindAndFailure(ase,index.intValue()));
					utils.handleError(ase);
					break;
				}
				else if(exp instanceof AgentSnmpException){
					utils.handleError((AgentSnmpException )exp);
					failedList.addElement(new VarBindAndFailure((AgentSnmpException)exp,index.intValue()));
					break;
				}
				utils.handleError(exp);
				failedList.addElement(new VarBindAndFailure(
						new AgentSnmpException("Exception occurred: ", SnmpAPI.SNMP_ERR_GENERR) ,index.intValue()));
				break;
			}
		}

		if(toSendHash.size() > 0){
			try{
				entry.setAttributes(toSendHash,columnsList);
				// Sending Traps
				if(trapHash.size() > 0){
					sendTraps(trapHash);
				}
			}catch(Exception exp){
				if(exp instanceof AgentException){
					Integer temp = entry.getFailedSubId();
					temp = (Integer)indexHash.get(temp);
					AgentException ae = (AgentException )exp;
					AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(),ae);
					failedList.addElement(new VarBindAndFailure(ase,temp.intValue()));
				}
				else {
					exp.printStackTrace();
				}
			}
		}
		return failedList;
	}


	/**
	* This method along with processReadRequest is used for processing the GET Requests
	* @param varbinds List of SnmpVarbinds for which GET Request is to be performed
	* @param nodes List of Agent Nodes for which GET Request is performed
	* @param pe VarbindRequest Event
	* @throws AgentSnmpException
	*/

	protected void processGetRequest(Vector varbinds,
 					 Vector nodes,
					 VarBindRequestEvent pe) {

		AaplicationUserEntry entry = null;
		SnmpVarBind varb = null;
		AgentNode node = null;
		Hashtable instanceAttributesMap = new Hashtable();
		Vector instanceList = new Vector();
		String insString = null;
		int instArray[] = null;
		Vector attributesList = null;
		Vector failedList = new Vector();
		Vector readFailedList = new Vector();
		int[] oid = null;
		int columnID = 0;
		int index = 0;

		int varSize = varbinds.size();
		for (int i = 0; i < varSize; i++) {
			varb = (SnmpVarBind) varbinds.elementAt(i);
			node = (AgentNode)nodes.elementAt(i);
			varbindIndexHash.put(varb,new Integer(i));
			oid = (int[]) varb.getObjectID().toValue();

			ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
			// Change event will be fired for those who implements ChangeListener
			fireChangeEvent(ce);

			try{
				if (oid.length < aaplicationUserTableOidRep.length + 2) {
					AgentUtil.throwNoSuchInstance(pe.getVersion());
				}
				instArray = AgentUtil.getInstance(oid,aaplicationUserTableOidRep.length + 1);
				insString = utils.intArrayToString(instArray);

				if (! instanceAttributesMap.containsKey(insString)) {
					instanceList.addElement(insString);
					attributesList = new Vector();
					attributesList.addElement(varb);
					instanceAttributesMap.put(insString, attributesList);
				}
				else {
					attributesList = (Vector) instanceAttributesMap.get(insString);
					attributesList.addElement(varb);
					instanceAttributesMap.put(insString, attributesList);
				}
			}
			catch (AgentSnmpException e) {
				failedList.addElement(new VarBindAndFailure(e,i));
			}
		} 

		for(int j=0;j<instanceList.size();j++){

			insString = (String)instanceList.elementAt(j);
			instArray=utils.stringToIntArray(insString);
			entry = (AaplicationUserEntry)tModelComplete.get(instArray);
			attributesList = (Vector)instanceAttributesMap.get(insString);

			if (entry == null) {
				for(int k=0;k<attributesList.size();k++){
					varb=(SnmpVarBind)attributesList.elementAt(k);
					oid = (int[]) varb.getObjectID().toValue();
					columnID = oid[aaplicationUserTableOidRep.length];
					if(columnID == AAPLICTIONUSERTABLESTATUS){
						if(varb.getVariable().getType() == SnmpAPI.INTEGER){
							varb.setVariable(new SnmpInt(DESTROY));
						}
					}
					try{
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					catch (AgentSnmpException e) {
						index =((Integer)varbindIndexHash.get(varb)).intValue();
						failedList.addElement(new VarBindAndFailure(e,index));
					}
				}
			}
			else{
				readFailedList = processReadRequest(pe,entry,attributesList);
				for(int a=0;a<readFailedList.size();a++){
					VarBindAndFailure vbfail = (VarBindAndFailure)readFailedList.elementAt(a);
					failedList.addElement(vbfail);
				}
			}
		}
		if(! pe.isRollback()){
			pe.setFailedList(failedList);
		}
	}

	/**
	* This method along with processWriteRequest is used for processing the incoming SET Requests
	* @param varbinds List of SnmpVarbinds for which SET Request is performed
	* @param nodes List of Agent Nodes for which SET Request is performed
	* @param pe VarbindRequest Event
	*/

	protected void processSetRequest(Vector varbinds,
 					 Vector nodes,
					 VarBindRequestEvent pe) {

		AaplicationUserEntry entry = null;
		SnmpVarBind varb = null;
		AgentNode node = null;
		Hashtable instanceAttributesMap = new Hashtable();
		Vector instanceList = new Vector();
		String insString = null;
		int instArray[] = null;
		Vector attributesList = null;
		Vector failedList = new Vector();
		Vector writeFailedList = new Vector();
		int[] oid = null;

		int varSize = varbinds.size();
		for (int i = 0; i < varSize; i++) {
			varb = (SnmpVarBind) varbinds.elementAt(i);
			node = (AgentNode)nodes.elementAt(i);
			varbindIndexHash.put(varb,new Integer(i));
			oid = (int[]) varb.getObjectID().toValue();

			ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
			// Change event will be fired for those who implements ChangeListener
			fireChangeEvent(ce);

			try{
				if (oid.length < aaplicationUserTableOidRep.length + 2) {
					AgentUtil.throwNoCreation(pe.getVersion());
				}
				instArray = AgentUtil.getInstance(oid,aaplicationUserTableOidRep.length + 1);
				insString = utils.intArrayToString(instArray);
				int columnID = oid[aaplicationUserTableOidRep.length];

				if (! instanceAttributesMap.containsKey(insString)) {
					instanceList.addElement(insString);
					attributesList = new Vector();
					attributesList.addElement(varb);
					instanceAttributesMap.put(insString, attributesList);
				}
				else {
					attributesList = (Vector) instanceAttributesMap.get(insString);
					attributesList.addElement(varb);
					instanceAttributesMap.put(insString, attributesList);
				}
			}
			catch (AgentSnmpException e) {
				failedList.addElement(new VarBindAndFailure(e,i));
				pe.setFailedList(failedList);
				break;
			}
		} 

		for(int a=0;a < instanceList.size();a++){
			insString = (String)instanceList.elementAt(a);
			attributesList = (Vector) instanceAttributesMap.get(insString);

			writeFailedList = processWriteRequest(insString,attributesList,pe);

			int size = writeFailedList.size();
			if(size>0){
				for(int z=0;z<size;z++){
					VarBindAndFailure vbfail = (VarBindAndFailure)writeFailedList.elementAt(z);
					failedList.addElement(vbfail);
				}
				break;
			}
		}
		if(listener != null){
			listener.writeIntoFile();
		}

		pe.setFailedList(failedList);
	}

	/**
	* This method is used for processing the incoming GETNEXT Requests
	* @param varbinds List of varbinds for which the GETNEXT Request is to be performed
	* @param nodes List of AgentNodes for which GETNEXT Request is to be performed
	* @param pe VarbindRequest Event
	*/

	protected void processGetNextRequest(Vector varbinds,
 					 Vector nodes,
					 VarBindRequestEvent pe) {

		AaplicationUserEntry entry = null;
		SnmpVarBind varb = null;
		AgentNode node = null;
		Hashtable instanceAttributesMap = new Hashtable();
		Vector instanceList = new Vector();
		String insString = null;
		int instArray[] = null;
		Vector attributesList = null;
		Vector failedList = new Vector();
		Vector readFailedList = new Vector();
		Vector firstVector = new Vector();
		int[] oid = null;
		int index = 0;

		int varSize = varbinds.size();
		for (int i = 0; i < varSize; i++) {
			varb = (SnmpVarBind) varbinds.elementAt(i);
			node = (AgentNode)nodes.elementAt(i);
			varbindIndexHash.put(varb,new Integer(i));
			oid = (int[]) varb.getObjectID().toValue();

			ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
			// Change event will be fired for those who implements ChangeListener
			fireChangeEvent(ce);

			if (oid.length < aaplicationUserTableOidRep.length + 2) {
				firstVector.addElement(varb);
				continue;
			}
			instArray = AgentUtil.getInstance(oid,aaplicationUserTableOidRep.length + 1);
			insString = utils.intArrayToString(instArray);

			if (! instanceAttributesMap.containsKey(insString)) {
				instanceList.addElement(insString);
				attributesList = new Vector();
				attributesList.addElement(varb);
				instanceAttributesMap.put(insString, attributesList);
			}
			else {
				attributesList = (Vector) instanceAttributesMap.get(insString);
				attributesList.addElement(varb);
				instanceAttributesMap.put(insString, attributesList);
			}
		} 

		if(firstVector.size() > 0){
			instanceList.addElement("FIRST");
			instanceAttributesMap.put("FIRST", firstVector);
		}

		for(int j=0; j<instanceList.size() ; j++){
			insString = (String)instanceList.elementAt(j);
			attributesList = (Vector)instanceAttributesMap.get(insString);

			if(insString.equals("FIRST")){
				entry = ( AaplicationUserEntry )tModelComplete.getFirstEntry();
			}
			else{
				instArray=utils.stringToIntArray(insString);
				entry = (AaplicationUserEntry)tModelComplete.getNext(instArray);
			}
			while(entry != null){
				readFailedList = processReadRequest(pe,entry,attributesList);
				if(readFailedList.size()>0){
					entry = (AaplicationUserEntry )tModelComplete.getNext(entry.getInstanceOID());
				}
				else{
					break;
				}
			}
			if (entry == null) {
				for(int k=0;k<attributesList.size();k++){
					varb=(SnmpVarBind)attributesList.elementAt(k);
					try{
						AgentUtil.throwNoNextObject();
					}
					catch (AgentSnmpException e) {
						index =((Integer)varbindIndexHash.get(varb)).intValue();
						failedList.addElement(new VarBindAndFailure(e,index));
					}
				}
			}
		}
		pe.setFailedList(failedList);
	}

	/**
	 * This method is used for sending Notification/Traps
	* @param trapHash List of Attributes(Sub-Ids in Integer) - Instance(int []) pairs
	*/

	public void sendTraps(Hashtable trapHash) {

		Hashtable notifHash = new Hashtable();
		Vector objectVec = new Vector();
		Hashtable instanceHash = new Hashtable();

		for(Enumeration enumer = trapHash.keys();enumer.hasMoreElements();){
			Integer column = (Integer)enumer.nextElement();
			int[] instance = (int[])trapHash.get(column);
			switch(column.intValue()){
				case AAPLICATIONUSERNAME:
					objectVec.addElement("aaplicationUserName");
					notifHash.put("aaplicationUserTable",objectVec);
					instanceHash.put("aaplicationUserTable",instance);
					agentName.getAclandVaclTableExampleTrap().sendTableNotifications(notifHash,instanceHash,null);
					break;
			}
			objectVec.removeAllElements();
			instanceHash.clear();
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

	/**
	 * Used for remvoing a row from this Table
	* @param entry Entry object representing a row in this Table
	* @throws AgentSnmpException Exception is thrown, if row cannot be deleted
	*/

	private void remove(AaplicationUserEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	/**
	 * Used for adding a row to this table
	* @param entry Entry object representing a row in this Table
	* @throws AgentSnmpException Exception is thrown, if row is not added properly
	*/

	private void addRow(AaplicationUserEntry entry)
				throws AgentSnmpException{

		tModelComplete.addRow(entry);
	}

	/**
	 * To Check whether the Status of this row is ACTIVE
	* @param entry Entry object representing a row in this Table
	* @return true, if the Status of this row is ACTIVE
	* @throws AgentException
	*/

	boolean checkForRowStatus(AaplicationUserEntry entry)
			throws AgentException{

		if(entry.getAaplictionUserTableStatus().intValue() == ACTIVE){
			return true;
		}
		else{
			return false;
		}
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
		AaplicationUserEntry entry = agentName.getAaplicationUserEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setAaplicationUserId(valueForAaplicationUserId);
			entry.setAaplicationUserName(valueForAaplicationUserName);
			entry.setAaplictionUserTableStatus(valueForAaplictionUserTableStatus);
			addRow(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
