/* $Id: ShoppingCartSummaryRequestHandler.java,v 1.3 2009/08/26 06:15:41 babji Exp $ */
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
* shoppingCartSummary group
*/ 


public class ShoppingCartSummaryRequestHandler extends SimpleRequestHandler {


  final static int TOTALITEMCOUNT = 1;
  final static int TOTALPRICE = 2;


  private final static int []shoppingCartSummaryOidRep = {1,3,6,1,4,1,2162,571,3};


  public static int[]  getShoppingCartSummaryOidRep(){return shoppingCartSummaryOidRep;}
  // This is generated to preserve the old API
  public int[]  getOidRep(){return getShoppingCartSummaryOidRep();}

  public ShoppingCartAgent agentName;


   // For Atomic SET handling
  private static final int REMOVE_ENTRY = -1;
  Hashtable atomicTable = null;

  protected int [] getSubidList(){

		int [] subidList = {1,2};
		return subidList;
  }


  ShoppingCartSummaryInstrument instrument = null;
  public void setShoppingCartSummaryInstrument(ShoppingCartSummaryInstrument instrument){
		this.instrument = instrument;
  }

  public ShoppingCartSummaryRequestHandler(ShoppingCartAgent agentRef){
		 agentName = agentRef;
  }



		
	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if (mibVarHash==null){
			mibVarHash=new Hashtable();
			mibVarHash.put("TOTALITEMCOUNT",new Integer(1));
			mibVarHash.put("TOTALPRICE",new Integer(2));
		}
		return mibVarHash;
	}



  protected void processGetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		try{
			// This means that the node is outside the perview of the
			// mibs loaded 
			if (node == null) AgentUtil.throwNoSuchInstance(pe.getVersion());
			int[] oid =  (int [])varb.getObjectID().toValue();

			if (oid.length != shoppingCartSummaryOidRep.length + 2){
				AgentUtil.throwNoSuchInstance (pe.getVersion());
			}

			int [] inst = (int [])AgentUtil.getInstance(oid,shoppingCartSummaryOidRep.length);
			if (inst [1] != 0)
				AgentUtil.throwNoSuchInstance (pe.getVersion());

			Object toReturn  = null;
			switch(node.getSubId()){
			case TOTALITEMCOUNT:	  
				toReturn = instrument.getTotalItemCount();
				if (toReturn == null){
					AgentUtil.throwNoSuchInstance (pe.getVersion());
				}
				SnmpInt  var0 =  new SnmpInt (((Integer  )toReturn).intValue());
				varb.setVariable(var0);
				break;
			case TOTALPRICE:	  
				toReturn = instrument.getTotalPrice();
				if (toReturn == null){
					AgentUtil.throwNoSuchInstance (pe.getVersion());
				}
				SnmpInt  var1 =  new SnmpInt (((Integer  )toReturn).intValue());
				varb.setVariable(var1);
				break;
			default:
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
		}
		varb.setObjectID(AgentUtil.getScalarSnmpOID (shoppingCartSummaryOidRep, node.getSubId()));
  }


  protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		try{
			// This means that the node is outside the perview of the
			// mibs loaded 
			if (node == null) AgentUtil.throwNoSuchInstance(pe.getVersion());
			int[] oid =  (int [])varb.getObjectID().toValue();

			if (oid.length != shoppingCartSummaryOidRep.length + 2){
				AgentUtil.throwNoSuchInstance (pe.getVersion());
			}

			int [] inst = (int [])AgentUtil.getInstance(oid,shoppingCartSummaryOidRep.length);
			if (inst [1] != 0)
				AgentUtil.throwNoSuchInstance (pe.getVersion());

			// For adding trap varbinds ...
			Vector varbindVector = new Vector();

			SnmpVar var =  varb.getVariable();
			switch(node.getSubId()){
			case TOTALITEMCOUNT:	  
				AgentUtil.throwReadOnly(pe.getVersion());
				break;
			case TOTALPRICE:	  
				AgentUtil.throwReadOnly(pe.getVersion());
				break;
			default:
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}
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
		}
  }


  protected void processGetNextRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

	try{
		if (node == null)  AgentUtil.throwNoNextObject();
		Object toReturn = null;

		int[] oid =  (int [])varb.getObjectID().toValue();
		if (oid.length >= shoppingCartSummaryOidRep.length + 2 ){
			// Get the next Node in the Sub Tree
			AgentUtil.throwNoNextObject();
		}

		node = node.getNearestLeafCell(oid);


			switch(node.getSubId()){
			case TOTALITEMCOUNT:	  
				toReturn = instrument.getTotalItemCount();
				if (toReturn == null){
					AgentUtil.throwNoNextObject ();
				}
				SnmpInt  var0 =  new SnmpInt (((Integer  )toReturn).intValue());
				varb.setVariable(var0);

				break;
			case TOTALPRICE:	  
				toReturn = instrument.getTotalPrice();
				if (toReturn == null){
					AgentUtil.throwNoNextObject ();
				}
				SnmpInt  var1 =  new SnmpInt (((Integer  )toReturn).intValue());
				varb.setVariable(var1);

				break;
			default:
				AgentUtil.throwNoNextObject();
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
		}
		varb.setObjectID(AgentUtil.getScalarSnmpOID (shoppingCartSummaryOidRep, node.getSubId()));
  }


}
