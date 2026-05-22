/* $Id: SnmpRequestHandler.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
package examples.snmp.proxy;

// SNMP API Imports
import com.adventnet.snmp.snmp2.SnmpVar;
import com.adventnet.snmp.snmp2.SnmpVarBind;
import com.adventnet.snmp.snmp2.SnmpCounter;
import com.adventnet.snmp.snmp2.SnmpInt;

// SNMP Agent API Imports
import com.adventnet.snmp.snmp2.agent.AgentNode;
import com.adventnet.snmp.snmp2.agent.AgentSnmpException;
import com.adventnet.snmp.snmp2.agent.AgentUtil;
import com.adventnet.snmp.snmp2.agent.SimpleRequestHandler;
import com.adventnet.snmp.snmp2.agent.VarBindRequestEvent;

// Agent Utility API Imports
import com.adventnet.utils.agent.utils;
import com.adventnet.utilities.common.AgentException;

// Java Imports
import java.util.Hashtable;
import java.util.Vector;


/** 
 * Handles all requests under
 * snmp group
 */ 

public class SnmpRequestHandler extends SimpleRequestHandler{

	final static int SNMPINPKTS = 1;
	final static int SNMPOUTPKTS = 2;
	final static int SNMPINBADVERSIONS = 3;
	final static int SNMPINBADCOMMUNITYNAMES = 4;
	final static int SNMPINBADCOMMUNITYUSES = 5;
	final static int SNMPINASNPARSEERRS = 6;
	final static int SNMPINTOOBIGS = 8;
	final static int SNMPINNOSUCHNAMES = 9;
	final static int SNMPINBADVALUES = 10;
	final static int SNMPINREADONLYS = 11;
	final static int SNMPINGENERRS = 12;
	final static int SNMPINTOTALREQVARS = 13;
	final static int SNMPINTOTALSETVARS = 14;
	final static int SNMPINGETREQUESTS = 15;
	final static int SNMPINGETNEXTS = 16;
	final static int SNMPINSETREQUESTS = 17;
	final static int SNMPINGETRESPONSES = 18;
	final static int SNMPINTRAPS = 19;
	final static int SNMPOUTTOOBIGS = 20;
	final static int SNMPOUTNOSUCHNAMES = 21;
	final static int SNMPOUTBADVALUES = 22;
	final static int SNMPOUTGENERRS = 24;
	final static int SNMPOUTGETREQUESTS = 25;
	final static int SNMPOUTGETNEXTS = 26;
	final static int SNMPOUTSETREQUESTS = 27;
	final static int SNMPOUTGETRESPONSES = 28;
	final static int SNMPOUTTRAPS = 29;
	final static int SNMPENABLEAUTHENTRAPS = 30;

	private final static int[]snmpOidRep = {1,3,6,1,2,1,11};

