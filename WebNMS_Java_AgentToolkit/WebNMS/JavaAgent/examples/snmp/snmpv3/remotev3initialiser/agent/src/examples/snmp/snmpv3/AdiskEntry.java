/* $Id: AdiskEntry.java,v 1.3 2009/08/26 04:29:12 babji Exp $ */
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
 * adiskEntry group
 */

public class AdiskEntry extends BaseTableEntry{

	protected Integer adiskID = new Integer(1);
	protected String adiskName = "adiskName not initialized";
	protected Integer adiskCapacity = new Integer(1);
	protected Integer adiskUsed = new Integer(1);
	protected Integer adiskFree = new Integer(1);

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
