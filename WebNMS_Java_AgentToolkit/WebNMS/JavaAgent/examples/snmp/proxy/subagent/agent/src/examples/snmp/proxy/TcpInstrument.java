/* $Id: TcpInstrument.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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

public class TcpInstrument{

	protected Integer tcpRtoAlgorithm = new Integer(1);
	protected Integer tcpRtoMin = new Integer(1);
	protected Integer tcpRtoMax = new Integer(1);
	protected Integer tcpMaxConn = new Integer(1);
	protected Long tcpActiveOpens = new Long(0);
	protected Long tcpPassiveOpens = new Long(0);
	protected Long tcpAttemptFails = new Long(0);
	protected Long tcpEstabResets = new Long(0);
	protected Long tcpCurrEstab = new Long(0);
	protected Long tcpInSegs = new Long(0);
	protected Long tcpOutSegs = new Long(0);
	protected Long tcpRetransSegs = new Long(0);
	protected Long tcpInErrs = new Long(0);
	protected Long tcpOutRsts = new Long(0);


	/**
	 * Handles the SNMP Get Request for tcpRtoAlgorithm
	 */
	public Integer getTcpRtoAlgorithm()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpRtoAlgorithm;
	}

	/**
	 * Handles the SNMP Set Request for tcpRtoAlgorithm
	 * @param value - The Integer value to be set
	 */
	public synchronized void setTcpRtoAlgorithm(Integer value){
		// Fill up the stub with required processing

		tcpRtoAlgorithm = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpRtoMin
	 */
	public Integer getTcpRtoMin()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpRtoMin;
	}

	/**
	 * Handles the SNMP Set Request for tcpRtoMin
	 * @param value - The Integer value to be set
	 */
	public synchronized void setTcpRtoMin(Integer value){
		// Fill up the stub with required processing

		tcpRtoMin = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpRtoMax
	 */
	public Integer getTcpRtoMax()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpRtoMax;
	}

	/**
	 * Handles the SNMP Set Request for tcpRtoMax
	 * @param value - The Integer value to be set
	 */
	public synchronized void setTcpRtoMax(Integer value){
		// Fill up the stub with required processing

		tcpRtoMax = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpMaxConn
	 */
	public Integer getTcpMaxConn()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpMaxConn;
	}

	/**
	 * Handles the SNMP Set Request for tcpMaxConn
	 * @param value - The Integer value to be set
	 */
	public synchronized void setTcpMaxConn(Integer value){
		// Fill up the stub with required processing

		tcpMaxConn = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpActiveOpens
	 */
	public Long getTcpActiveOpens()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpActiveOpens;
	}

	/**
	 * Handles the SNMP Set Request for tcpActiveOpens
	 * @param value - The Long value to be set
	 */
	public synchronized void setTcpActiveOpens(Long value){
		// Fill up the stub with required processing

		tcpActiveOpens = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpPassiveOpens
	 */
	public Long getTcpPassiveOpens()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpPassiveOpens;
	}

	/**
	 * Handles the SNMP Set Request for tcpPassiveOpens
	 * @param value - The Long value to be set
	 */
	public synchronized void setTcpPassiveOpens(Long value){
		// Fill up the stub with required processing

		tcpPassiveOpens = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpAttemptFails
	 */
	public Long getTcpAttemptFails()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpAttemptFails;
	}

	/**
	 * Handles the SNMP Set Request for tcpAttemptFails
	 * @param value - The Long value to be set
	 */
	public synchronized void setTcpAttemptFails(Long value){
		// Fill up the stub with required processing

		tcpAttemptFails = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpEstabResets
	 */
	public Long getTcpEstabResets()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpEstabResets;
	}

	/**
	 * Handles the SNMP Set Request for tcpEstabResets
	 * @param value - The Long value to be set
	 */
	public synchronized void setTcpEstabResets(Long value){
		// Fill up the stub with required processing

		tcpEstabResets = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpCurrEstab
	 */
	public Long getTcpCurrEstab()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpCurrEstab;
	}

	/**
	 * Handles the SNMP Set Request for tcpCurrEstab
	 * @param value - The Long value to be set
	 */
	public synchronized void setTcpCurrEstab(Long value){
		// Fill up the stub with required processing

		tcpCurrEstab = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpInSegs
	 */
	public Long getTcpInSegs()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpInSegs;
	}

	/**
	 * Handles the SNMP Set Request for tcpInSegs
	 * @param value - The Long value to be set
	 */
	public synchronized void setTcpInSegs(Long value){
		// Fill up the stub with required processing

		tcpInSegs = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpOutSegs
	 */
	public Long getTcpOutSegs()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpOutSegs;
	}

	/**
	 * Handles the SNMP Set Request for tcpOutSegs
	 * @param value - The Long value to be set
	 */
	public synchronized void setTcpOutSegs(Long value){
		// Fill up the stub with required processing

		tcpOutSegs = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpRetransSegs
	 */
	public Long getTcpRetransSegs()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpRetransSegs;
	}

	/**
	 * Handles the SNMP Set Request for tcpRetransSegs
	 * @param value - The Long value to be set
	 */
	public synchronized void setTcpRetransSegs(Long value){
		// Fill up the stub with required processing

		tcpRetransSegs = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpInErrs
	 */
	public Long getTcpInErrs()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpInErrs;
	}

	/**
	 * Handles the SNMP Set Request for tcpInErrs
	 * @param value - The Long value to be set
	 */
	public synchronized void setTcpInErrs(Long value){
		// Fill up the stub with required processing

		tcpInErrs = value;
	}

	/**
	 * Handles the SNMP Get Request for tcpOutRsts
	 */
	public Long getTcpOutRsts()
				 throws AgentException{
		// Fill up the stub with required processing

		return tcpOutRsts;
	}

	/**
	 * Handles the SNMP Set Request for tcpOutRsts
	 * @param value - The Long value to be set
	 */
	public synchronized void setTcpOutRsts(Long value){
		// Fill up the stub with required processing

		tcpOutRsts = value;
	}


}