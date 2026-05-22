/*$Id: AaplicationUserEntry.java,v 1.3 2009/12/10 06:37:58 tjyothi Exp $*/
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
 * @Version : 6.0.0 Thu Dec 09 16:13:01 GMT+05:30 2004
 * @Author  : AdventNet Agent Toolkit Java Edition
 */

// Any changes made to this file will be lost, if regenerated. 
// User code should be added within user tags for code merging support, if regenerated.


// Package Name (Dont Delete this comment)
package examples.snmp.ruleengine;

// SNMP API Imports
import com.adventnet.snmp.snmp2.agent.BaseTableEntry;
import com.adventnet.utils.agent.RowStatusHandlerInterface;

// Agent Utility API Imports
import com.adventnet.utilities.common.AgentException;
import com.adventnet.utilities.common.CommonUtils;

// Java Imports
import java.util.Hashtable;
import java.util.Vector;
import java.util.Enumeration;


import java.util.StringTokenizer;


/**
 * Contains the data handling under
 * aaplicationUserEntry group
 */

public class AaplicationUserEntry extends BaseTableEntry{

	protected Integer aaplicationID = new Integer(1);
	protected Integer aaplicationUserId = new Integer(1);
	protected String aaplicationUserName = "aaplicationUserName not initialized";
	protected Integer aaplictionUserTableStatus = new Integer(1);

	RuleengineExample agentName = null;

	/**
	 * Setter for the agent reference. 
	 * @param agentRef Reference of the agent.
	 */
	public void setAgentRef(RuleengineExample agentRef){
		agentName = agentRef;
	}

	final static int AAPLICATIONUSERID = 1;
	final static int AAPLICATIONUSERNAME = 2;
	final static int AAPLICTIONUSERTABLESTATUS = 3;

	static Integer failedSubId = new Integer(-1);

	/**
	*
	* @return the index of the varbind for which the failure occured
	*/
	public Integer getFailedSubId(){
		return failedSubId;
	}

	/**
	*
	* @param subId failed subId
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

		toReturn.put(new Integer(AAPLICATIONUSERID),getAaplicationUserId());
		toReturn.put(new Integer(AAPLICATIONUSERNAME),getAaplicationUserName());
		toReturn.put(new Integer(AAPLICTIONUSERTABLESTATUS),getAaplictionUserTableStatus());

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
				case AAPLICATIONUSERID:
					toReturn.put(new Integer(AAPLICATIONUSERID),getAaplicationUserId());
					break;
				case AAPLICATIONUSERNAME:
					toReturn.put(new Integer(AAPLICATIONUSERNAME),getAaplicationUserName());
					break;
				case AAPLICTIONUSERTABLESTATUS:
					toReturn.put(new Integer(AAPLICTIONUSERTABLESTATUS),getAaplictionUserTableStatus());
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
				case AAPLICATIONUSERID:
					// This attribute is not Writable !!! 
					break;
				case AAPLICATIONUSERNAME:
					setAaplicationUserName((String)var);
					break;
				case AAPLICTIONUSERTABLESTATUS:
					setAaplictionUserTableStatus((Integer)var);
					break;
				default:

			}
		}
	}

	/**
	 * Handles the SNMP Get Request for aaplicationID
	 */
	public Integer getAaplicationID()
				throws AgentException{
		// Fill up with necessary processing

		return aaplicationID;
	}


	/**
	 * Handles the SNMP Set Request for aaplicationID
	 * @param value - The Integer value to be set
	 */
	public synchronized void setAaplicationID(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		aaplicationID = value;
	}


	/**
	 * Handles the SNMP Get Request for aaplicationUserId
	 */
	public Integer getAaplicationUserId()
				throws AgentException{
		// Fill up with necessary processing

		return aaplicationUserId;
	}


	/**
	 * Handles the SNMP Set Request for aaplicationUserId
	 * @param value - The Integer value to be set
	 */
	public synchronized void setAaplicationUserId(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		aaplicationUserId = value;
	}


	/**
	 * Handles the SNMP Get Request for aaplicationUserName
	 */
	public String getAaplicationUserName()
				throws AgentException{
		// Fill up with necessary processing

		return aaplicationUserName;
	}


	/**
	 * Handles the SNMP Set Request for aaplicationUserName
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAaplicationUserName(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		aaplicationUserName = value;
	}


	/**
	 * Handles the SNMP Get Request for aaplictionUserTableStatus
	 */
	public Integer getAaplictionUserTableStatus()
				throws AgentException{
		// Fill up with necessary processing

		return aaplictionUserTableStatus;
	}


	/**
	 * Handles the SNMP Set Request for aaplictionUserTableStatus
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAaplictionUserTableStatus(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2)||(value.intValue() == 3)||(value.intValue() == 4)||(value.intValue() == 5)||(value.intValue() == 6))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		aaplictionUserTableStatus = value;
	}


	/** This Method is for Setting the Row Status Column
	 *  This will be called from the API
	 */
	public void setrowStatus(Integer value){
		try{
			setAaplictionUserTableStatus(value);
		}catch (AgentException ae){
			//ae.printStackTrace();
		}
	}

}
