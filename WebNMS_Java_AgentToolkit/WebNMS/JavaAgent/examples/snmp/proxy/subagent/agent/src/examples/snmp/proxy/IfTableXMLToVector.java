/* $Id: IfTableXMLToVector.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
package examples.snmp.proxy;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.AgentUtil;

// Agent Utility API Imports
import com.adventnet.utils.agent.TableEntry;
import com.adventnet.utils.agent.utils;
import com.adventnet.utilities.common.UpdateListener;

// WebNMS XML Utility API Imports
import com.adventnet.utilities.xml.dom.XMLDataReader;
import com.adventnet.utilities.xml.dom.XMLDataWriter;
import com.adventnet.utilities.xml.dom.XMLNode;

// Java Imports
import java.io.File;
import java.io.RandomAccessFile;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class IfTableXMLToVector implements UpdateListener{

	final static int IFINDEX = 1;
	final static int IFDESCR = 2;
	final static int IFTYPE = 3;
	final static int IFMTU = 4;
	final static int IFSPEED = 5;
	final static int IFPHYSADDRESS = 6;
	final static int IFADMINSTATUS = 7;
	final static int IFOPERSTATUS = 8;
	final static int IFLASTCHANGE = 9;
	final static int IFINOCTETS = 10;
	final static int IFINUCASTPKTS = 11;
	final static int IFINNUCASTPKTS = 12;
	final static int IFINDISCARDS = 13;
	final static int IFINERRORS = 14;
	final static int IFINUNKNOWNPROTOS = 15;
	final static int IFOUTOCTETS = 16;
	final static int IFOUTUCASTPKTS = 17;
	final static int IFOUTNUCASTPKTS = 18;
	final static int IFOUTDISCARDS = 19;
	final static int IFOUTERRORS = 20;
	final static int IFOUTQLEN = 21;
	final static int IFSPECIFIC = 22;
	final static String [] columnNames = {"ifIndex" , "ifDescr" , "ifType" , "ifMtu" , "ifSpeed" , "ifPhysAddress" , "ifAdminStatus" , "ifOperStatus" , "ifLastChange" , "ifInOctets" , "ifInUcastPkts" , "ifInNUcastPkts" , "ifInDiscards" , "ifInErrors" , "ifInUnknownProtos" , "ifOutOctets" , "ifOutUcastPkts" , "ifOutNUcastPkts" , "ifOutDiscards" , "ifOutErrors" , "ifOutQLen" , "ifSpecific"  };

	private String dirStr = null;
	private String fileName = null;
	private String name = null;

	private Vector tableVector = null;
	private IfTableRequestHandler handler = null;
	private SubAgent agentName;

	public static int getColumnId(String name){

		for(int i=0;i<columnNames.length;i++){
			if(columnNames[i].equals(name)){
				return (i+1);
			}
		}
		return -1;
	}

	public String getColumnValue(IfEntry entry, String columnName){

		String toRet = null;
		int columnId = getColumnId(columnName);
		try{
			switch(columnId){
				case IFINDEX:
					toRet = ""+entry.getIfIndex();
					break;
				case IFDESCR:
					toRet = ""+entry.getIfDescr();
					break;
				case IFTYPE:
					toRet = ""+entry.getIfType();
					break;
				case IFMTU:
					toRet = ""+entry.getIfMtu();
					break;
				case IFSPEED:
					toRet = ""+entry.getIfSpeed();
					break;
				case IFPHYSADDRESS:
					toRet = ""+entry.getIfPhysAddress();
					break;
				case IFADMINSTATUS:
					toRet = ""+entry.getIfAdminStatus();
					break;
				case IFOPERSTATUS:
					toRet = ""+entry.getIfOperStatus();
					break;
				case IFLASTCHANGE:
					toRet = ""+entry.getIfLastChange();
					break;
				case IFINOCTETS:
					toRet = ""+entry.getIfInOctets();
					break;
				case IFINUCASTPKTS:
					toRet = ""+entry.getIfInUcastPkts();
					break;
				case IFINNUCASTPKTS:
					toRet = ""+entry.getIfInNUcastPkts();
					break;
				case IFINDISCARDS:
					toRet = ""+entry.getIfInDiscards();
					break;
				case IFINERRORS:
					toRet = ""+entry.getIfInErrors();
					break;
				case IFINUNKNOWNPROTOS:
					toRet = ""+entry.getIfInUnknownProtos();
					break;
				case IFOUTOCTETS:
					toRet = ""+entry.getIfOutOctets();
					break;
				case IFOUTUCASTPKTS:
					toRet = ""+entry.getIfOutUcastPkts();
					break;
				case IFOUTNUCASTPKTS:
					toRet = ""+entry.getIfOutNUcastPkts();
					break;
				case IFOUTDISCARDS:
					toRet = ""+entry.getIfOutDiscards();
					break;
				case IFOUTERRORS:
					toRet = ""+entry.getIfOutErrors();
					break;
				case IFOUTQLEN:
					toRet = ""+entry.getIfOutQLen();
					break;
				case IFSPECIFIC:
					toRet = ""+entry.getIfSpecific();
					break;
			}
		}catch(Exception e){
			System.out.println("Exception"+e.getMessage());
		}
		return toRet;
	}

	public IfTableXMLToVector(String dirStr, String fileName, SubAgent agentRef){

		agentName = agentRef;
		if(dirStr == null){
			this.dirStr = "xmlFiles"  + File.separator + "RFC1213-MIB";
		}
		else{
			this.dirStr = dirStr;
		}

		File f = new File(dirStr);
		if(!f.exists()){ // If the Directory does not exist, create it.
			f.mkdirs();
		}
		 if (fileName == null){
			 this.fileName = "IfTable.xml";
		}
		else{
			this.fileName = fileName;
		}
		this.name = dirStr + File.separator + fileName;
		tableVector = new Vector();
	}

	public void readFromFile() throws Exception{

		IfEntry entry = null;

		new RandomAccessFile(name, "r");

		XMLDataReader xmlReader = new XMLDataReader(name.trim(), false);
		Vector children = xmlReader.getRootChildNodes();

		for(Enumeration en = children.elements(); en.hasMoreElements();){

			XMLNode rowNode = (XMLNode)en.nextElement();

			if(rowNode.getNodeType() == XMLNode.ELEMENT){
				if(rowNode.getNodeName().equalsIgnoreCase("row")){
					entry = agentName.getIfEntryInstance();
					for(Enumeration e = rowNode.children();e.hasMoreElements();){

						XMLNode columnNode = (XMLNode )e.nextElement();
						Hashtable indhash = columnNode.getAttributeList();

						String columnName = (String )indhash.get("name");
						String columnValue = (String )indhash.get("value");

						int[] ins = {0};
						int columnId = getColumnId(columnName);
						switch(columnId){
							case IFINDEX:	  
								ins[0] = Integer.parseInt(columnValue);
								ins = utils.addIntArrays(entry.getInstanceOID(),ins);
								entry.setInstanceOID(ins);
								entry.ifIndex = new Integer(columnValue);
								break;
							case IFDESCR:	  
								entry.ifDescr = new String(columnValue);
								break;
							case IFTYPE:	  
								entry.ifType = new Integer(columnValue);
								break;
							case IFMTU:	  
								entry.ifMtu = new Integer(columnValue);
								break;
							case IFSPEED:	  
								entry.ifSpeed = new Long(columnValue);
								break;
							case IFPHYSADDRESS:	  
								entry.ifPhysAddress = new String(columnValue);
								break;
							case IFADMINSTATUS:	  
								entry.ifAdminStatus = new Integer(columnValue);
								break;
							case IFOPERSTATUS:	  
								entry.ifOperStatus = new Integer(columnValue);
								break;
							case IFLASTCHANGE:	  
								entry.ifLastChange = new Long(columnValue);
								break;
							case IFINOCTETS:	  
								entry.ifInOctets = new Long(columnValue);
								break;
							case IFINUCASTPKTS:	  
								entry.ifInUcastPkts = new Long(columnValue);
								break;
							case IFINNUCASTPKTS:	  
								entry.ifInNUcastPkts = new Long(columnValue);
								break;
							case IFINDISCARDS:	  
								entry.ifInDiscards = new Long(columnValue);
								break;
							case IFINERRORS:	  
								entry.ifInErrors = new Long(columnValue);
								break;
							case IFINUNKNOWNPROTOS:	  
								entry.ifInUnknownProtos = new Long(columnValue);
								break;
							case IFOUTOCTETS:	  
								entry.ifOutOctets = new Long(columnValue);
								break;
							case IFOUTUCASTPKTS:	  
								entry.ifOutUcastPkts = new Long(columnValue);
								break;
							case IFOUTNUCASTPKTS:	  
								entry.ifOutNUcastPkts = new Long(columnValue);
								break;
							case IFOUTDISCARDS:	  
								entry.ifOutDiscards = new Long(columnValue);
								break;
							case IFOUTERRORS:	  
								entry.ifOutErrors = new Long(columnValue);
								break;
							case IFOUTQLEN:	  
								entry.ifOutQLen = new Long(columnValue);
								break;
							case IFSPECIFIC:	  
								entry.ifSpecific = new String(columnValue);
								break;
						} //end of switch
					} // End While (strtok.hasMoreElements())

					boolean flag = false;
					// Checking for duplicate instance while reading from the file
					for(int i=0;i<tableVector.size();i++){
						int[] oldOID = ((TableEntry )tableVector.elementAt(i)).getInstanceOID();
						if(AgentUtil.compareTo(oldOID, entry.getInstanceOID()) == 0){
							tableVector.setElementAt(entry,i);
							flag = true;
							break;
						}
					}
					if(!flag){
						tableVector.addElement(entry);
					}
				}
			} // End of if loop
		}
	}

	public void writeIntoFile(){

		IfEntry ent = null;

		byte[] date = null;

		if(handler != null){
			tableVector = handler.getTableVector();
		}
		utils.sort(tableVector);

		XMLNode rootNode = new XMLNode();
		rootNode.setNodeName("Table");
		rootNode.setNodeType(XMLNode.ELEMENT);

		for(int i = 0;i < tableVector.size();i++){

			XMLNode rowNode = new XMLNode();
			rowNode.setNodeName("row");
			rowNode.setNodeType(XMLNode.ELEMENT);
			rootNode.addChildNode(rowNode);

			ent = (IfEntry )tableVector.elementAt(i);

			for(int j=0;j<columnNames.length;j++){

				XMLNode columnNode = new XMLNode();
				columnNode.setNodeName("column");
				columnNode.setNodeType(XMLNode.ELEMENT);
				rowNode.addChildNode(columnNode);

				columnNode.setAttribute("name", columnNames[j]);
				columnNode.setAttribute("value", getColumnValue(ent, columnNames[j]));
			}
		}
		XMLDataWriter writer = new XMLDataWriter(name, rootNode);
	}

	public void setTableRequestHandler(IfTableRequestHandler handler){

		this.handler = handler;
		// Sort the entries read from the file
		utils.sort(tableVector);
		this.handler.setTableVector(tableVector);
	}

}
