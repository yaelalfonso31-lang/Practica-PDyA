/* $Id: AtEntry.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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

// Java Imports
import java.util.StringTokenizer;


/**
 * Contains the data handling under
 * atEntry group
 */

public class AtEntry extends BaseTableEntry{

	protected Integer atIfIndex = new Integer(1);
	protected String atPhysAddress = "atPhysAddress not initialized";
	protected String atNetAddress = "255.255.255.0";

	/**
	 * Handles the SNMP Get Request for atIfIndex
	 */
	public Integer getAtIfIndex()
				throws AgentException{
		// Fill up with necessary processing

		return atIfIndex;
	}


	/**
	 * Handles the SNMP Set Request for atIfIndex
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAtIfIndex(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		atIfIndex = value;
	}


	/**
	 * Handles the SNMP Get Request for atPhysAddress
	 */
	public String getAtPhysAddress()
				throws AgentException{
		// Fill up with necessary processing

		return atPhysAddress;
	}


	/**
	 * Handles the SNMP Set Request for atPhysAddress
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAtPhysAddress(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		atPhysAddress = value;
	}


	/**
	 * Handles the SNMP Get Request for atNetAddress
	 */
	public String getAtNetAddress()
				throws AgentException{
		// Fill up with necessary processing

		return atNetAddress;
	}


	/**
	 * Handles the SNMP Set Request for atNetAddress
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setAtNetAddress(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		StringTokenizer tok = new StringTokenizer(value, ".", true);
		if(tok.countTokens() > ((4*2) -1)){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		atNetAddress = value;
	}


	/** This is A DummyMethod Generated,
	 *  If the Table does not have a RowStatus Column
	 */
	public void setrowStatus(Integer value){
	}

}
