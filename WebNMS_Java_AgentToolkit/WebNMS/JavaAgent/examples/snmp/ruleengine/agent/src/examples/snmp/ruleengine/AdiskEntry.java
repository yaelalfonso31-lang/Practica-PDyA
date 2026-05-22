/*$Id: AdiskEntry.java,v 1.3 2009/12/10 06:37:58 tjyothi Exp $*/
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
 * adiskEntry group
 */

public class AdiskEntry extends BaseTableEntry{

	protected Integer adiskID = new Integer(1);
	protected String adiskName = "adiskName not initialized";
	protected Integer adiskCapacity = new Integer(1);
	protected Integer adiskUsed = new Integer(1);
	protected Integer adiskFree = new Integer(1);

	RuleengineExample agentName = null;

	/**
	 * Setter for the agent reference. 
	 * @param agentRef Reference of the agent.
	 */
	public void setAgentRef(RuleengineExample agentRef){
		agentName = agentRef;
	}

	final static int ADISKID = 1;
	final static int ADISKNAME = 2;
	final static int ADISKCAPACITY = 3;
	final static int ADISKUSED = 4;
	final static int ADISKFREE = 5;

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

		toReturn.put(new Integer(ADISKID),getAdiskID());
		toReturn.put(new Integer(ADISKNAME),getAdiskName());
		toReturn.put(new Integer(ADISKCAPACITY),getAdiskCapacity());
		toReturn.put(new Integer(ADISKUSED),getAdiskUsed());
		toReturn.put(new Integer(ADISKFREE),getAdiskFree());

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
				case ADISKID:
					toReturn.put(new Integer(ADISKID),getAdiskID());
					break;
				case ADISKNAME:
					toReturn.put(new Integer(ADISKNAME),getAdiskName());
					break;
				case ADISKCAPACITY:
					toReturn.put(new Integer(ADISKCAPACITY),getAdiskCapacity());
					break;
				case ADISKUSED:
					toReturn.put(new Integer(ADISKUSED),getAdiskUsed());
					break;
				case ADISKFREE:
					toReturn.put(new Integer(ADISKFREE),getAdiskFree());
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
				case ADISKID:
					// This attribute is not Writable !!! 
					break;
				case ADISKNAME:
					setAdiskName((String)var);
					break;
				case ADISKCAPACITY:
					setAdiskCapacity((Integer)var);
					break;
				case ADISKUSED:
					setAdiskUsed((Integer)var);
					break;
				case ADISKFREE:
					setAdiskFree((Integer)var);
					break;
				default:

			}
		}
	}

	/**
	 * Handles the SNMP Get Request for adiskID
	 */
	public Integer getAdiskID()
				throws AgentException{
		// Fill up with necessary processing

		return adiskID;
	}


	/**
	 * Handles the SNMP Set Request for adiskID
	 * @param value - The Integer value to be set
	 */
	public synchronized void setAdiskID(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		adiskID = value;
	}


	/**
	 * Handles the SNMP Get Request for adiskName
	 */
	public String getAdiskName()
				throws AgentException{
		// Fill up with necessary processing

		return adiskName;
	}


	/**
	 * Handles the SNMP Set Request for adiskName
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAdiskName(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		adiskName = value;
	}


	/**
	 * Handles the SNMP Get Request for adiskCapacity
	 */
	public Integer getAdiskCapacity()
				throws AgentException{
		// Fill up with necessary processing

		return adiskCapacity;
	}


	/**
	 * Handles the SNMP Set Request for adiskCapacity
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAdiskCapacity(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		adiskCapacity = value;
	}


	/**
	 * Handles the SNMP Get Request for adiskUsed
	 */
	public Integer getAdiskUsed()
				throws AgentException{
		// Fill up with necessary processing

		return adiskUsed;
	}


	/**
	 * Handles the SNMP Set Request for adiskUsed
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAdiskUsed(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		adiskUsed = value;
	}


	/**
	 * Handles the SNMP Get Request for adiskFree
	 */
	public Integer getAdiskFree()
				throws AgentException{
		// Fill up with necessary processing

		return adiskFree;
	}


	/**
	 * Handles the SNMP Set Request for adiskFree
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAdiskFree(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		adiskFree = value;
	}


	/** This is A DummyMethod Generated,
	 *  If the Table does not have a RowStatus Column
	 */
	public void setrowStatus(Integer value){
	}

}
