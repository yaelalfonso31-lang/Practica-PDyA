/* $Id: MultipleIndexEntry.java,v 1.3 2009/08/26 04:29:15 babji Exp $ */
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
 * multipleIndexEntry group
 */

public class MultipleIndexEntry extends BaseTableEntry{

	protected Integer mulintIndex = new Integer(1);
	protected String mulstrIndex = "mulstrIndex not initialized";
	protected String mulstrcolumn = "mulstrcolumn not initialized";
	protected Integer mulstatus = new Integer(1);

	/**
	 * Handles the SNMP Get Request for mulintIndex
	 */
	public Integer getMulintIndex()
				throws AgentException{
		// Fill up with necessary processing

		return mulintIndex;
	}


	/**
	 * Handles the SNMP Set Request for mulintIndex
	 * @param value - The Integer value to be set
	 */
	public synchronized void setMulintIndex(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		mulintIndex = value;
	}


	/**
	 * Handles the SNMP Get Request for mulstrIndex
	 */
	public String getMulstrIndex()
				throws AgentException{
		// Fill up with necessary processing

		return mulstrIndex;
	}


	/**
	 * Handles the SNMP Set Request for mulstrIndex
	 * @param value - The String value to be set
	 */
	public synchronized void setMulstrIndex(String value)
				 throws AgentException{
		// Fill up with necessary processing

		mulstrIndex = value;
	}


	/**
	 * Handles the SNMP Get Request for mulstrcolumn
	 */
	public String getMulstrcolumn()
				throws AgentException{
		// Fill up with necessary processing

		return mulstrcolumn;
	}


	/**
	 * Handles the SNMP Set Request for mulstrcolumn
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setMulstrcolumn(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		mulstrcolumn = value;
	}


	/**
	 * Handles the SNMP Get Request for mulstatus
	 */
	public Integer getMulstatus()
				throws AgentException{
		// Fill up with necessary processing

		return mulstatus;
	}


	/**
	 * Handles the SNMP Set Request for mulstatus
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setMulstatus(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2)||(value.intValue() == 3)||(value.intValue() == 4)||(value.intValue() == 5)||(value.intValue() == 6))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		mulstatus = value;
	}


	/** This Method is for Setting the Row Status Column
	 *  This will be called from the API
	 */
	public void setrowStatus(Integer value){
		try{
			setMulstatus(value);
		}catch (AgentException ae){
			//ae.printStackTrace();
		}
	}

}
