/* $Id: AgentSystemRequestHandler.java,v 1.6 2009/08/26 04:29:04 babji Exp $ */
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
import com.adventnet.snmp.snmp2.SnmpVar;
import com.adventnet.snmp.snmp2.SnmpVarBind;
import com.adventnet.snmp.snmp2.SnmpString;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.AgentNode;
import com.adventnet.snmp.snmp2.agent.AgentSnmpException;
import com.adventnet.snmp.snmp2.agent.AgentUtil;
import com.adventnet.snmp.snmp2.agent.SimpleRequestHandler;
import com.adventnet.snmp.snmp2.agent.VarBindRequestEvent;
import com.adventnet.snmp.snmp2.agent.VarBindAndFailure;

// Agent Utility API Imports
import com.adventnet.utils.agent.utils;
import  com.adventnet.utils.agent.ScalarModelListener;
import com.adventnet.utilities.common.AgentException;

// Java Imports
import java.util.Hashtable;
import java.util.Vector;


/** 
 * Handles all requests under
 * agentSystem group
 */ 

public class AgentSystemRequestHandler extends SimpleRequestHandler{

	final static int AGENTDESCR = 1;
	final static int AGENTSUPPORTCONTACT = 3;
	final static int AGENTLOCATION = 4;
	final static int AGENTAVAILMEMORY = 5;
	final static int AGENTPLATFORMNAME = 6;

	private final static int[]agentSystemOidRep = {1,3,6,1,4,1,2162,4,1};

	/**
	 * To get OID array of this Scalar Group
	* @return OID array of this Scalar Group
	*/

	public static int[] getAgentSystemOidRep(){
		return agentSystemOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getAgentSystemOidRep();
	}
	public AclandVaclTableExample agentName;

	/**
	* Used for retreiving Sub-Ids of the Attributes in this Scalar Group
	* @return array of Sub-Ids of the Attributes in this Scalar group
	*/
	protected int[] getSubidList(){
		int[] subidList = {1,3,4,5,6};
		return subidList;
	}

	public void setAgentSystemInstrument(AgentSystemInstrument instrument){
		this.addInstrumentHandler(instrument);
	}

