/*$Id: ServerInfo.java,v 1.2 2009/08/13 09:28:37 tjyothi Exp $*/
package examples.tables.userStorageModel.info;

public class ServerInfo {

	private String serverName = "default";
	private String serverAddress = "127.0.0.1";
	private String serverPort = "80";
	private String serverType = "0";
	private String serverDescr = "normal server";
	private String serverUpTime = "0";
	private String serverStatus = "1";
	private int[] inst = null;

	public ServerInfo() {
	}

	public ServerInfo(String serverName, String serverAddress, String serverPort,
					  String serverType, String serverDescr, String serverUpTime,
					  String serverStatus) {
		this.serverName = serverName;
		this.serverAddress = serverAddress;
		this.serverPort = serverPort;
		this.serverType = serverType;
		this.serverDescr = serverDescr;
		this.serverUpTime = serverUpTime;
		this.serverStatus = serverStatus;

		inst = null;
		if (serverName != null) {
			inst = new int[serverName.length()];
			for (int i = 0; i < inst.length; i++) {
				inst[i] = (int)(serverName.charAt(i));
			}
			inst = addIntArrays(new int[] {inst.length}, inst);
		}
	}

	public String getServerName() {
		return serverName;
	}

	public void setServerName(String  value) {
		serverName = value;
	}

	public String getServerAddress() {
		return serverAddress;
	}

	public void setServerAddress (String  value){
		serverAddress = value;
	}

	public String getServerPort() {
		return serverPort;
	}

	public void setServerPort(String  value){
		serverPort = value;
	}

	public String getServerType() {
		return serverType;
	}

	public void setServerType(String value){
		serverType = value;
	}

	public String getServerDescr() {
		return serverDescr;
	}

	public void setServerDescr(String value) {
		serverDescr = value;
	}

	public String getServerUpTime() {
		return serverUpTime;
	}

	public void setServerUpTime(String  value){
		serverUpTime = value;
	}

	public String getServerStatus() {
		return serverStatus;
	}

	public void setServerStatus(String value) {
		serverStatus = value;
	}

	private int[] addIntArrays(int[] arr1, int[] arr2) {
		if(arr1 == null)
			arr1 = new int[0];
		if(arr2 == null)
			arr2 = new int[0];

		int[] tmp = new int[arr1.length+arr2.length];

		for(int i=0;i<arr1.length;i++) tmp[i] = arr1[i];
		for(int i=arr1.length;i<(arr1.length+arr2.length);i++)
			tmp[i] = arr2[i-arr1.length];

		return tmp;
	}

	public int[] getInstanceIntArray() {
		return inst;
	}

	public void setInstance(int[] inst) {
		this.inst = inst;
		// updating the serverName
		byte[] arr = new byte[inst[0]];
		for(int i=1;i<inst.length;i++)
		{
			arr[i-1] = (byte)inst[i];
		}
		serverName = new String(arr);
	}

	public String toString() {
		return "{"+serverName+","+serverAddress+","+serverPort+","+serverType+","
			   +serverDescr+","+serverUpTime+","+serverStatus+"}";
	}

}
