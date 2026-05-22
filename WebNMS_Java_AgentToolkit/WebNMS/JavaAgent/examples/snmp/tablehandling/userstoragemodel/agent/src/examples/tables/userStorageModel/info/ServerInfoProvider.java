/*$Id: ServerInfoProvider.java,v 1.2 2009/08/13 09:30:41 tjyothi Exp $*/
package examples.tables.userStorageModel.info;

import java.net.*;
import java.util.*;
import java.io.*;
import com.adventnet.utils.agent.utils;

public class ServerInfoProvider implements Runnable {

	private ServerSocket myServer = null;
	private Vector serverInfoVector = null;
	private int port = 8050;
	private int responsePort = 8051;

	public ServerInfoProvider() {

		serverInfoVector = new Vector();
		try {
		initialize();
		} catch (Exception e){
			System.out.println("Exception while starting to listen for request");
		}

		serverInfoVector.addElement(new ServerInfo("web-server", "100.112.121.67", "80", "0",
												   "normal server", "0", "1"));
		serverInfoVector.addElement(new ServerInfo("it-server", "100.112.121.68", "80", "1",
												   "cache server", "0", "1"));
		serverInfoVector.addElement(new ServerInfo("agent-server", "100.112.121.69", "80001", "2",
												   "proxy server", "0", "1"));
		serverInfoVector.addElement(new ServerInfo("support-server", "100.112.121.70", "8080", "0",
												   "normal server", "0", "1"));
		SorterUtil.sort(serverInfoVector);
	}

	public void initialize() throws Exception {
		myServer = new ServerSocket(port);
		Thread th = new Thread(this);
		th.start();
		System.out.println("***** Listening for requests *****");
	}

	public void run() {
		try {
			while (true) {
				Socket sock = myServer.accept();
				InputStream in = sock.getInputStream();
				StringBuffer buff = new StringBuffer();
				int i ;
				while (in.available() == 0) {}
				while((in.available() != 0) && (i = in.read()) != -1) {
					buff.append((char)i);
				}
				String responseStr = "null";
				int instStartIndex = buff.toString().indexOf("[");
				int instEndIndex = buff.toString().indexOf("]");
				int entryEndIndex = buff.toString().indexOf("}")+1;

				String request = buff.toString().substring(0, instStartIndex);

				String instStr = buff.toString().substring(instStartIndex, instEndIndex+1);
				instStr = removeBraces(instStr, "[", "]");

				String entryStr = buff.toString().substring(instEndIndex+1, entryEndIndex);
				entryStr = removeBraces(entryStr, "{", "}");

				String requestValue = buff.toString().substring(entryEndIndex);
				System.out.println("\n\n" + request + " Request for instance: " + instStr);

				int[] inst = null;
				int size = serverInfoVector.size();
				try {
					inst = utils.stringToIntArray(instStr);
				} catch (Exception eee) {
					System.out.println("Invalid Instance OID "+instStr);
				}
				if (inst == null) {
					if (request.equals("getFirst")) {
						try {
							responseStr = ((ServerInfo)serverInfoVector.firstElement()).toString();
						} catch (java.util.NoSuchElementException nse) {}
					}
				} else if (request.equals("getFirst")) {
					try {
						responseStr = ((ServerInfo)serverInfoVector.firstElement()).toString();
					} catch (java.util.NoSuchElementException nse) {}
				} else if (request.equals("getNext")) {
					try {
						for (int k = 0; k < size; k++) {
							ServerInfo serverInfo = (ServerInfo)serverInfoVector.elementAt(k);
							if (SorterUtil.compareTo(inst, serverInfo.getInstanceIntArray()) == 0 ) {
								responseStr = ((ServerInfo)serverInfoVector.elementAt(k+1)).toString();
								break;
							}
						}
					} catch (Exception e) {}
				} else if (request.equals("get")) {
					for (int k = 0; k < size; k++) {
						ServerInfo serverInfo = (ServerInfo)serverInfoVector.elementAt(k);
						if (SorterUtil.compareTo(inst, serverInfo.getInstanceIntArray()) == 0){
							responseStr = serverInfo.toString();
							break;
						}
					}
				} else if (request.equals("deleteRow")) {
					for (int k = 0; k < size; k++) {
						ServerInfo serverInfo = (ServerInfo)serverInfoVector.elementAt(k);
						if (SorterUtil.compareTo(inst, serverInfo.getInstanceIntArray()) == 0){
							serverInfoVector.removeElement(serverInfo);
							responseStr = "Row successfully deleted";
							break;
						}
					}
				} else if (request.equals("addRow")) {
					System.out.println("Entry STRING >> " + entryStr);
					StringTokenizer tokens = new StringTokenizer(entryStr, ",");
					String [] entry = new String[tokens.countTokens()];
					int l = 0;
					while (tokens.hasMoreTokens()) {
						entry[l++] = (String)tokens.nextToken();
					}
					serverInfoVector.addElement(new ServerInfo(entry[0], entry[1], entry[2],
															   entry[3], entry[4], entry[5],
															   entry[6]));
					SorterUtil.sort(serverInfoVector);
					responseStr = "Row successfully added";
				} else if (request.equals("modifyRow")) {
					System.out.println("Entry STRING >> " + entryStr);
					int k = 0;
					for (; k < size; k++) {
						ServerInfo serverInfo = (ServerInfo)serverInfoVector.elementAt(k);
						if (SorterUtil.compareTo(inst, serverInfo.getInstanceIntArray()) == 0) {
							// Row is present, this should be updated with new Value(s)
							 updateServerInfo(serverInfo,entryStr);
							 break;
						}
					}
					if(k == size) {
						// Row does not exist. Thus, adding a new row
						ServerInfo serverInfo = new ServerInfo();
						serverInfo.setInstance(inst);
						updateServerInfo(serverInfo,entryStr);
						serverInfoVector.addElement(serverInfo);
						SorterUtil.sort(serverInfoVector);
					}
					responseStr = "Row successfully modified";
				}
				try {
					System.out.println("***** Sending response... *****" + responseStr);
					OutputStream out = sock.getOutputStream();
					byte[] responseByte = responseStr.getBytes();
					out.write(responseByte);
				} catch (Exception eeee) {
					System.out.println("Error while sending response "+eeee.getMessage());
				}
				sock.close();
			} // end of While
		} catch (Exception ee) {
			ee.printStackTrace();
		}
	}

