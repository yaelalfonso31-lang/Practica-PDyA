/* $Id: NotificationListenerImpl.java,v 1.2 2009/08/26 06:15:40 babji Exp $ */
// Package Name (Dont Delete this comment)
package refimpl.shoppingcart.jmx ; 

import javax.management.Notification; 
import javax.management.NotificationListener; 
import javax.management.NotificationFilterSupport; 

/** 
 *	This class is an implementation of the NotificationListener interface. This  
 *	will be passed as the listener object to the  addNotificationListener() of  
 *	the various services that are instantiated by the agent.  
 */ 
public class NotificationListenerImpl extends NotificationFilterSupport implements NotificationListener 
{ 
	/** 
	 *	Default Constructor 
	 */ 
	public NotificationListenerImpl() 
	{ 
	super.enableType("jmx"); 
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
		System.out.println("Notification Type			: "+notification.getType());		 
		System.out.println("Notification TimeStamp		: "+notification.getType());		 
		System.out.println("Notification Source		: "+notification.getSource()); 
		System.out.println("Notification Message		: "+notification.getMessage()); 
	} 
} 
