/* $Id: IntegerIndexEntry.java,v 1.3 2009/08/26 04:29:15 babji Exp $ */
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
package examples.snmp.tables;

// Agent Utility API Imports
import com.adventnet.utilities.common.AgentException;
import com.adventnet.utilities.common.CommonUtils;

// Java Imports
import java.util.StringTokenizer;


/**
 * Contains the data handling under
 * integerIndexEntry group
 */

public class IntegerIndexEntry extends BaseTableEntry{

	protected Integer intindex = new Integer(1);
	protected Integer intcolumn = new Integer(1);
	protected Integer intstatus = new Integer(1);

	/**
	 * Handles the SNMP Get Request for intindex
	 */
	public Integer getIntindex()
				throws AgentException{
		// Fill up with necessary processing

		return intindex;
	}


	/**
	 * Handles the SNMP Set Request for intindex
	 * @param value - The Integer value to be set
	 */
	public synchronized void setIntindex(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		intindex = value;
	}


	/**
	 * Handles the SNMP Get Request for intcolumn
	 */
	public Integer getIntcolumn()
				throws AgentException{
		// Fill up with necessary processing

		return intcolumn;
	}


	/**
	 * Handles the SNMP Set Request for intcolumn
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIntcolumn(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		intcolumn = value;
	}


	/**
	 * Handles the SNMP Get Request for intstatus
	 */
	public Integer getIntstatus()
				throws AgentException{
		// Fill up with necessary processing

		return intstatus;
	}


	/**
	 * Handles the SNMP Set Request for intstatus
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIntstatus(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2)||(value.intValue() == 3)||(value.intValue() == 4)||(value.intValue() == 5)||(value.intValue() == 6))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		intstatus = value;
	}


	/** This Method is for Setting the Row Status Column
	 *  This will be called from the API
	 */
	public void setrowStatus(Integer value){
		try{
			setIntstatus(value);
		}catch (AgentException ae){
			//ae.printStackTrace();
		}
	}

}
