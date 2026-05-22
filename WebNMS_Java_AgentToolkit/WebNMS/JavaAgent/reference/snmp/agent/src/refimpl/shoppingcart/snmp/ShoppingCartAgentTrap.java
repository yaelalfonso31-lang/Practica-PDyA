/* $Id: ShoppingCartAgentTrap.java,v 1.3 2009/08/26 06:15:41 babji Exp $ */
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

/**
* Agent for MIB module ShoppingCartAgent
* <p>
* This is the main file for trap which includes methods to send traps/notifications.
* <p>
*/

public class ShoppingCartAgentTrap {

	ShoppingCartAgent agentRef = null;
	SnmpTrapService trapListener = null;

	/* User code starts here */
	monitorThreshold trapThread = null;
	/* User code ends here */

	/**
	 * Primary constructor of the Agent
	 */
	public ShoppingCartAgentTrap(ShoppingCartAgent agentRef, SnmpTrapService trapListener){
		this.agentRef = agentRef;
		this.trapListener = trapListener;

		/* User code starts here */
		trapThread = new monitorThreshold();
		/* User code ends here */
	}

	/** This notification is triggered whenever there is a change in null
	 *This notification is for identify the threshold codition of item count
	 @param extraVarbindVector which contains the SnmpVarBind of the state change.
	 */
	 public void sendoutOfStockNotification (Vector extraVarbindVector){
		Vector varbindVector = getTableVarBinds();

		if (extraVarbindVector != null)
		{
			for (int i=0; i < extraVarbindVector.size(); i++)
			{
				varbindVector.addElement(extraVarbindVector.elementAt(i));
			}
		}

		TrapRequestEvent te =  new TrapRequestEvent(this,
				varbindVector,
				TrapRequestEvent.TFTABLE,
				".1.3.6.1.4.1.2162.571.1",
				1);

		te.setTimeTicks(agentRef.getUpTime());
		// setting the trap version to SNMP v1
		trapListener.setVersion(SnmpAPI.SNMP_VERSION_1);

		// setting the manager host to localhost
		trapListener.setManagerHost("localhost");

		// setting the manager port to 8002
		trapListener.setManagerPort(8002);

		if(trapListener != null){
			trapListener.sendTrap(te);
		try{
			agentRef.incrementSnmpOutTraps();
		}catch(Exception ase){}
		}
	}

	 /**
	 *This method is a dummy method to avoid compilation error
	 */
	public Vector getScalarVarBinds() {
		return null;
	}
	 /**
	 *This method will create a varbind for the tabular
	 *variables defined as trap and finally add it to the vector
	 */
	public Vector getTableVarBinds() {
		Vector vect = new Vector();

		SnmpOID petNameOid = null;
		byte petNameType = 4;

		/**
		* Here the user can change the value of petNameRowNum
		* to specify the row, the trap has to be sent.
		* By default the value will be 0(i.e., for the first row)
		*/
		int petNameRowNum = 0;
		ShoppingCartEntry petNameEntry = (ShoppingCartEntry) agentRef.getShoppingCartTable().tModelComplete.getEntryAt(petNameRowNum);

		SnmpOID quantityOid = null;
		byte quantityType = 2;

		/**
		* Here the user can change the value of quantityRowNum
		* to specify the row, the trap has to be sent.
		* By default the value will be 0(i.e., for the first row)
		*/
		int quantityRowNum = 0;
		ShoppingCartEntry quantityEntry = (ShoppingCartEntry) agentRef.getShoppingCartTable().tModelComplete.getEntryAt(quantityRowNum);

		try {
			if (petNameEntry != null)
			{
				petNameOid = new SnmpOID(".1.3.6.1.4.1.2162.571.2.1.3" + new SnmpOID(petNameEntry.getInstanceOID()).toString());
				// Creating the Snmp variable for the given value and type
				SnmpVar petNameVar = SnmpVar.createVariable((petNameEntry.getPetName()).toString(), petNameType);
				// Creating the Snmp varbind for the given oid and Snmp Variable
				SnmpVarBind petNameVarBind = new SnmpVarBind(petNameOid, petNameVar);
				// Finally add the created varbind to the vector
				vect.addElement(petNameVarBind);
			}


			if (quantityEntry != null)
			{
				quantityOid = new SnmpOID(".1.3.6.1.4.1.2162.571.2.1.5" + new SnmpOID(quantityEntry.getInstanceOID()).toString());
				// Creating the Snmp variable for the given value and type
				SnmpVar quantityVar = SnmpVar.createVariable((quantityEntry.getQuantity()).toString(), quantityType);
				// Creating the Snmp varbind for the given oid and Snmp Variable
				SnmpVarBind quantityVarBind = new SnmpVarBind(quantityOid, quantityVar);
				// Finally add the created varbind to the vector
				vect.addElement(quantityVarBind);
			}


		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return vect;

	}

	/* User code starts here */
	class monitorThreshold implements Runnable{

	public void run()
	{

		com.adventnet.agent.application.shoppingcart.ShoppingCart shoppingCart = null;

		com.adventnet.agent.application.shoppingcart.ShoppingItem item = null;


		while(true)
		{

			shoppingCart = ReferenceProvider.getShoppingCart();


			for(int i=0; i<shoppingCart.getTotalItemCount(); i++)
			{
			shoppingCart = ReferenceProvider.getShoppingCart();

			item = shoppingCart.getItemAt(i);

			// For extra checking
			if (item != null)
			{

			// If the quantity exceeds 15 then trap will be sent periodically

			try{
			if(item.getQuantity().intValue() >= 15)
			{


				agentRef.getShoppingCartTable().createAndAddNewShoppingCartEntry(
											item.getPetName(),
											item.getUnitCost(),
											item.getQuantity(),
											item.getListPrice(),
											new Integer(1));


				sendoutOfStockNotification(null);

				agentRef.getShoppingCartTable().tModelComplete.getTableElements().removeAllElements() ;

			}
			}
			catch(Exception e)
			{
				System.out.println("Problem in retriving the data from the application");
			}

			}

			}
			try{
				Thread.sleep(5000);
			}
			catch(Exception e)
			{
				System.out.println("Problem in thread sleep");
			}


		}

	}

	}

	public monitorThreshold getTrapThread()
	{
		return trapThread;
	}

	/* User code ends here */



}