	/**
	* This method is used for updating the serverInfo object
	* @param serverInfo the ServerInfo object which needs updation
	* @param entry the String having new values(comma saperated) with which serverInfo object will be updated
	*/
	public void updateServerInfo(ServerInfo serverInfo, String entry ) {
		StringTokenizer tokens = new StringTokenizer(entry, ",");
		//String [] entry = new String[tokens.countTokens()];
		int i = -1;
		while (tokens.hasMoreTokens()) {
			String val = tokens.nextToken();
			i++;
			if(val.equals("NULL")) {
				// needs no modification
				continue;
			}
			switch(i) {
				case 0:
					// this is index column.
					serverInfo.setServerName(val);
					break;
				case 1:
					// updating serverAddress
					serverInfo.setServerAddress(val);
					break;
				case 2:
					// updating serverPort
					serverInfo.setServerPort(val);
					break;
				case 3:
					// updating serverType
					serverInfo.setServerType(val);
					break;
				case 4:
					// updating serverDescr
					serverInfo.setServerDescr(val);
					break;
				case 5:
					// updating serverUpTime
					serverInfo.setServerUpTime(val);
					break;
				case 6:
					// updating serverStatus
					serverInfo.setServerStatus(val);
					break;
				default:
			}
		}// end of while
	}

	public String removeBraces(String toRemove, String startBrace, String endBrace) {
		int start = toRemove.indexOf(startBrace);
		int end = toRemove.indexOf(endBrace);
		if (start != -1 && end != -1)
			toRemove = toRemove.substring(start+1, end);
		return toRemove.trim();
	}

	public static void main(String args[]) {
		ServerInfoProvider myServerInfoProvider = new ServerInfoProvider();
	}

}
