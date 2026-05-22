/*$Id: TftpModuleRequestHandler.java,v 1.2 2009/08/13 08:38:42 tjyothi Exp $*/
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
import com.adventnet.snmp.snmp2.SnmpVar;
import com.adventnet.snmp.snmp2.SnmpVarBind;
import com.adventnet.snmp.snmp2.SnmpString;
import com.adventnet.snmp.snmp2.SnmpInt;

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

// RuleEngine API Imports
import com.adventnet.ruleengine.framework.RuleEngineFactory;

// Java Imports
import java.util.Hashtable;
import java.util.Vector;


/** 
 * Handles all requests under
 * tftpModule group
 */ 

public class TftpModuleRequestHandler extends SimpleRequestHandler{

	final static int TFTPSERVERNAME = 1;
	final static int TFTPSOURCEFILENAME = 2;
	final static int TFTPDESTFILENAME = 3;
	final static int TFTPREQUEST = 4;

	private final static int[]tftpModuleOidRep = {1,3,6,1,4,1,2162,1,2,2};

	/**
	 * To get OID array of this Scalar Group
	* @return OID array of this Scalar Group
	*/

	public static int[] getTftpModuleOidRep(){
		return tftpModuleOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getTftpModuleOidRep();
	}
	public RuleengineExample agentName;

	/**
	* Used for retreiving Sub-Ids of the Attributes in this Scalar Group
	* @return array of Sub-Ids of the Attributes in this Scalar group
	*/
	protected int[] getSubidList(){
		int[] subidList = {1,2,3,4};
		return subidList;
	}

	TftpModuleInstrument instrument = null;

	public void setTftpModuleInstrument(TftpModuleInstrument instrument){
		this.instrument = instrument;
		this.addInstrumentHandler(instrument);
	}

	public TftpModuleRequestHandler(RuleengineExample agentRef){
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
			objectHash.put("TFTPSERVERNAME",new Integer(1));
			objectHash.put("TFTPSOURCEFILENAME",new Integer(2));
			objectHash.put("TFTPDESTFILENAME",new Integer(3));
			objectHash.put("TFTPREQUEST",new Integer(4));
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
			objectTypeHash.put("TFTPSERVERNAME",new Integer(4));
			objectTypeHash.put("TFTPSOURCEFILENAME",new Integer(4));
			objectTypeHash.put("TFTPDESTFILENAME",new Integer(4));
			objectTypeHash.put("TFTPREQUEST",new Integer(2));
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
				if(oid.length != tftpModuleOidRep.length + 2){
					AgentUtil.throwNoSuchInstance(pe.getVersion());
				}

				int[] inst = AgentUtil.getInstance(oid,tftpModuleOidRep.length);
				if(inst[1] != 0){
					AgentUtil.throwNoSuchInstance(pe.getVersion());
				}

				Object toReturn  = null;
				switch(node.getSubId()){
					case TFTPSERVERNAME:	  
						toReturn = valuesHash.get(new Integer(TFTPSERVERNAME));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var0 = new SnmpString((String )toReturn);
						varb.setVariable(var0);
						break;

					case TFTPSOURCEFILENAME:	  
						toReturn = valuesHash.get(new Integer(TFTPSOURCEFILENAME));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var1 = new SnmpString((String )toReturn);
						varb.setVariable(var1);
						break;

					case TFTPDESTFILENAME:	  
						toReturn = valuesHash.get(new Integer(TFTPDESTFILENAME));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var2 = new SnmpString((String )toReturn);
						varb.setVariable(var2);
						break;

					case TFTPREQUEST:	  
						toReturn = valuesHash.get(new Integer(TFTPREQUEST));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
						varb.setVariable(var3);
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
			varb.setObjectID(AgentUtil.getScalarSnmpOID(tftpModuleOidRep, node.getSubId()));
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
				if(oid.length != tftpModuleOidRep.length + 2){
					AgentUtil.throwNoCreation(pe.getVersion());
				}

				int[] inst = AgentUtil.getInstance(oid,tftpModuleOidRep.length);
				if(inst[1] != 0){
					AgentUtil.throwNoCreation(pe.getVersion());
				}

				indexHash.put(new Integer(node.getSubId()),new Integer(i));
				SnmpVar var =  varb.getVariable();
				switch(node.getSubId()){
					case TFTPSERVERNAME:	  
						// Check for the proper instance
						if(!(var instanceof SnmpString )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						String tftpServerNameStr = (String )var.getVarObject();
						toSendHash.put(new Integer(TFTPSERVERNAME),tftpServerNameStr);

						indexList.removeElement(new Integer(TFTPSERVERNAME));
						indexList.addElement(new Integer(TFTPSERVERNAME));
						break;

					case TFTPSOURCEFILENAME:	  
						// Check for the proper instance
						if(!(var instanceof SnmpString )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						String tftpSourceFileNameStr = (String )var.getVarObject();
						toSendHash.put(new Integer(TFTPSOURCEFILENAME),tftpSourceFileNameStr);

						indexList.removeElement(new Integer(TFTPSOURCEFILENAME));
						indexList.addElement(new Integer(TFTPSOURCEFILENAME));
						break;

					case TFTPDESTFILENAME:	  
						// Check for the proper instance
						if(!(var instanceof SnmpString )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						String tftpDestFileNameStr = (String )var.getVarObject();
						toSendHash.put(new Integer(TFTPDESTFILENAME),tftpDestFileNameStr);

						indexList.removeElement(new Integer(TFTPDESTFILENAME));
						indexList.addElement(new Integer(TFTPDESTFILENAME));
						break;

					case TFTPREQUEST:	  
						// Check for the proper instance
						if(!(var instanceof SnmpInt )){
							AgentUtil.throwWrongType(pe.getVersion());
						}
						Integer tftpRequestStr = (Integer )var.getVarObject();
						toSendHash.put(new Integer(TFTPREQUEST),tftpRequestStr);

						indexList.removeElement(new Integer(TFTPREQUEST));
						indexList.addElement(new Integer(TFTPREQUEST));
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
				if(oid.length >= tftpModuleOidRep.length + 2){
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
				varb=(SnmpVarBind)varbVector.elementAt(j);
				int[] oid =  (int[] )varb.getObjectID().toValue();
				columnID = oid[tftpModuleOidRep.length];

				Object toReturn  = null;

				switch(columnID){
					case TFTPSERVERNAME:	  
						toReturn = valuesHash.get(new Integer(TFTPSERVERNAME));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var0 = new SnmpString((String )toReturn);
						varb.setVariable(var0);
						break;

					case TFTPSOURCEFILENAME:	  
						toReturn = valuesHash.get(new Integer(TFTPSOURCEFILENAME));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var1 = new SnmpString((String )toReturn);
						varb.setVariable(var1);
						break;

					case TFTPDESTFILENAME:	  
						toReturn = valuesHash.get(new Integer(TFTPDESTFILENAME));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						// Generating for other TC
						SnmpString var2 = new SnmpString((String )toReturn);
						varb.setVariable(var2);
						break;

					case TFTPREQUEST:	  
						toReturn = valuesHash.get(new Integer(TFTPREQUEST));
						if(toReturn == null){
							AgentUtil.throwNoSuchInstance(pe.getVersion());
						}
						SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
						varb.setVariable(var3);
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
			varb.setObjectID(AgentUtil.getScalarSnmpOID(tftpModuleOidRep, columnID));
		}

		return failedList;
	}

}
