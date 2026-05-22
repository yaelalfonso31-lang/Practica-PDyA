/*$Id: TftpModuleInstrument.java,v 1.3 2009/12/10 06:37:59 tjyothi Exp $*/
/* Copyright (c)  1996 - 2004   Adventnet, Inc. All Rights Reserved.
 * PLEASE READ THE ASSOCIATED COPYRIGHTS FILE FOR MORE DETAILS.
 * ADVENTNET, INC. MAKES NO REPRESENTATIONS OR WARRANTIES  ABOUT THE
 * SUITABILITY OF THE SOFTWARE, EITHER EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE IMPLIED WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE, OR NON-INFRINGEMENT.
 * ADVENTNET, INC. SHALL NOT BE LIABLE FOR ANY DAMAGES SUFFERED BY LICENSEE 
 * AS A RESULT OF USING, MODIFYING OR DISTRIBUTING THIS SOFTWARE
 * OR ITS DERIVATIVES.
 */

/**
 * @Version : 6.0.0 Thu Dec 09 16:13:00 GMT+05:30 2004
 * @Author  : AdventNet Agent Toolkit Java Edition
 */

// Any changes made to this file will be lost, if regenerated. 
// User code should be added within user tags for code merging support, if regenerated.

// Package Name (Dont Delete this comment)
package examples.snmp.ruleengine;

// Agent Utility API Imports
import com.adventnet.utilities.common.AgentException;
import com.adventnet.utilities.common.CommonUtils;
import com.adventnet.utils.agent.InstrumentHandlerInterface;

import java.util.Hashtable;
import java.util.Vector;
import java.util.Enumeration;

public class TftpModuleInstrument implements InstrumentHandlerInterface{

	protected String tftpServerName = "localhost";
	protected String tftpSourceFileName = "autoexec.bat";
	protected String tftpDestFileName = "destFile.txt";
	protected Integer tftpRequest = new Integer(1);

	final static int TFTPSERVERNAME = 1;
	final static int TFTPSOURCEFILENAME = 2;
	final static int TFTPDESTFILENAME = 3;
	final static int TFTPREQUEST = 4;

	static Integer failedSubId = new Integer(-1);

	/**
	*
	* @return the subId of the attribute for which Set could not be performed
	*/
	public Integer getFailedSubId(){
		return failedSubId;
	}

	/**
	*
	* @param subId failed SubId
	*/
	public void setFailedSubId(Integer subId){
		failedSubId = subId;
	}

	/**
	*
	* @return Hashtable having values of all the Objects belonging to this Group
	* @throws Exception
	*/
	public Hashtable getAttributes() throws Exception { 
		Hashtable toReturn = new Hashtable();

		toReturn.put(new Integer(TFTPSERVERNAME),getTftpServerName());
		toReturn.put(new Integer(TFTPSOURCEFILENAME),getTftpSourceFileName());
		toReturn.put(new Integer(TFTPDESTFILENAME),getTftpDestFileName());
		toReturn.put(new Integer(TFTPREQUEST),getTftpRequest());

		return toReturn;
	}

	/**
	*
	* @param enumer Enumeration having the Objects for which value is sought
	* @return Hashtable having values of the Objects present in the Enumeration enumer
	* @throws Exception
	*/
	public Hashtable getAttributes(Enumeration enumer) throws Exception { 
		Hashtable toReturn = new Hashtable();

		while(enumer.hasMoreElements()){
			Integer key =(Integer) enumer.nextElement();
			switch(key.intValue()){
				case TFTPSERVERNAME:
					toReturn.put(new Integer(TFTPSERVERNAME),getTftpServerName());
					break;
				case TFTPSOURCEFILENAME:
					toReturn.put(new Integer(TFTPSOURCEFILENAME),getTftpSourceFileName());
					break;
				case TFTPDESTFILENAME:
					toReturn.put(new Integer(TFTPDESTFILENAME),getTftpDestFileName());
					break;
				case TFTPREQUEST:
					toReturn.put(new Integer(TFTPREQUEST),getTftpRequest());
					break;
				default:
			}
		}

		return toReturn;
	}

	/**
	*
	* @param values Hashtable having values of Objects,for which SET is to be performed
	* @param subIdList Vector having list of Objects for which SET is to be performed
	* @throws AgentException
	*/
	public void setAttributes(Hashtable values,Vector subIdList) throws AgentException { 
		Object var = null;
		int size = subIdList.size();
		for(int i = 0;i < size;i++) {
			failedSubId = (Integer)subIdList.elementAt(i);
			var = values.get(failedSubId);

			switch(failedSubId.intValue()){
				case TFTPSERVERNAME:
					setTftpServerName((String)var);
					break;
				case TFTPSOURCEFILENAME:
					setTftpSourceFileName((String)var);
					break;
				case TFTPDESTFILENAME:
					setTftpDestFileName((String)var);
					break;
				case TFTPREQUEST:
					setTftpRequest((Integer)var);
					break;
				default:

			}
		}
	}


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