	public AgentSystemRequestHandler(AclandVaclTableExample agentRef){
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
			objectHash.put("AGENTDESCR",new Integer(1));
			objectHash.put("AGENTSUPPORTCONTACT",new Integer(3));
			objectHash.put("AGENTLOCATION",new Integer(4));
			objectHash.put("AGENTAVAILMEMORY",new Integer(5));
			objectHash.put("AGENTPLATFORMNAME",new Integer(6));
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
			objectTypeHash.put("AGENTDESCR",new Integer(4));
			objectTypeHash.put("AGENTSUPPORTCONTACT",new Integer(4));
			objectTypeHash.put("AGENTLOCATION",new Integer(4));
			objectTypeHash.put("AGENTAVAILMEMORY",new Integer(4));
			objectTypeHash.put("AGENTPLATFORMNAME",new Integer(4));
		}
		return objectTypeHash;
	}


	/**
	* This method is used for processing the incoming GET Requests
	* @param listOfVarbinds List of SnmpVarbinds for which GET Request is to be performed
	* @param listOfNodes List of AgentNodes for which GET Request is to be performed
	* @param pe VarbindRequestEvent
	*/

	protected void processGetRequest(Vector listOfVarbinds,
					 Vector listOfNodes,
					 VarBindRequestEvent pe) {


		SnmpVarBind varb = null;
		AgentNode node = null;
		Vector failedList = new Vector();
		int nodeSize = listOfNodes.size();

		Hashtable valuesHash = new Hashtable();

		try{
			valuesHash = instrumentHandler.getAttributes();
		}catch(Exception exp){
			try{
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}catch(AgentSnmpException ex){
				for(int j=0;j<listOfVarbinds.size();j++){
					failedList.addElement(new VarBindAndFailure(ex,j));
				}
				pe.setFailedList(failedList);
				return;
			}
		}

		for(int i=0;i<nodeSize;i++){
			try{
				node = (AgentNode)listOfNodes.elementAt(i);
				varb =(SnmpVarBind) listOfVarbinds.elementAt(i);
				if(node == null){
					AgentUtil.throwNoSuchInstance(pe.getVersion());
				}
				int[] oid = (int[] )varb.getObjectID().toValue();
				if(oid.length != agentSystemOidRep.length + 2){
					AgentUtil.throwNoSuchInstance(pe.getVersion());
				}

				int[] inst = AgentUtil.getInstance(oid,agentSystemOidRep.length);
				if(inst[1] != 0){
					AgentUtil.throwNoSuchInstance(pe.getVersion());
				}

				Object toReturn  = null;
				switch(node.getSubId()){
					case AGENTDESCR:	  
						toReturn = valuesHash.get(new Integer(AGENTDESCR));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var0 = new SnmpString((String )toReturn);
						varb.setVariable(var0);
						break;

					case AGENTSUPPORTCONTACT:	  
						toReturn = valuesHash.get(new Integer(AGENTSUPPORTCONTACT));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var1 = new SnmpString((String )toReturn);
						varb.setVariable(var1);
						break;

					case AGENTLOCATION:	  
						toReturn = valuesHash.get(new Integer(AGENTLOCATION));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var2 = new SnmpString((String )toReturn);
						varb.setVariable(var2);
						break;

					case AGENTAVAILMEMORY:	  
						toReturn = valuesHash.get(new Integer(AGENTAVAILMEMORY));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var3 = new SnmpString((String )toReturn);
						varb.setVariable(var3);
						break;

					case AGENTPLATFORMNAME:	  
						toReturn = valuesHash.get(new Integer(AGENTPLATFORMNAME));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var4 = new SnmpString((String )toReturn);
						varb.setVariable(var4);
						break;

					default:
						AgentUtil.throwNoSuchInstance(pe.getVersion());
				} //end of switch
			}catch(Exception exp){
				if(exp instanceof AgentException){
					AgentException ae = (AgentException )exp;
					AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(),ae);
					utils.handleError(ase);
					failedList.addElement(new VarBindAndFailure(ase,i));
				}
				else if(exp instanceof AgentSnmpException){
					utils.handleError(exp);
					failedList.addElement(new VarBindAndFailure((AgentSnmpException )exp,i));
				}
				else{
					utils.handleError(exp);
					failedList.addElement(new VarBindAndFailure(
							new AgentSnmpException("Exception occurred: ", SnmpAPI.SNMP_ERR_GENERR) ,i));
				}
			}
			varb.setObjectID(AgentUtil.getScalarSnmpOID(agentSystemOidRep, node.getSubId()));
		}

		if(!pe.isRollback()){
			pe.setFailedList(failedList);
		}
	}

	/**
	* This method is used for processing the incoming SET Requests
	* @param listOfVarbinds List of SnmpVarbinds for which SET Request is to be performed
	* @param listOfNodes List of Agent Nodes for which SET Request is to be performed

	* @param pe VarbindRequest Event
	*/

	protected void processSetRequest(Vector listOfVarbinds,
					 Vector listOfNodes,
					 VarBindRequestEvent pe) {


		SnmpVarBind varb = null;
		AgentNode node = null;
		Vector failedList = new Vector();
		Hashtable toSendHash = new Hashtable();
		Vector indexList = new Vector();
		Hashtable indexHash = new Hashtable();
		Vector trapVector = new Vector();

		int nodeSize = listOfNodes.size();

		for(int i=0;i<nodeSize;i++){
			try{
				node = (AgentNode)listOfNodes.elementAt(i);
				varb =(SnmpVarBind) listOfVarbinds.elementAt(i);
				if(node == null){
					AgentUtil.throwNoCreation(pe.getVersion());
				}
				int[] oid = (int[] )varb.getObjectID().toValue();
				if(oid.length != agentSystemOidRep.length + 2){
					AgentUtil.throwNoCreation(pe.getVersion());
				}

				int[] inst = AgentUtil.getInstance(oid,agentSystemOidRep.length);
				if(inst[1] != 0){
					AgentUtil.throwNoCreation(pe.getVersion());
				}

				indexHash.put(new Integer(node.getSubId()),new Integer(i));
				SnmpVar var =  varb.getVariable();
				switch(node.getSubId()){
					case AGENTDESCR:	  
						// Check for the proper instance
						if(!(var instanceof SnmpString )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						String agentDescrStr = (String )var.getVarObject();
						toSendHash.put(new Integer(AGENTDESCR),agentDescrStr);

						indexList.removeElement(new Integer(AGENTDESCR));
						indexList.addElement(new Integer(AGENTDESCR));
						break;

					case AGENTSUPPORTCONTACT:	  
						// Check for the proper instance
						if(!(var instanceof SnmpString )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						String agentSupportContactStr = (String )var.getVarObject();
						toSendHash.put(new Integer(AGENTSUPPORTCONTACT),agentSupportContactStr);

						indexList.removeElement(new Integer(AGENTSUPPORTCONTACT));
						indexList.addElement(new Integer(AGENTSUPPORTCONTACT));
						break;

					case AGENTLOCATION:	  
						// Check for the proper instance
						if(!(var instanceof SnmpString )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						String agentLocationStr = (String )var.getVarObject();
						toSendHash.put(new Integer(AGENTLOCATION),agentLocationStr);

						trapVector.addElement(new Integer(AGENTLOCATION));
						indexList.removeElement(new Integer(AGENTLOCATION));
						indexList.addElement(new Integer(AGENTLOCATION));
						break;

					case AGENTAVAILMEMORY:	  
						// Check for the proper instance
						if(!(var instanceof SnmpString )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						String agentAvailMemoryStr = (String )var.getVarObject();
						toSendHash.put(new Integer(AGENTAVAILMEMORY),agentAvailMemoryStr);

						trapVector.addElement(new Integer(AGENTAVAILMEMORY));
						indexList.removeElement(new Integer(AGENTAVAILMEMORY));
						indexList.addElement(new Integer(AGENTAVAILMEMORY));
						break;

					case AGENTPLATFORMNAME:	  
						AgentUtil.throwNotWritable(pe.getVersion());

						break;

					default:
						AgentUtil.throwNoSuchInstance(pe.getVersion());
				}
			}catch(Exception exp){
				if(exp instanceof AgentException){
					AgentException ae = (AgentException )exp;
					AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(),ae);
					utils.handleError(ase);
					failedList.addElement(new VarBindAndFailure(ase,i));
				}
				else if(exp instanceof AgentSnmpException){
					utils.handleError(exp);
					failedList.addElement(new VarBindAndFailure((AgentSnmpException )exp,i));
				}
				else{
					utils.handleError(exp);
					failedList.addElement(new VarBindAndFailure(
							new AgentSnmpException("Exception occurred: ", SnmpAPI.SNMP_ERR_GENERR) ,i));
				}
				break;
			}
		}

		if(toSendHash.size() > 0){
			try{
				instrumentHandler.setAttributes(toSendHash,indexList);
				// Sending Traps
				if(trapVector.size() > 0){
					sendTraps(trapVector);
				}

			}catch(Exception exp){
				if(exp instanceof AgentException){
					Integer temp = instrumentHandler.getFailedSubId();
					temp = (Integer)indexHash.get(temp);
					AgentException ae = (AgentException )exp;
					AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(),ae);
					failedList.addElement(new VarBindAndFailure(ase,temp.intValue()));
				}
				else{
					exp.printStackTrace();
				}
				pe.setFailedList(failedList);
				return;
			}
		}
		pe.setFailedList(failedList);
	}

	/**
	* This method along with getNextExtract will be used for processing the Incoming GETNEXT Requests
	* @param listOfVarbinds List of SnmpVarbinds for which GETNEXT Request is to be performed
	* @param listOfNodes List of AgentNodes for which GETNEXT Request is to be performed
	* @param pe VarbindRequest Event
	*/

	protected void processGetNextRequest(Vector listOfVarbinds,
					 Vector listOfNodes,
					 VarBindRequestEvent pe) {


		SnmpVarBind varb = null;
		AgentNode node = null;
		Vector failedList = new Vector();
		Vector extractFailedList = new Vector();
		Vector varbVector = new Vector();
		int columnID;

		int nodeSize = listOfNodes.size();

		for(int i=0;i<nodeSize;i++){
			try{
				node = (AgentNode)listOfNodes.elementAt(i);
				varb =(SnmpVarBind) listOfVarbinds.elementAt(i);
				if(node == null){
					AgentUtil.throwNoNextObject();
				}
				int[] oid = (int[] )varb.getObjectID().toValue();
				columnID=node.getSubId();
				if(oid.length >= agentSystemOidRep.length + 2){
					AgentUtil.throwNoNextObject();
				}
				node = node.getNearestLeafCell(oid);
				varbVector.addElement(varb);
			}catch(Exception exp){
				if(exp instanceof AgentException){
					AgentException ae = (AgentException )exp;
					AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(),ae);
					utils.handleError(ase);
					failedList.addElement(new VarBindAndFailure(ase,i));
				}
				else if(exp instanceof AgentSnmpException){
					utils.handleError(exp);
					failedList.addElement(new VarBindAndFailure((AgentSnmpException )exp,i));
				}
				else{
					utils.handleError(exp);
				}
			}
		}

		if(varbVector.size() > 0 ){
			extractFailedList = getNextExtract(pe,varbVector);
			for(int a=0;a<extractFailedList.size();a++){
				VarBindAndFailure vbfail = (VarBindAndFailure)extractFailedList.elementAt(a);
				failedList.addElement(vbfail);
			}
		}

		pe.setFailedList(failedList);
	}

	/**
	* This method along with processGetNextRequest is used for processing the incoming GETNEXT Requests
	* @param pe VarbindRequest Event
	* @param varbVector List of varbinds for which value is to be retreived
	* @return List of Objects for which GETNEXT is failed
	*/
	public  Vector getNextExtract(VarBindRequestEvent pe, Vector varbVector) {

		Vector failedList = new Vector();
		Hashtable valuesHash = new Hashtable();
		int size = varbVector.size();
		try{
			valuesHash = instrumentHandler.getAttributes();
		}catch(Exception exp){
			try{
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}catch(AgentSnmpException ex){
				for(int j=0;j<size;j++){
					failedList.addElement(new VarBindAndFailure(ex,j));
				}
				return failedList;
			}
		}

		SnmpVarBind varb=null;
		int columnID=0;

		for(int j=0; j< size; j++){
			try{
				varb=(SnmpVarBind)varbVector.elementAt(0);
				int[] oid =  (int[] )varb.getObjectID().toValue();
				columnID = oid[agentSystemOidRep.length];

				Object toReturn  = null;

				switch(columnID){
					case AGENTDESCR:	  
						toReturn = valuesHash.get(new Integer(AGENTDESCR));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var0 = new SnmpString((String )toReturn);
						varb.setVariable(var0);
						break;

					case AGENTSUPPORTCONTACT:	  
						toReturn = valuesHash.get(new Integer(AGENTSUPPORTCONTACT));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var1 = new SnmpString((String )toReturn);
						varb.setVariable(var1);
						break;

					case AGENTLOCATION:	  
						toReturn = valuesHash.get(new Integer(AGENTLOCATION));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var2 = new SnmpString((String )toReturn);
						varb.setVariable(var2);
						break;

					case AGENTAVAILMEMORY:	  
						toReturn = valuesHash.get(new Integer(AGENTAVAILMEMORY));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var3 = new SnmpString((String )toReturn);
						varb.setVariable(var3);
						break;

					case AGENTPLATFORMNAME:	  
						toReturn = valuesHash.get(new Integer(AGENTPLATFORMNAME));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var4 = new SnmpString((String )toReturn);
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
					failedList.addElement(new VarBindAndFailure(ase,j));
				}
				else if(exp instanceof AgentSnmpException){
					utils.handleError(exp);
					failedList.addElement(new VarBindAndFailure((AgentSnmpException )exp,j));
				}
				else{
					utils.handleError(exp);
					failedList.addElement(new VarBindAndFailure(
							new AgentSnmpException("Exception occurred: ", SnmpAPI.SNMP_ERR_GENERR) ,j));
				}
			}
			varb.setObjectID(AgentUtil.getScalarSnmpOID(agentSystemOidRep, columnID));
		}

		return failedList;
	}

	/**
	 * This method is used for sending Notification/Traps
	* @param trapVector List of Attributes(Sub-Ids in Integer)for which Trap/Notification has to be Sent
	*/

	public void sendTraps(Vector trapVector) {

		Hashtable notifHash = new Hashtable();
		Vector objectVec = new Vector();
		for(int i=0;i < trapVector.size(); i++){
			Integer column = (Integer)trapVector.elementAt(i);
			switch(column.intValue()){
				case AGENTAVAILMEMORY:
					objectVec.addElement("agentAvailMemory");
					notifHash.put("agentSystem",objectVec);
					agentName.getAclandVaclTableExampleTrap().sendScalarNotifications(notifHash,null,null);
					break;
				case AGENTLOCATION:
					objectVec.addElement("agentLocation");
					notifHash.put("agentSystem",objectVec);
					agentName.getAclandVaclTableExampleTrap().sendScalarNotifications(notifHash,null,null);
					break;
			}
			objectVec.removeAllElements();
		}
	}

}
