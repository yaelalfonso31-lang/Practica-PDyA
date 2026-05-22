/* $Id: BaseTableEntry.java,v 1.3 2009/08/26 06:15:41 babji Exp $ */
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


public abstract class BaseTableEntry implements RowStatusHandlerInterface
{
  public ShoppingCartAgent agentName;
  public void setAgentRef(ShoppingCartAgent agentRef){agentName = agentRef;}

  protected int[] instanceOID;

/**
*Part of interface TableEntry 
*@returns instanceOID
*/
  public int[] getInstanceOID(){
		return instanceOID;
  }

/**
*Part of interface TableEntry 
*set the instanceOID
*/
  public void setInstanceOID(int [] instanceOID){
		this.instanceOID =  instanceOID;
  }

/**
*@seealso AgentUtil.encodeInstanceString
*/
  public int [] computeInstanceOID(){
// Fill up with required processing 
	return null;
  }


// For RowStatus Handling
  private int columnCount = 0;

  public int getCount(){
		return columnCount;
  }
  public void setCount(int count){
		columnCount = count;
  }

  public void decrementCount(){
		columnCount--;
  }



}
