/*$Id: ServerTableModelListener.java,v 1.3 2009/08/26 04:29:16 babji Exp $*/
// Package Name (Dont Delete this comment)
package examples.snmp.tables;


import com.adventnet.utilities.common.AgentException;
import com.adventnet.utilities.common.CommonUtils;
import com.adventnet.utils.agent.TableModelListenerExt;
import com.adventnet.utils.agent.TableEntry;
import com.adventnet.utils.agent.utils;

import java.io.*;
import java.util.*;
import java.net.*;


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


public class ServerTableModelListener implements TableModelListenerExt {

	protected String serverName = "serverName not initialized";
	protected String serverAddress = "255.255.255.0";
	protected Integer serverPort = new Integer(1);
	protected Integer serverType = new Integer(0);
	protected String serverDescr = "serverDescr not initialized";
	protected Long serverUpTime = new Long(0);
	protected Integer serverStatus = new Integer(1);
	protected Integer serverRowStatus = new Integer(1);

	final static int SERVERNAME = 1;
	final static int SERVERADDRESS = 2;
	final static int SERVERPORT = 3;
	final static int SERVERTYPE = 4;
	final static int SERVERDESCR = 5;
	final static int SERVERUPTIME = 6;
	final static int SERVERSTATUS = 7;
	final static int SERVERROWSTATUS = 8;
	final static int COLUMNCOUNT = 7;

	static Integer failedSubId = new Integer(-1);

	/**
	*
	* @return the subId of the Table column for which Set was not performed sucessfully
	*/
	public Integer getFailedSubId(){
		return failedSubId;
	}

	/**
	*
	* @param subId failed subId
	*/
	public void setFailedSubId(Integer subId){
		failedSubId = subId;
	}

	/* User Code starts here */

	public static Socket sendRequest(String request) throws Exception {
		Socket sock = new Socket("localhost", 8050);

		OutputStream out = sock.getOutputStream();
		out.write(request.getBytes());
		return sock;
	}

	public static String getResponse(Socket responseSock) throws Exception {

		InputStream in = responseSock.getInputStream();

		int i = 0;
		StringBuffer buff = new StringBuffer();
		while ((i = in.read()) != -1) {
			buff.append((char)i);
		}
		responseSock.close();
		return buff.toString();
	}

	/* User code ends here */

	/**
	* To get the entry for the given row (identified by the instance)
	* @param inst The instance Value
	* @return instance of TableEntry interface with the entry information
	*Otherwise null
	*/
	public TableEntry get(int[] inst){
		//Entry corresponding to the instance given,should be retreived and returned.
		//If the entry is not available,null is returned.
		try {
			Socket sock = sendRequest("get"+"["+utils.intArrayToString(inst)+"]"+"{}");

			String response = getResponse(sock);
			if (response.equals("null")) {
				return null;
			}
			return new ServerEntry(response);
		} catch (Exception ee) {
			ee.printStackTrace();
		}
		return null;
	}

	/**
	* To get the next entry for the given row (identified by the instance)
	* @param inst The instance Value
	* @return instance of TableEntry interface with the entry information
	* Otherwise null
	*/
	public TableEntry getNext(int[] inst){
		//Next Entry corresponding to the instance given,should be retreived and returned.
		//If the entry is not available,null is returned.
		try {
			Socket sock = sendRequest("getNext"+"["+utils.intArrayToString(inst)+"]"+"{}");

			String response = getResponse(sock);
			if (response.equals("null")) {
				return null;
			}
			return new ServerEntry(response);
		} catch (Exception ee) {
			ee.printStackTrace();
		}
		return null;
	}

	/**
	* To get the first entry in the table
	* @return instance of TableEntry interface with the entry information
	* Otherwise null
	*/
	public TableEntry getFirstEntry(){
		//First Entry from the table should be retreived and returned.
		//If the entry is not available,null is returned.
		try {
			Socket sock = sendRequest("getFirst[]{}");

			String response = getResponse(sock);
			if (response.equals("null")) {
				return null;
			}
			return new ServerEntry(response);
		} catch (Exception ee) {
			ee.printStackTrace();
		}
		return null;
	}

