/* $Id: UdpEntry.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
 * udpEntry group
 */

public class UdpEntry extends BaseTableEntry{

	protected String udpLocalAddress = "255.255.255.0";
	protected Integer udpLocalPort = new Integer(1);

	/**
	 * Handles the SNMP Get Request for udpLocalAddress
	 */
	public String getUdpLocalAddress()
				throws AgentException{
		// Fill up with necessary processing

		return udpLocalAddress;
	}


	/**
	 * Handles the SNMP Set Request for udpLocalAddress
	 * @param value - The String value to be set
	 */
	public synchronized void setUdpLocalAddress(String value)
				 throws AgentException{
		// Fill up with necessary processing

		udpLocalAddress = value;
	}


	/**
	 * Handles the SNMP Get Request for udpLocalPort
	 */
	public Integer getUdpLocalPort()
				throws AgentException{
		// Fill up with necessary processing

		return udpLocalPort;
	}


	/**
	 * Handles the SNMP Set Request for udpLocalPort
	 * @param value - The Integer value to be set
	 */
	public synchronized void setUdpLocalPort(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		udpLocalPort = value;
	}


	/** This is A DummyMethod Generated,
	 *  If the Table does not have a RowStatus Column
	 */
	public void setrowStatus(Integer value){
	}

}
