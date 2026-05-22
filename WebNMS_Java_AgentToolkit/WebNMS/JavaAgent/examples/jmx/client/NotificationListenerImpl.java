/* $Id: NotificationListenerImpl.java,v 1.2 2009/08/26 04:29:02 babji Exp $ */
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

///////////////////////////Importing the JAVA API Packages//////////////////////

import java.util.Date;

///////////////////////////Importing the JMX API Packages///////////////////////

import javax.management.Notification; 
import javax.management.NotificationListener; 
import javax.management.NotificationFilterSupport; 

/** 
 *	This class is an implementation of the NotificationListener interface. This 
 *	will be passed as the listener object to the  addNotificationListener() of  
 *	the various services that are instantiated by the agent.  
 *	@author <a href="mailto:agent-support@webnms.com">Agent Team</a>
 *	@version 1.0
 */ 
 
public class NotificationListenerImpl extends NotificationFilterSupport 
		implements NotificationListener 
{ 
	/** 
	 *	Default Constructor 
	 */ 
	public NotificationListenerImpl() 
	{ 
	} 

	/** 
	 *  @param	notification - The notification. 
	 *  @param  handback - An opaque object which helps the listener to  
	 *  associate information regarding the MBean emitter. This object  is passed 
	 *  to the MBean during the addListener call and resent, without  
	 *  modification, to the listener. The MBean object should not use  or modify the object.
	 */ 
	public void handleNotification(Notification notification, Object handback) 
	{ 
		System.out.println("Notification Type			: "+
												notification.getType());		 
		System.out.println("Notification TimeStamp		: "+
										new Date(notification.getTimeStamp()));		 
		System.out.println("Notification Source		: "+
												notification.getSource()); 
		System.out.println("Notification Message		: "+
												notification.getMessage()); 
	} 
} 
