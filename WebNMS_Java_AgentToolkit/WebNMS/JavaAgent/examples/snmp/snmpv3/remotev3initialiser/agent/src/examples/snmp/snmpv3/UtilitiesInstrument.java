/* $Id: UtilitiesInstrument.java,v 1.3 2009/08/26 04:29:13 babji Exp $ */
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
package examples.snmp.snmpv3;

// Agent Utility API Imports
import com.adventnet.utilities.common.AgentException;
import com.adventnet.utilities.common.CommonUtils;

public class UtilitiesInstrument{

	protected String agentDate = "agentDate not initialized";
	protected String agentNetstat = "agentNetstat not initialized";
	protected String agentPing = "agentPing not initialized";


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