/* $Id: UdpInstrument.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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

public class UdpInstrument{

	protected Long udpInDatagrams = new Long(0);
	protected Long udpNoPorts = new Long(0);
	protected Long udpInErrors = new Long(0);
	protected Long udpOutDatagrams = new Long(0);


	/**
	 * Handles the SNMP Get Request for udpInDatagrams
	 */
	public Long getUdpInDatagrams()
				 throws AgentException{
		// Fill up the stub with required processing

		return udpInDatagrams;
	}

	/**
	 * Handles the SNMP Set Request for udpInDatagrams
	 * @param value - The Long value to be set
	 */
	public synchronized void setUdpInDatagrams(Long value){
		// Fill up the stub with required processing

		udpInDatagrams = value;
	}

	/**
	 * Handles the SNMP Get Request for udpNoPorts
	 */
	public Long getUdpNoPorts()
				 throws AgentException{
		// Fill up the stub with required processing

		return udpNoPorts;
	}

	/**
	 * Handles the SNMP Set Request for udpNoPorts
	 * @param value - The Long value to be set
	 */
	public synchronized void setUdpNoPorts(Long value){
		// Fill up the stub with required processing

		udpNoPorts = value;
	}

	/**
	 * Handles the SNMP Get Request for udpInErrors
	 */
	public Long getUdpInErrors()
				 throws AgentException{
		// Fill up the stub with required processing

		return udpInErrors;
	}

	/**
	 * Handles the SNMP Set Request for udpInErrors
	 * @param value - The Long value to be set
	 */
	public synchronized void setUdpInErrors(Long value){
		// Fill up the stub with required processing

		udpInErrors = value;
	}

	/**
	 * Handles the SNMP Get Request for udpOutDatagrams
	 */
	public Long getUdpOutDatagrams()
				 throws AgentException{
		// Fill up the stub with required processing

		return udpOutDatagrams;
	}

	/**
	 * Handles the SNMP Set Request for udpOutDatagrams
	 * @param value - The Long value to be set
	 */
	public synchronized void setUdpOutDatagrams(Long value){
		// Fill up the stub with required processing

		udpOutDatagrams = value;
	}


}