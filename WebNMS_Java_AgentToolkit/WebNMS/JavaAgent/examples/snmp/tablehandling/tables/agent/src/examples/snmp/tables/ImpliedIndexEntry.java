/* $Id: ImpliedIndexEntry.java,v 1.3 2009/08/26 04:29:15 babji Exp $ */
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
 * impliedIndexEntry group
 */

public class ImpliedIndexEntry extends BaseTableEntry{

	protected byte[] impliedIndex = {(byte)0x41,(byte)0x64,(byte)0x76,(byte)0x65,(byte)0x6e,(byte)0x74,(byte)0x4e,(byte)0x65,(byte)0x74};
	protected String impliedcolumn = "impliedcolumn not initialized";
	protected Integer impliedstatus = new Integer(1);

	/**
	 * Handles the SNMP Get Request for impliedIndex
	 */
	public byte[] getImpliedIndex()
				throws AgentException{
		// Fill up with necessary processing

		return impliedIndex;
	}


	/**
	 * Handles the SNMP Set Request for impliedIndex
	 * @param value - The String value to be set
	 */
	public synchronized void setImpliedIndex(byte[]value)
				 throws AgentException{
		// Fill up with necessary processing

		impliedIndex = value;
	}


	/**
	 * Handles the SNMP Get Request for impliedcolumn
	 */
	public String getImpliedcolumn()
				throws AgentException{
		// Fill up with necessary processing

		return impliedcolumn;
	}


	/**
	 * Handles the SNMP Set Request for impliedcolumn
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setImpliedcolumn(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		impliedcolumn = value;
	}


	/**
	 * Handles the SNMP Get Request for impliedstatus
	 */
	public Integer getImpliedstatus()
				throws AgentException{
		// Fill up with necessary processing

		return impliedstatus;
	}


	/**
	 * Handles the SNMP Set Request for impliedstatus
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setImpliedstatus(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2)||(value.intValue() == 3)||(value.intValue() == 4)||(value.intValue() == 5)||(value.intValue() == 6))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		impliedstatus = value;
	}


	/** This Method is for Setting the Row Status Column
	 *  This will be called from the API
	 */
	public void setrowStatus(Integer value){
		try{
			setImpliedstatus(value);
		}catch (AgentException ae){
			//ae.printStackTrace();
		}
	}

}
