/*$Id: ServerEntry.java,v 1.4 2009/08/26 04:29:16 babji Exp $*/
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
package examples.snmp.tables;

// SNMP API Imports
import com.adventnet.snmp.snmp2.agent.BaseTableEntry;
import com.adventnet.utils.agent.RowStatusHandlerInterface;

// Agent Utility API Imports
import com.adventnet.utilities.common.AgentException;
import com.adventnet.utilities.common.CommonUtils;
import com.adventnet.utils.agent.utils;

// Java Imports

import java.util.StringTokenizer;

/**
 * Contains the data handling under
 * serverEntry group
 */
public class ServerEntry extends BaseTableEntry{

	protected String serverName = "serverName not initialized";
	protected String serverAddress = "255.255.255.0";
	protected Integer serverPort = new Integer(1);
	protected Integer serverType = new Integer(0);
	protected String serverDescr = "serverDescr not initialized";
	protected Long serverUpTime = new Long(0);
	protected Integer serverStatus = new Integer(1);
	protected Integer serverRowStatus = new Integer(1);

	UserStorageModelAgent agentName = null;

	/* User code starts here */

	public ServerEntry() {
	}

	public ServerEntry(String serverInfo) {
		serverInfo = serverInfo.substring(1, (serverInfo.length()-1));
		StringTokenizer tok = new StringTokenizer(serverInfo, ",");
		int column = 1;
		while (tok.hasMoreTokens()) {
			switch (column) {
				case 1:
					this.serverName = (String)tok.nextToken();
					break;
				case 2:
					this.serverAddress = (String)tok.nextToken();
					break;
				case 3:
					this.serverPort = new Integer((String)tok.nextToken());
					break;
				case 4:
					this.serverType = new Integer((String)tok.nextToken());
					break;
				case 5:
					this.serverDescr = (String)tok.nextToken();
					break;
				case 6:
					this.serverUpTime = new Long((String)tok.nextToken());
					break;
				case 7:
					this.serverStatus = new Integer((String)tok.nextToken());
					break;
			}
			column++;
		}
		// instance calculation
		int[] ins = utils.stringToIntegerArray(serverName);
		ins = utils.addIntArrays(new int[] {ins.length}, ins);
		setInstanceOID(ins);
	}

	public String toString() {
		return "{" + serverName + "," + serverAddress + "," + serverPort + "," + serverType + "," + serverDescr + "," + serverUpTime + "," + serverStatus + "}";
	}

	/* User code ends here */


	/**
	 * Setter for the agent reference.
	 * @param agentRef Reference of the agent.
	 */
	public void setAgentRef(UserStorageModelAgent agentRef){
		agentName = agentRef;
	}

	/**
	 * Handles the SNMP Get Request for serverName
	 */
	public String getServerName()
				throws AgentException{
		// Fill up with necessary processing

		return serverName;
	}


	/**
	 * Handles the SNMP Set Request for serverName
	 * @param value - The String value to be set
	 */
	public synchronized void setServerName(String value)
				 throws AgentException{
		// Fill up with necessary processing

		serverName = value;
	}


	/**
	 * Handles the SNMP Get Request for serverAddress
	 */
	public String getServerAddress()
				throws AgentException{
		// Fill up with necessary processing

		return serverAddress;
	}


	/**
	 * Handles the SNMP Set Request for serverAddress
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setServerAddress(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		StringTokenizer tok = new StringTokenizer(value, ".", true);
		if(tok.countTokens() > ((4*2) -1)){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		serverAddress = value;
	}


	/**
	 * Handles the SNMP Get Request for serverPort
	 */
	public Integer getServerPort()
				throws AgentException{
		// Fill up with necessary processing

		return serverPort;
	}


	/**
	 * Handles the SNMP Set Request for serverPort
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setServerPort(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		serverPort = value;
	}


	/**
	 * Handles the SNMP Get Request for serverType
	 */
	public Integer getServerType()
				throws AgentException{
		// Fill up with necessary processing

		return serverType;
	}


	/**
	 * Handles the SNMP Set Request for serverType
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setServerType(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 0)||(value.intValue() == 1)||(value.intValue() == 2))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		serverType = value;
	}


	/**
	 * Handles the SNMP Get Request for serverDescr
	 */
	public String getServerDescr()
				throws AgentException{
		// Fill up with necessary processing

		return serverDescr;
	}


	/**
	 * Handles the SNMP Set Request for serverDescr
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setServerDescr(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		serverDescr = value;
	}


	/**
	 * Handles the SNMP Get Request for serverUpTime
	 */
	public Long getServerUpTime()
				throws AgentException{
		// Fill up with necessary processing

		return serverUpTime;
	}


	/**
	 * Handles the SNMP Set Request for serverUpTime
	 * @param value - The Long value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setServerUpTime(Long value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		serverUpTime = value;
	}


	/**
	 * Handles the SNMP Get Request for serverStatus
	 */
	public Integer getServerStatus()
				throws AgentException{
		// Fill up with necessary processing

		return serverStatus;
	}


	/**
	 * Handles the SNMP Set Request for serverStatus
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setServerStatus(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		serverStatus = value;
	}


	/**
	 * Handles the SNMP Get Request for serverRowStatus
	 */
	public Integer getServerRowStatus()
				throws AgentException{
		// Fill up with necessary processing

		return serverRowStatus;
	}


	/**
	 * Handles the SNMP Set Request for serverRowStatus
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setServerRowStatus(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2)||(value.intValue() == 3)||(value.intValue() == 4)||(value.intValue() == 5)||(value.intValue() == 6))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		serverRowStatus = value;
	}


	/** This Method is for Setting the Row Status Column
	 *  This will be called from the API
	 */
	public void setrowStatus(Integer value){
		try{
			setServerRowStatus(value);
		}catch (AgentException ae){
			//ae.printStackTrace();
		}
	}

}
