/* $Id: ShoppingCartSummaryInstrument.java,v 1.3 2009/08/26 06:15:41 babji Exp $ */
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

public class ShoppingCartSummaryInstrument {

protected Integer totalItemCount = new Integer(1) ;
protected Integer totalPrice = new Integer(1) ;




/** 
* Handles the  SNMP  Get Request for totalItemCount
*/ 
  public Integer  getTotalItemCount() 
				 throws AgentException {
// Fill up the stub with required processing 
		/* User code starts here */
        com.adventnet.agent.application.shoppingcart.ShoppingCart shoppingCart =ReferenceProvider.getShoppingCart();
        if(shoppingCart == null)
            throw new AgentException("null reference got", CommonUtils.GENERR);

         totalItemCount = new java.lang.Integer (shoppingCart.getTotalItemCount());

        /* User code ends here */
	

	return totalItemCount;
  }


/** 
* Handles the  SNMP  Set Request for totalItemCount
* @param Integer 
*/ 
  public synchronized void setTotalItemCount (Integer  value) {
// Fill up the stub with required processing 

	totalItemCount = value;
  }


/** 
* Handles the  SNMP  Get Request for totalPrice
*/ 
  public Integer  getTotalPrice() 
				 throws AgentException {
// Fill up the stub with required processing 

	/* User code starts here */

	com.adventnet.agent.application.shoppingcart.ShoppingCart shoppingCart = ReferenceProvider.getShoppingCart();

	if(shoppingCart == null)
		throw new AgentException("null reference got", CommonUtils.GENERR);

	totalPrice =  new java.lang.Integer (shoppingCart.getTotalPrice());

	/* User code ends here */ 

	return totalPrice;
  }


/** 
* Handles the  SNMP  Set Request for totalPrice
* @param Integer 
*/ 
  public synchronized void setTotalPrice (Integer  value) {
// Fill up the stub with required processing 

	totalPrice = value;
  }


}
