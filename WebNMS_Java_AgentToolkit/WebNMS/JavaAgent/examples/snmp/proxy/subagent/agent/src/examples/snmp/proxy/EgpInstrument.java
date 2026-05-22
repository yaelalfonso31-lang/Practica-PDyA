/* $Id: EgpInstrument.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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

public class EgpInstrument{

	protected Long egpInMsgs = new Long(0);
	protected Long egpInErrors = new Long(0);
	protected Long egpOutMsgs = new Long(0);
	protected Long egpOutErrors = new Long(0);
	protected Integer egpAs = new Integer(1);


	/**
	 * Handles the SNMP Get Request for egpInMsgs
	 */
	public Long getEgpInMsgs()
				 throws AgentException{
		// Fill up the stub with required processing

		return egpInMsgs;
	}

	/**
	 * Handles the SNMP Set Request for egpInMsgs
	 * @param value - The Long value to be set
	 */
	public synchronized void setEgpInMsgs(Long value){
		// Fill up the stub with required processing

		egpInMsgs = value;
	}

	/**
	 * Handles the SNMP Get Request for egpInErrors
	 */
	public Long getEgpInErrors()
				 throws AgentException{
		// Fill up the stub with required processing

		return egpInErrors;
	}

	/**
	 * Handles the SNMP Set Request for egpInErrors
	 * @param value - The Long value to be set
	 */
	public synchronized void setEgpInErrors(Long value){
		// Fill up the stub with required processing

		egpInErrors = value;
	}

	/**
	 * Handles the SNMP Get Request for egpOutMsgs
	 */
	public Long getEgpOutMsgs()
				 throws AgentException{
		// Fill up the stub with required processing

		return egpOutMsgs;
	}

	/**
	 * Handles the SNMP Set Request for egpOutMsgs
	 * @param value - The Long value to be set
	 */
	public synchronized void setEgpOutMsgs(Long value){
		// Fill up the stub with required processing

		egpOutMsgs = value;
	}

	/**
	 * Handles the SNMP Get Request for egpOutErrors
	 */
	public Long getEgpOutErrors()
				 throws AgentException{
		// Fill up the stub with required processing

		return egpOutErrors;
	}

	/**
	 * Handles the SNMP Set Request for egpOutErrors
	 * @param value - The Long value to be set
	 */
	public synchronized void setEgpOutErrors(Long value){
		// Fill up the stub with required processing

		egpOutErrors = value;
	}

	/**
	 * Handles the SNMP Get Request for egpAs
	 */
	public Integer getEgpAs()
				 throws AgentException{
		// Fill up the stub with required processing

		return egpAs;
	}

	/**
	 * Handles the SNMP Set Request for egpAs
	 * @param value - The Integer value to be set
	 */
	public synchronized void setEgpAs(Integer value){
		// Fill up the stub with required processing

		egpAs = value;
	}


}