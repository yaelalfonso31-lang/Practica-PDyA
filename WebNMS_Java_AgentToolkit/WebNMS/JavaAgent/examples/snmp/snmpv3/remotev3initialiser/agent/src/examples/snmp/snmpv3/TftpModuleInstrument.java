/* $Id: TftpModuleInstrument.java,v 1.3 2009/08/26 04:29:13 babji Exp $ */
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
package examples.snmp.snmpv3;

// Agent Utility API Imports
import com.adventnet.utilities.common.AgentException;
import com.adventnet.utilities.common.CommonUtils;

public class TftpModuleInstrument{

	protected String tftpServerName = "localhost";
	protected String tftpSourceFileName = "autoexec.bat";
	protected String tftpDestFileName = "destFile.txt";
	protected Integer tftpRequest = new Integer(1);


	/**
	 * Handles the SNMP Get Request for tftpServerName
	 */
	public String getTftpServerName()
				 throws AgentException{
		// Fill up the stub with required processing

		return tftpServerName;
	}

	/**
	 * Handles the SNMP Set Request for tftpServerName
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setTftpServerName(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		tftpServerName = value;
	}

	/**
	 * Handles the SNMP Get Request for tftpSourceFileName
	 */
	public String getTftpSourceFileName()
				 throws AgentException{
		// Fill up the stub with required processing

		return tftpSourceFileName;
	}

	/**
	 * Handles the SNMP Set Request for tftpSourceFileName
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setTftpSourceFileName(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		tftpSourceFileName = value;
	}

	/**
	 * Handles the SNMP Get Request for tftpDestFileName
	 */
	public String getTftpDestFileName()
				 throws AgentException{
		// Fill up the stub with required processing

		return tftpDestFileName;
	}

	/**
	 * Handles the SNMP Set Request for tftpDestFileName
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setTftpDestFileName(String value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.length()>=0)&&(value.length()<=255)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		tftpDestFileName = value;
	}

	/**
	 * Handles the SNMP Get Request for tftpRequest
	 */
	public Integer getTftpRequest()
				 throws AgentException{
		// Fill up the stub with required processing

		return tftpRequest;
	}

	/**
	 * Handles the SNMP Set Request for tftpRequest
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setTftpRequest(Integer value)
				 throws AgentException{
		// Fill up the stub with required processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		tftpRequest = value;
	}


}