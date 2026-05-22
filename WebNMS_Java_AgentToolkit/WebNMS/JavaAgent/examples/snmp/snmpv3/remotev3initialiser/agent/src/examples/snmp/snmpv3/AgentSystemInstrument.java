/* $Id: AgentSystemInstrument.java,v 1.3 2009/08/26 04:29:12 babji Exp $ */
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

public class AgentSystemInstrument{

	protected String agentDescr = "agentDescr not initialized";
	protected String agentSupportContact = "agentSupportContact not initialized";
	protected String agentLocation = "agentLocation not initialized";
	protected String agentAvailMemory = "agentAvailMemory not initialized";
	protected String agentPlatformName = "agentPlatformName not initialized";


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