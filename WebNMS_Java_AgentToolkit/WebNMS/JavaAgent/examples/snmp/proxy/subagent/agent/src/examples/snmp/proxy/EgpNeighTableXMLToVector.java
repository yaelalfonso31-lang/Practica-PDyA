/* $Id: EgpNeighTableXMLToVector.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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

public class EgpNeighTableXMLToVector implements UpdateListener{

	final static int EGPNEIGHSTATE = 1;
	final static int EGPNEIGHADDR = 2;
	final static int EGPNEIGHAS = 3;
	final static int EGPNEIGHINMSGS = 4;
	final static int EGPNEIGHINERRS = 5;
	final static int EGPNEIGHOUTMSGS = 6;
	final static int EGPNEIGHOUTERRS = 7;
	final static int EGPNEIGHINERRMSGS = 8;
	final static int EGPNEIGHOUTERRMSGS = 9;
	final static int EGPNEIGHSTATEUPS = 10;
	final static int EGPNEIGHSTATEDOWNS = 11;
	final static int EGPNEIGHINTERVALHELLO = 12;
	final static int EGPNEIGHINTERVALPOLL = 13;
	final static int EGPNEIGHMODE = 14;
	final static int EGPNEIGHEVENTTRIGGER = 15;
	final static String [] columnNames = {"egpNeighState" , "egpNeighAddr" , "egpNeighAs" , "egpNeighInMsgs" , "egpNeighInErrs" , "egpNeighOutMsgs" , "egpNeighOutErrs" , "egpNeighInErrMsgs" , "egpNeighOutErrMsgs" , "egpNeighStateUps" , "egpNeighStateDowns" , "egpNeighIntervalHello" , "egpNeighIntervalPoll" , "egpNeighMode" , "egpNeighEventTrigger"  };

	private String dirStr = null;
	private String fileName = null;
	private String name = null;

	private Vector tableVector = null;
	private EgpNeighTableRequestHandler handler = null;
	private SubAgent agentName;

	public static int getColumnId(String name){

		for(int i=0;i<columnNames.length;i++){
			if(columnNames[i].equals(name)){
				return (i+1);
			}
		}
		return -1;
	}

	public String getColumnValue(EgpNeighEntry entry, String columnName){

		String toRet = null;
		int columnId = getColumnId(columnName);
		try{
			switch(columnId){
				case EGPNEIGHSTATE:
					toRet = ""+entry.getEgpNeighState();
					break;
				case EGPNEIGHADDR:
					toRet = ""+entry.getEgpNeighAddr();
					break;
				case EGPNEIGHAS:
					toRet = ""+entry.getEgpNeighAs();
					break;
				case EGPNEIGHINMSGS:
					toRet = ""+entry.getEgpNeighInMsgs();
					break;
				case EGPNEIGHINERRS:
					toRet = ""+entry.getEgpNeighInErrs();
					break;
				case EGPNEIGHOUTMSGS:
					toRet = ""+entry.getEgpNeighOutMsgs();
					break;
				case EGPNEIGHOUTERRS:
					toRet = ""+entry.getEgpNeighOutErrs();
					break;
				case EGPNEIGHINERRMSGS:
					toRet = ""+entry.getEgpNeighInErrMsgs();
					break;
				case EGPNEIGHOUTERRMSGS:
					toRet = ""+entry.getEgpNeighOutErrMsgs();
					break;
				case EGPNEIGHSTATEUPS:
					toRet = ""+entry.getEgpNeighStateUps();
					break;
				case EGPNEIGHSTATEDOWNS:
					toRet = ""+entry.getEgpNeighStateDowns();
					break;
				case EGPNEIGHINTERVALHELLO:
					toRet = ""+entry.getEgpNeighIntervalHello();
					break;
				case EGPNEIGHINTERVALPOLL:
					toRet = ""+entry.getEgpNeighIntervalPoll();
					break;
				case EGPNEIGHMODE:
					toRet = ""+entry.getEgpNeighMode();
					break;
				case EGPNEIGHEVENTTRIGGER:
					toRet = ""+entry.getEgpNeighEventTrigger();
					break;
			}
		}catch(Exception e){
			System.out.println("Exception"+e.getMessage());
		}
		return toRet;
	}

	public EgpNeighTableXMLToVector(String dirStr, String fileName, SubAgent agentRef){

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
			 this.fileName = "EgpNeighTable.xml";
		}
		else{
			this.fileName = fileName;
		}
		this.name = dirStr + File.separator + fileName;
		tableVector = new Vector();
	}

	public void readFromFile() throws Exception{

		EgpNeighEntry entry = null;

		new RandomAccessFile(name, "r");

		XMLDataReader xmlReader = new XMLDataReader(name.trim(), false);
		Vector children = xmlReader.getRootChildNodes();

		for(Enumeration en = children.elements(); en.hasMoreElements();){

			XMLNode rowNode = (XMLNode)en.nextElement();

			if(rowNode.getNodeType() == XMLNode.ELEMENT){
				if(rowNode.getNodeName().equalsIgnoreCase("row")){
					entry = agentName.getEgpNeighEntryInstance();
					for(Enumeration e = rowNode.children();e.hasMoreElements();){

						XMLNode columnNode = (XMLNode )e.nextElement();
						Hashtable indhash = columnNode.getAttributeList();

						String columnName = (String )indhash.get("name");
						String columnValue = (String )indhash.get("value");

						int[] ins = {0};
						int columnId = getColumnId(columnName);
						switch(columnId){
							case EGPNEIGHSTATE:	  
								entry.egpNeighState = new Integer(columnValue);
								break;
							case EGPNEIGHADDR:	  
								ins = utils.stringToIntArray(columnValue);
								ins = utils.addIntArrays(entry.getInstanceOID(),ins);
								entry.setInstanceOID(ins);
								entry.egpNeighAddr = new String(columnValue);
								break;
							case EGPNEIGHAS:	  
								entry.egpNeighAs = new Integer(columnValue);
								break;
							case EGPNEIGHINMSGS:	  
								entry.egpNeighInMsgs = new Long(columnValue);
								break;
							case EGPNEIGHINERRS:	  
								entry.egpNeighInErrs = new Long(columnValue);
								break;
							case EGPNEIGHOUTMSGS:	  
								entry.egpNeighOutMsgs = new Long(columnValue);
								break;
							case EGPNEIGHOUTERRS:	  
								entry.egpNeighOutErrs = new Long(columnValue);
								break;
							case EGPNEIGHINERRMSGS:	  
								entry.egpNeighInErrMsgs = new Long(columnValue);
								break;
							case EGPNEIGHOUTERRMSGS:	  
								entry.egpNeighOutErrMsgs = new Long(columnValue);
								break;
							case EGPNEIGHSTATEUPS:	  
								entry.egpNeighStateUps = new Long(columnValue);
								break;
							case EGPNEIGHSTATEDOWNS:	  
								entry.egpNeighStateDowns = new Long(columnValue);
								break;
							case EGPNEIGHINTERVALHELLO:	  
								entry.egpNeighIntervalHello = new Integer(columnValue);
								break;
							case EGPNEIGHINTERVALPOLL:	  
								entry.egpNeighIntervalPoll = new Integer(columnValue);
								break;
							case EGPNEIGHMODE:	  
								entry.egpNeighMode = new Integer(columnValue);
								break;
							case EGPNEIGHEVENTTRIGGER:	  
								entry.egpNeighEventTrigger = new Integer(columnValue);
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

		EgpNeighEntry ent = null;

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

			ent = (EgpNeighEntry )tableVector.elementAt(i);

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

	public void setTableRequestHandler(EgpNeighTableRequestHandler handler){

		this.handler = handler;
		// Sort the entries read from the file
		utils.sort(tableVector);
		this.handler.setTableVector(tableVector);
	}

}
