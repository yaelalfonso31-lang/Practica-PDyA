/* $Id: IfEntry.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
 * ifEntry group
 */

public class IfEntry extends BaseTableEntry{

	protected Integer ifIndex = new Integer(1);
	protected String ifDescr = "Test Interface";
	protected Integer ifType = new Integer(32);
	protected Integer ifMtu = new Integer(1);
	protected Long ifSpeed = new Long(0);
	protected String ifPhysAddress = "ifPhysAddress not initialized";
	protected Integer ifAdminStatus = new Integer(1);
	protected Integer ifOperStatus = new Integer(1);
	protected Long ifLastChange = new Long(0);
	protected Long ifInOctets = new Long(0);
	protected Long ifInUcastPkts = new Long(0);
	protected Long ifInNUcastPkts = new Long(0);
	protected Long ifInDiscards = new Long(0);
	protected Long ifInErrors = new Long(0);
	protected Long ifInUnknownProtos = new Long(0);
	protected Long ifOutOctets = new Long(0);
	protected Long ifOutUcastPkts = new Long(0);
	protected Long ifOutNUcastPkts = new Long(0);
	protected Long ifOutDiscards = new Long(0);
	protected Long ifOutErrors = new Long(0);
	protected Long ifOutQLen = new Long(0);
	protected String ifSpecific = ".1.3.6.1.2.1";

	/**
	 * Handles the SNMP Get Request for ifIndex
	 */
	public Integer getIfIndex()
				throws AgentException{
		// Fill up with necessary processing

		return ifIndex;
	}


	/**
	 * Handles the SNMP Set Request for ifIndex
	 * @param value - The Integer value to be set
	 */
	public synchronized void setIfIndex(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		ifIndex = value;
	}


	/**
	 * Handles the SNMP Get Request for ifDescr
	 */
	public String getIfDescr()
				throws AgentException{
		// Fill up with necessary processing

		return ifDescr;
	}


	/**
	 * Handles the SNMP Set Request for ifDescr
	 * @param value - The String value to be set
	 */
	public synchronized void setIfDescr(String value){
		// Fill up with necessary processing

		ifDescr = value;
	}


	/**
	 * Handles the SNMP Get Request for ifType
	 */
	public Integer getIfType()
				throws AgentException{
		// Fill up with necessary processing

		return ifType;
	}


	/**
	 * Handles the SNMP Set Request for ifType
	 * @param value - The Integer value to be set
	 */
	public synchronized void setIfType(Integer value){
		// Fill up with necessary processing

		ifType = value;
	}


	/**
	 * Handles the SNMP Get Request for ifMtu
	 */
	public Integer getIfMtu()
				throws AgentException{
		// Fill up with necessary processing

		return ifMtu;
	}


	/**
	 * Handles the SNMP Set Request for ifMtu
	 * @param value - The Integer value to be set
	 */
	public synchronized void setIfMtu(Integer value){
		// Fill up with necessary processing

		ifMtu = value;
	}


	/**
	 * Handles the SNMP Get Request for ifSpeed
	 */
	public Long getIfSpeed()
				throws AgentException{
		// Fill up with necessary processing

		return ifSpeed;
	}


	/**
	 * Handles the SNMP Set Request for ifSpeed
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfSpeed(Long value){
		// Fill up with necessary processing

		ifSpeed = value;
	}


	/**
	 * Handles the SNMP Get Request for ifPhysAddress
	 */
	public String getIfPhysAddress()
				throws AgentException{
		// Fill up with necessary processing

		return ifPhysAddress;
	}


	/**
	 * Handles the SNMP Set Request for ifPhysAddress
	 * @param value - The String value to be set
	 */
	public synchronized void setIfPhysAddress(String value){
		// Fill up with necessary processing

		ifPhysAddress = value;
	}


	/**
	 * Handles the SNMP Get Request for ifAdminStatus
	 */
	public Integer getIfAdminStatus()
				throws AgentException{
		// Fill up with necessary processing

		return ifAdminStatus;
	}


	/**
	 * Handles the SNMP Set Request for ifAdminStatus
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIfAdminStatus(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2)||(value.intValue() == 3))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ifAdminStatus = value;
	}


	/**
	 * Handles the SNMP Get Request for ifOperStatus
	 */
	public Integer getIfOperStatus()
				throws AgentException{
		// Fill up with necessary processing

		return ifOperStatus;
	}


	/**
	 * Handles the SNMP Set Request for ifOperStatus
	 * @param value - The Integer value to be set
	 */
	public synchronized void setIfOperStatus(Integer value){
		// Fill up with necessary processing

		ifOperStatus = value;
	}


	/**
	 * Handles the SNMP Get Request for ifLastChange
	 */
	public Long getIfLastChange()
				throws AgentException{
		// Fill up with necessary processing

		return ifLastChange;
	}


	/**
	 * Handles the SNMP Set Request for ifLastChange
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfLastChange(Long value){
		// Fill up with necessary processing

		ifLastChange = value;
	}


	/**
	 * Handles the SNMP Get Request for ifInOctets
	 */
	public Long getIfInOctets()
				throws AgentException{
		// Fill up with necessary processing

		return ifInOctets;
	}


