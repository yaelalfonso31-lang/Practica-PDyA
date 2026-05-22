/*$Id: AaplicationEntry.java,v 1.3 2009/12/10 06:37:57 tjyothi Exp $*/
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
 * aaplicationEntry group
 */

public class AaplicationEntry extends BaseTableEntry{

	protected Integer aaplicationID = new Integer(1);
	protected String aaplicationName = "aaplicationName not initialized";
	protected String aaplicationVersion = "aaplicationVersion not initialized";
	protected String aaplicationInstallDate = "aaplicationInstallDate not initialized";
	protected Integer aaplictionTablestatus = new Integer(1);

	RuleengineExample agentName = null;

	/**
	 * Setter for the agent reference. 
	 * @param agentRef Reference of the agent.
	 */
	public void setAgentRef(RuleengineExample agentRef){
		agentName = agentRef;
	}

	final static int AAPLICATIONID = 1;
	final static int AAPLICATIONNAME = 2;
	final static int AAPLICATIONVERSION = 3;
	final static int AAPLICATIONINSTALLDATE = 4;
	final static int AAPLICTIONTABLESTATUS = 5;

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

		toReturn.put(new Integer(AAPLICATIONID),getAaplicationID());
		toReturn.put(new Integer(AAPLICATIONNAME),getAaplicationName());
		toReturn.put(new Integer(AAPLICATIONVERSION),getAaplicationVersion());
		toReturn.put(new Integer(AAPLICATIONINSTALLDATE),getAaplicationInstallDate());
		toReturn.put(new Integer(AAPLICTIONTABLESTATUS),getAaplictionTablestatus());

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
				case AAPLICATIONID:
					toReturn.put(new Integer(AAPLICATIONID),getAaplicationID());
					break;
				case AAPLICATIONNAME:
					toReturn.put(new Integer(AAPLICATIONNAME),getAaplicationName());
					break;
				case AAPLICATIONVERSION:
					toReturn.put(new Integer(AAPLICATIONVERSION),getAaplicationVersion());
					break;
				case AAPLICATIONINSTALLDATE:
					toReturn.put(new Integer(AAPLICATIONINSTALLDATE),getAaplicationInstallDate());
					break;
				case AAPLICTIONTABLESTATUS:
					toReturn.put(new Integer(AAPLICTIONTABLESTATUS),getAaplictionTablestatus());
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
				case AAPLICATIONID:
					// This attribute is not Writable !!! 
					break;
				case AAPLICATIONNAME:
					setAaplicationName((String)var);
					break;
				case AAPLICATIONVERSION:
					setAaplicationVersion((String)var);
					break;
				case AAPLICATIONINSTALLDATE:
					setAaplicationInstallDate((String)var);
					break;
				case AAPLICTIONTABLESTATUS:
					setAaplictionTablestatus((Integer)var);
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
	 * Handles the SNMP Get Request for aaplicationName
	 */
	public String getAaplicationName()
				throws AgentException{
		// Fill up with necessary processing

		return aaplicationName;
	}


	/**
	 * Handles the SNMP Set Request for aaplicationName
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAaplicationName(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		aaplicationName = value;
	}


	/**
	 * Handles the SNMP Get Request for aaplicationVersion
	 */
	public String getAaplicationVersion()
				throws AgentException{
		// Fill up with necessary processing

		return aaplicationVersion;
	}


	/**
	 * Handles the SNMP Set Request for aaplicationVersion
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAaplicationVersion(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		aaplicationVersion = value;
	}


	/**
	 * Handles the SNMP Get Request for aaplicationInstallDate
	 */
	public String getAaplicationInstallDate()
				throws AgentException{
		// Fill up with necessary processing

		return aaplicationInstallDate;
	}


	/**
	 * Handles the SNMP Set Request for aaplicationInstallDate
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAaplicationInstallDate(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		aaplicationInstallDate = value;
	}


	/**
	 * Handles the SNMP Get Request for aaplictionTablestatus
	 */
	public Integer getAaplictionTablestatus()
				throws AgentException{
		// Fill up with necessary processing

		return aaplictionTablestatus;
	}


	/**
	 * Handles the SNMP Set Request for aaplictionTablestatus
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAaplictionTablestatus(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2)||(value.intValue() == 3)||(value.intValue() == 4)||(value.intValue() == 5)||(value.intValue() == 6))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		aaplictionTablestatus = value;
	}


	/** This Method is for Setting the Row Status Column
	 *  This will be called from the API
	 */
	public void setrowStatus(Integer value){
		try{
			setAaplictionTablestatus(value);
		}catch (AgentException ae){
			//ae.printStackTrace();
		}
	}

}
