/* $Id: IpNetToMediaEntry.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
 * ipNetToMediaEntry group
 */

public class IpNetToMediaEntry extends BaseTableEntry{

	protected Integer ipNetToMediaIfIndex = new Integer(1);
	protected String ipNetToMediaPhysAddress = "ipNetToMediaPhysAddress not initialized";
	protected String ipNetToMediaNetAddress = "255.255.255.0";
	protected Integer ipNetToMediaType = new Integer(1);

	/**
	 * Handles the SNMP Get Request for ipNetToMediaIfIndex
	 */
	public Integer getIpNetToMediaIfIndex()
				throws AgentException{
		// Fill up with necessary processing

		return ipNetToMediaIfIndex;
	}


	/**
	 * Handles the SNMP Set Request for ipNetToMediaIfIndex
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpNetToMediaIfIndex(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipNetToMediaIfIndex = value;
	}


	/**
	 * Handles the SNMP Get Request for ipNetToMediaPhysAddress
	 */
	public String getIpNetToMediaPhysAddress()
				throws AgentException{
		// Fill up with necessary processing

		return ipNetToMediaPhysAddress;
	}


	/**
	 * Handles the SNMP Set Request for ipNetToMediaPhysAddress
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpNetToMediaPhysAddress(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipNetToMediaPhysAddress = value;
	}


	/**
	 * Handles the SNMP Get Request for ipNetToMediaNetAddress
	 */
	public String getIpNetToMediaNetAddress()
				throws AgentException{
		// Fill up with necessary processing

		return ipNetToMediaNetAddress;
	}


	/**
	 * Handles the SNMP Set Request for ipNetToMediaNetAddress
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpNetToMediaNetAddress(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		StringTokenizer tok = new StringTokenizer(value, ".", true);
		if(tok.countTokens() > ((4*2) -1)){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipNetToMediaNetAddress = value;
	}


	/**
	 * Handles the SNMP Get Request for ipNetToMediaType
	 */
	public Integer getIpNetToMediaType()
				throws AgentException{
		// Fill up with necessary processing

		return ipNetToMediaType;
	}


	/**
	 * Handles the SNMP Set Request for ipNetToMediaType
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpNetToMediaType(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2)||(value.intValue() == 3)||(value.intValue() == 4))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipNetToMediaType = value;
	}


	/** This is A DummyMethod Generated,
	 *  If the Table does not have a RowStatus Column
	 */
	public void setrowStatus(Integer value){
	}

}
