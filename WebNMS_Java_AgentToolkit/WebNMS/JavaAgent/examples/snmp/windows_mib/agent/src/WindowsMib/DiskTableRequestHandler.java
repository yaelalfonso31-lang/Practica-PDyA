/* $Id: DiskTableRequestHandler.java,v 1.3 2009/08/26 04:29:19 babji Exp $ */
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

// SNMP API Imports
import com.adventnet.snmp.snmp2.SnmpAPI;
import com.adventnet.snmp.snmp2.SnmpInt;
import com.adventnet.snmp.snmp2.SnmpNull;
import com.adventnet.snmp.snmp2.SnmpOID;
import com.adventnet.snmp.snmp2.SnmpVar;
import com.adventnet.snmp.snmp2.SnmpVarBind;
import com.adventnet.snmp.snmp2.SnmpString;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.AgentNode;
import com.adventnet.snmp.snmp2.agent.AgentSnmpException;
import com.adventnet.snmp.snmp2.agent.AgentUtil;
import com.adventnet.snmp.snmp2.agent.ChangeEvent;
import com.adventnet.snmp.snmp2.agent.TrapRequestEvent;
import com.adventnet.snmp.snmp2.agent.SnmpTrapService;
import com.adventnet.snmp.snmp2.agent.VarBindRequestEvent;

// Agent Utility API Imports
import com.adventnet.utils.agent.AgentTableModel;
import com.adventnet.utils.agent.RowStatusHandlerInterface;
import com.adventnet.utils.agent.utils;
import com.adventnet.utilities.common.AgentException;

// Java Imports
import java.io.File;
import java.util.Hashtable;
import java.util.Vector;
import java.util.StringTokenizer;

/**
 * Handles all requests under
 * diskTable group
 */

public class DiskTableRequestHandler extends WinNative{

	final static int DISKNAME = 1;
	final static int DISKTYPE = 2;
	final static int SECTORPERCLUSTER = 3;
	final static int BYTESPERSECTOR = 4;
	final static int TOTALSPACEINBYTES = 5;
	final static int FREESPACEINBYTES = 6;

	int drives =  0 ;
	SnmpTrapService trapGen = null;

	private final static int[]diskTableOidRep = {1,3,6,1,4,1,2162,2,1,1};

