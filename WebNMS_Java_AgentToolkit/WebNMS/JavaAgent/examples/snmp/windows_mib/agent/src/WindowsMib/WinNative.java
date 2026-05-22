/* $Id: WinNative.java,v 1.3 2009/08/26 04:29:19 babji Exp $ */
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


// Package Name (Dont Delete this comment)
package WindowsMib;

import java.util.*;

// SNMP API Imports
import com.adventnet.snmp.snmp2.*;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.*;
import com.adventnet.utils.agent.*;
import com.adventnet.snmp.snmp2.agent.AgentSnmpException ;
import com.adventnet.utilities.common.*;


/**
* This class instruments the Native method invocation for WinNative.dll .
*/
//

public class WinNative extends BaseTableRequestHandler{

	// Error Codes
	final static int ERROR = 0;
	final static int SUCCESS = 1 ;
	 // Last sub ID of all OIDs instrumented by this class
	final static int USER_NAME = 1;
	final static int COMPUTER_NAME = 2 ;
	final static int NUM_OF_PROCESSORS = 3 ;
	final static int PROCESSOR_TYPE = 4 ;
	final static int OPERATING_SYSTEM = 5 ;
	final static int VARIABLE_INFO = 6 ;
	final static int SYS_DATE= 7 ;
	final static int SYS_TIME = 8 ;
	final static int DISK_ENTRY = 100 ;
	final static int PROCESS_ENTRY = 110 ;
	final static int DISK_IN_HASH_ENTRY = 120 ;

	private AgentTableModel tModelNative = null ;

	/**
	 * Process Entries stored in this vector
	 */
	protected Vector process = null ;

	/**
	 * Disk Entries stored in this vector
	 */
	protected Vector disk = null ;

	/**
	 * Native functions which are accessed through this class
	 */
	protected  WinNative()
	{
	}

	protected  native String nativeMethod(int option);
	protected  native int sysOption(int option, int[] values );
	protected  native String nativeDiskValue(String diskName, int instance );
	protected  native boolean KillProcess(int  pid );

	static {
		System.loadLibrary("WinNative");
	}

	/**
	 * This function will be called from native code
	 * Stores  the process details in a vector when
	 * each time it calls this function.
	 */
	public void setProcessInHash(String szModName1,
						  int pid1,
						  int dwPriorityClass1,
						  int pcPriClassBase1,
						  int cntThreads1,
						  int uAppType1,
						  String szFullPath1,
						  boolean initVector )

	{
		if (!initVector ) tModelNative =  new AgentTableModel();

		ProcessEntry de = new ProcessEntry();

		try{
		de.setProcessID(new Integer(pid1 * -1));
		}
		catch (AgentException e) {}

		de.setInstanceOID( de.computeInstanceOID());

		de.setProcessModuleName(szModName1) ;
		de.setProcessPriority(new Integer (dwPriorityClass1)) ;
		de.setProcessBasePriority(new Integer(pcPriClassBase1)) ;
		de.setProcessNumOfThreads(new Integer (cntThreads1)) ;
		de.setProcessAppType(String.valueOf(uAppType1));
		de.setProcessFullPath(szFullPath1) ;

		try {
			tModelNative.addRow(de);
		} catch (AgentSnmpException e) {}

	}



	/**
	 * This function invokes the native method and populates the
	 * process details in the "process" vector of WinNative.class
	 */
	protected AgentTableModel getProcessInHash(AgentTableModel processModel)
	{
		String Drives ;
		int i = 0 ;

		tModelNative = processModel;
		Drives = nativeMethod(PROCESS_ENTRY);

		if (!(Drives.equals("Ok")))
			System.err.println("Process entry problem exists  ");

		if (tModelNative == null ) return null ;
		return tModelNative ;

	}

	protected synchronized AgentTableModel getAgentTableModel() {
		return tModelNative ;
	}

	/**
	 * This function invokes the native method and populates the
	 * disk details in the "disk" vector of WinNative.class
	 */

	protected void getdiskInHash()
	{
		String Drives ;
		int i = 0 ;
		Drives = nativeMethod(DISK_IN_HASH_ENTRY);

		if (!(Drives.equals("Ok"))){
			System.err.println("Disk entry problem exists  ");
		}
	}

	/**
	 * This function will be called from native code
	 * Stores  the disk entry  details in a vector when
	 * each time it calls this function.
	 */
	public void setdiskInHash(String sdiskString,
							  int	isectorPerCluster,
							  int	ibytesPerSector	,
							  int 	ibytesPerCluster ,
							  int	itotalSpaceInBytes,
							  int	ifreeSpaceInBytes ,
							  boolean initVector )

	{
		diskGroup d = new diskGroup();

		if (!initVector ) disk = new Vector();


		d.diskString       = sdiskString ;
		d.sectorPerCluster = isectorPerCluster ;
		d.bytesPerSector   = ibytesPerSector ;
		d.bytesPerCluster  = ibytesPerCluster ;
		d.totalSpaceInBytes	= itotalSpaceInBytes ;
		d.freeSpaceInBytes	= ifreeSpaceInBytes ;


		disk.addElement(d);

	}

	protected class diskGroup {
		String 	diskString ;        // Disk String
		int		sectorPerCluster;	// Sector per cluster
		int		bytesPerSector	;	// bytes per Sector
		int		bytesPerCluster	;	// bytes per Cluster
		int		totalSpaceInBytes;	// total Space of the drive in bytes
		int		freeSpaceInBytes;	// free Space of the drive in bytes
	}
}
