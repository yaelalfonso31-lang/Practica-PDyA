/* $Id: TestClient.java,v 1.2 2009/08/26 04:29:02 babji Exp $ */

package examples.jmx.discovery;

import java.net.*;
import java.io.*;
import java.util.*;

import com.adventnet.services.discovery.*;

public class TestClient implements DiscoveryObjectListener
{
	public static void main(String[] args)
	{		
		try{
			new TestClient().init();
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	void init() throws Exception
	{		
		DiscoveryClient client = new DiscoveryClient();
		client.addDiscoveryObjectListener(this);
		client.start();
		
		Thread.sleep(6000);		
		System.out.println("before discoverJMXAgents ...");
		DiscoveryEvent event = client.discoverJMXAgents();		
		printEvent(event);		
		System.out.println("After discoverJMXAgents ...");
		
		Thread.sleep(6000);		
		System.out.println("before single discoverJMXAgent ...");
		event = client.discoverJMXAgents("hyther");
		printEvent(event);		
		System.out.println("After single discoverJMXAgent ...");		
		
	}
	
	public synchronized void handleDiscoveryEvent(DiscoveryEvent event)
	{
		printEvent(event);
	}
	
	void printEvent(DiscoveryEvent event)
	{
		System.out.println("\nTimestamp ... "+new Date().toString());
		Vector vec = event.getDiscoveredObjects();
		for(int i=0;i<vec.size();i++)
		{
			DiscoveryObject dobj = (DiscoveryObject)vec.elementAt(i);
			System.out.println("JMX agent hostname = "+dobj.getAgentHost());
			System.out.println("JMX agent serverID = "+dobj.getMBeanServerId());
			System.out.println("JMX agent status = "+dobj.getAgentState());
			//System.out.println("****************Auto message = "+dobj.getDiscoveryPacket().getAutoMessage());
			System.out.println("Adaptors Info ...");
			if(dobj.getAdaptorsInfo().get(DiscoveryObject.SNMP) != null)
				System.out.println("SNMP  = "+dobj.getAdaptorsInfo().get(DiscoveryObject.SNMP));
			if(dobj.getAdaptorsInfo().get(DiscoveryObject.RMI) != null)
				System.out.println("RMI   = "+dobj.getAdaptorsInfo().get(DiscoveryObject.RMI));
			if(dobj.getAdaptorsInfo().get(DiscoveryObject.HTTP) != null)			
				System.out.println("HTTP  = "+dobj.getAdaptorsInfo().get(DiscoveryObject.HTTP));
			if(dobj.getAdaptorsInfo().get(DiscoveryObject.HTML) != null)
				System.out.println("HTML  = "+dobj.getAdaptorsInfo().get(DiscoveryObject.HTML));
			if(dobj.getAdaptorsInfo().get(DiscoveryObject.CORBA) != null)
				System.out.println("CORBA = "+dobj.getAdaptorsInfo().get(DiscoveryObject.CORBA));					
			if(dobj.getAdaptorsInfo().get(DiscoveryObject.TL1) != null)
				System.out.println("TL1   = "+dobj.getAdaptorsInfo().get(DiscoveryObject.TL1));					
			System.out.println("User data ...");
			Properties prop = dobj.getUserData();
			for(Enumeration e = prop.keys();e.hasMoreElements();)
			{
				String key = (String)e.nextElement();
				System.out.println(key+" = "+prop.getProperty(key));
			}
		}
	}
}