	/**
	 * Handles the SNMP Set Request for ifInOctets
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfInOctets(Long value){
		// Fill up with necessary processing

		ifInOctets = value;
	}


	/**
	 * Handles the SNMP Get Request for ifInUcastPkts
	 */
	public Long getIfInUcastPkts()
				throws AgentException{
		// Fill up with necessary processing

		return ifInUcastPkts;
	}


	/**
	 * Handles the SNMP Set Request for ifInUcastPkts
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfInUcastPkts(Long value){
		// Fill up with necessary processing

		ifInUcastPkts = value;
	}


	/**
	 * Handles the SNMP Get Request for ifInNUcastPkts
	 */
	public Long getIfInNUcastPkts()
				throws AgentException{
		// Fill up with necessary processing

		return ifInNUcastPkts;
	}


	/**
	 * Handles the SNMP Set Request for ifInNUcastPkts
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfInNUcastPkts(Long value){
		// Fill up with necessary processing

		ifInNUcastPkts = value;
	}


	/**
	 * Handles the SNMP Get Request for ifInDiscards
	 */
	public Long getIfInDiscards()
				throws AgentException{
		// Fill up with necessary processing

		return ifInDiscards;
	}


	/**
	 * Handles the SNMP Set Request for ifInDiscards
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfInDiscards(Long value){
		// Fill up with necessary processing

		ifInDiscards = value;
	}


	/**
	 * Handles the SNMP Get Request for ifInErrors
	 */
	public Long getIfInErrors()
				throws AgentException{
		// Fill up with necessary processing

		return ifInErrors;
	}


	/**
	 * Handles the SNMP Set Request for ifInErrors
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfInErrors(Long value){
		// Fill up with necessary processing

		ifInErrors = value;
	}


	/**
	 * Handles the SNMP Get Request for ifInUnknownProtos
	 */
	public Long getIfInUnknownProtos()
				throws AgentException{
		// Fill up with necessary processing

		return ifInUnknownProtos;
	}


	/**
	 * Handles the SNMP Set Request for ifInUnknownProtos
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfInUnknownProtos(Long value){
		// Fill up with necessary processing

		ifInUnknownProtos = value;
	}


	/**
	 * Handles the SNMP Get Request for ifOutOctets
	 */
	public Long getIfOutOctets()
				throws AgentException{
		// Fill up with necessary processing

		return ifOutOctets;
	}


	/**
	 * Handles the SNMP Set Request for ifOutOctets
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfOutOctets(Long value){
		// Fill up with necessary processing

		ifOutOctets = value;
	}


	/**
	 * Handles the SNMP Get Request for ifOutUcastPkts
	 */
	public Long getIfOutUcastPkts()
				throws AgentException{
		// Fill up with necessary processing

		return ifOutUcastPkts;
	}


	/**
	 * Handles the SNMP Set Request for ifOutUcastPkts
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfOutUcastPkts(Long value){
		// Fill up with necessary processing

		ifOutUcastPkts = value;
	}


	/**
	 * Handles the SNMP Get Request for ifOutNUcastPkts
	 */
	public Long getIfOutNUcastPkts()
				throws AgentException{
		// Fill up with necessary processing

		return ifOutNUcastPkts;
	}


	/**
	 * Handles the SNMP Set Request for ifOutNUcastPkts
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfOutNUcastPkts(Long value){
		// Fill up with necessary processing

		ifOutNUcastPkts = value;
	}


	/**
	 * Handles the SNMP Get Request for ifOutDiscards
	 */
	public Long getIfOutDiscards()
				throws AgentException{
		// Fill up with necessary processing

		return ifOutDiscards;
	}


	/**
	 * Handles the SNMP Set Request for ifOutDiscards
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfOutDiscards(Long value){
		// Fill up with necessary processing

		ifOutDiscards = value;
	}


	/**
	 * Handles the SNMP Get Request for ifOutErrors
	 */
	public Long getIfOutErrors()
				throws AgentException{
		// Fill up with necessary processing

		return ifOutErrors;
	}


	/**
	 * Handles the SNMP Set Request for ifOutErrors
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfOutErrors(Long value){
		// Fill up with necessary processing

		ifOutErrors = value;
	}


	/**
	 * Handles the SNMP Get Request for ifOutQLen
	 */
	public Long getIfOutQLen()
				throws AgentException{
		// Fill up with necessary processing

		return ifOutQLen;
	}


	/**
	 * Handles the SNMP Set Request for ifOutQLen
	 * @param value - The Long value to be set
	 */
	public synchronized void setIfOutQLen(Long value){
		// Fill up with necessary processing

		ifOutQLen = value;
	}


	/**
	 * Handles the SNMP Get Request for ifSpecific
	 */
	public String getIfSpecific()
				throws AgentException{
		// Fill up with necessary processing

		return ifSpecific;
	}


	/**
	 * Handles the SNMP Set Request for ifSpecific
	 * @param value - The String value to be set
	 */
	public synchronized void setIfSpecific(String value){
		// Fill up with necessary processing

		ifSpecific = value;
	}


	/** This is A DummyMethod Generated,
	 *  If the Table does not have a RowStatus Column
	 */
	public void setrowStatus(Integer value){
	}

}
