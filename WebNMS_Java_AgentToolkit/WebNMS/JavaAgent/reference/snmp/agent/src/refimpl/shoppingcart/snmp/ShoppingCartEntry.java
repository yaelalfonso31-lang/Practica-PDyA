/* $Id: ShoppingCartEntry.java,v 1.3 2009/08/26 06:15:41 babji Exp $ */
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

// Agent Utility API Imports
import com.adventnet.utilities.common.*;

// Java Imports
import java.io.*;
import java.util.*;



/**
* Contains the data handling under
* shoppingCartEntry group
*/


public class ShoppingCartEntry extends BaseTableEntry {


protected String petName = "petName not initialized" ;
protected Integer unitCost = new Integer(1) ;
protected Integer quantity = new Integer(1) ;
protected Integer listPrice = new Integer(1) ;
protected Integer rowStatus = new Integer(1) ;


/**
* Handles the  SNMP  Get Request for petName
*/
  public String  getPetName()
				throws AgentException {
// fill up with necessary processing
	return petName;
  }


/**
* Handles the  SNMP  Set Request for petName
* @param String
*/
  public synchronized void setPetName (String  value)
				 throws AgentException {
// fill up with necessary processing

	petName = value;
  }


/**
* Handles the  SNMP  Get Request for unitCost
*/
  public Integer  getUnitCost()
				throws AgentException {
// fill up with necessary processing
	return unitCost;
  }


/**
* Handles the  SNMP  Set Request for unitCost
* @param Integer
* @throws AgentException on error
*/
  public synchronized void setUnitCost (Integer  value)
				 throws AgentException {
// fill up with necessary processing

	if(value == null)
		throw new AgentException("", CommonUtils.WRONGVALUE);

if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647))))
		throw new AgentException("", CommonUtils.WRONGVALUE);

	unitCost = value;
  }


/**
* Handles the  SNMP  Get Request for quantity
*/
  public Integer  getQuantity()
				throws AgentException {
// fill up with necessary processing
	return quantity;
  }


/**
* Handles the  SNMP  Set Request for quantity
* @param Integer
* @throws AgentException on error
*/
  public synchronized void setQuantity (Integer  value)
				 throws AgentException {
// fill up with necessary processing

	if(value == null)
		throw new AgentException("", CommonUtils.WRONGVALUE);

if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647))))
		throw new AgentException("", CommonUtils.WRONGVALUE);

	quantity = value;
  }


/**
* Handles the  SNMP  Get Request for listPrice
*/
  public Integer  getListPrice()
				throws AgentException {
// fill up with necessary processing
	return listPrice;
  }


/**
* Handles the  SNMP  Set Request for listPrice
* @param Integer
* @throws AgentException on error
*/
  public synchronized void setListPrice (Integer  value)
				 throws AgentException {
// fill up with necessary processing

	if(value == null)
		throw new AgentException("", CommonUtils.WRONGVALUE);

if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647))))
		throw new AgentException("", CommonUtils.WRONGVALUE);

	listPrice = value;
  }


/**
* Handles the  SNMP  Get Request for rowStatus
*/
  public Integer  getRowStatus()
				throws AgentException {
// fill up with necessary processing
	return rowStatus;
  }


/**
* Handles the  SNMP  Set Request for rowStatus
* @param Integer
* @throws AgentException on error
*/
  public synchronized void setRowStatus (Integer  value)
				 throws AgentException {
// fill up with necessary processing

	if(value == null)
		throw new AgentException("", CommonUtils.WRONGVALUE);

	if(!((value.intValue() == 1)||(value.intValue() == 2)||(value.intValue() == 3)||(value.intValue() == 4)||(value.intValue() == 5)||(value.intValue() == 6)))
		throw new AgentException("", CommonUtils.WRONGVALUE);

	rowStatus = value;
  }


	/** This Method is for Setting the Row Status Column
	 *  This will be called from the API
	 */
	public void setrowStatus(Integer value){
		try{
			setRowStatus(value);
		}catch (AgentException ae){
			//ae.printStackTrace();
		}
	}

}
