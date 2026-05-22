/* $Id: HeartBeatListenerImpl.java,v 1.2 2009/08/26 04:29:02 babji Exp $ */
/* 
 * Copyright (c) 2009  ZOHO Corp. All Rights Reserved.
 * Please read the associated COPYRIGHTS file for more details.
 *
 * ZOHO CORPORATION MAKES NO REPRESENTATIONS OR WARRANTIES  ABOUT THE
 * SUITABILITY OF THE SOFTWARE, EITHER EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE IMPLIED WARRANTIES OF MERCHANTABILITY, FITNESS
 * FOR A PARTICULAR PURPOSE, OR NON-INFRINGEMENT. ZOHO CORPORATION SHALL
 * NOT BE LIABLE FOR ANY DAMAGES SUFFERED BY LICENSEE AS A RESULT OF
 * USING, MODIFYING OR DISTRIBUTING THIS SOFTWARE  OR ITS DERIVATIVES.
 */

package examples.jmx.client; 

//////////////////////////Importing the WebNMS Packages//////////////////////
import com.adventnet.adaptors.clients.*;

/**
 *	This class provides an implementation for HeartBeatListener interface.
 *	@author <a href="mailto:agent-support@webnms.com">Agent Team</a>
 *	@version 1.0 
 */ 
 
public class HeartBeatListenerImpl implements HeartBeatListener
{
	/**	 
	 *
	 */
	public HeartBeatListenerImpl()
	{
	}
	
	/**
	 *
	 */
	public void handleHeartBeat(HeartBeatEvent event)
	{
		System.out.println("\nConnector host = "+event.getConnectorHost());
		System.out.println("Connector port = "+event.getConnectorPort());
		System.out.println("Connector type = "+event.getProtocol());		
		if(!event.getConnectorStatus())
			System.out.println("Connector is down !");		
			
	}
}
