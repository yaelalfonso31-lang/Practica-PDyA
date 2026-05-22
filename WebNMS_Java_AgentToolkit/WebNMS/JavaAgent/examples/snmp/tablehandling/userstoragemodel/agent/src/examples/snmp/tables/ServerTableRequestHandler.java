/*$Id: ServerTableRequestHandler.java,v 1.4 2009/08/26 04:29:16 babji Exp $*/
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
import com.adventnet.snmp.snmp2.SnmpIpAddress;
import com.adventnet.snmp.snmp2.SnmpTimeticks;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.AgentNode;
import com.adventnet.snmp.snmp2.agent.AgentSnmpException;
import com.adventnet.snmp.snmp2.agent.BaseTableRequestHandler;
import com.adventnet.snmp.snmp2.agent.AgentUtil;
import com.adventnet.snmp.snmp2.agent.ChangeEvent;
import com.adventnet.snmp.snmp2.agent.VarBindRequestEvent;
import com.adventnet.snmp.snmp2.agent.VarBindAndFailure;

// Agent Utility API Imports
import com.adventnet.utils.agent.TableModelListenerExt;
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
 * serverTable group
 */

public class ServerTableRequestHandler extends BaseTableRequestHandler{

	final static int SERVERNAME = 1;
	final static int SERVERADDRESS = 2;
	final static int SERVERPORT = 3;
	final static int SERVERTYPE = 4;
	final static int SERVERDESCR = 5;
	final static int SERVERUPTIME = 6;
	final static int SERVERSTATUS = 7;
	final static int SERVERROWSTATUS = 8;
	final static int COLUMNCOUNT = 7;


	private final static int[]serverTableOidRep = {1,3,6,1,4,1,2162,300,1,1};

	/**
	 * To get OID array of this Table Group
	* @return OID array of this Table Group
	*/

	public static int[] getServerTableOidRep(){
		return serverTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getServerTableOidRep();
	}
	UserStorageModelAgent agentName = null;

	// For Atomic SET handling
	private Hashtable virtualEntries = null;


	TableModelListenerExt tableListener = new ServerTableModelListener();

	/**
	* Used for retreiving Sub-Ids of the Attributes in this Table Group
	* @return array of Sub-Ids of the Attributes in this Table group
	**/

	protected int[] getSubidList(){
		int[] subidList = {1,2,3,4,5,6,7,8};
		return subidList;
	}

