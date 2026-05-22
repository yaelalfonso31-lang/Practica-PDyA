/* $Id: IpRouteTableXMLToVector.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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

public class IpRouteTableXMLToVector implements UpdateListener{

	final static int IPROUTEDEST = 1;
	final static int IPROUTEIFINDEX = 2;
	final static int IPROUTEMETRIC1 = 3;
	final static int IPROUTEMETRIC2 = 4;
	final static int IPROUTEMETRIC3 = 5;
	final static int IPROUTEMETRIC4 = 6;
	final static int IPROUTENEXTHOP = 7;
	final static int IPROUTETYPE = 8;
	final static int IPROUTEPROTO = 9;
	final static int IPROUTEAGE = 10;
	final static int IPROUTEMASK = 11;
	final static int IPROUTEMETRIC5 = 12;
	final static int IPROUTEINFO = 13;
	final static String [] columnNames = {"ipRouteDest" , "ipRouteIfIndex" , "ipRouteMetric1" , "ipRouteMetric2" , "ipRouteMetric3" , "ipRouteMetric4" , "ipRouteNextHop" , "ipRouteType" , "ipRouteProto" , "ipRouteAge" , "ipRouteMask" , "ipRouteMetric5" , "ipRouteInfo"  };

	private String dirStr = null;
	private String fileName = null;
	private String name = null;

	private Vector tableVector = null;
	private IpRouteTableRequestHandler handler = null;
	private SubAgent agentName;

	public static int getColumnId(String name){

		for(int i=0;i<columnNames.length;i++){
			if(columnNames[i].equals(name)){
				return (i+1);
			}
		}
		return -1;
	}

	public String getColumnValue(IpRouteEntry entry, String columnName){

		String toRet = null;
		int columnId = getColumnId(columnName);
		try{
			switch(columnId){
				case IPROUTEDEST:
					toRet = ""+entry.getIpRouteDest();
					break;
				case IPROUTEIFINDEX:
					toRet = ""+entry.getIpRouteIfIndex();
					break;
				case IPROUTEMETRIC1:
					toRet = ""+entry.getIpRouteMetric1();
					break;
				case IPROUTEMETRIC2:
					toRet = ""+entry.getIpRouteMetric2();
					break;
				case IPROUTEMETRIC3:
					toRet = ""+entry.getIpRouteMetric3();
					break;
				case IPROUTEMETRIC4:
					toRet = ""+entry.getIpRouteMetric4();
					break;
				case IPROUTENEXTHOP:
					toRet = ""+entry.getIpRouteNextHop();
					break;
				case IPROUTETYPE:
					toRet = ""+entry.getIpRouteType();
					break;
				case IPROUTEPROTO:
					toRet = ""+entry.getIpRouteProto();
					break;
				case IPROUTEAGE:
					toRet = ""+entry.getIpRouteAge();
					break;
				case IPROUTEMASK:
					toRet = ""+entry.getIpRouteMask();
					break;
				case IPROUTEMETRIC5:
					toRet = ""+entry.getIpRouteMetric5();
					break;
				case IPROUTEINFO:
					toRet = ""+entry.getIpRouteInfo();
					break;
			}
		}catch(Exception e){
			System.out.println("Exception"+e.getMessage());
		}
		return toRet;
	}

	public IpRouteTableXMLToVector(String dirStr, String fileName, SubAgent agentRef){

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
			 this.fileName = "IpRouteTable.xml";
		}
		else{
			this.fileName = fileName;
		}
		this.name = dirStr + File.separator + fileName;
		tableVector = new Vector();
	}

	public void readFromFile() throws Exception{

		IpRouteEntry entry = null;

		new RandomAccessFile(name, "r");

		XMLDataReader xmlReader = new XMLDataReader(name.trim(), false);
		Vector children = xmlReader.getRootChildNodes();

		for(Enumeration en = children.elements(); en.hasMoreElements();){

			XMLNode rowNode = (XMLNode)en.nextElement();

			if(rowNode.getNodeType() == XMLNode.ELEMENT){
				if(rowNode.getNodeName().equalsIgnoreCase("row")){
					entry = agentName.getIpRouteEntryInstance();
					for(Enumeration e = rowNode.children();e.hasMoreElements();){

						XMLNode columnNode = (XMLNode )e.nextElement();
						Hashtable indhash = columnNode.getAttributeList();

						String columnName = (String )indhash.get("name");
						String columnValue = (String )indhash.get("value");

						int[] ins = {0};
						int columnId = getColumnId(columnName);
						switch(columnId){
							case IPROUTEDEST:	  
								ins = utils.stringToIntArray(columnValue);
								ins = utils.addIntArrays(entry.getInstanceOID(),ins);
								entry.setInstanceOID(ins);
								entry.ipRouteDest = new String(columnValue);
								break;
							case IPROUTEIFINDEX:	  
								entry.ipRouteIfIndex = new Integer(columnValue);
								break;
							case IPROUTEMETRIC1:	  
								entry.ipRouteMetric1 = new Integer(columnValue);
								break;
							case IPROUTEMETRIC2:	  
								entry.ipRouteMetric2 = new Integer(columnValue);
								break;
							case IPROUTEMETRIC3:	  
								entry.ipRouteMetric3 = new Integer(columnValue);
								break;
							case IPROUTEMETRIC4:	  
								entry.ipRouteMetric4 = new Integer(columnValue);
								break;
							case IPROUTENEXTHOP:	  
								entry.ipRouteNextHop = new String(columnValue);
								break;
							case IPROUTETYPE:	  
								entry.ipRouteType = new Integer(columnValue);
								break;
							case IPROUTEPROTO:	  
								entry.ipRouteProto = new Integer(columnValue);
								break;
							case IPROUTEAGE:	  
								entry.ipRouteAge = new Integer(columnValue);
								break;
							case IPROUTEMASK:	  
								entry.ipRouteMask = new String(columnValue);
								break;
							case IPROUTEMETRIC5:	  
								entry.ipRouteMetric5 = new Integer(columnValue);
								break;
							case IPROUTEINFO:	  
								entry.ipRouteInfo = new String(columnValue);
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

		IpRouteEntry ent = null;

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

			ent = (IpRouteEntry )tableVector.elementAt(i);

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

	public void setTableRequestHandler(IpRouteTableRequestHandler handler){

		this.handler = handler;
		// Sort the entries read from the file
		utils.sort(tableVector);
		this.handler.setTableVector(tableVector);
	}

}
