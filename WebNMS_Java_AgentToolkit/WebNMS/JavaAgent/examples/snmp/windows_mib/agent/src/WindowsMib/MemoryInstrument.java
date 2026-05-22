/* $Id: MemoryInstrument.java,v 1.3 2009/08/26 04:29:19 babji Exp $ */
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

import com.adventnet.utils.agent.AgentTableModel;
import com.adventnet.utils.agent.utils;

// Agent Utility API Imports
import com.adventnet.utilities.common.AgentException;
import com.adventnet.utilities.common.CommonUtils;

public class MemoryInstrument extends WinNative{

	protected Long noOfProcess = new Long(0);
	protected Long noOfThreads = new Long(0);


	/**
	 * Handles the SNMP Get Request for noOfProcess
	 */
	public Long getNoOfProcess()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		AgentTableModel processTableModel = new AgentTableModel() ;
		processTableModel = getProcessInHash( processTableModel );

		 if (processTableModel !=null) {
			noOfProcess = new Long(processTableModel.size());
			utils.println("processTableModel is not null");
		 }
		 else {
			utils.println("processTableModel is null");
			noOfProcess = new Long(0);
		 }

		 /* User code ends here */

		return noOfProcess;
	}

	/**
	 * Handles the SNMP Set Request for noOfProcess
	 * @param value - The Long value to be set
	 */
	public synchronized void setNoOfProcess(Long value){
		// Fill up the stub with required processing

		noOfProcess = value;
	}

	/**
	 * Handles the SNMP Get Request for noOfThreads
	 */
	public Long getNoOfThreads()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		AgentTableModel processTableModel = new AgentTableModel() ;
		processTableModel = getProcessInHash( processTableModel );

		ProcessEntry entry = null ;
			int threads = 0 ;
			if (processTableModel !=null) {
				utils.println("processTableModel is not null");
				for(int i =0 ; i < processTableModel.size();i++ ) {
					entry = (ProcessEntry) processTableModel.getEntryAt(i);
					if (entry !=null )
						threads += entry.getProcessNumOfThreads().intValue();
				}
				noOfThreads = new Long(threads);
			}
			else {
				noOfThreads = new Long(0);
				utils.println("processTableModel is null");
			}

		/* User code ends here */

		return noOfThreads;
	}

	/**
	 * Handles the SNMP Set Request for noOfThreads
	 * @param value - The Long value to be set
	 */
	public synchronized void setNoOfThreads(Long value){
		// Fill up the stub with required processing

		noOfThreads = value;
	}


}