	public ServerTableRequestHandler(UserStorageModelAgent agentRef){

		this.addTableListener(tableListener);
		virtualEntries = new Hashtable();
		agentName = agentRef;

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
			objectHash.put("SERVERNAME",new Integer(1));
			objectHash.put("SERVERADDRESS",new Integer(2));
			objectHash.put("SERVERPORT",new Integer(3));
			objectHash.put("SERVERTYPE",new Integer(4));
			objectHash.put("SERVERDESCR",new Integer(5));
			objectHash.put("SERVERUPTIME",new Integer(6));
			objectHash.put("SERVERSTATUS",new Integer(7));
			objectHash.put("SERVERROWSTATUS",new Integer(8));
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
			objectTypeHash.put("SERVERNAME",new Integer(4));
			objectTypeHash.put("SERVERADDRESS",new Integer(64));
			objectTypeHash.put("SERVERPORT",new Integer(2));
			objectTypeHash.put("SERVERTYPE",new Integer(2));
			objectTypeHash.put("SERVERDESCR",new Integer(4));
			objectTypeHash.put("SERVERUPTIME",new Integer(67));
			objectTypeHash.put("SERVERSTATUS",new Integer(2));
			objectTypeHash.put("SERVERROWSTATUS",new Integer(2));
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
					ServerEntry entry,Vector attributesList,
					Hashtable varbindIndexHash){

		SnmpVarBind varb = null;
		Vector failedList = new Vector();
		int columnID=0;
		int index = 0;

		for(int i=0;i<attributesList.size();i++){
			varb = (SnmpVarBind)attributesList.elementAt(i);
			int[] oid = (int[]) varb.getObjectID().toValue();

			if (oid.length < serverTableOidRep.length + 1){
				columnID =SERVERNAME;
			}
			else{
				columnID = oid[serverTableOidRep.length];
			}

			if(columnID == SERVERROWSTATUS){
				SnmpVar var = varb.getVariable();
				if(var.getType() == SnmpAPI.INTEGER &&
								((Integer)var.getVarObject()).intValue() == DESTROY){
					varb.setVariable(new SnmpInt(VIRTUAL));
					continue;
				}
			}

			try {
				if(! checkForRowStatus(entry)){
					if(columnID != SERVERROWSTATUS){
						if(pe.getVarBindList().size() > 1){
							//varb.setVariable(new SnmpNull());
							SnmpOID objectId
								=AgentUtil.getColumnarOid(serverTableOidRep,columnID,entry.getInstanceOID());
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
					case SERVERNAME:
						toReturn = entry.getServerName();
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var0 = new SnmpString((String )toReturn);
						varb.setVariable(var0);
						break;

					case SERVERADDRESS:
						toReturn = entry.getServerAddress();
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpIpAddress var1 = new SnmpIpAddress((String )toReturn);
						varb.setVariable(var1);
						break;

					case SERVERPORT:
						toReturn = entry.getServerPort();
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
						varb.setVariable(var2);
						break;

					case SERVERTYPE:
						toReturn = entry.getServerType();
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
						varb.setVariable(var3);
						break;

					case SERVERDESCR:
						toReturn = entry.getServerDescr();
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var4 = new SnmpString((String )toReturn);
						varb.setVariable(var4);
						break;

					case SERVERUPTIME:
						toReturn = entry.getServerUpTime();
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						SnmpTimeticks var5 = new SnmpTimeticks(((Long )toReturn).longValue());
						varb.setVariable(var5);
						break;

					case SERVERSTATUS:
						toReturn = entry.getServerStatus();
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						SnmpInt var6 = new SnmpInt(((Integer )toReturn).intValue());
						varb.setVariable(var6);
						break;

					case SERVERROWSTATUS:
						toReturn = entry.getServerRowStatus();
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						SnmpInt var7 = new SnmpInt(((Integer )toReturn).intValue());
						varb.setVariable(var7);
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
				= AgentUtil.getColumnarOid(serverTableOidRep,columnID,entry.getInstanceOID());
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
		ServerEntry entry = null;
		SnmpVarBind varb = null;
		Hashtable toSendHash = new Hashtable();
		Vector failedList = new Vector();
		Hashtable indexHash = new Hashtable();
		Integer index = new Integer(0);
		boolean newEntry = false;
		boolean deleted = false;

		int[] instArray = utils.stringToIntArray(instanceString);

		try{
			indexVar = new SnmpVar[1];
			byte[] type = {
				SnmpAPI.STRING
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
		entry = (ServerEntry )tableListener.get(instArray);

		if(entry != null ){
			try{
				if(! checkForRowStatus(entry)){
					toSendHash.put(new Integer(SERVERROWSTATUS),new Integer(NOT_READY));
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
				int columnID = oid[serverTableOidRep.length];
				index =(Integer)varbindIndexHash.get(varb);
				indexHash.put(new Integer(columnID),index);

				switch(columnID){
					case SERVERNAME:
						AgentUtil.throwNotWritable(pe.getVersion());
						break;

					case SERVERADDRESS:
						// Check for the proper instance
						if(!(var instanceof SnmpIpAddress)){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						String serverAddressStr = (String )var.getVarObject();
						if((entry == null && !newEntry) || deleted){
							AgentUtil.throwNoCreation(pe.getVersion());
						}
						else{
							toSendHash.put(new Integer(SERVERADDRESS),serverAddressStr);
						}

						columnsList.removeElement(new Integer(SERVERADDRESS));
						columnsList.addElement(new Integer(SERVERADDRESS));
						break;

					case SERVERPORT:
						// Check for the proper instance
						if(!(var instanceof SnmpInt )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						Integer serverPortStr = (Integer )var.getVarObject();
						if((entry == null && !newEntry) || deleted){
							AgentUtil.throwNoCreation(pe.getVersion());
						}
						else{
							toSendHash.put(new Integer(SERVERPORT),serverPortStr);
						}

						columnsList.removeElement(new Integer(SERVERPORT));
						columnsList.addElement(new Integer(SERVERPORT));
						break;

					case SERVERTYPE:
						// Check for the proper instance
						if(!(var instanceof SnmpInt )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						Integer serverTypeStr = (Integer )var.getVarObject();
						if((entry == null && !newEntry) || deleted){
							AgentUtil.throwNoCreation(pe.getVersion());
						}
						else{
							toSendHash.put(new Integer(SERVERTYPE),serverTypeStr);
						}

						columnsList.removeElement(new Integer(SERVERTYPE));
						columnsList.addElement(new Integer(SERVERTYPE));
						break;

					case SERVERDESCR:
						// Check for the proper instance
						if(!(var instanceof SnmpString )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						String serverDescrStr = (String )var.getVarObject();
						if((entry == null && !newEntry) || deleted){
							AgentUtil.throwNoCreation(pe.getVersion());
						}
						else{
							toSendHash.put(new Integer(SERVERDESCR),serverDescrStr);
						}

						columnsList.removeElement(new Integer(SERVERDESCR));
						columnsList.addElement(new Integer(SERVERDESCR));
						break;

					case SERVERUPTIME:
						// Check for the proper instance
						if(!(var instanceof SnmpTimeticks )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						Long serverUpTimeStr = (Long )var.getVarObject();
						if((entry == null && !newEntry) || deleted){
							AgentUtil.throwNoCreation(pe.getVersion());
						}
						else{
							toSendHash.put(new Integer(SERVERUPTIME),serverUpTimeStr);
						}

						columnsList.removeElement(new Integer(SERVERUPTIME));
						columnsList.addElement(new Integer(SERVERUPTIME));
						break;

					case SERVERSTATUS:
						// Check for the proper instance
						if(!(var instanceof SnmpInt )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						Integer serverStatusStr = (Integer )var.getVarObject();
						if((entry == null && !newEntry) || deleted){
							AgentUtil.throwNoCreation(pe.getVersion());
						}
						else{
							toSendHash.put(new Integer(SERVERSTATUS),serverStatusStr);
						}

						columnsList.removeElement(new Integer(SERVERSTATUS));
						columnsList.addElement(new Integer(SERVERSTATUS));
						break;

					case SERVERROWSTATUS:
						SnmpInt varInt = (SnmpInt) var;
						int nRowStatus = varInt.intValue();

						if(toSendHash.size() > 0 ){
							toSendHash.remove(new Integer(SERVERROWSTATUS));
						}
						RowStatusHandlerInterface rowEntry = entry;
						boolean forGoAndWait = validateAndSetRowStatus(nRowStatus,pe,toSendHash,rowEntry,instanceString);

						if(forGoAndWait){
							newEntry = true;
						}
						if (nRowStatus == DESTROY){
							if(entry == null && ! newEntry) {
								AgentUtil.throwNoCreation(pe.getVersion());
							}
							else {
								toSendHash.clear();
								if(! newEntry) {
									toSendHash.put(new Integer(SERVERROWSTATUS),new Integer(DESTROY));
								}
								deleted=true;
								if(entry != null) {
									virtualEntries.put(instanceString, entry);
								}
							}
						}
						else{
							deleted = false;
						}
						columnsList.removeElement(new Integer(SERVERROWSTATUS));
						columnsList.addElement(new Integer(SERVERROWSTATUS));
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
				tableListener.modifyRow(instanceString,toSendHash,columnsList);
			}catch(Exception exp){
				if(exp instanceof AgentException){
					Integer temp = tableListener.getFailedSubId();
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
	*/

	protected void processGetRequest(Vector varbinds,
 					 Vector nodes,
					 VarBindRequestEvent pe) {

		ServerEntry entry = null;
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
				if (oid.length < serverTableOidRep.length + 2) {
					AgentUtil.throwNoSuchInstance(pe.getVersion());
				}
				instArray = AgentUtil.getInstance(oid,serverTableOidRep.length + 1);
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
			entry = (ServerEntry)tableListener.get(instArray);
			attributesList = (Vector)instanceAttributesMap.get(insString);

			if (entry == null) {
				for(int k=0;k<attributesList.size();k++){
					varb=(SnmpVarBind)attributesList.elementAt(k);
					oid = (int[]) varb.getObjectID().toValue();
					columnID = oid[serverTableOidRep.length];
					if(columnID == SERVERROWSTATUS){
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
				if (oid.length < serverTableOidRep.length + 2) {
					AgentUtil.throwNoCreation(pe.getVersion());
				}
				instArray = AgentUtil.getInstance(oid,serverTableOidRep.length + 1);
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

		ServerEntry entry = null;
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

			if (oid.length < serverTableOidRep.length + 2) {
				firstVector.addElement(varb);
				continue;
			}
			instArray = AgentUtil.getInstance(oid,serverTableOidRep.length + 1);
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
				entry = (ServerEntry)tableListener.getFirstEntry();
			}
			else{
				instArray=utils.stringToIntArray(insString);
				entry = (ServerEntry)tableListener.getNext(instArray);
			}
			while(entry != null){
				readFailedList = processReadRequest(pe,entry,attributesList,varbindIndexHash);
				if(readFailedList.size()>0){
					entry = (ServerEntry )tableListener.getNext(entry.getInstanceOID());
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
	* This method is used for validating and setting the RowStatus of the Entry
	* @param nRowStatus Status of the Row
	* @param pe VarbindRequest Event
	* @param toSendHash Hashtable containing Attribute(String) - value to be Set(Object) pairs
	* @param entry Entry Object, which contains getter/setter methods for the attributes in this Table Group
	* @param instanceString Index of the row in which SET Request is to be performed
	* @throws Exception if the validated Row is inconsistent
	* @return  true, if row status is CREATE_AND_GO or CREATE_AND_WAIT, else false
	*/

	public boolean validateAndSetRowStatus(int nRowStatus,
				VarBindRequestEvent pe,
				Hashtable toSendHash,
				RowStatusHandlerInterface entry,
				 String instanceString ) throws Exception{

		if (nRowStatus == VIRTUAL){
			RowStatusHandlerInterface virtualEntry =(RowStatusHandlerInterface )virtualEntries.get(instanceString);
			if(virtualEntry == null){
				AgentUtil.throwInconsistentName(pe.getVersion());
			}
			tableListener.addRow(virtualEntry);
			virtualEntries.remove(instanceString);
			return false;
		}

		if ((nRowStatus < ACTIVE) || (nRowStatus > DESTROY)){
			AgentUtil.throwInconsistentValue(pe.getVersion());
		}

		if(nRowStatus == NOT_READY){
			AgentUtil.throwInconsistentValue(pe.getVersion());
		}

		if (nRowStatus == NOT_IN_SERVICE ){
			if (entry == null){
				AgentUtil.throwInconsistentValue(pe.getVersion());
			}
			toSendHash.put(new Integer(SERVERROWSTATUS),new Integer(NOT_IN_SERVICE ));
			return false;
		}

		if (nRowStatus == ACTIVE){
			if (entry == null){
				AgentUtil.throwInconsistentValue(pe.getVersion());
			}
			toSendHash.put(new Integer(SERVERROWSTATUS),new Integer(ACTIVE ));
			return false;
		}

		if(nRowStatus == CREATE_AND_GO || nRowStatus == CREATE_AND_WAIT){
			if (entry != null){
				AgentUtil.throwInconsistentValue(pe.getVersion());
			}
			if (nRowStatus == CREATE_AND_GO){
				toSendHash.put(new Integer(SERVERROWSTATUS),new Integer(ACTIVE));
			}
			else{
				toSendHash.put(new Integer(SERVERROWSTATUS),new Integer(NOT_READY));
			}
			return true;
		}

		return false;
	}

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

	private void remove(ServerEntry entry)
				throws AgentSnmpException{

		try{
			tableListener.deleteRow(entry.getInstanceOID());
		}catch (Exception e){
			throw new AgentSnmpException("row cannot be deleted");
		}
	}

	/**
	 * Used for adding a row to this table
	* @param entry Entry object representing a row in this Table
	* @throws AgentSnmpException Exception is thrown, if row is not added properly
	*/

	private void addRow(ServerEntry entry)
				throws AgentSnmpException{

		try{
			tableListener.addRow(entry);
		}catch (Exception e){
			throw new AgentSnmpException("row cannot be added");
		}
	}

	/**
	 * To Check whether the Status of this row is ACTIVE
	* @param entry Entry object representing a row in this Table
	* @return true, if the Status of this row is ACTIVE
	* @throws AgentException
	*/

	boolean checkForRowStatus(ServerEntry entry)
			throws AgentException{

		if(entry.getServerRowStatus().intValue() == ACTIVE){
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
	public boolean createAndAddNewServerEntry(
					String valueForServerName,
					String valueForServerAddress,
					Integer valueForServerPort,
					Integer valueForServerType,
					String valueForServerDescr,
					Long valueForServerUpTime,
					Integer valueForServerStatus,
					Integer valueForServerRowStatus){

		String instString = createInstanceForServerEntry(
						valueForServerName);
		return createAndAddServerEntry(instString,
 					valueForServerName,
 					valueForServerAddress,
 					valueForServerPort,
 					valueForServerType,
 					valueForServerDescr,
 					valueForServerUpTime,
 					valueForServerStatus,
 					valueForServerRowStatus);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForServerEntry(
					String valueForServerName){

		int[] inst = null;
		int[] ins = null;
		ins = null;
		ins = utils.stringToIntegerArray(valueForServerName);
		ins = utils.addIntArrays(new int[]{ins.length}, ins);
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString(inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddServerEntry(String instString,
					String valueForServerName,
					String valueForServerAddress,
					Integer valueForServerPort,
					Integer valueForServerType,
					String valueForServerDescr,
					Long valueForServerUpTime,
					Integer valueForServerStatus,
					Integer valueForServerRowStatus){

		int[] inst = utils.stringToIntArray(instString);
		if(tableListener.get(inst) != null){
			return false;
		}
		ServerEntry entry = agentName.getServerEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setServerName(valueForServerName);
			entry.setServerAddress(valueForServerAddress);
			entry.setServerPort(valueForServerPort);
			entry.setServerType(valueForServerType);
			entry.setServerDescr(valueForServerDescr);
			entry.setServerUpTime(valueForServerUpTime);
			entry.setServerStatus(valueForServerStatus);
			entry.setServerRowStatus(valueForServerRowStatus);
			addRow(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

}
