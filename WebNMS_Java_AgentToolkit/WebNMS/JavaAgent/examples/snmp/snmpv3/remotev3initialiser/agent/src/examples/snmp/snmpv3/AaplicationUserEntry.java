/* $Id: AaplicationUserEntry.java,v 1.3 2009/08/26 04:29:12 babji Exp $ */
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

// Java Imports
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