	/**
	* This method can be used for adding a row to the table
	* @param entry the table entry class instance
	* @exception Exception If the entry given is wrong Exceptions will be thrown.
	*/
	public void addRow(TableEntry entry) throws Exception {
		//The incoming entry should be  added to the existing list of entries
		Socket sock = sendRequest("addRow"+"["+utils.intArrayToString(entry.getInstanceOID())+"]"+((ServerEntry)entry).toString());
		String response = getResponse(sock);
		if (response.equals("Row successfully added")) {
			return;
		}
		throw new Exception("Failure in addition");
	}

	/**
	* This method can be used for deleting a row from the table
	* @param entry the table entry class instance
	* @exception Exception If the entry given is wrong Exceptions will be thrown
	*/
	public void deleteRow(int[] inst) throws Exception{
		//The incoming entry should be  deleted from the existing list of entries
		Socket sock = sendRequest("deleteRow"+"["+utils.intArrayToString(inst)+"]"+"{}");
		String response = getResponse(sock);
		if (response.equals("Row successfully deleted")) {
			return;
		}
		throw new Exception("Failure in deletion");
	}

	/**
	* When the manager is trying to modify a row in the table, this method will be called
	* @param instance the instance String uniqely identifying a row in this table
	* @param values hashtable having values of columns,for which SET is to be performed
	* @param subIdList List of columns for which Set is to be performed
	* @exception Exception If the entry given is wrong Exceptions will be thrown.
	*/
	public void modifyRow(String instance, Hashtable values,Vector subIdList) throws AgentException {
		//The entry corresponding to the incoming instance should be updated with the
		//values in the incoming Hashtable.If the entry is not present,a new entry with the
 		//given instance and values should be formed and added to the existing list of entries
		//If any error occured, the failedSubId variable should be updated with the subId of the column causing the problem

		// Updating the columns to be modified
		String arr[] = new String [] { "NULL","NULL","NULL","NULL","NULL","NULL","NULL"};
		try
		{
			Object var = null;
			int size = subIdList.size();
			for(int i = 0;i < size;i++) {
				failedSubId = (Integer)subIdList.elementAt(i);
				var = values.get(failedSubId);
				switch(failedSubId.intValue()){
					case SERVERNAME:
						arr[0] = var.toString();
						break;
					case SERVERADDRESS:
						arr[1] = var.toString();
						break;
					case SERVERPORT:
						arr[2] = var.toString();
						break;
					case SERVERTYPE:
						arr[3] = var.toString();
						break;
					case SERVERDESCR:
						arr[4] = var.toString();
						break;
					case SERVERUPTIME:
						arr[5] = var.toString();
						break;
					case SERVERSTATUS:
						arr[6] = var.toString();
						break;
					case SERVERROWSTATUS:
						Integer status = (Integer)var;
						// RowStatus handling should be done as in RFC 2579
						//If RowStatus is DESTROY(6),then this particular row should be removed
						if(status.intValue() == 6) {
							int[] inst = utils.stringToIntArray(instance);
							deleteRow(inst);
							return;
						}
						break;
					default:
				}
			} // end of for loop

			// Forming the RequestString and sending the data for modifying the row
			StringBuffer buff = new StringBuffer("{ ");
			for(int j=0;j<6;j++)
			{
				buff.append(arr[j] + ",");
			}
			buff.append(arr[6] + "}");

			Socket sock = sendRequest("modifyRow"+"["+instance+"]"+ buff.toString());
			String response = getResponse(sock);
			if (response.equals("Row successfully modified")) {
				return;
			}
			throw new Exception("Failure in deletion");
		}catch(Exception exp) {
			exp.printStackTrace();
			throw new AgentException("General Error",(byte)5);
			// Here we are throwing Snmp General error.Refer javadoc of com.adventnet.snmp.snmp2.SnmpAPI for details
		}
	}

	/**
	* To set the table elements
	* @param tableElements the collection of TableEntry instances.
	*/
	public void setTableElements(Vector tableElements){
		//The existing list of table entries should be updated with the incoming list of table entriesn
	}

	/**
	* To get the table elements
	* @return the Vector instance with collection of TableEntry instances.
	*/
	public Vector getTableElements(){
		//The list of existing table entries should be returned in a Vector
		return null;
	}

}
