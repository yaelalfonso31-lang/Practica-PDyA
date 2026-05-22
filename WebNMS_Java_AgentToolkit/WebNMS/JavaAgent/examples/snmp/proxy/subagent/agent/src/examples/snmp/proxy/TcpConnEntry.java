/* $Id: TcpConnEntry.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
 * tcpConnEntry group
 */

public class TcpConnEntry extends BaseTableEntry{

	protected Integer tcpConnState = new Integer(1);
	protected String tcpConnLocalAddress = "255.255.255.0";
	protected Integer tcpConnLocalPort = new Integer(1);
	protected String tcpConnRemAddress = "255.255.255.0";
	protected Integer tcpConnRemPort = new Integer(1);

	/**
	 * Handles the SNMP Get Request for tcpConnState
	 */
	public Integer getTcpConnState()
				throws AgentException{
		// Fill up with necessary processing

		return tcpConnState;
	}


	/**
	 * Handles the SNMP Set Request for tcpConnState
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setTcpConnState(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2)||(value.intValue() == 3)||(value.intValue() == 4)||(value.intValue() == 5)||(value.intValue() == 6)||(value.intValue() == 7)||(value.intValue() == 8)||(value.intValue() == 9)||(value.intValue() == 10)||(value.intValue() == 11)||(value.intValue() == 12))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		tcpConnState = value;
	}


	/**
	 * Handles the SNMP Get Request for tcpConnLocalAddress
	 */
	public String getTcpConnLocalAddress()
				throws AgentException{
		// Fill up with necessary processing

		return tcpConnLocalAddress;
	}


	/**
	 * Handles the SNMP Set Request for tcpConnLocalAddress
	 * @param value - The String value to be set
	 */
	public synchronized void setTcpConnLocalAddress(String value)
				 throws AgentException{
		// Fill up with necessary processing

		tcpConnLocalAddress = value;
	}


	/**
	 * Handles the SNMP Get Request for tcpConnLocalPort
	 */
	public Integer getTcpConnLocalPort()
				throws AgentException{
		// Fill up with necessary processing

		return tcpConnLocalPort;
	}


	/**
	 * Handles the SNMP Set Request for tcpConnLocalPort
	 * @param value - The Integer value to be set
	 */
	public synchronized void setTcpConnLocalPort(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		tcpConnLocalPort = value;
	}


	/**
	 * Handles the SNMP Get Request for tcpConnRemAddress
	 */
	public String getTcpConnRemAddress()
				throws AgentException{
		// Fill up with necessary processing

		return tcpConnRemAddress;
	}


	/**
	 * Handles the SNMP Set Request for tcpConnRemAddress
	 * @param value - The String value to be set
	 */
	public synchronized void setTcpConnRemAddress(String value)
				 throws AgentException{
		// Fill up with necessary processing

		tcpConnRemAddress = value;
	}


	/**
	 * Handles the SNMP Get Request for tcpConnRemPort
	 */
	public Integer getTcpConnRemPort()
				throws AgentException{
		// Fill up with necessary processing

		return tcpConnRemPort;
	}


	/**
	 * Handles the SNMP Set Request for tcpConnRemPort
	 * @param value - The Integer value to be set
	 */
	public synchronized void setTcpConnRemPort(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		tcpConnRemPort = value;
	}


	/** This is A DummyMethod Generated,
	 *  If the Table does not have a RowStatus Column
	 */
	public void setrowStatus(Integer value){
	}

}
