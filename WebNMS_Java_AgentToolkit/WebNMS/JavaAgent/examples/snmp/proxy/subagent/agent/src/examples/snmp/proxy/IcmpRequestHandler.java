/* $Id: IcmpRequestHandler.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
 * icmp group
 */ 

public class IcmpRequestHandler extends SimpleRequestHandler{

	final static int ICMPINMSGS = 1;
	final static int ICMPINERRORS = 2;
	final static int ICMPINDESTUNREACHS = 3;
	final static int ICMPINTIMEEXCDS = 4;
	final static int ICMPINPARMPROBS = 5;
	final static int ICMPINSRCQUENCHS = 6;
	final static int ICMPINREDIRECTS = 7;
	final static int ICMPINECHOS = 8;
	final static int ICMPINECHOREPS = 9;
	final static int ICMPINTIMESTAMPS = 10;
	final static int ICMPINTIMESTAMPREPS = 11;
	final static int ICMPINADDRMASKS = 12;
	final static int ICMPINADDRMASKREPS = 13;
	final static int ICMPOUTMSGS = 14;
	final static int ICMPOUTERRORS = 15;
	final static int ICMPOUTDESTUNREACHS = 16;
	final static int ICMPOUTTIMEEXCDS = 17;
	final static int ICMPOUTPARMPROBS = 18;
	final static int ICMPOUTSRCQUENCHS = 19;
	final static int ICMPOUTREDIRECTS = 20;
	final static int ICMPOUTECHOS = 21;
	final static int ICMPOUTECHOREPS = 22;
	final static int ICMPOUTTIMESTAMPS = 23;
	final static int ICMPOUTTIMESTAMPREPS = 24;
	final static int ICMPOUTADDRMASKS = 25;
	final static int ICMPOUTADDRMASKREPS = 26;

	private final static int[]icmpOidRep = {1,3,6,1,2,1,5};

