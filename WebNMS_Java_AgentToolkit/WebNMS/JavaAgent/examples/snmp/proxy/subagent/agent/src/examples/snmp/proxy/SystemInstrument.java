/* $Id: SystemInstrument.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
package examples.snmp.proxy;

// Agent Utility API Imports
import com.adventnet.utilities.common.AgentException;
import com.adventnet.utilities.common.CommonUtils;

public class SystemInstrument{

	protected String sysDescr = "Test Agent Simulator";
	protected String sysObjectID = ".1.3.6.1.2.1";
	protected Long sysUpTime = new Long(0);
	protected String sysContact = "sysContact not initialized";
	protected String sysName = "sysName not initialized";
	protected String sysLocation = "sysLocation not initialized";
	protected Integer sysServices = new Integer(1);


	/**
	 * Handles the SNMP Get Request for sysDescr
	 */
	public String getSysDescr()
				 throws AgentException{
		// Fill up the stub with required processing

		return sysDescr;
	}

	/**
	 * Handles the SNMP Set Request for sysDescr
	 * @param value - The String value to be set
	 */
	public synchronized void setSysDescr(String value){
		// Fill up the stub with required processing

		sysDescr = value;
	}

	/**
	 * Handles the SNMP Get Request for sysObjectID
	 */
	public String getSysObjectID()
				 throws AgentException{
		// Fill up the stub with required processing

		return sysObjectID;
	}

	/**
	 * Handles the SNMP Set Request for sysObjectID
	 * @param value - The String value to be set
	 */
	public synchronized void setSysObjectID(String value){
		// Fill up the stub with required processing

		sysObjectID = value;
	}

	/**
	 * Handles the SNMP Get Request for sysUpTime
	 */
	public Long getSysUpTime()
				 throws AgentException{
		// Fill up the stub with required processing

		return sysUpTime;
	}

	/**
	 * Handles the SNMP Set Request for sysUpTime
	 * @param value - The Long value to be set
	 */
	public synchronized void setSysUpTime(Long value){
		// Fill up the stub with required processing

		sysUpTime = value;
	}

	/**
	 * Handles the SNMP Get Request for sysContact
	 */
	public String getSysContact()
				 throws AgentException{
		// Fill up the stub with required processing

		return sysContact;
	}

	/**
	 * Handles the SNMP Set Request for sysContact
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setSysContact(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		sysContact = value;
	}

	/**
	 * Handles the SNMP Get Request for sysName
	 */
	public String getSysName()
				 throws AgentException{
		// Fill up the stub with required processing

		return sysName;
	}

	/**
	 * Handles the SNMP Set Request for sysName
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setSysName(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		sysName = value;
	}

	/**
	 * Handles the SNMP Get Request for sysLocation
	 */
	public String getSysLocation()
				 throws AgentException{
		// Fill up the stub with required processing

		return sysLocation;
	}

	/**
	 * Handles the SNMP Set Request for sysLocation
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setSysLocation(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		sysLocation = value;
	}

	/**
	 * Handles the SNMP Get Request for sysServices
	 */
	public Integer getSysServices()
				 throws AgentException{
		// Fill up the stub with required processing

		return sysServices;
	}

	/**
	 * Handles the SNMP Set Request for sysServices
	 * @param value - The Integer value to be set
	 */
	public synchronized void setSysServices(Integer value){
		// Fill up the stub with required processing

		sysServices = value;
	}


}