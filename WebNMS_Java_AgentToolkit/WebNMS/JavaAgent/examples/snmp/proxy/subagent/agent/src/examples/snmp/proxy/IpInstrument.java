/* $Id: IpInstrument.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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

public class IpInstrument{

	protected Integer ipForwarding = new Integer(1);
	protected Integer ipDefaultTTL = new Integer(1);
	protected Long ipInReceives = new Long(0);
	protected Long ipInHdrErrors = new Long(0);
	protected Long ipInAddrErrors = new Long(0);
	protected Long ipForwDatagrams = new Long(0);
	protected Long ipInUnknownProtos = new Long(0);
	protected Long ipInDiscards = new Long(0);
	protected Long ipInDelivers = new Long(0);
	protected Long ipOutRequests = new Long(0);
	protected Long ipOutDiscards = new Long(0);
	protected Long ipOutNoRoutes = new Long(0);
	protected Integer ipReasmTimeout = new Integer(1);
	protected Long ipReasmReqds = new Long(0);
	protected Long ipReasmOKs = new Long(0);
	protected Long ipReasmFails = new Long(0);
	protected Long ipFragOKs = new Long(0);
	protected Long ipFragFails = new Long(0);
	protected Long ipFragCreates = new Long(0);
	protected Long ipRoutingDiscards = new Long(0);


	/**
	 * Handles the SNMP Get Request for ipForwarding
	 */
	public Integer getIpForwarding()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipForwarding;
	}

	/**
	 * Handles the SNMP Set Request for ipForwarding
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpForwarding(Integer value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipForwarding = value;
	}

	/**
	 * Handles the SNMP Get Request for ipDefaultTTL
	 */
	public Integer getIpDefaultTTL()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipDefaultTTL;
	}

	/**
	 * Handles the SNMP Set Request for ipDefaultTTL
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpDefaultTTL(Integer value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipDefaultTTL = value;
	}

	/**
	 * Handles the SNMP Get Request for ipInReceives
	 */
	public Long getIpInReceives()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipInReceives;
	}

	/**
	 * Handles the SNMP Set Request for ipInReceives
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpInReceives(Long value){
		// Fill up the stub with required processing

		ipInReceives = value;
	}

	/**
	 * Handles the SNMP Get Request for ipInHdrErrors
	 */
	public Long getIpInHdrErrors()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipInHdrErrors;
	}

	/**
	 * Handles the SNMP Set Request for ipInHdrErrors
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpInHdrErrors(Long value){
		// Fill up the stub with required processing

		ipInHdrErrors = value;
	}

	/**
	 * Handles the SNMP Get Request for ipInAddrErrors
	 */
	public Long getIpInAddrErrors()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipInAddrErrors;
	}

	/**
	 * Handles the SNMP Set Request for ipInAddrErrors
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpInAddrErrors(Long value){
		// Fill up the stub with required processing

		ipInAddrErrors = value;
	}

	/**
	 * Handles the SNMP Get Request for ipForwDatagrams
	 */
	public Long getIpForwDatagrams()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipForwDatagrams;
	}

	/**
	 * Handles the SNMP Set Request for ipForwDatagrams
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpForwDatagrams(Long value){
		// Fill up the stub with required processing

		ipForwDatagrams = value;
	}

	/**
	 * Handles the SNMP Get Request for ipInUnknownProtos
	 */
	public Long getIpInUnknownProtos()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipInUnknownProtos;
	}

	/**
	 * Handles the SNMP Set Request for ipInUnknownProtos
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpInUnknownProtos(Long value){
		// Fill up the stub with required processing

		ipInUnknownProtos = value;
	}

	/**
	 * Handles the SNMP Get Request for ipInDiscards
	 */
	public Long getIpInDiscards()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipInDiscards;
	}

	/**
	 * Handles the SNMP Set Request for ipInDiscards
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpInDiscards(Long value){
		// Fill up the stub with required processing

		ipInDiscards = value;
	}

	/**
	 * Handles the SNMP Get Request for ipInDelivers
	 */
	public Long getIpInDelivers()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipInDelivers;
	}

	/**
	 * Handles the SNMP Set Request for ipInDelivers
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpInDelivers(Long value){
		// Fill up the stub with required processing

		ipInDelivers = value;
	}

	/**
	 * Handles the SNMP Get Request for ipOutRequests
	 */
	public Long getIpOutRequests()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipOutRequests;
	}

	/**
	 * Handles the SNMP Set Request for ipOutRequests
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpOutRequests(Long value){
		// Fill up the stub with required processing

		ipOutRequests = value;
	}

	/**
	 * Handles the SNMP Get Request for ipOutDiscards
	 */
	public Long getIpOutDiscards()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipOutDiscards;
	}

	/**
	 * Handles the SNMP Set Request for ipOutDiscards
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpOutDiscards(Long value){
		// Fill up the stub with required processing

		ipOutDiscards = value;
	}

	/**
	 * Handles the SNMP Get Request for ipOutNoRoutes
	 */
	public Long getIpOutNoRoutes()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipOutNoRoutes;
	}

	/**
	 * Handles the SNMP Set Request for ipOutNoRoutes
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpOutNoRoutes(Long value){
		// Fill up the stub with required processing

		ipOutNoRoutes = value;
	}

	/**
	 * Handles the SNMP Get Request for ipReasmTimeout
	 */
	public Integer getIpReasmTimeout()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipReasmTimeout;
	}

	/**
	 * Handles the SNMP Set Request for ipReasmTimeout
	 * @param value - The Integer value to be set
	 */
	public synchronized void setIpReasmTimeout(Integer value){
		// Fill up the stub with required processing

		ipReasmTimeout = value;
	}

	/**
	 * Handles the SNMP Get Request for ipReasmReqds
	 */
	public Long getIpReasmReqds()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipReasmReqds;
	}

	/**
	 * Handles the SNMP Set Request for ipReasmReqds
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpReasmReqds(Long value){
		// Fill up the stub with required processing

		ipReasmReqds = value;
	}

	/**
	 * Handles the SNMP Get Request for ipReasmOKs
	 */
	public Long getIpReasmOKs()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipReasmOKs;
	}

	/**
	 * Handles the SNMP Set Request for ipReasmOKs
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpReasmOKs(Long value){
		// Fill up the stub with required processing

		ipReasmOKs = value;
	}

	/**
	 * Handles the SNMP Get Request for ipReasmFails
	 */
	public Long getIpReasmFails()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipReasmFails;
	}

	/**
	 * Handles the SNMP Set Request for ipReasmFails
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpReasmFails(Long value){
		// Fill up the stub with required processing

		ipReasmFails = value;
	}

	/**
	 * Handles the SNMP Get Request for ipFragOKs
	 */
	public Long getIpFragOKs()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipFragOKs;
	}

	/**
	 * Handles the SNMP Set Request for ipFragOKs
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpFragOKs(Long value){
		// Fill up the stub with required processing

		ipFragOKs = value;
	}

	/**
	 * Handles the SNMP Get Request for ipFragFails
	 */
	public Long getIpFragFails()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipFragFails;
	}

	/**
	 * Handles the SNMP Set Request for ipFragFails
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpFragFails(Long value){
		// Fill up the stub with required processing

		ipFragFails = value;
	}

	/**
	 * Handles the SNMP Get Request for ipFragCreates
	 */
	public Long getIpFragCreates()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipFragCreates;
	}

	/**
	 * Handles the SNMP Set Request for ipFragCreates
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpFragCreates(Long value){
		// Fill up the stub with required processing

		ipFragCreates = value;
	}

	/**
	 * Handles the SNMP Get Request for ipRoutingDiscards
	 */
	public Long getIpRoutingDiscards()
				 throws AgentException{
		// Fill up the stub with required processing

		return ipRoutingDiscards;
	}

	/**
	 * Handles the SNMP Set Request for ipRoutingDiscards
	 * @param value - The Long value to be set
	 */
	public synchronized void setIpRoutingDiscards(Long value){
		// Fill up the stub with required processing

		ipRoutingDiscards = value;
	}


}