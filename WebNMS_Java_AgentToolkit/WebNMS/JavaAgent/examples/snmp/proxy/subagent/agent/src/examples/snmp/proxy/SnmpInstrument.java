/* $Id: SnmpInstrument.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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

public class SnmpInstrument{

	protected Long snmpInPkts = new Long(0);
	protected Long snmpOutPkts = new Long(0);
	protected Long snmpInBadVersions = new Long(0);
	protected Long snmpInBadCommunityNames = new Long(0);
	protected Long snmpInBadCommunityUses = new Long(0);
	protected Long snmpInASNParseErrs = new Long(0);
	protected Long snmpInTooBigs = new Long(0);
	protected Long snmpInNoSuchNames = new Long(0);
	protected Long snmpInBadValues = new Long(0);
	protected Long snmpInReadOnlys = new Long(0);
	protected Long snmpInGenErrs = new Long(0);
	protected Long snmpInTotalReqVars = new Long(0);
	protected Long snmpInTotalSetVars = new Long(0);
	protected Long snmpInGetRequests = new Long(0);
	protected Long snmpInGetNexts = new Long(0);
	protected Long snmpInSetRequests = new Long(0);
	protected Long snmpInGetResponses = new Long(0);
	protected Long snmpInTraps = new Long(0);
	protected Long snmpOutTooBigs = new Long(0);
	protected Long snmpOutNoSuchNames = new Long(0);
	protected Long snmpOutBadValues = new Long(0);
	protected Long snmpOutGenErrs = new Long(0);
	protected Long snmpOutGetRequests = new Long(0);
	protected Long snmpOutGetNexts = new Long(0);
	protected Long snmpOutSetRequests = new Long(0);
	protected Long snmpOutGetResponses = new Long(0);
	protected Long snmpOutTraps = new Long(0);
	protected Integer snmpEnableAuthenTraps = new Integer(1);


	/**
	 * Handles the SNMP Get Request for snmpInPkts
	 */
	public Long getSnmpInPkts()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInPkts;
	}

	/**
	 * Handles the SNMP Set Request for snmpInPkts
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInPkts(Long value){
		// Fill up the stub with required processing

		snmpInPkts = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpOutPkts
	 */
	public Long getSnmpOutPkts()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpOutPkts;
	}

	/**
	 * Handles the SNMP Set Request for snmpOutPkts
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpOutPkts(Long value){
		// Fill up the stub with required processing

		snmpOutPkts = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInBadVersions
	 */
	public Long getSnmpInBadVersions()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInBadVersions;
	}

	/**
	 * Handles the SNMP Set Request for snmpInBadVersions
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInBadVersions(Long value){
		// Fill up the stub with required processing

		snmpInBadVersions = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInBadCommunityNames
	 */
	public Long getSnmpInBadCommunityNames()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInBadCommunityNames;
	}

	/**
	 * Handles the SNMP Set Request for snmpInBadCommunityNames
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInBadCommunityNames(Long value){
		// Fill up the stub with required processing

		snmpInBadCommunityNames = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInBadCommunityUses
	 */
	public Long getSnmpInBadCommunityUses()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInBadCommunityUses;
	}

	/**
	 * Handles the SNMP Set Request for snmpInBadCommunityUses
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInBadCommunityUses(Long value){
		// Fill up the stub with required processing

		snmpInBadCommunityUses = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInASNParseErrs
	 */
	public Long getSnmpInASNParseErrs()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInASNParseErrs;
	}

	/**
	 * Handles the SNMP Set Request for snmpInASNParseErrs
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInASNParseErrs(Long value){
		// Fill up the stub with required processing

		snmpInASNParseErrs = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInTooBigs
	 */
	public Long getSnmpInTooBigs()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInTooBigs;
	}

	/**
	 * Handles the SNMP Set Request for snmpInTooBigs
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInTooBigs(Long value){
		// Fill up the stub with required processing

		snmpInTooBigs = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInNoSuchNames
	 */
	public Long getSnmpInNoSuchNames()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInNoSuchNames;
	}

	/**
	 * Handles the SNMP Set Request for snmpInNoSuchNames
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInNoSuchNames(Long value){
		// Fill up the stub with required processing

		snmpInNoSuchNames = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInBadValues
	 */
	public Long getSnmpInBadValues()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInBadValues;
	}

	/**
	 * Handles the SNMP Set Request for snmpInBadValues
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInBadValues(Long value){
		// Fill up the stub with required processing

		snmpInBadValues = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInReadOnlys
	 */
	public Long getSnmpInReadOnlys()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInReadOnlys;
	}

	/**
	 * Handles the SNMP Set Request for snmpInReadOnlys
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInReadOnlys(Long value){
		// Fill up the stub with required processing

		snmpInReadOnlys = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInGenErrs
	 */
	public Long getSnmpInGenErrs()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInGenErrs;
	}

	/**
	 * Handles the SNMP Set Request for snmpInGenErrs
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInGenErrs(Long value){
		// Fill up the stub with required processing

		snmpInGenErrs = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInTotalReqVars
	 */
	public Long getSnmpInTotalReqVars()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInTotalReqVars;
	}

	/**
	 * Handles the SNMP Set Request for snmpInTotalReqVars
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInTotalReqVars(Long value){
		// Fill up the stub with required processing

		snmpInTotalReqVars = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInTotalSetVars
	 */
	public Long getSnmpInTotalSetVars()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInTotalSetVars;
	}

	/**
	 * Handles the SNMP Set Request for snmpInTotalSetVars
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInTotalSetVars(Long value){
		// Fill up the stub with required processing

		snmpInTotalSetVars = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInGetRequests
	 */
	public Long getSnmpInGetRequests()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInGetRequests;
	}

	/**
	 * Handles the SNMP Set Request for snmpInGetRequests
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInGetRequests(Long value){
		// Fill up the stub with required processing

		snmpInGetRequests = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInGetNexts
	 */
	public Long getSnmpInGetNexts()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInGetNexts;
	}

	/**
	 * Handles the SNMP Set Request for snmpInGetNexts
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInGetNexts(Long value){
		// Fill up the stub with required processing

		snmpInGetNexts = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInSetRequests
	 */
	public Long getSnmpInSetRequests()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInSetRequests;
	}

	/**
	 * Handles the SNMP Set Request for snmpInSetRequests
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInSetRequests(Long value){
		// Fill up the stub with required processing

		snmpInSetRequests = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInGetResponses
	 */
	public Long getSnmpInGetResponses()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInGetResponses;
	}

	/**
	 * Handles the SNMP Set Request for snmpInGetResponses
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInGetResponses(Long value){
		// Fill up the stub with required processing

		snmpInGetResponses = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpInTraps
	 */
	public Long getSnmpInTraps()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpInTraps;
	}

	/**
	 * Handles the SNMP Set Request for snmpInTraps
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpInTraps(Long value){
		// Fill up the stub with required processing

		snmpInTraps = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpOutTooBigs
	 */
	public Long getSnmpOutTooBigs()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpOutTooBigs;
	}

	/**
	 * Handles the SNMP Set Request for snmpOutTooBigs
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpOutTooBigs(Long value){
		// Fill up the stub with required processing

		snmpOutTooBigs = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpOutNoSuchNames
	 */
	public Long getSnmpOutNoSuchNames()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpOutNoSuchNames;
	}

	/**
	 * Handles the SNMP Set Request for snmpOutNoSuchNames
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpOutNoSuchNames(Long value){
		// Fill up the stub with required processing

		snmpOutNoSuchNames = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpOutBadValues
	 */
	public Long getSnmpOutBadValues()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpOutBadValues;
	}

	/**
	 * Handles the SNMP Set Request for snmpOutBadValues
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpOutBadValues(Long value){
		// Fill up the stub with required processing

		snmpOutBadValues = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpOutGenErrs
	 */
	public Long getSnmpOutGenErrs()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpOutGenErrs;
	}

	/**
	 * Handles the SNMP Set Request for snmpOutGenErrs
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpOutGenErrs(Long value){
		// Fill up the stub with required processing

		snmpOutGenErrs = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpOutGetRequests
	 */
	public Long getSnmpOutGetRequests()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpOutGetRequests;
	}

	/**
	 * Handles the SNMP Set Request for snmpOutGetRequests
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpOutGetRequests(Long value){
		// Fill up the stub with required processing

		snmpOutGetRequests = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpOutGetNexts
	 */
	public Long getSnmpOutGetNexts()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpOutGetNexts;
	}

	/**
	 * Handles the SNMP Set Request for snmpOutGetNexts
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpOutGetNexts(Long value){
		// Fill up the stub with required processing

		snmpOutGetNexts = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpOutSetRequests
	 */
	public Long getSnmpOutSetRequests()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpOutSetRequests;
	}

	/**
	 * Handles the SNMP Set Request for snmpOutSetRequests
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpOutSetRequests(Long value){
		// Fill up the stub with required processing

		snmpOutSetRequests = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpOutGetResponses
	 */
	public Long getSnmpOutGetResponses()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpOutGetResponses;
	}

	/**
	 * Handles the SNMP Set Request for snmpOutGetResponses
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpOutGetResponses(Long value){
		// Fill up the stub with required processing

		snmpOutGetResponses = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpOutTraps
	 */
	public Long getSnmpOutTraps()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpOutTraps;
	}

	/**
	 * Handles the SNMP Set Request for snmpOutTraps
	 * @param value - The Long value to be set
	 */
	public synchronized void setSnmpOutTraps(Long value){
		// Fill up the stub with required processing

		snmpOutTraps = value;
	}

	/**
	 * Handles the SNMP Get Request for snmpEnableAuthenTraps
	 */
	public Integer getSnmpEnableAuthenTraps()
				 throws AgentException{
		// Fill up the stub with required processing

		return snmpEnableAuthenTraps;
	}

	/**
	 * Handles the SNMP Set Request for snmpEnableAuthenTraps
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setSnmpEnableAuthenTraps(Integer value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		snmpEnableAuthenTraps = value;
	}


}