	public static int[] getIcmpOidRep(){
		return icmpOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getIcmpOidRep();
	}
	public SubAgent agentName;

	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){
		int[] subidList = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26};
		return subidList;
	}

	IcmpInstrument instrument = null;

	public void setIcmpInstrument(IcmpInstrument instrument){
		this.instrument = instrument;
	}
	public IcmpRequestHandler(SubAgent agentRef){

		 agentName = agentRef;
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("ICMPINMSGS",new Integer(1));
			mibVarHash.put("ICMPINERRORS",new Integer(2));
			mibVarHash.put("ICMPINDESTUNREACHS",new Integer(3));
			mibVarHash.put("ICMPINTIMEEXCDS",new Integer(4));
			mibVarHash.put("ICMPINPARMPROBS",new Integer(5));
			mibVarHash.put("ICMPINSRCQUENCHS",new Integer(6));
			mibVarHash.put("ICMPINREDIRECTS",new Integer(7));
			mibVarHash.put("ICMPINECHOS",new Integer(8));
			mibVarHash.put("ICMPINECHOREPS",new Integer(9));
			mibVarHash.put("ICMPINTIMESTAMPS",new Integer(10));
			mibVarHash.put("ICMPINTIMESTAMPREPS",new Integer(11));
			mibVarHash.put("ICMPINADDRMASKS",new Integer(12));
			mibVarHash.put("ICMPINADDRMASKREPS",new Integer(13));
			mibVarHash.put("ICMPOUTMSGS",new Integer(14));
			mibVarHash.put("ICMPOUTERRORS",new Integer(15));
			mibVarHash.put("ICMPOUTDESTUNREACHS",new Integer(16));
			mibVarHash.put("ICMPOUTTIMEEXCDS",new Integer(17));
			mibVarHash.put("ICMPOUTPARMPROBS",new Integer(18));
			mibVarHash.put("ICMPOUTSRCQUENCHS",new Integer(19));
			mibVarHash.put("ICMPOUTREDIRECTS",new Integer(20));
			mibVarHash.put("ICMPOUTECHOS",new Integer(21));
			mibVarHash.put("ICMPOUTECHOREPS",new Integer(22));
			mibVarHash.put("ICMPOUTTIMESTAMPS",new Integer(23));
			mibVarHash.put("ICMPOUTTIMESTAMPREPS",new Integer(24));
			mibVarHash.put("ICMPOUTADDRMASKS",new Integer(25));
			mibVarHash.put("ICMPOUTADDRMASKREPS",new Integer(26));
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

			if(oid.length != icmpOidRep.length + 2){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,icmpOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			Object toReturn  = null;
			switch(node.getSubId()){
				case ICMPINMSGS:	  
					toReturn = instrument.getIcmpInMsgs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var0 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var0);
					break;

				case ICMPINERRORS:	  
					toReturn = instrument.getIcmpInErrors();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var1 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var1);
					break;

				case ICMPINDESTUNREACHS:	  
					toReturn = instrument.getIcmpInDestUnreachs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var2 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var2);
					break;

				case ICMPINTIMEEXCDS:	  
					toReturn = instrument.getIcmpInTimeExcds();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var3 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var3);
					break;

				case ICMPINPARMPROBS:	  
					toReturn = instrument.getIcmpInParmProbs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var4 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var4);
					break;

				case ICMPINSRCQUENCHS:	  
					toReturn = instrument.getIcmpInSrcQuenchs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var5 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var5);
					break;

				case ICMPINREDIRECTS:	  
					toReturn = instrument.getIcmpInRedirects();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var6 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var6);
					break;

				case ICMPINECHOS:	  
					toReturn = instrument.getIcmpInEchos();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var7 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var7);
					break;

				case ICMPINECHOREPS:	  
					toReturn = instrument.getIcmpInEchoReps();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var8 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var8);
					break;

				case ICMPINTIMESTAMPS:	  
					toReturn = instrument.getIcmpInTimestamps();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var9 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var9);
					break;

				case ICMPINTIMESTAMPREPS:	  
					toReturn = instrument.getIcmpInTimestampReps();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var10 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var10);
					break;

				case ICMPINADDRMASKS:	  
					toReturn = instrument.getIcmpInAddrMasks();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var11 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var11);
					break;

				case ICMPINADDRMASKREPS:	  
					toReturn = instrument.getIcmpInAddrMaskReps();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var12 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var12);
					break;

				case ICMPOUTMSGS:	  
					toReturn = instrument.getIcmpOutMsgs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var13 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var13);
					break;

				case ICMPOUTERRORS:	  
					toReturn = instrument.getIcmpOutErrors();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var14 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var14);
					break;

				case ICMPOUTDESTUNREACHS:	  
					toReturn = instrument.getIcmpOutDestUnreachs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var15 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var15);
					break;

				case ICMPOUTTIMEEXCDS:	  
					toReturn = instrument.getIcmpOutTimeExcds();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var16 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var16);
					break;

				case ICMPOUTPARMPROBS:	  
					toReturn = instrument.getIcmpOutParmProbs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var17 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var17);
					break;

				case ICMPOUTSRCQUENCHS:	  
					toReturn = instrument.getIcmpOutSrcQuenchs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var18 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var18);
					break;

				case ICMPOUTREDIRECTS:	  
					toReturn = instrument.getIcmpOutRedirects();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var19 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var19);
					break;

				case ICMPOUTECHOS:	  
					toReturn = instrument.getIcmpOutEchos();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var20 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var20);
					break;

				case ICMPOUTECHOREPS:	  
					toReturn = instrument.getIcmpOutEchoReps();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var21 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var21);
					break;

				case ICMPOUTTIMESTAMPS:	  
					toReturn = instrument.getIcmpOutTimestamps();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var22 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var22);
					break;

				case ICMPOUTTIMESTAMPREPS:	  
					toReturn = instrument.getIcmpOutTimestampReps();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var23 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var23);
					break;

				case ICMPOUTADDRMASKS:	  
					toReturn = instrument.getIcmpOutAddrMasks();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var24 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var24);
					break;

				case ICMPOUTADDRMASKREPS:	  
					toReturn = instrument.getIcmpOutAddrMaskReps();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var25 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var25);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(icmpOidRep, node.getSubId()));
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

			if(oid.length != icmpOidRep.length + 2){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,icmpOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			// For adding trap varbinds ...
			Vector varbindVector = new Vector();

			SnmpVar var =  varb.getVariable();
			switch(node.getSubId()){
				case ICMPINMSGS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPINERRORS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPINDESTUNREACHS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPINTIMEEXCDS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPINPARMPROBS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPINSRCQUENCHS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPINREDIRECTS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPINECHOS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPINECHOREPS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPINTIMESTAMPS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPINTIMESTAMPREPS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPINADDRMASKS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPINADDRMASKREPS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTMSGS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTERRORS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTDESTUNREACHS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTTIMEEXCDS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTPARMPROBS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTSRCQUENCHS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTREDIRECTS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTECHOS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTECHOREPS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTTIMESTAMPS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTTIMESTAMPREPS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTADDRMASKS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case ICMPOUTADDRMASKREPS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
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
			if(oid.length >= icmpOidRep.length + 2 ){
				// Get the next Node in the Sub Tree
				AgentUtil.throwNoNextObject();
			}

			node = node.getNearestLeafCell(oid);


			switch(node.getSubId()){
				case ICMPINMSGS:	  
					toReturn = instrument.getIcmpInMsgs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var0 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var0);
					break;

				case ICMPINERRORS:	  
					toReturn = instrument.getIcmpInErrors();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var1 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var1);
					break;

				case ICMPINDESTUNREACHS:	  
					toReturn = instrument.getIcmpInDestUnreachs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var2 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var2);
					break;

				case ICMPINTIMEEXCDS:	  
					toReturn = instrument.getIcmpInTimeExcds();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var3 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var3);
					break;

				case ICMPINPARMPROBS:	  
					toReturn = instrument.getIcmpInParmProbs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var4 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var4);
					break;

				case ICMPINSRCQUENCHS:	  
					toReturn = instrument.getIcmpInSrcQuenchs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var5 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var5);
					break;

				case ICMPINREDIRECTS:	  
					toReturn = instrument.getIcmpInRedirects();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var6 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var6);
					break;

				case ICMPINECHOS:	  
					toReturn = instrument.getIcmpInEchos();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var7 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var7);
					break;

				case ICMPINECHOREPS:	  
					toReturn = instrument.getIcmpInEchoReps();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var8 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var8);
					break;

				case ICMPINTIMESTAMPS:	  
					toReturn = instrument.getIcmpInTimestamps();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var9 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var9);
					break;

				case ICMPINTIMESTAMPREPS:	  
					toReturn = instrument.getIcmpInTimestampReps();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var10 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var10);
					break;

				case ICMPINADDRMASKS:	  
					toReturn = instrument.getIcmpInAddrMasks();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var11 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var11);
					break;

				case ICMPINADDRMASKREPS:	  
					toReturn = instrument.getIcmpInAddrMaskReps();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var12 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var12);
					break;

				case ICMPOUTMSGS:	  
					toReturn = instrument.getIcmpOutMsgs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var13 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var13);
					break;

				case ICMPOUTERRORS:	  
					toReturn = instrument.getIcmpOutErrors();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var14 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var14);
					break;

				case ICMPOUTDESTUNREACHS:	  
					toReturn = instrument.getIcmpOutDestUnreachs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var15 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var15);
					break;

				case ICMPOUTTIMEEXCDS:	  
					toReturn = instrument.getIcmpOutTimeExcds();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var16 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var16);
					break;

				case ICMPOUTPARMPROBS:	  
					toReturn = instrument.getIcmpOutParmProbs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var17 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var17);
					break;

				case ICMPOUTSRCQUENCHS:	  
					toReturn = instrument.getIcmpOutSrcQuenchs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var18 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var18);
					break;

				case ICMPOUTREDIRECTS:	  
					toReturn = instrument.getIcmpOutRedirects();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var19 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var19);
					break;

				case ICMPOUTECHOS:	  
					toReturn = instrument.getIcmpOutEchos();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var20 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var20);
					break;

				case ICMPOUTECHOREPS:	  
					toReturn = instrument.getIcmpOutEchoReps();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var21 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var21);
					break;

				case ICMPOUTTIMESTAMPS:	  
					toReturn = instrument.getIcmpOutTimestamps();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var22 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var22);
					break;

				case ICMPOUTTIMESTAMPREPS:	  
					toReturn = instrument.getIcmpOutTimestampReps();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var23 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var23);
					break;

				case ICMPOUTADDRMASKS:	  
					toReturn = instrument.getIcmpOutAddrMasks();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var24 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var24);
					break;

				case ICMPOUTADDRMASKREPS:	  
					toReturn = instrument.getIcmpOutAddrMaskReps();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var25 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var25);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(icmpOidRep, node.getSubId()));
	}

}