	public static int[] getDiskTableOidRep(){
		return diskTableOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getDiskTableOidRep();
	}
	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){

		int[] subidList = {1,2,3,4,5,6};
		return subidList;
	}


	public DiskTableRequestHandler(Windows_System_Mib agentRef){

		tModelComplete =  new AgentTableModel();
		agentName = agentRef;

		trapGen = agentName.trapListener;

		/* User code starts here */

		SimpleThread st = new SimpleThread("sample",this);
		st.start();

		/* User code ends here */

		DiskTableXMLToVector xmlToVector = new DiskTableXMLToVector(Windows_System_Mib.agentDir + File.separator + "xmlFiles" + File.separator +  "Windows-System-Mib", "DiskTable.xml", agentName);
		try{
			xmlToVector.readFromFile();
		}catch(Exception e){
			//e.printStackTrace();
		}

		this.addUpdateListener(xmlToVector);
		xmlToVector.setTableRequestHandler(this);
		super.setWriteEachTime(false);
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("DISKNAME",new Integer(1));
			mibVarHash.put("DISKTYPE",new Integer(2));
			mibVarHash.put("SECTORPERCLUSTER",new Integer(3));
			mibVarHash.put("BYTESPERSECTOR",new Integer(4));
			mibVarHash.put("TOTALSPACEINBYTES",new Integer(5));
			mibVarHash.put("FREESPACEINBYTES",new Integer(6));
		}
		return mibVarHash;
	}


	protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		DiskEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < diskTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,diskTableOidRep.length + 1);
		entry = (DiskEntry )tModelComplete.get(inst);

		int req = oid[diskTableOidRep.length];
		if(entry == null){
			// For Atomic SET handling
			varb.setVariable(new SnmpInt(REMOVE_ENTRY));
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		processGetRequest(varb,req,pe,entry);
		// Set the instance
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(diskTableOidRep,req,inst);
		varb.setObjectID(oid1);

	}

	protected void processGetRequest(SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, DiskEntry entry)
				throws AgentSnmpException{

		try{
			Object toReturn = null;
			switch(req){
				case DISKNAME:
					toReturn = entry.getDiskName();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var0 = new SnmpString((String )toReturn);
					varb.setVariable(var0);
					break;

				case DISKTYPE:
					toReturn = entry.getDiskType();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					// Generating for other TC
					SnmpString var1 = new SnmpString((String )toReturn);
					varb.setVariable(var1);
					break;

				case SECTORPERCLUSTER:
					toReturn = entry.getSectorPerCluster();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var2);
					break;

				case BYTESPERSECTOR:
					toReturn = entry.getBytesPerSector();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var3);
					break;

				case TOTALSPACEINBYTES:
					toReturn = entry.getTotalSpaceinBytes();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var4 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var4);
					break;

				case FREESPACEINBYTES:
					toReturn = entry.getFreeSpaceinBytes();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var5 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var5);
					break;

				default:
					AgentUtil.throwNoSuchInstance(pe.getVersion());
			} //end of switch
		}catch(Exception exp){

			if(exp instanceof AgentException){
				AgentException ae = (AgentException )exp;
				AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(), ae);
				utils.handleError(ase);
				throw ase;
			}
			else if(exp instanceof AgentSnmpException){
				utils.handleError((AgentSnmpException )exp);
				throw((AgentSnmpException )exp);
			}
			utils.handleError(exp);
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}
		SnmpOID oid1
				= AgentUtil.getColumnarOid(diskTableOidRep,req,entry.getInstanceOID());
		varb.setObjectID(oid1);

	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		DiskEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		if(oid.length < diskTableOidRep.length + 2){
			AgentUtil.throwNoCreation(pe.getVersion());
		}
		int[] inst = AgentUtil.getInstance(oid,diskTableOidRep.length + 1);
		entry = (DiskEntry )tModelComplete.get(inst);

		boolean newEntry = false;
		try{
			SnmpVar var =  varb.getVariable();

			// For Atomic SET handling
			if(var instanceof SnmpInt)
			{
				Integer value = (Integer )var.getVarObject();
				if(value.intValue() == REMOVE_ENTRY)
				{
					if(entry != null && pe.isRollback() && atomicTable.get(entry) != null && pe.isRemoveEntry()){
						remove(entry);
						atomicTable.remove(entry);
						return;
					}
				}
			}

			SnmpVar[] indexVar = new SnmpVar[1];
			byte[] type = {
				SnmpAPI.STRING
			};

			// Resolving the Index
			indexVar = AgentUtil.resolveIndex(inst, type);
			if(indexVar == null){
				AgentUtil.throwWrongValue(pe.getVersion());

			}
			if(entry == null){
				entry =  agentName.getDiskEntryInstance();
				entry.setAgentRef(agentName);
				entry.setInstanceOID(inst);
				tModelComplete.addRow(entry);
				if(!pe.isRollback())
				{
					atomicTable = new Hashtable();
					atomicTable.put(entry, new Object());
				}
				newEntry = true;
			}
			int req = node.getSubId();
			switch(req){
				case DISKNAME:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case DISKTYPE:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SECTORPERCLUSTER:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case BYTESPERSECTOR:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TOTALSPACEINBYTES:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case FREESPACEINBYTES:
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				default:
					AgentUtil.throwNoCreation(pe.getVersion());
			} //end of switch
		}catch(Exception exp){

			if(newEntry){
				remove(entry);
			}
			if(exp instanceof AgentException){
				AgentException ae = (AgentException )exp;
				AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(), ae);
				utils.handleError(ase);
				throw ase;
			}
			else if(exp instanceof AgentSnmpException){
				utils.handleError((AgentSnmpException )exp);
				throw((AgentSnmpException )exp);
			}
			utils.handleError(exp);
			AgentUtil.throwGenErr();
		}
	}


	protected void processGetNextRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{
		DiskEntry entry = null;

		int[] oid = (int[] )varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		Object toReturn =  null;
		int[] inst = null;

		if(oid.length < diskTableOidRep.length + 2){
			// Get the first Entry.
			entry = (DiskEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int[] )AgentUtil.getInstance(oid,diskTableOidRep.length + 1);
			entry = (DiskEntry )tModelComplete.getNext(inst);
		}

		while(entry != null){
			try{
				processGetRequest(varb, node.getSubId(), pe, entry);
				return;
			}
			catch(AgentSnmpException ae){
				entry = (DiskEntry )tModelComplete.getNextEntry(entry);
				continue;
			}
		}// end while
		if(entry == null){
			AgentUtil.throwNoNextObject();
		}// end if(entry == null)
	}

	private void remove(DiskEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * with out giving the instance.
	 */
	public boolean createAndAddNewDiskEntry(
					String valueForDiskName,
					String valueForDiskType,
					Integer valueForSectorPerCluster,
					Integer valueForBytesPerSector,
					Integer valueForTotalSpaceinBytes,
					Integer valueForFreeSpaceinBytes){

		String instString = createInstanceForDiskEntry(
						valueForDiskName);
		return createAndAddDiskEntry(instString,
 					valueForDiskName,
 					valueForDiskType,
 					valueForSectorPerCluster,
 					valueForBytesPerSector,
 					valueForTotalSpaceinBytes,
 					valueForFreeSpaceinBytes);
	}

	/**
	 * The Method to create the Instance OID for this entry.
	 */
	public String createInstanceForDiskEntry(
					String valueForDiskName){

		int[] inst = null;
		int[] ins = null;
		ins = null;
		ins = utils.stringToIntegerArray(valueForDiskName);
		ins = utils.addIntArrays(new int[]{ins.length}, ins);
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/**
	 * The Method to Add a New Row in this Table,
	 * By giving the instance value String.
	 */
	public boolean createAndAddDiskEntry(String instString,
					String valueForDiskName,
					String valueForDiskType,
					Integer valueForSectorPerCluster,
					Integer valueForBytesPerSector,
					Integer valueForTotalSpaceinBytes,
					Integer valueForFreeSpaceinBytes){

		int[] inst = utils.stringToIntArray(instString);
		if(tModelComplete.tableGet(inst) != null){
			return false;
		}
		Vector tableVector = super.getTableVector();
		DiskEntry entry = agentName.getDiskEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setDiskName(valueForDiskName);
			entry.setDiskType(valueForDiskType);
			entry.setSectorPerCluster(valueForSectorPerCluster);
			entry.setBytesPerSector(valueForBytesPerSector);
			entry.setTotalSpaceinBytes(valueForTotalSpaceinBytes);
			entry.setFreeSpaceinBytes(valueForFreeSpaceinBytes);
			tableVector.addElement(entry);
		}
		catch(Exception ee){
			ee.printStackTrace();
		}
		return true;
	}

	public  void putDataToTableModel(AgentTableModel tModel) {

		String Drives ;

		int i = 0 ;
		Drives = nativeMethod(DISK_ENTRY);

		StringTokenizer tok = new StringTokenizer(Drives,";");

		utils.println("Calling putDataToTableModel()");

		while(tok.hasMoreElements()) {
			String d = tok.nextToken();
			DiskEntry de = new DiskEntry();
			try {
				de.setDiskName(d);
				de.setInstanceOID( de.computeInstanceOID());
			}
			catch(AgentException e1){
			}

			try {
				tModel.addRow(de);
			} catch (AgentSnmpException e) {
				utils.println("Adding Disk failed "+ d );
			}
			i++ ;
		}
		if (drives == 0){
			drives = i ;
		}else if ( drives != i ){
			drives = i;
			generateTrap();
		}
	}

	public synchronized void setAgentTableModel(AgentTableModel tModel){
		this.tModelComplete = tModel ;
	}

	private void generateTrap(){

		TrapRequestEvent te =  new TrapRequestEvent(this,
				null,
				TrapRequestEvent.TFTABLE,
				".1.3.6.1.4.1.2162",
				1);

        trapGen.sendTrap(te);
	}

}
