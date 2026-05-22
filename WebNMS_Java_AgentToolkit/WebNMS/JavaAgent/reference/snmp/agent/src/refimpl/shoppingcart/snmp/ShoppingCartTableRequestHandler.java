/* $Id: ShoppingCartTableRequestHandler.java,v 1.5 2009/08/26 06:15:41 babji Exp $ */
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
* Handles all requests under
* shoppingCartTable group
*/


public class ShoppingCartTableRequestHandler extends BaseTableRequestHandler {


  final static int PETNAME = 3;
  final static int UNITCOST = 4;
  final static int QUANTITY = 5;
  final static int LISTPRICE = 6;
  final static int ROWSTATUS = 7;
  final static int COLUMNCOUNT = 4;



  private final static int []shoppingCartTableOidRep = {1,3,6,1,4,1,2162,571,2,1};


  public static int[]  getShoppingCartTableOidRep(){return shoppingCartTableOidRep;}
  // This is generated to preserve the old API
  public int[]  getOidRep(){return getShoppingCartTableOidRep();}

   // For Atomic SET handling
  private Hashtable virtualEntries = null;
  protected int [] getSubidList(){

		int [] subidList = {3,4,5,6,7};
		return subidList;
  }


  public ShoppingCartTableRequestHandler (ShoppingCartAgent agentRef){
		 tModelComplete =  new AgentTableModel();
		  virtualEntries = new Hashtable();
		 agentName = agentRef;

  }



	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if (mibVarHash==null){
			mibVarHash=new Hashtable();
			mibVarHash.put("PETNAME",new Integer(3));
			mibVarHash.put("UNITCOST",new Integer(4));
			mibVarHash.put("QUANTITY",new Integer(5));
			mibVarHash.put("LISTPRICE",new Integer(6));
			mibVarHash.put("ROWSTATUS",new Integer(7));
		}
		return mibVarHash;
	}



  protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		ShoppingCartEntry entry = null;

		int[] oid =  (int [])varb.getObjectID().toValue();

		utils.debugPrintLow("ShoppingCartTableRequestHandler : processGetRequest ");
		ChangeEvent ce = createChangeEvent(SnmpAPI.GET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		utils.debugPrintLow("ShoppingCartTableRequestHandler : processGetRequest : oid = " + utils.intArrayToString(oid));
		if (oid.length < shoppingCartTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance (pe.getVersion());
		}
		int [] inst = AgentUtil.getInstance(oid,shoppingCartTableOidRep.length + 1);

		/* User code starts here */

		GetDataFromApplication(inst, SnmpAPI.GET_REQ_MSG);

		/* User code ends here */

		entry = (ShoppingCartEntry )tModelComplete.get(inst);

		int req = oid [shoppingCartTableOidRep.length ];
		if (entry == null) {
			if(req == ROWSTATUS)
			{
				if(varb.getVariable().getType() == SnmpAPI.INTEGER)
					//this takes care of deleting the created entry when rollbacked.
					varb.setVariable(new SnmpInt(6));
			}
			utils.debugPrintLow("ShoppingCartTableRequestHandler : processGetRequest : Throwing NoSuchInstance -> entry is null");
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		}

		else
		{
			if(req == ROWSTATUS)
			{
				SnmpVar var = varb.getVariable();
				if(var.getType() == SnmpAPI.INTEGER &&
							((Integer)var.getVarObject()).intValue() == DESTROY)
				{
					//this takes care of deleting the created entry when rollbacked.
					varb.setVariable(new SnmpInt(VIRTUAL));
					return;
				}
			}
		}
		processGetRequest(varb,req,pe,entry);
		// Set the instance
		SnmpOID oid1 = 	AgentUtil.getColumnarOid(shoppingCartTableOidRep,req,inst);
		varb.setObjectID(oid1);

  }

  protected void processGetRequest (SnmpVarBind varb,
				int req,
				VarBindRequestEvent pe, ShoppingCartEntry entry)
				throws AgentSnmpException{


	try{
		Object toReturn = null;
		if (entry == null) {
			utils.debugPrintLow("ShoppingCartTableRequestHandler : processGetRequest : Throwing NoSuchInstance -> entry is null");
			AgentUtil.throwNoSuchInstance (pe.getVersion());
		}
		if(!checkForRowStatus(entry))
		{
			if(req != ROWSTATUS)
			{
				if(pe.getVarBindList().size() > 1)
				{
					varb.setVariable(new SnmpNull());
					SnmpOID oid1
							= AgentUtil.getColumnarOid(shoppingCartTableOidRep,req,entry.getInstanceOID());
					varb.setObjectID(oid1);
					return;
				}
				else
					AgentUtil.throwNoAccess (pe.getVersion());
			}
		}

		utils.debugPrintLow("ShoppingCartTableRequestHandler : processGetRequest : req = " + req);
		switch(req){
		case PETNAME:
			toReturn = entry.getPetName();
			if (toReturn == null){
				AgentUtil.throwNoSuchInstance (pe.getVersion());
			}
			// Generating for other TC
			SnmpString  var0 =  new SnmpString  ((String )toReturn);
			varb.setVariable(var0);

			break;
		case UNITCOST:
			toReturn = entry.getUnitCost();
			if (toReturn == null){
				AgentUtil.throwNoSuchInstance (pe.getVersion());
			}
			SnmpInt  var1 =  new SnmpInt (((Integer  )toReturn).intValue());
			varb.setVariable(var1);

			break;
		case QUANTITY:
			toReturn = entry.getQuantity();
			if (toReturn == null){
				AgentUtil.throwNoSuchInstance (pe.getVersion());
			}
			SnmpInt  var2 =  new SnmpInt (((Integer  )toReturn).intValue());
			varb.setVariable(var2);

			break;
		case LISTPRICE:
			toReturn = entry.getListPrice();
			if (toReturn == null){
				AgentUtil.throwNoSuchInstance (pe.getVersion());
			}
			SnmpInt  var3 =  new SnmpInt (((Integer  )toReturn).intValue());
			varb.setVariable(var3);

			break;
		case ROWSTATUS:
			toReturn = entry.getRowStatus();
			if (toReturn == null){
				AgentUtil.throwNoSuchInstance (pe.getVersion());
			}
			SnmpInt  var4 =  new SnmpInt (((Integer  )toReturn).intValue());
			varb.setVariable(var4);

			break;
		default:
			utils.debugPrintLow("ShoppingCartTableRequestHandler : processGetRequest : Throwing NoSuchInstance -> default ");
			AgentUtil.throwNoSuchInstance(pe.getVersion());
		} //end of switch
	}catch(Exception exp){
		if(exp instanceof AgentException){
			AgentException ae = (AgentException )exp;
			AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(), ae);
			utils.handleError(ase);
			throw ase;
		}
		else if(exp instanceof AgentSnmpException){
			utils.handleError((AgentSnmpException )exp);
			throw ((AgentSnmpException )exp);
		}
		utils.handleError(exp);
		AgentUtil.throwNoSuchInstance(pe.getVersion());
	}
	SnmpOID oid1
			= AgentUtil.getColumnarOid(shoppingCartTableOidRep,req,entry.getInstanceOID());
	varb.setObjectID(oid1);


  }


  protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		 if( varb == pe.getVarBindList().elementAt(0))
			entryToAdd = null;

		ShoppingCartEntry entry = null;

		int[] oid =  (int [])varb.getObjectID().toValue();

		// For adding trap varbinds ...
		Vector varbindVector = new Vector();

		utils.debugPrintLow("ShoppingCartTableRequestHandler : processSetRequest ");
		ChangeEvent ce = createChangeEvent(SnmpAPI.SET_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		utils.debugPrintLow("ShoppingCartTableRequestHandler : processSetRequest : oid = " + utils.intArrayToString(oid));
		if (oid.length < shoppingCartTableOidRep.length + 2){
			AgentUtil.throwNoSuchInstance (pe.getVersion());
		}
		int [] inst = AgentUtil.getInstance(oid,shoppingCartTableOidRep.length + 1);

		/* User code starts here */

		GetDataFromApplication(inst, SnmpAPI.SET_REQ_MSG);

		/* User code ends here */

		entry = (ShoppingCartEntry )tModelComplete.get(inst);

		boolean newEntry = false;
		try{
			SnmpVar var =  varb.getVariable();

			SnmpVar[] indexVar = new SnmpVar[1];
			byte[] type = {
				SnmpAPI.STRING
			};

			// Resolving the Index
			indexVar = AgentUtil.resolveIndex(inst,type);
			if(indexVar == null){
				utils.debugPrintLow("ShoppingCartTableRequestHandler : processSetRequest : Throwing WrongValue -> indexVar is null");
				AgentUtil.throwWrongValue (pe.getVersion());

			}
			int req = node.getSubId();
			utils.debugPrintLow("ShoppingCartTableRequestHandler : processSetRequest : req = " + req);
			switch(req){
			case PETNAME:
				utils.debugPrintLow("ShoppingCartTableRequestHandler : processSetRequest : Throwing NoAccess -> No Access for variable");
				AgentUtil.throwReadOnly(pe.getVersion());
				break;
			case UNITCOST:
				// Check for the proper instance

				AgentUtil.throwNotWritable(pe.getVersion());

				break;
			case QUANTITY:
				// Check for the proper instance
				if(!(var instanceof SnmpInt ))
					AgentUtil.throwWrongType(pe.getVersion());

				Integer  quantityStr = (Integer )var.getVarObject();
				if (entry == null){
					if (entryToAdd == null){
						if(pe.getVarBindList().size() > 1){
							utils.debugPrintLow("ShoppingCartTableRequestHandler : processSetRequest : Creating New entry -> MultiVar request");
							entryToAdd = agentName.getShoppingCartEntryInstance();

						}
						else{
						utils.debugPrintLow("ShoppingCartTableRequestHandler : processSetRequest : Throwing NoSuchInstance -> Single varbind request");
							AgentUtil.throwNoCreation(pe.getVersion());
						}
					}

					entryToAdd.setAgentRef(agentName);
					entryToAdd.setInstanceOID(inst);
					entryToAdd.setCount(COLUMNCOUNT);
					entryToAdd.setQuantity(quantityStr);
				}

				else{
					if(checkForRowStatus(entry))
						entry.setQuantity(quantityStr);
					else
					{
						changeToNotInService(entry,entry.getQuantity());
						entry.setQuantity(quantityStr);
					}
				}
				break;
			case LISTPRICE:

				AgentUtil.throwNotWritable(pe.getVersion());

				break;
			case ROWSTATUS:
				SnmpInt varInt = (SnmpInt) var;
				int nRowStatus = varInt.intValue();

				if (entry == null && entryToAdd == null){
					entryToAdd = agentName.getShoppingCartEntryInstance();
				}

				RowStatusHandlerInterface rowEntry = (RowStatusHandlerInterface )entry;
				RowStatusHandlerInterface rowEntryToAdd = (RowStatusHandlerInterface )entryToAdd;
				boolean forGoAndWait = AgentUtil.validateAndSetRowStatus(var,
																	pe,
																	virtualEntries,
																	rowEntry,
																	rowEntryToAdd,
																	inst,
																	tModelComplete,
																	COLUMNCOUNT,
																	agentName,
																	"ShoppingCartTableRequestHandler");

				if (forGoAndWait){
					if (entry == null){
						entry = entryToAdd;					}

					// Setting the Index Column
					entry.setPetName((String )indexVar[0].getVarObject());

				if (nRowStatus == CREATE_AND_WAIT){
					changeToNotInService( entry,entry.getRowStatus());
				}
			}
				break;
			default:
				utils.debugPrintLow("ShoppingCartTableRequestHandler : processSetRequest : Throwing NoSuchInstance -> default");
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			} //end of switch
		}catch(Exception exp){
			if(newEntry)
				remove(entry);
			if(exp instanceof AgentException){
				AgentException ae = (AgentException )exp;
			AgentSnmpException ase = AgentUtil.convertToAgentSnmpException(pe.getVersion(), ae);
				utils.handleError(ase);
				throw ase;
			}
			else if(exp instanceof AgentSnmpException){
				utils.handleError((AgentSnmpException )exp);
				throw ((AgentSnmpException )exp);
			}
			utils.handleError(exp);
			AgentUtil.throwGenErr();
		}

		/* User code starts here */
		if (UpdateApplication() == false)
		{
			AgentUtil.throwGenErr();
		}
		/* User code ends here */

  }

  protected void processGetNextRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{
		utils.debugPrintLow("ShoppingCartTableRequestHandler : processGetNextRequest ");
		ShoppingCartEntry entry = null;

		int[] oid =  (int [])varb.getObjectID().toValue();

		ChangeEvent ce = createChangeEvent(SnmpAPI.GETNEXT_REQ_MSG, node.getSubId(), varb, oid);
		// Change event will be fired for those who implements ChangeListener
		fireChangeEvent(ce);

		utils.debugPrintLow("ShoppingCartTableRequestHandler : processGetNextRequest : oid = " + utils.intArrayToString(oid));
		Object toReturn =  null;
		int [] inst = null;

		if (oid.length < shoppingCartTableOidRep.length + 2){
				// Get the first Entry.

				/* User code starts here */

				GetDataFromApplication(null, SnmpAPI.GETNEXT_REQ_MSG);

				/* User code ends here */

			entry = (ShoppingCartEntry )tModelComplete.getFirstEntry();
		}else {
			inst = (int [])AgentUtil.getInstance(oid,shoppingCartTableOidRep.length + 1);

				/* User code starts here */

				GetDataFromApplication(inst, SnmpAPI.GETNEXT_REQ_MSG);

				/* User code ends here */

			entry = (ShoppingCartEntry )tModelComplete.getNext(inst);

		}

		while (entry != null){
			utils.debugPrintLow("ShoppingCartTableRequestHandler : processGetNextRequest : entry is not null");
			try{
				processGetRequest(varb,node.getSubId(), pe, entry);
				return;
			}
			catch (AgentSnmpException  ae){
				if(pe.getVarBindList().size() > 1){
					utils.handleWarning(ae);
					utils.debugPrintLow("ShoppingCartTableRequestHandler : processGetNextRequest : Throwing Exception -> MultiVar");
					throw ae;
				}
				entry = (ShoppingCartEntry )tModelComplete.getNextEntry (entry);
			}
		}// end while
		if (entry == null){
		utils.debugPrintLow("ShoppingCartTableRequestHandler : processGetNextRequest : Throwing NoNextObject -> Entry is null");
			AgentUtil.throwNoNextObject();
		}// end if (entry == null)

		//tModelComplete.getTableElements().removeAllElements() ;
  }


  boolean checkForRowStatus(ShoppingCartEntry entry)
			throws AgentException {

		if(entry.getRowStatus().intValue() == ACTIVE)
			return true;
		else
			return false;
  }

  private ShoppingCartEntry entryToAdd = null;

  private static final int ACTIVE = 1;
  private static final int NOT_IN_SERVICE = 2;
  private static final int NOT_READY = 3;
  private static final int CREATE_AND_GO = 4;
  private static final int CREATE_AND_WAIT = 5;
  private static final int DESTROY = 6;
  private static final int VIRTUAL = 7;



  private void changeToNotInService(ShoppingCartEntry ent,Object obj)
					throws AgentException{

		if(obj == null)
			ent.decrementCount();

		if(ent.getCount() == 0)
			ent.setRowStatus(new Integer(NOT_IN_SERVICE));
		else
			ent.setRowStatus(new Integer(NOT_READY));

  }

  private void remove (ShoppingCartEntry entry)
				throws AgentSnmpException{

		tModelComplete.deleteRow(entry);
  }

  private void addRow (ShoppingCartEntry entry)
				throws AgentSnmpException{

		tModelComplete.addRow (entry);
  }



	/* The Method is to Add a New Row in the Table,
	   with out giving the instance.*/
	public boolean createAndAddNewShoppingCartEntry(
											String valueForPetName,
											Integer valueForUnitCost,
											Integer valueForQuantity,
											Integer valueForListPrice,
											Integer valueForRowStatus) {
		String instString = createInstanceForShoppingCartEntry(
											valueForPetName);
		return createAndAddShoppingCartEntry(instString,
 											valueForPetName,
 											valueForUnitCost,
 											valueForQuantity,
 											valueForListPrice,
 											valueForRowStatus);
	}

	/* The Method is to create the Instance OID for the Table.*/
	public String createInstanceForShoppingCartEntry(
											String valueForPetName) {
		int [] inst = null;
		int [] ins = null;
		ins = null;
		ins = utils.stringToIntegerArray(valueForPetName);
		ins = utils.addIntArrays(new int[]{ins.length}, ins);
		inst = utils.addIntArrays(inst, ins);
		return utils.intArrayToString((int[])inst);
	}

	/* The Method is to Add a New Row in the Table,
	   By giving the instance.*/
	public boolean createAndAddShoppingCartEntry(String instString,
											String valueForPetName,
											Integer valueForUnitCost,
											Integer valueForQuantity,
											Integer valueForListPrice,
											Integer valueForRowStatus) {
		int[] inst = utils.stringToIntArray(instString);
		if (tModelComplete.tableGet(inst) != null)
			return false;
		Vector tableVector = super.getTableVector();
		ShoppingCartEntry entry = agentName.getShoppingCartEntryInstance();
		try{
			entry.setInstanceOID(inst);
			entry.setPetName(valueForPetName);
			entry.setUnitCost(valueForUnitCost);
			entry.setQuantity(valueForQuantity);
			entry.setListPrice(valueForListPrice);
			entry.setRowStatus(valueForRowStatus);
			tableVector.addElement(entry);
			utils.sort(tableVector);
		}
		catch (Exception ee) {
			ee.printStackTrace();
		}
		return true;
	}

	/* User code starts here */

	public void GetDataFromApplication(int[] inst, byte commandType)
	{
		com.adventnet.agent.application.shoppingcart.ShoppingCart shoppingCart = ReferenceProvider.getShoppingCart();

		com.adventnet.agent.application.shoppingcart.ShoppingItem item = null;

		tModelComplete.getTableElements().removeAllElements() ;

		for(int i=0; ;i++){
			item = shoppingCart.getItemAt(i);

			if (item == null)
			{
				return;
			}
			else
			{
				createAndAddNewShoppingCartEntry(item.getPetName(),item.getUnitCost(),
						item.getQuantity(),
						item.getListPrice(),
						new Integer(ACTIVE));
			}
		}

	}

	public boolean UpdateApplication()
	{

		com.adventnet.agent.application.shoppingcart.ShoppingCart shoppingCart = ReferenceProvider.getShoppingCart();

		ShoppingCartEntry entry = null;

		for (int i = 0; i<tModelComplete.size(); i++)
		{
			entry = (ShoppingCartEntry)tModelComplete.getEntryAt(i);

			try{
				if (shoppingCart.updateItem(entry.getPetName(),entry.getQuantity()) == false)
				{
					try{
					shoppingCart.addItem(entry.getPetName(),entry.getQuantity());
					}
					catch(Exception e)
					{
						System.out.println("Exception while updating the application.");
						return false;
					}

				}
			}
			catch(Exception e)
			{
				System.out.println("Exception while updating the application.");
			}
		}

		return true;
	}

	/* User code ends here */

}
