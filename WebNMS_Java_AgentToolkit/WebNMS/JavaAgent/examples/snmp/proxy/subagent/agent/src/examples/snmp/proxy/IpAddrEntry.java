/* $Id: IpAddrEntry.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
 * ipAddrEntry group
 */

public class IpAddrEntry extends BaseTableEntry{

	protected String ipAdEntAddr = "255.255.255.0";
	protected Integer ipAdEntIfIndex = new Integer(1);
	protected String ipAdEntNetMask = "255.255.255.0";
	protected Integer ipAdEntBcastAddr = new Integer(1);
	protected Integer ipAdEntReasmMaxSize = new Integer(1);

	/**
	 * Handles the SNMP Get Request for ipAdEntAddr
	 */
	public String getIpAdEntAddr()
				throws AgentException{
		// Fill up with necessary processing

		return ipAdEntAddr;
	}


	/**
	 * Handles the SNMP Set Request for ipAdEntAddr
	 * @param value - The String value to be set
	 */
	public synchronized void setIpAdEntAddr(String value)
				 throws AgentException{
		// Fill up with necessary processing

		ipAdEntAddr = value;
	}


	/**
	 * Handles the SNMP Get Request for ipAdEntIfIndex
	 */
	public Integer getIpAdEntIfIndex()
				throws AgentException{
		// Fill up with necessary processing

		return ipAdEntIfIndex;
	}


	/**
	 * Handles the SNMP Set Request for ipAdEntIfIndex
	 * @param value - The Integer value to be set
	 */
	public synchronized void setIpAdEntIfIndex(Integer value){
		// Fill up with necessary processing

		ipAdEntIfIndex = value;
	}


	/**
	 * Handles the SNMP Get Request for ipAdEntNetMask
	 */
	public String getIpAdEntNetMask()
				throws AgentException{
		// Fill up with necessary processing

		return ipAdEntNetMask;
	}


	/**
	 * Handles the SNMP Set Request for ipAdEntNetMask
	 * @param value - The String value to be set
	 */
	public synchronized void setIpAdEntNetMask(String value){
		// Fill up with necessary processing

		ipAdEntNetMask = value;
	}


	/**
	 * Handles the SNMP Get Request for ipAdEntBcastAddr
	 */
	public Integer getIpAdEntBcastAddr()
				throws AgentException{
		// Fill up with necessary processing

		return ipAdEntBcastAddr;
	}


	/**
	 * Handles the SNMP Set Request for ipAdEntBcastAddr
	 * @param value - The Integer value to be set
	 */
	public synchronized void setIpAdEntBcastAddr(Integer value){
		// Fill up with necessary processing

		ipAdEntBcastAddr = value;
	}


	/**
	 * Handles the SNMP Get Request for ipAdEntReasmMaxSize
	 */
	public Integer getIpAdEntReasmMaxSize()
				throws AgentException{
		// Fill up with necessary processing

		return ipAdEntReasmMaxSize;
	}


	/**
	 * Handles the SNMP Set Request for ipAdEntReasmMaxSize
	 * @param value - The Integer value to be set
	 */
	public synchronized void setIpAdEntReasmMaxSize(Integer value){
		// Fill up with necessary processing

		ipAdEntReasmMaxSize = value;
	}


	/** This is A DummyMethod Generated,
	 *  If the Table does not have a RowStatus Column
	 */
	public void setrowStatus(Integer value){
	}

}
