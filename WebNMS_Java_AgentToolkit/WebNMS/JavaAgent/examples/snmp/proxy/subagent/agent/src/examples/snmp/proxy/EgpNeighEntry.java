/* $Id: EgpNeighEntry.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
 * egpNeighEntry group
 */

public class EgpNeighEntry extends BaseTableEntry{

	protected Integer egpNeighState = new Integer(1);
	protected String egpNeighAddr = "255.255.255.0";
	protected Integer egpNeighAs = new Integer(1);
	protected Long egpNeighInMsgs = new Long(0);
	protected Long egpNeighInErrs = new Long(0);
	protected Long egpNeighOutMsgs = new Long(0);
	protected Long egpNeighOutErrs = new Long(0);
	protected Long egpNeighInErrMsgs = new Long(0);
	protected Long egpNeighOutErrMsgs = new Long(0);
	protected Long egpNeighStateUps = new Long(0);
	protected Long egpNeighStateDowns = new Long(0);
	protected Integer egpNeighIntervalHello = new Integer(1);
	protected Integer egpNeighIntervalPoll = new Integer(1);
	protected Integer egpNeighMode = new Integer(1);
	protected Integer egpNeighEventTrigger = new Integer(1);

	/**
	 * Handles the SNMP Get Request for egpNeighState
	 */
	public Integer getEgpNeighState()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighState;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighState
	 * @param value - The Integer value to be set
	 */
	public synchronized void setEgpNeighState(Integer value){
		// Fill up with necessary processing

		egpNeighState = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighAddr
	 */
	public String getEgpNeighAddr()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighAddr;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighAddr
	 * @param value - The String value to be set
	 */
	public synchronized void setEgpNeighAddr(String value)
				 throws AgentException{
		// Fill up with necessary processing

		egpNeighAddr = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighAs
	 */
	public Integer getEgpNeighAs()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighAs;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighAs
	 * @param value - The Integer value to be set
	 */
	public synchronized void setEgpNeighAs(Integer value){
		// Fill up with necessary processing

		egpNeighAs = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighInMsgs
	 */
	public Long getEgpNeighInMsgs()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighInMsgs;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighInMsgs
	 * @param value - The Long value to be set
	 */
	public synchronized void setEgpNeighInMsgs(Long value){
		// Fill up with necessary processing

		egpNeighInMsgs = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighInErrs
	 */
	public Long getEgpNeighInErrs()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighInErrs;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighInErrs
	 * @param value - The Long value to be set
	 */
	public synchronized void setEgpNeighInErrs(Long value){
		// Fill up with necessary processing

		egpNeighInErrs = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighOutMsgs
	 */
	public Long getEgpNeighOutMsgs()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighOutMsgs;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighOutMsgs
	 * @param value - The Long value to be set
	 */
	public synchronized void setEgpNeighOutMsgs(Long value){
		// Fill up with necessary processing

		egpNeighOutMsgs = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighOutErrs
	 */
	public Long getEgpNeighOutErrs()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighOutErrs;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighOutErrs
	 * @param value - The Long value to be set
	 */
	public synchronized void setEgpNeighOutErrs(Long value){
		// Fill up with necessary processing

		egpNeighOutErrs = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighInErrMsgs
	 */
	public Long getEgpNeighInErrMsgs()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighInErrMsgs;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighInErrMsgs
	 * @param value - The Long value to be set
	 */
	public synchronized void setEgpNeighInErrMsgs(Long value){
		// Fill up with necessary processing

		egpNeighInErrMsgs = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighOutErrMsgs
	 */
	public Long getEgpNeighOutErrMsgs()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighOutErrMsgs;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighOutErrMsgs
	 * @param value - The Long value to be set
	 */
	public synchronized void setEgpNeighOutErrMsgs(Long value){
		// Fill up with necessary processing

		egpNeighOutErrMsgs = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighStateUps
	 */
	public Long getEgpNeighStateUps()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighStateUps;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighStateUps
	 * @param value - The Long value to be set
	 */
	public synchronized void setEgpNeighStateUps(Long value){
		// Fill up with necessary processing

		egpNeighStateUps = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighStateDowns
	 */
	public Long getEgpNeighStateDowns()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighStateDowns;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighStateDowns
	 * @param value - The Long value to be set
	 */
	public synchronized void setEgpNeighStateDowns(Long value){
		// Fill up with necessary processing

		egpNeighStateDowns = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighIntervalHello
	 */
	public Integer getEgpNeighIntervalHello()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighIntervalHello;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighIntervalHello
	 * @param value - The Integer value to be set
	 */
	public synchronized void setEgpNeighIntervalHello(Integer value){
		// Fill up with necessary processing

		egpNeighIntervalHello = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighIntervalPoll
	 */
	public Integer getEgpNeighIntervalPoll()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighIntervalPoll;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighIntervalPoll
	 * @param value - The Integer value to be set
	 */
	public synchronized void setEgpNeighIntervalPoll(Integer value){
		// Fill up with necessary processing

		egpNeighIntervalPoll = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighMode
	 */
	public Integer getEgpNeighMode()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighMode;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighMode
	 * @param value - The Integer value to be set
	 */
	public synchronized void setEgpNeighMode(Integer value){
		// Fill up with necessary processing

		egpNeighMode = value;
	}


	/**
	 * Handles the SNMP Get Request for egpNeighEventTrigger
	 */
	public Integer getEgpNeighEventTrigger()
				throws AgentException{
		// Fill up with necessary processing

		return egpNeighEventTrigger;
	}


	/**
	 * Handles the SNMP Set Request for egpNeighEventTrigger
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setEgpNeighEventTrigger(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		egpNeighEventTrigger = value;
	}


	/** This is A DummyMethod Generated,
	 *  If the Table does not have a RowStatus Column
	 */
	public void setrowStatus(Integer value){
	}

}
