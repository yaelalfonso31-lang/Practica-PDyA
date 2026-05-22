/* $Id: System1Instrument.java,v 1.3 2009/08/26 04:29:19 babji Exp $ */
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

public class System1Instrument extends WinNative{

	protected String userName = "userName not initialized";
	protected String computerName = "computerName not initialized";
	protected Integer numOfProcessors = new Integer(1);
	protected String processorType = "processorType not initialized";
	protected String oS = "oS not initialized";
	protected String variableReferce = "variableReferce not initialized";
	protected String sysDate = "sysDate not initialized";
	protected String sysTime = "sysTime not initialized";


	/**
	 * Handles the SNMP Get Request for userName
	 */
	public String getUserName()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		userName  = nativeMethod(USER_NAME);

		System.out.println();
		return userName.trim();

		/* User code ends here */
	}

	/**
	 * Handles the SNMP Set Request for userName
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setUserName(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		userName = value;
	}

	/**
	 * Handles the SNMP Get Request for computerName
	 */
	public String getComputerName()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		computerName = nativeMethod(COMPUTER_NAME);
		return computerName.trim();

		/* User code ends here */

	}

	/**
	 * Handles the SNMP Set Request for computerName
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setComputerName(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		computerName = value;
	}

	/**
	 * Handles the SNMP Get Request for numOfProcessors
	 */
	public Integer getNumOfProcessors()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		String nP = nativeMethod(NUM_OF_PROCESSORS);
		numOfProcessors = new Integer(Integer.parseInt(nP));

		/* User code ends here */

		return numOfProcessors;
	}

	/**
	 * Handles the SNMP Set Request for numOfProcessors
	 * @param value - The Integer value to be set
	 */
	public synchronized void setNumOfProcessors(Integer value){
		// Fill up the stub with required processing

		numOfProcessors = value;
	}

	/**
	 * Handles the SNMP Get Request for processorType
	 */
	public String getProcessorType()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		processorType =  nativeMethod(PROCESSOR_TYPE );
		return processorType.trim();

		/* User code ends here */

	}

	/**
	 * Handles the SNMP Set Request for processorType
	 * @param value - The String value to be set
	 */
	public synchronized void setProcessorType(String value){
		// Fill up the stub with required processing

		processorType = value;
	}

	/**
	 * Handles the SNMP Get Request for oS
	 */
	public String getOS()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		oS = nativeMethod(OPERATING_SYSTEM);
		return oS.trim();

		/* User code ends here */
	}

	/**
	 * Handles the SNMP Set Request for oS
	 * @param value - The String value to be set
	 */
	public synchronized void setOS(String value){
		// Fill up the stub with required processing

		oS = value;
	}

	/**
	 * Handles the SNMP Get Request for variableReferce
	 */
	public String getVariableReferce()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		variableReferce =  nativeMethod(VARIABLE_INFO);
		return variableReferce.toString();

		/* User code ends here */
	}

	/**
	 * Handles the SNMP Set Request for variableReferce
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setVariableReferce(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		variableReferce = value;
	}

	/**
	 * Handles the SNMP Get Request for sysDate
	 */
	public String getSysDate()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		sysDate = nativeMethod(SYS_DATE);
		return sysDate.trim();

		/* User code ends here */
	}

	/**
	 * Handles the SNMP Set Request for sysDate
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setSysDate(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		sysDate = value;
	}

	/**
	 * Handles the SNMP Get Request for sysTime
	 */
	public String getSysTime()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		sysTime= nativeMethod(SYS_TIME);
		return sysTime.trim();

		/* User code ends here */
	}

	/**
	 * Handles the SNMP Set Request for sysTime
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setSysTime(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		sysTime = value;
	}


}
