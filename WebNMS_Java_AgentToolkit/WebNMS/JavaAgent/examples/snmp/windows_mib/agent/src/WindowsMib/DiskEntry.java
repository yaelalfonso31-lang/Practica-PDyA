/* $Id: DiskEntry.java,v 1.3 2009/08/26 04:29:19 babji Exp $ */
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
 * diskEntry group
 */

public class DiskEntry extends BaseTableEntry{

	protected String diskName = "diskName not initialized";
	protected String diskType = "diskType not initialized";
	protected Integer sectorPerCluster = new Integer(1);
	protected Integer bytesPerSector = new Integer(1);
	protected Integer totalSpaceinBytes = new Integer(1);
	protected Integer freeSpaceinBytes = new Integer(1);

	/**
	 * Handles the SNMP Get Request for diskName
	 */
	public String getDiskName()
				throws AgentException{
		// Fill up with necessary processing

		return diskName;
	}


	/**
	 * Handles the SNMP Set Request for diskName
	 * @param value - The String value to be set
	 */
	public synchronized void setDiskName(String value)
				 throws AgentException{
		// Fill up with necessary processing

		diskName = value;
	}


	/**
	 * Handles the SNMP Get Request for diskType
	 */
	public String getDiskType()
				throws AgentException{
		// Fill up with necessary processing

		return diskType;
	}


	/**
	 * Handles the SNMP Set Request for diskType
	 * @param value - The String value to be set
	 */
	public synchronized void setDiskType(String value){
		// Fill up with necessary processing

		diskType = value;
	}


	/**
	 * Handles the SNMP Get Request for sectorPerCluster
	 */
	public Integer getSectorPerCluster()
				throws AgentException{
		// Fill up with necessary processing

		return sectorPerCluster;
	}


	/**
	 * Handles the SNMP Set Request for sectorPerCluster
	 * @param value - The Integer value to be set
	 */
	public synchronized void setSectorPerCluster(Integer value){
		// Fill up with necessary processing

		sectorPerCluster = value;
	}


	/**
	 * Handles the SNMP Get Request for bytesPerSector
	 */
	public Integer getBytesPerSector()
				throws AgentException{
		// Fill up with necessary processing

		return bytesPerSector;
	}


	/**
	 * Handles the SNMP Set Request for bytesPerSector
	 * @param value - The Integer value to be set
	 */
	public synchronized void setBytesPerSector(Integer value){
		// Fill up with necessary processing

		bytesPerSector = value;
	}


	/**
	 * Handles the SNMP Get Request for totalSpaceinBytes
	 */
	public Integer getTotalSpaceinBytes()
				throws AgentException{
		// Fill up with necessary processing

		return totalSpaceinBytes;
	}


	/**
	 * Handles the SNMP Set Request for totalSpaceinBytes
	 * @param value - The Integer value to be set
	 */
	public synchronized void setTotalSpaceinBytes(Integer value){
		// Fill up with necessary processing

		totalSpaceinBytes = value;
	}


	/**
	 * Handles the SNMP Get Request for freeSpaceinBytes
	 */
	public Integer getFreeSpaceinBytes()
				throws AgentException{
		// Fill up with necessary processing

		return freeSpaceinBytes;
	}


	/**
	 * Handles the SNMP Set Request for freeSpaceinBytes
	 * @param value - The Integer value to be set
	 */
	public synchronized void setFreeSpaceinBytes(Integer value){
		// Fill up with necessary processing

		freeSpaceinBytes = value;
	}


	/** This is A DummyMethod Generated,
	 *  If the Table does not have a RowStatus Column
	 */
	public void setrowStatus(Integer value){
	}

}
