/*$Id: AgentSystemInstrument.java,v 1.3 2009/12/10 06:37:58 tjyothi Exp $*/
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

// Agent Utility API Imports
import com.adventnet.utilities.common.AgentException;
import com.adventnet.utilities.common.CommonUtils;
import com.adventnet.utils.agent.InstrumentHandlerInterface;

import java.util.Hashtable;
import java.util.Vector;
import java.util.Enumeration;

public class AgentSystemInstrument implements InstrumentHandlerInterface{

	protected String agentDescr = "agentDescr not initialized";
	protected String agentSupportContact = "agentSupportContact not initialized";
	protected String agentLocation = "agentLocation not initialized";
	protected String agentAvailMemory = "agentAvailMemory not initialized";
	protected String agentPlatformName = "agentPlatformName not initialized";

	final static int AGENTDESCR = 1;
	final static int AGENTSUPPORTCONTACT = 3;
	final static int AGENTLOCATION = 4;
	final static int AGENTAVAILMEMORY = 5;
	final static int AGENTPLATFORMNAME = 6;

	static Integer failedSubId = new Integer(-1);

	/**
	*
	* @return the subId of the attribute for which Set could not be performed
	*/
	public Integer getFailedSubId(){
		return failedSubId;
	}

	/**
	*
	* @param subId failed SubId
	*/
	public void setFailedSubId(Integer subId){
		failedSubId = subId;
	}

	/**
	*
	* @return Hashtable having values of all the Objects belonging to this Group
	* @throws Exception
	*/
	public Hashtable getAttributes() throws Exception { 
		Hashtable toReturn = new Hashtable();

		toReturn.put(new Integer(AGENTDESCR),getAgentDescr());
		toReturn.put(new Integer(AGENTSUPPORTCONTACT),getAgentSupportContact());
		toReturn.put(new Integer(AGENTLOCATION),getAgentLocation());
		toReturn.put(new Integer(AGENTAVAILMEMORY),getAgentAvailMemory());
		toReturn.put(new Integer(AGENTPLATFORMNAME),getAgentPlatformName());

		return toReturn;
	}

	/**
	*
	* @param enumer Enumeration having the Objects for which value is sought
	* @return Hashtable having values of the Objects present in the Enumeration enumer
	* @throws Exception
	*/
	public Hashtable getAttributes(Enumeration enumer) throws Exception { 
		Hashtable toReturn = new Hashtable();

		while(enumer.hasMoreElements()){
			Integer key =(Integer) enumer.nextElement();
			switch(key.intValue()){
				case AGENTDESCR:
					toReturn.put(new Integer(AGENTDESCR),getAgentDescr());
					break;
				case AGENTSUPPORTCONTACT:
					toReturn.put(new Integer(AGENTSUPPORTCONTACT),getAgentSupportContact());
					break;
				case AGENTLOCATION:
					toReturn.put(new Integer(AGENTLOCATION),getAgentLocation());
					break;
				case AGENTAVAILMEMORY:
					toReturn.put(new Integer(AGENTAVAILMEMORY),getAgentAvailMemory());
					break;
				case AGENTPLATFORMNAME:
					toReturn.put(new Integer(AGENTPLATFORMNAME),getAgentPlatformName());
					break;
				default:
			}
		}

		return toReturn;
	}

	/**
	*
	* @param values Hashtable having values of Objects,for which SET is to be performed
	* @param subIdList Vector having list of Objects for which SET is to be performed
	* @throws AgentException
	*/
	public void setAttributes(Hashtable values,Vector subIdList) throws AgentException { 
		Object var = null;
		int size = subIdList.size();
		for(int i = 0;i < size;i++) {
			failedSubId = (Integer)subIdList.elementAt(i);
			var = values.get(failedSubId);

			switch(failedSubId.intValue()){
				case AGENTDESCR:
					setAgentDescr((String)var);
					break;
				case AGENTSUPPORTCONTACT:
					setAgentSupportContact((String)var);
					break;
				case AGENTLOCATION:
					setAgentLocation((String)var);
					break;
				case AGENTAVAILMEMORY:
					setAgentAvailMemory((String)var);
					break;
				case AGENTPLATFORMNAME:
					// This attribute is not Writable !!! 
					break;
				default:

			}
		}
	}


	/**
	 * Handles the SNMP Get Request for agentDescr
	 */
	public String getAgentDescr()
				 throws AgentException{
		// Fill up the stub with required processing

		return agentDescr;
	}

	/**
	 * Handles the SNMP Set Request for agentDescr
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAgentDescr(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		agentDescr = value;
	}

	/**
	 * Handles the SNMP Get Request for agentSupportContact
	 */
	public String getAgentSupportContact()
				 throws AgentException{
		// Fill up the stub with required processing

		return agentSupportContact;
	}

	/**
	 * Handles the SNMP Set Request for agentSupportContact
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAgentSupportContact(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		agentSupportContact = value;
	}

	/**
	 * Handles the SNMP Get Request for agentLocation
	 */
	public String getAgentLocation()
				 throws AgentException{
		// Fill up the stub with required processing

		return agentLocation;
	}

	/**
	 * Handles the SNMP Set Request for agentLocation
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAgentLocation(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		agentLocation = value;
	}

	/**
	 * Handles the SNMP Get Request for agentAvailMemory
	 */
	public String getAgentAvailMemory()
				 throws AgentException{
		// Fill up the stub with required processing

		return agentAvailMemory;
	}

	/**
	 * Handles the SNMP Set Request for agentAvailMemory
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAgentAvailMemory(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		agentAvailMemory = value;
	}

	/**
	 * Handles the SNMP Get Request for agentPlatformName
	 */
	public String getAgentPlatformName()
				 throws AgentException{
		// Fill up the stub with required processing

		return agentPlatformName;
	}

	/**
	 * Handles the SNMP Set Request for agentPlatformName
	 * @param value - The String value to be set
	 */
	public synchronized void setAgentPlatformName(String value){
		// Fill up the stub with required processing

		agentPlatformName = value;
	}


}