	public static int[] getSnmpOidRep(){
		return snmpOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getSnmpOidRep();
	}
	public SubAgent agentName;

	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){
		int[] subidList = {1,2,3,4,5,6,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,24,25,26,27,28,29,30};
		return subidList;
	}

	SnmpInstrument instrument = null;

	public void setSnmpInstrument(SnmpInstrument instrument){
		this.instrument = instrument;
	}
	public SnmpRequestHandler(SubAgent agentRef){

		 agentName = agentRef;
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("SNMPINPKTS",new Integer(1));
			mibVarHash.put("SNMPOUTPKTS",new Integer(2));
			mibVarHash.put("SNMPINBADVERSIONS",new Integer(3));
			mibVarHash.put("SNMPINBADCOMMUNITYNAMES",new Integer(4));
			mibVarHash.put("SNMPINBADCOMMUNITYUSES",new Integer(5));
			mibVarHash.put("SNMPINASNPARSEERRS",new Integer(6));
			mibVarHash.put("SNMPINTOOBIGS",new Integer(8));
			mibVarHash.put("SNMPINNOSUCHNAMES",new Integer(9));
			mibVarHash.put("SNMPINBADVALUES",new Integer(10));
			mibVarHash.put("SNMPINREADONLYS",new Integer(11));
			mibVarHash.put("SNMPINGENERRS",new Integer(12));
			mibVarHash.put("SNMPINTOTALREQVARS",new Integer(13));
			mibVarHash.put("SNMPINTOTALSETVARS",new Integer(14));
			mibVarHash.put("SNMPINGETREQUESTS",new Integer(15));
			mibVarHash.put("SNMPINGETNEXTS",new Integer(16));
			mibVarHash.put("SNMPINSETREQUESTS",new Integer(17));
			mibVarHash.put("SNMPINGETRESPONSES",new Integer(18));
			mibVarHash.put("SNMPINTRAPS",new Integer(19));
			mibVarHash.put("SNMPOUTTOOBIGS",new Integer(20));
			mibVarHash.put("SNMPOUTNOSUCHNAMES",new Integer(21));
			mibVarHash.put("SNMPOUTBADVALUES",new Integer(22));
			mibVarHash.put("SNMPOUTGENERRS",new Integer(24));
			mibVarHash.put("SNMPOUTGETREQUESTS",new Integer(25));
			mibVarHash.put("SNMPOUTGETNEXTS",new Integer(26));
			mibVarHash.put("SNMPOUTSETREQUESTS",new Integer(27));
			mibVarHash.put("SNMPOUTGETRESPONSES",new Integer(28));
			mibVarHash.put("SNMPOUTTRAPS",new Integer(29));
			mibVarHash.put("SNMPENABLEAUTHENTRAPS",new Integer(30));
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
			if(node == null){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}
			int[] oid =  (int[] )varb.getObjectID().toValue();

			if(oid.length != snmpOidRep.length + 2){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,snmpOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			Object toReturn  = null;
			switch(node.getSubId()){
				case SNMPINPKTS:	  
					toReturn = instrument.getSnmpInPkts();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var0 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var0);
					break;

				case SNMPOUTPKTS:	  
					toReturn = instrument.getSnmpOutPkts();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var1 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var1);
					break;

				case SNMPINBADVERSIONS:	  
					toReturn = instrument.getSnmpInBadVersions();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var2 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var2);
					break;

				case SNMPINBADCOMMUNITYNAMES:	  
					toReturn = instrument.getSnmpInBadCommunityNames();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var3 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var3);
					break;

				case SNMPINBADCOMMUNITYUSES:	  
					toReturn = instrument.getSnmpInBadCommunityUses();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var4 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var4);
					break;

				case SNMPINASNPARSEERRS:	  
					toReturn = instrument.getSnmpInASNParseErrs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var5 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var5);
					break;

				case SNMPINTOOBIGS:	  
					toReturn = instrument.getSnmpInTooBigs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var6 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var6);
					break;

				case SNMPINNOSUCHNAMES:	  
					toReturn = instrument.getSnmpInNoSuchNames();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var7 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var7);
					break;

				case SNMPINBADVALUES:	  
					toReturn = instrument.getSnmpInBadValues();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var8 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var8);
					break;

				case SNMPINREADONLYS:	  
					toReturn = instrument.getSnmpInReadOnlys();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var9 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var9);
					break;

				case SNMPINGENERRS:	  
					toReturn = instrument.getSnmpInGenErrs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var10 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var10);
					break;

				case SNMPINTOTALREQVARS:	  
					toReturn = instrument.getSnmpInTotalReqVars();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var11 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var11);
					break;

				case SNMPINTOTALSETVARS:	  
					toReturn = instrument.getSnmpInTotalSetVars();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var12 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var12);
					break;

				case SNMPINGETREQUESTS:	  
					toReturn = instrument.getSnmpInGetRequests();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var13 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var13);
					break;

				case SNMPINGETNEXTS:	  
					toReturn = instrument.getSnmpInGetNexts();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var14 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var14);
					break;

				case SNMPINSETREQUESTS:	  
					toReturn = instrument.getSnmpInSetRequests();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var15 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var15);
					break;

				case SNMPINGETRESPONSES:	  
					toReturn = instrument.getSnmpInGetResponses();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var16 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var16);
					break;

				case SNMPINTRAPS:	  
					toReturn = instrument.getSnmpInTraps();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var17 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var17);
					break;

				case SNMPOUTTOOBIGS:	  
					toReturn = instrument.getSnmpOutTooBigs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var18 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var18);
					break;

				case SNMPOUTNOSUCHNAMES:	  
					toReturn = instrument.getSnmpOutNoSuchNames();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var19 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var19);
					break;

				case SNMPOUTBADVALUES:	  
					toReturn = instrument.getSnmpOutBadValues();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var20 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var20);
					break;

				case SNMPOUTGENERRS:	  
					toReturn = instrument.getSnmpOutGenErrs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var21 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var21);
					break;

				case SNMPOUTGETREQUESTS:	  
					toReturn = instrument.getSnmpOutGetRequests();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var22 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var22);
					break;

				case SNMPOUTGETNEXTS:	  
					toReturn = instrument.getSnmpOutGetNexts();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var23 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var23);
					break;

				case SNMPOUTSETREQUESTS:	  
					toReturn = instrument.getSnmpOutSetRequests();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var24 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var24);
					break;

				case SNMPOUTGETRESPONSES:	  
					toReturn = instrument.getSnmpOutGetResponses();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var25 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var25);
					break;

				case SNMPOUTTRAPS:	  
					toReturn = instrument.getSnmpOutTraps();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var26 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var26);
					break;

				case SNMPENABLEAUTHENTRAPS:	  
					toReturn = instrument.getSnmpEnableAuthenTraps();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var27 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var27);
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
				throw((AgentSnmpException )exp);
			}
			utils.handleError(exp);
		}
		varb.setObjectID(AgentUtil.getScalarSnmpOID(snmpOidRep, node.getSubId()));
	}

	protected void processSetRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		try{
			// This means that the node is outside the perview of the
			// mibs loaded 
			if(node == null){
				AgentUtil.throwNoCreation(pe.getVersion());
			}
			int[] oid =  (int[] )varb.getObjectID().toValue();

			if(oid.length != snmpOidRep.length + 2){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,snmpOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			// For adding trap varbinds ...
			Vector varbindVector = new Vector();

			SnmpVar var =  varb.getVariable();
			switch(node.getSubId()){
				case SNMPINPKTS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPOUTPKTS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINBADVERSIONS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINBADCOMMUNITYNAMES:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINBADCOMMUNITYUSES:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINASNPARSEERRS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINTOOBIGS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINNOSUCHNAMES:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINBADVALUES:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINREADONLYS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINGENERRS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINTOTALREQVARS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINTOTALSETVARS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINGETREQUESTS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINGETNEXTS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINSETREQUESTS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINGETRESPONSES:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPINTRAPS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPOUTTOOBIGS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPOUTNOSUCHNAMES:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPOUTBADVALUES:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPOUTGENERRS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPOUTGETREQUESTS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPOUTGETNEXTS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPOUTSETREQUESTS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPOUTGETRESPONSES:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPOUTTRAPS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case SNMPENABLEAUTHENTRAPS:	  
					// Check for the proper instance
					if(!(var instanceof SnmpInt )){
						AgentUtil.throwWrongType(pe.getVersion());
					}
					Integer snmpEnableAuthenTrapsStr = (Integer )var.getVarObject();
					instrument.setSnmpEnableAuthenTraps(snmpEnableAuthenTrapsStr);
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
				throw((AgentSnmpException )exp);
			}
			utils.handleError(exp);
		}
	}

	protected void processGetNextRequest(SnmpVarBind varb,
					 AgentNode node,
					 VarBindRequestEvent pe)
					 throws AgentSnmpException{

		try{
			if(node == null){
				AgentUtil.throwNoNextObject();
			}
			Object toReturn = null;

			int[] oid = (int[] )varb.getObjectID().toValue();
			if(oid.length >= snmpOidRep.length + 2 ){
				// Get the next Node in the Sub Tree
				AgentUtil.throwNoNextObject();
			}

			node = node.getNearestLeafCell(oid);


			switch(node.getSubId()){
				case SNMPINPKTS:	  
					toReturn = instrument.getSnmpInPkts();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var0 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var0);
					break;

				case SNMPOUTPKTS:	  
					toReturn = instrument.getSnmpOutPkts();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var1 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var1);
					break;

				case SNMPINBADVERSIONS:	  
					toReturn = instrument.getSnmpInBadVersions();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var2 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var2);
					break;

				case SNMPINBADCOMMUNITYNAMES:	  
					toReturn = instrument.getSnmpInBadCommunityNames();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var3 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var3);
					break;

				case SNMPINBADCOMMUNITYUSES:	  
					toReturn = instrument.getSnmpInBadCommunityUses();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var4 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var4);
					break;

				case SNMPINASNPARSEERRS:	  
					toReturn = instrument.getSnmpInASNParseErrs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var5 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var5);
					break;

				case SNMPINTOOBIGS:	  
					toReturn = instrument.getSnmpInTooBigs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var6 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var6);
					break;

				case SNMPINNOSUCHNAMES:	  
					toReturn = instrument.getSnmpInNoSuchNames();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var7 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var7);
					break;

				case SNMPINBADVALUES:	  
					toReturn = instrument.getSnmpInBadValues();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var8 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var8);
					break;

				case SNMPINREADONLYS:	  
					toReturn = instrument.getSnmpInReadOnlys();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var9 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var9);
					break;

				case SNMPINGENERRS:	  
					toReturn = instrument.getSnmpInGenErrs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var10 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var10);
					break;

				case SNMPINTOTALREQVARS:	  
					toReturn = instrument.getSnmpInTotalReqVars();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var11 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var11);
					break;

				case SNMPINTOTALSETVARS:	  
					toReturn = instrument.getSnmpInTotalSetVars();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var12 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var12);
					break;

				case SNMPINGETREQUESTS:	  
					toReturn = instrument.getSnmpInGetRequests();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var13 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var13);
					break;

				case SNMPINGETNEXTS:	  
					toReturn = instrument.getSnmpInGetNexts();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var14 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var14);
					break;

				case SNMPINSETREQUESTS:	  
					toReturn = instrument.getSnmpInSetRequests();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var15 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var15);
					break;

				case SNMPINGETRESPONSES:	  
					toReturn = instrument.getSnmpInGetResponses();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var16 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var16);
					break;

				case SNMPINTRAPS:	  
					toReturn = instrument.getSnmpInTraps();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var17 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var17);
					break;

				case SNMPOUTTOOBIGS:	  
					toReturn = instrument.getSnmpOutTooBigs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var18 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var18);
					break;

				case SNMPOUTNOSUCHNAMES:	  
					toReturn = instrument.getSnmpOutNoSuchNames();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var19 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var19);
					break;

				case SNMPOUTBADVALUES:	  
					toReturn = instrument.getSnmpOutBadValues();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var20 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var20);
					break;

				case SNMPOUTGENERRS:	  
					toReturn = instrument.getSnmpOutGenErrs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var21 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var21);
					break;

				case SNMPOUTGETREQUESTS:	  
					toReturn = instrument.getSnmpOutGetRequests();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var22 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var22);
					break;

				case SNMPOUTGETNEXTS:	  
					toReturn = instrument.getSnmpOutGetNexts();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var23 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var23);
					break;

				case SNMPOUTSETREQUESTS:	  
					toReturn = instrument.getSnmpOutSetRequests();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var24 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var24);
					break;

				case SNMPOUTGETRESPONSES:	  
					toReturn = instrument.getSnmpOutGetResponses();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var25 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var25);
					break;

				case SNMPOUTTRAPS:	  
					toReturn = instrument.getSnmpOutTraps();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var26 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var26);
					break;

				case SNMPENABLEAUTHENTRAPS:	  
					toReturn = instrument.getSnmpEnableAuthenTraps();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpInt var27 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var27);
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
				throw((AgentSnmpException )exp);
			}
			utils.handleError(exp);
		}
		varb.setObjectID(AgentUtil.getScalarSnmpOID(snmpOidRep, node.getSubId()));
	}

}
