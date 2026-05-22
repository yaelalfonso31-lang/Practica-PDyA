/* $Id: DiskInstrument.java,v 1.3 2009/08/26 04:29:19 babji Exp $ */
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

import java.util.Enumeration;

/* User code starts here */

public class DiskInstrument extends WinNative{

/* User code ends here */

	protected Long totalFreeSpaceInBytes = new Long(0);
	protected Long totalSpaceInBytes = new Long(0);
	protected Long totalOccupiedSpaceInBytes = new Long(0);


	/**
	 * Handles the SNMP Get Request for totalFreeSpaceInBytes
	 */
	public Long getTotalFreeSpaceInBytes()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		getdiskInHash() ;
		int nfreeSpaceInBytes = 0 ;
		for(Enumeration eApi = disk.elements();eApi.hasMoreElements();) {
			diskGroup pg = (diskGroup) eApi.nextElement() ;
			nfreeSpaceInBytes += pg.freeSpaceInBytes ;
		}

		Long returnValue = new Long((long) nfreeSpaceInBytes);
		return returnValue;

		/* User code ends here */
	}

	/**
	 * Handles the SNMP Set Request for totalFreeSpaceInBytes
	 * @param value - The Long value to be set
	 */
	public synchronized void setTotalFreeSpaceInBytes(Long value){
		// Fill up the stub with required processing

		totalFreeSpaceInBytes = value;
	}

	/**
	 * Handles the SNMP Get Request for totalSpaceInBytes
	 */
	public Long getTotalSpaceInBytes()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		getdiskInHash() ;
		int ntotalSpace = 0 ;
		for(Enumeration eApi = disk.elements();eApi.hasMoreElements();) {
			diskGroup pg = (diskGroup) eApi.nextElement() ;
			ntotalSpace += pg.totalSpaceInBytes ;
		}
		Long returnValue = new Long((long) ntotalSpace);
		return returnValue ;

		/* User code ends here */

	}

	/**
	 * Handles the SNMP Set Request for totalSpaceInBytes
	 * @param value - The Long value to be set
	 */
	public synchronized void setTotalSpaceInBytes(Long value){
		// Fill up the stub with required processing

		totalSpaceInBytes = value;
	}

	/**
	 * Handles the SNMP Get Request for totalOccupiedSpaceInBytes
	 */
	public Long getTotalOccupiedSpaceInBytes()
				 throws AgentException{
		// Fill up the stub with required processing

		/* User code starts here */

		getdiskInHash() ;
		int nOccupiedSpace = 0 ;
		for(Enumeration eApi = disk.elements();eApi.hasMoreElements();) {
			diskGroup pg = (diskGroup) eApi.nextElement() ;
			nOccupiedSpace  += pg.totalSpaceInBytes - pg.freeSpaceInBytes;
		}
		Long returnValue = new Long((long) nOccupiedSpace);
		return returnValue ;

		/* User code ends here */

	}

	/**
	 * Handles the SNMP Set Request for totalOccupiedSpaceInBytes
	 * @param value - The Long value to be set
	 */
	public synchronized void setTotalOccupiedSpaceInBytes(Long value){
		// Fill up the stub with required processing

		totalOccupiedSpaceInBytes = value;
	}


}
