/* $Id: BaseTableRequestHandler.java,v 1.3 2009/08/26 06:15:41 babji Exp $ */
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
package refimpl.shoppingcart.snmp ; 

// SNMP API Imports
import com.adventnet.snmp.snmp2.*; 

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.*; 

// Agent Utility API Imports
import com.adventnet.utils.agent.*; 
import com.adventnet.utilities.common.*;
import com.adventnet.utils.*;

// Java Imports
import java.io.*; 
import java.util.*; 

//Logging Module imports

import com.adventnet.utilities.logging.*;


public abstract class BaseTableRequestHandler extends SimpleRequestHandler
{
  protected ShoppingCartAgent agentName;
  public Vector listenerList = null;

  public AgentTableModel tModelComplete =  null;

  public void setTableVector(Vector tableVector)
  {
		tModelComplete.setTableElements(tableVector);
  }

  public Vector getTableVector()
  {
		return tModelComplete.getTableElements();
  }

  public ChangeEvent createChangeEvent(byte requestType, int subId, SnmpVarBind varb, int[] oidArray){
		if(listenerList == null)
			return null;

		SnmpVar var = varb.getVariable();
		Object value = var.getVarObject();
		ChangeEvent ce = new ChangeEvent(this);
		ce.setRequestType(requestType);
		ce.setSubId(subId);
		ce.setOIDArray(oidArray);
		if(requestType == SnmpAPI.SET_REQ_MSG)
			ce.setValue(value);
		return ce;

  }

  public void addChangeListener(ChangeListener l){
		if(listenerList == null){
			listenerList = new Vector();
		}

		listenerList.addElement(l);
  }

  public void removeChangeListener(ChangeListener l){
		if(listenerList == null){
			return;
		}

		listenerList.removeElement(l);
  }

  public void fireChangeEvent(ChangeEvent ce){
		if(ce == null)
			return;

		if(listenerList == null)
			return;

		for(Enumeration e=listenerList.elements();e.hasMoreElements();){
			ChangeListener l = (ChangeListener )e.nextElement();
			l.handleRequest(ce);
		}	  

  }

}
