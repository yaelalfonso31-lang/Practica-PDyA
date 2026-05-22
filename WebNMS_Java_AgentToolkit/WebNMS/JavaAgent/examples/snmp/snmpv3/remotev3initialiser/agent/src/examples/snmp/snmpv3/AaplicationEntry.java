/* $Id: AaplicationEntry.java,v 1.3 2009/08/26 04:29:12 babji Exp $ */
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
 * aaplicationEntry group
 */

public class AaplicationEntry extends BaseTableEntry{

	protected Integer aaplicationID = new Integer(1);
	protected String aaplicationName = "aaplicationName not initialized";
	protected String aaplicationVersion = "aaplicationVersion not initialized";
	protected String aaplicationInstallDate = "aaplicationInstallDate not initialized";
	protected Integer aaplictionTablestatus = new Integer(1);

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
