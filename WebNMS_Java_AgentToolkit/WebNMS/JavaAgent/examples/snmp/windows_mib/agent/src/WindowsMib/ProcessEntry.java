/* $Id: ProcessEntry.java,v 1.3 2009/08/26 04:29:19 babji Exp $ */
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
package WindowsMib;

// Agent Utility API Imports
import com.adventnet.utilities.common.AgentException;
import com.adventnet.utilities.common.CommonUtils;

// Java Imports
import java.util.StringTokenizer;


/**
 * Contains the data handling under
 * processEntry group
 */

public class ProcessEntry extends BaseTableEntry{

	protected Integer processID = new Integer(1);
	protected String processModuleName = "processModuleName not initialized";
	protected Integer processPriority = new Integer(1);
	protected Integer processBasePriority = new Integer(1);
	protected Integer processNumOfThreads = new Integer(1);
	protected String processAppType = "processAppType not initialized";
	protected String processFullPath = "processFullPath not initialized";
	protected Integer processKill = new Integer(1);

	/**
	 * Handles the SNMP Get Request for processID
	 */
	public Integer getProcessID()
				throws AgentException{
		// Fill up with necessary processing

		return processID;
	}


	/**
	 * Handles the SNMP Set Request for processID
	 * @param value - The Integer value to be set
	 */
	public synchronized void setProcessID(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		processID = value;
	}


	/**
	 * Handles the SNMP Get Request for processModuleName
	 */
	public String getProcessModuleName()
				throws AgentException{
		// Fill up with necessary processing

		return processModuleName;
	}


	/**
	 * Handles the SNMP Set Request for processModuleName
	 * @param value - The String value to be set
	 */
	public synchronized void setProcessModuleName(String value){
		// Fill up with necessary processing

		processModuleName = value;
	}


	/**
	 * Handles the SNMP Get Request for processPriority
	 */
	public Integer getProcessPriority()
				throws AgentException{
		// Fill up with necessary processing

		return processPriority;
	}


	/**
	 * Handles the SNMP Set Request for processPriority
	 * @param value - The Integer value to be set
	 */
	public synchronized void setProcessPriority(Integer value){
		// Fill up with necessary processing

		processPriority = value;
	}


	/**
	 * Handles the SNMP Get Request for processBasePriority
	 */
	public Integer getProcessBasePriority()
				throws AgentException{
		// Fill up with necessary processing

		return processBasePriority;
	}


	/**
	 * Handles the SNMP Set Request for processBasePriority
	 * @param value - The Integer value to be set
	 */
	public synchronized void setProcessBasePriority(Integer value){
		// Fill up with necessary processing

		processBasePriority = value;
	}


	/**
	 * Handles the SNMP Get Request for processNumOfThreads
	 */
	public Integer getProcessNumOfThreads()
				throws AgentException{
		// Fill up with necessary processing

		return processNumOfThreads;
	}


	/**
	 * Handles the SNMP Set Request for processNumOfThreads
	 * @param value - The Integer value to be set
	 */
	public synchronized void setProcessNumOfThreads(Integer value){
		// Fill up with necessary processing

		processNumOfThreads = value;
	}


	/**
	 * Handles the SNMP Get Request for processAppType
	 */
	public String getProcessAppType()
				throws AgentException{
		// Fill up with necessary processing

		return processAppType;
	}


	/**
	 * Handles the SNMP Set Request for processAppType
	 * @param value - The String value to be set
	 */
	public synchronized void setProcessAppType(String value){
		// Fill up with necessary processing

		processAppType = value;
	}


	/**
	 * Handles the SNMP Get Request for processFullPath
	 */
	public String getProcessFullPath()
				throws AgentException{
		// Fill up with necessary processing

		return processFullPath;
	}


	/**
	 * Handles the SNMP Set Request for processFullPath
	 * @param value - The String value to be set
	 */
	public synchronized void setProcessFullPath(String value){
		// Fill up with necessary processing

		processFullPath = value;
	}


	/**
	 * Handles the SNMP Get Request for processKill
	 */
	public Integer getProcessKill()
				throws AgentException{
		// Fill up with necessary processing

		return processKill;
	}


	/**
	 * Handles the SNMP Set Request for processKill
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setProcessKill(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		processKill = value;
	}


	/** This is A DummyMethod Generated,
	 *  If the Table does not have a RowStatus Column
	 */
	public void setrowStatus(Integer value){
	}

}
