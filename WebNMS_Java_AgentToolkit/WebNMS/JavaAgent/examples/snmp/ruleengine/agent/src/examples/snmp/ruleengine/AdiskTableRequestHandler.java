/*$Id: AdiskTableRequestHandler.java,v 1.3 2009/12/10 06:37:58 tjyothi Exp $*/
/* Copyright (c)  1996 - 2004   Adventnet, Inc. All Rights Reserved.
 * PLEASE READ THE ASSOCIATED COPYRIGHTS FILE FOR MORE DETAILS.
 * ADVENTNET, INC. MAKES NO REPRESENTATIONS OR WARRANTIES  ABOUT THE
 * SUITABILITY OF THE SOFTWARE, EITHER EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE IMPLIED WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE, OR NON-INFRINGEMENT.
 * ADVENTNET, INC. SHALL NOT BE LIABLE FOR ANY DAMAGES SUFFERED BY LICENSEE 
 * AS A RESULT OF USING, MODIFYING OR DISTRIBUTING THIS SOFTWARE
 * OR ITS DERIVATIVES.
 */

/**
 * @Version : 6.0.0 Thu Dec 09 16:13:00 GMT+05:30 2004
 * @Author  : AdventNet Agent Toolkit Java Edition
 */

// Any changes made to this file will be lost, if regenerated. 
// User code should be added within user tags for code merging support, if regenerated.

// Package Name (Dont Delete this comment)
package examples.snmp.ruleengine;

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

// RuleEngine API Imports
import com.adventnet.ruleengine.framework.RuleEngineFactory;

// Java Imports
import java.io.File; 
import java.util.Hashtable;
import java.util.Vector;
import java.util.Enumeration;


/** 
 * Handles all requests under
 * adiskTable group
 */ 

public class AdiskTableRequestHandler extends BaseTableRequestHandler{

	final static int ADISKID = 1;
	final static int ADISKNAME = 2;
	final static int ADISKCAPACITY = 3;
	final static int ADISKUSED = 4;
	final static int ADISKFREE = 5;


	private final static int[]adiskTableOidRep = {1,3,6,1,4,1,2162,4,2,1,1};

	/**
	 * To get OID array of this Table Group
	* @return OID array of this Table Group
	*/

	public static int[] getAdiskTableOidRep(){
		return adiskTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getAdiskTableOidRep();
	}
	RuleengineExample agentName = null;

	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;

	/**
	* Used for retreiving Sub-Ids of the Attributes in this Table Group
	* @return array of Sub-Ids of the Attributes in this Table group
	**/

	protected int[] getSubidList(){
		int[] subidList = {1,2,3,4,5};
		return subidList;
	}

