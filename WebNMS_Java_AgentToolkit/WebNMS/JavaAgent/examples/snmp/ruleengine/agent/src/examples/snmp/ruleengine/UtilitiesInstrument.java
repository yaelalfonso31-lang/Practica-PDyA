/*$Id: UtilitiesInstrument.java,v 1.3 2009/12/10 06:37:59 tjyothi Exp $*/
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

public class UtilitiesInstrument implements InstrumentHandlerInterface{

	protected String agentDate = "agentDate not initialized";
	protected String agentNetstat = "agentNetstat not initialized";
	protected String agentPing = "agentPing not initialized";

	final static int AGENTDATE = 1;
	final static int AGENTNETSTAT = 2;
	final static int AGENTPING = 3;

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

		toReturn.put(new Integer(AGENTDATE),getAgentDate());
		toReturn.put(new Integer(AGENTNETSTAT),getAgentNetstat());
		toReturn.put(new Integer(AGENTPING),getAgentPing());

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
				case AGENTDATE:
					toReturn.put(new Integer(AGENTDATE),getAgentDate());
					break;
				case AGENTNETSTAT:
					toReturn.put(new Integer(AGENTNETSTAT),getAgentNetstat());
					break;
				case AGENTPING:
					toReturn.put(new Integer(AGENTPING),getAgentPing());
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
				case AGENTDATE:
					// This attribute is not Writable !!! 
					break;
				case AGENTNETSTAT:
					setAgentNetstat((String)var);
					break;
				case AGENTPING:
					setAgentPing((String)var);
					break;
				default:

			}
		}
	}


	/**
	 * Handles the SNMP Get Request for agentDate
	 */
	public String getAgentDate()
				 throws AgentException{
		// Fill up the stub with required processing

		return agentDate;
	}

	/**
	 * Handles the SNMP Set Request for agentDate
	 * @param value - The String value to be set
	 */
	public synchronized void setAgentDate(String value){
		// Fill up the stub with required processing

		agentDate = value;
	}

	/**
	 * Handles the SNMP Get Request for agentNetstat
	 */
	public String getAgentNetstat()
				 throws AgentException{
		// Fill up the stub with required processing

		return agentNetstat;
	}

	/**
	 * Handles the SNMP Set Request for agentNetstat
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAgentNetstat(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		agentNetstat = value;
	}

	/**
	 * Handles the SNMP Get Request for agentPing
	 */
	public String getAgentPing()
				 throws AgentException{
		// Fill up the stub with required processing

		return agentPing;
	}

	/**
	 * Handles the SNMP Set Request for agentPing
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAgentPing(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		agentPing = value;
	}


}