	public AdiskTableRequestHandler(RuleengineExample agentRef){

		tModelComplete =  new AgentTableModel();
		agentName = agentRef;

		AdiskTableXMLToVector xmlToVector = new AdiskTableXMLToVector(RuleengineExample.agentDir + File.separator + "xmlFiles" + File.separator +  "AGENT-SAMPLE-MIB", "AdiskTable.xml", agentName);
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
			objectHash.put("ADISKID",new Integer(1));
			objectHash.put("ADISKNAME",new Integer(2));
			objectHash.put("ADISKCAPACITY",new Integer(3));
			objectHash.put("ADISKUSED",new Integer(4));
			objectHash.put("ADISKFREE",new Integer(5));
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
			objectTypeHash.put("ADISKID",new Integer(2));
			objectTypeHash.put("ADISKNAME",new Integer(4));
			objectTypeHash.put("ADISKCAPACITY",new Integer(2));
			objectTypeHash.put("ADISKUSED",new Integer(2));
			objectTypeHash.put("ADISKFREE",new Integer(2));
		}
		return objectTypeHash;
	}


	/**
	 * This method along with processGetRequest, will be used for processing the incoming GET Requests
	* @param pe VarbindRequestEvent
	* @param entry Entry Object, which contains getter/setter methods for the attributes in this Table Group
	* @param attributesList List of SnmpVarbinds of Attributes for which GET Request is to be perfortmed
	* @param varbindIndexHash Hashtable for storing the index of the incoming varbinds
	* @return List of Objects, for which GET is failed
	*/

	protected Vector processReadRequest(VarBindRequestEvent pe,
					AdiskEntry entry,Vector attributesList,
					Hashtable varbindIndexHash){

		SnmpVarBind varb = null;
		Vector failedList = new Vector();
		int columnID=0;
		int index = 0;

		for(int i=0;i<attributesList.size();i++){
			varb = (SnmpVarBind)attributesList.elementAt(i);
			int[] oid = (int[]) varb.getObjectID().toValue();

			if (oid.length < adiskTableOidRep.length + 1){
				columnID =ADISKID;
			}
			else{
				columnID = oid[adiskTableOidRep.length];
			}

			try {
				Object toReturn = null;

				switch(columnID){
					case ADISKID:
						toReturn = entry.getAdiskID();
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						SnmpInt var0 = new SnmpInt(((Integer )toReturn).intValue());
						varb.setVariable(var0);
						break;

					case ADISKNAME:
						toReturn = entry.getAdiskName();
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var1 = new SnmpString((String )toReturn);
						varb.setVariable(var1);
						break;

					case ADISKCAPACITY:
						toReturn = entry.getAdiskCapacity();
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
						varb.setVariable(var2);
						break;

					case ADISKUSED:
						toReturn = entry.getAdiskUsed();
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
						varb.setVariable(var3);
						break;

					case ADISKFREE:
						toReturn = entry.getAdiskFree();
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
				index =((Integer)varbindIndexHash.get(varb)).intValue();

				if(exp instanceof AgentException){
					AgentException ae = (AgentException )exp;
					AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(), ae);
					utils.handleError(ase);
					failedList.addElement(new VarBindAndFailure(ase,index));
				}
				else if(exp instanceof AgentSnmpException){
					utils.handleError(exp);
					failedList.addElement(new VarBindAndFailure((AgentSnmpException)exp,index));
				}
				utils.handleError(exp);
				failedList.addElement(new VarBindAndFailure(
						new AgentSnmpException("Exception occurred: ", SnmpAPI.SNMP_ERR_GENERR) ,index));
			}
			SnmpOID objectId 
				= AgentUtil.getColumnarOid(adiskTableOidRep,columnID,entry.getInstanceOID());
			varb.setObjectID(objectId);
		}
		 return failedList;
	}

	/**
	* This method along with the ProcessSetRequest is used for processing the Incoming Set Requests
	* @param instanceString Index of the row in which SET Request is to be performed
	* @param list List of SnmpVarbinds of Attributes for which SET is performed
	* @param pe VarbindRequest Event
	* @param varbindIndexHash Hashtable for storing the index of the incoming varbinds
	* @return  List of Objects, for which SET is failed
	*/

	public Vector processWriteRequest(String instanceString,
					Vector list,VarBindRequestEvent pe,
					Hashtable varbindIndexHash){

		SnmpVar[] indexVar = null;
		Hashtable trapHash = new Hashtable();

		Vector columnsList = new Vector();
		AdiskEntry entry = null;
		SnmpVarBind varb = null;
		Hashtable toSendHash = new Hashtable();
		Vector failedList = new Vector();
		Hashtable indexHash = new Hashtable();
		Integer index = new Integer(0);
		boolean newRow = false;

		int[] instArray = utils.stringToIntArray(instanceString);

		try{
			indexVar = new SnmpVar[1];
			byte[] type = {
				SnmpAPI.INTEGER
			  };

			// Resolving the Index
			indexVar = AgentUtil.resolveIndex(instArray, type );
			if(indexVar == null){
				AgentUtil.throwWrongValue(pe.getVersion());
			}
		}catch(Exception ex){
			varb = (SnmpVarBind)list.elementAt(0);
			index =(Integer)varbindIndexHash.get(varb);
			failedList.addElement(new VarBindAndFailure((AgentSnmpException)ex,index.intValue()));
			return failedList;
		}

		entry = (AdiskEntry )tModelComplete.get(instArray);

		if(entry == null && !pe.isRollback()) {
			entry =  agentName.getAdiskEntryInstance();
			entry.setAgentRef(agentName);
			entry.setInstanceOID(instArray);
			try{
				entry.setAdiskID((Integer )indexVar[0].getVarObject());
				addRow(entry);
				newRow = true;
			}catch(Exception exp){
				varb = (SnmpVarBind)list.elementAt(0);
				index =(Integer)varbindIndexHash.get(varb);
				if(exp instanceof AgentException){
					AgentException ae = (AgentException )exp;
					AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(), ae);
					failedList.addElement(new VarBindAndFailure(ase,index.intValue()));
					utils.handleError(ase);
				}
				else if(exp instanceof AgentSnmpException){
					utils.handleError(exp);
					failedList.addElement(new VarBindAndFailure((AgentSnmpException)exp,index.intValue()));
				}
				return failedList;
			}
		}

		int size = list.size();
		for(int i=0;i<size;i++){
			try{
				varb = (SnmpVarBind)list.elementAt(i);
				SnmpVar var =  varb.getVariable();
				// For Atomic SET handling
				if(var instanceof SnmpInt) {
					Integer value = (Integer )var.getVarObject();
					if(value.intValue() == REMOVE_ENTRY) {
						if(entry != null && pe.isRollback()){
							remove(entry);
						}
						return failedList;
					}
				}
				int[] oid = (int[]) varb.getObjectID().toValue();
				int columnID = oid[adiskTableOidRep.length];
				index =(Integer)varbindIndexHash.get(varb);
				indexHash.put(new Integer(columnID),index);

				switch(columnID){
					case ADISKID:
						AgentUtil.throwNotWritable(pe.getVersion());

						break;

					case ADISKNAME:
						// Check for the proper instance
						if(!(var instanceof SnmpString )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						String adiskNameStr = (String )var.getVarObject();
						toSendHash.put(new Integer(ADISKNAME),adiskNameStr);

						trapHash.put(new Integer(ADISKNAME),instArray);
						columnsList.removeElement(new Integer(ADISKNAME));
						columnsList.addElement(new Integer(ADISKNAME));
						break;

					case ADISKCAPACITY:
						// Check for the proper instance
						if(!(var instanceof SnmpInt )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						Integer adiskCapacityStr = (Integer )var.getVarObject();
						toSendHash.put(new Integer(ADISKCAPACITY),adiskCapacityStr);

						columnsList.removeElement(new Integer(ADISKCAPACITY));
						columnsList.addElement(new Integer(ADISKCAPACITY));
						break;

					case ADISKUSED:
						// Check for the proper instance
						if(!(var instanceof SnmpInt )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						Integer adiskUsedStr = (Integer )var.getVarObject();
						toSendHash.put(new Integer(ADISKUSED),adiskUsedStr);

						trapHash.put(new Integer(ADISKUSED),instArray);
						columnsList.removeElement(new Integer(ADISKUSED));
						columnsList.addElement(new Integer(ADISKUSED));
						break;

					case ADISKFREE:
						// Check for the proper instance
						if(!(var instanceof SnmpInt )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						Integer adiskFreeStr = (Integer )var.getVarObject();
						toSendHash.put(new Integer(ADISKFREE),adiskFreeStr);

						columnsList.removeElement(new Integer(ADISKFREE));
						columnsList.addElement(new Integer(ADISKFREE));
						break;

					default:
						AgentUtil.throwNoCreation(pe.getVersion());
				} //end of switch
			}catch(Exception exp){
				if(pe.isRollback()){
					toSendHash.clear();
				}
				// Removing Row if this is a newly added row with multi-var set and one set fails
				if (newRow && ! pe.isRollback()&& size==1) {
					try {
						toSendHash.clear();
						remove(entry);
					} catch (Exception ee) {
					}
				}

				if(exp instanceof AgentException){
					AgentException ae = (AgentException )exp;
					AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(), ae);
					failedList.addElement(new VarBindAndFailure(ase,index.intValue()));
					utils.handleError(ase);
					break;
				}
				else if(exp instanceof AgentSnmpException){
					utils.handleError(exp);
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
					if (newRow && ! pe.isRollback()&& size==1) {
						try {
							remove(entry);
						} catch (Exception ee) { }
					}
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
	*/

	protected void processGetRequest(Vector varbinds,
 					 Vector nodes,
					 VarBindRequestEvent pe) {

		AdiskEntry entry = null;
		SnmpVarBind varb = null;
		AgentNode node = null;
		Hashtable instanceAttributesMap = new Hashtable();
		Vector instanceList = new Vector();
		String insString = null;
		int instArray[] = null;
		Vector attributesList = null;
		Vector failedList = new Vector();
		Hashtable varbindIndexHash = new Hashtable();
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
				if (oid.length < adiskTableOidRep.length + 2) {
					AgentUtil.throwNoSuchInstance(pe.getVersion());
				}
				instArray = AgentUtil.getInstance(oid,adiskTableOidRep.length + 1);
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
			entry = (AdiskEntry)tModelComplete.get(instArray);
			attributesList = (Vector)instanceAttributesMap.get(insString);

			if (entry == null) {
				for(int k=0;k<attributesList.size();k++){
					varb=(SnmpVarBind)attributesList.elementAt(k);
					try{
						// For Atomic SET handling
						varb.setVariable(new SnmpInt(REMOVE_ENTRY));
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					catch (AgentSnmpException e) {
						index =((Integer)varbindIndexHash.get(varb)).intValue();
						failedList.addElement(new VarBindAndFailure(e,index));
					}
				}
			}
			else{
				readFailedList = processReadRequest(pe,entry,attributesList,varbindIndexHash);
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

		SnmpVarBind varb = null;
		AgentNode node = null;
		Hashtable instanceAttributesMap = new Hashtable();
		Vector instanceList = new Vector();
		String insString = null;
		int instArray[] = null;
		Vector attributesList = null;
		Vector failedList = new Vector();
		Hashtable varbindIndexHash = new Hashtable();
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
				if (oid.length < adiskTableOidRep.length + 2) {
					AgentUtil.throwNoCreation(pe.getVersion());
				}
				instArray = AgentUtil.getInstance(oid,adiskTableOidRep.length + 1);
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
				pe.setFailedList(failedList);
				break;
			}
		} 

		for(int a=0;a < instanceList.size();a++){
			insString = (String)instanceList.elementAt(a);
			attributesList = (Vector) instanceAttributesMap.get(insString);

			writeFailedList = processWriteRequest(insString,attributesList,pe,varbindIndexHash);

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

		AdiskEntry entry = null;
		SnmpVarBind varb = null;
		AgentNode node = null;
		Hashtable instanceAttributesMap = new Hashtable();
		Vector instanceList = new Vector();
		String insString = null;
		int instArray[] = null;
		Vector attributesList = null;
		Vector failedList = new Vector();
		Hashtable varbindIndexHash = new Hashtable();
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

			if (oid.length < adiskTableOidRep.length + 2) {
				firstVector.addElement(varb);
				continue;
			}
			instArray = AgentUtil.getInstance(oid,adiskTableOidRep.length + 1);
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
				entry = ( AdiskEntry )tModelComplete.getFirstEntry();
			}
			else{
				instArray=utils.stringToIntArray(insString);
				entry = (AdiskEntry)tModelComplete.getNext(instArray);
			}
			while(entry != null){
				readFailedList = processReadRequest(pe,entry,attributesList,varbindIndexHash);
				if(readFailedList.size()>0){
					entry = (AdiskEntry )tModelComplete.getNext(entry.getInstanceOID());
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

		Hashtable instanceHash = new Hashtable();

		for(Enumeration enumer = trapHash.keys();enumer.hasMoreElements();){
			Integer column = (Integer)enumer.nextElement();
			switch(column.intValue()){
				case ADISKNAME:
					RuleEngineFactory.getRule().execute(5);
					break;
				case ADISKUSED:
					RuleEngineFactory.getRule().execute(7);
					break;
			}
		}
	}


	/**
	 * Used for remvoing a row from this Table
	* @param entry Entry object representing a row in this Table
	* @throws AgentSnmpException Exception is thrown, if row cannot be deleted
	*/

	private void remove(AdiskEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	/**
	 * Used for adding a row to this table
	* @param entry Entry object representing a row in this Table
	* @throws AgentSnmpException Exception is thrown, if row is not added properly
	*/

	private void addRow(AdiskEntry entry)
				throws AgentSnmpException{

		tModelComplete.addRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewAdiskEntry(
					Integer valueForAdiskID,
					String valueForAdiskName,
					Integer valueForAdiskCapacity,
					Integer valueForAdiskUsed,
					Integer valueForAdiskFree){

		String instString = createInstanceForAdiskEntry(
						valueForAdiskID);
		return createAndAddAdiskEntry(instString,
 					valueForAdiskID,
 					valueForAdiskName,
 					valueForAdiskCapacity,
 					valueForAdiskUsed,
 					valueForAdiskFree);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForAdiskEntry(
					Integer valueForAdiskID){

		int[] inst = null;
		int[] ins = null;
		int insInt = valueForAdiskID.intValue();
		ins = new int[]{insInt};
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString(inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddAdiskEntry(String instString, 
					Integer valueForAdiskID, 
					String valueForAdiskName, 
					Integer valueForAdiskCapacity, 
					Integer valueForAdiskUsed, 
					Integer valueForAdiskFree){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		AdiskEntry entry = agentName.getAdiskEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setAdiskID(valueForAdiskID);
			entry.setAdiskName(valueForAdiskName);
			entry.setAdiskCapacity(valueForAdiskCapacity);
			entry.setAdiskUsed(valueForAdiskUsed);
			entry.setAdiskFree(valueForAdiskFree);
			addRow(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
