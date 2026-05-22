/* $Id: TcpRequestHandler.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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
import com.adventnet.snmp.snmp2.SnmpInt;
import com.adventnet.snmp.snmp2.SnmpCounter;
import com.adventnet.snmp.snmp2.SnmpGauge;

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
 * tcp group
 */ 

public class TcpRequestHandler extends SimpleRequestHandler{

	final static int TCPRTOALGORITHM = 1;
	final static int TCPRTOMIN = 2;
	final static int TCPRTOMAX = 3;
	final static int TCPMAXCONN = 4;
	final static int TCPACTIVEOPENS = 5;
	final static int TCPPASSIVEOPENS = 6;
	final static int TCPATTEMPTFAILS = 7;
	final static int TCPESTABRESETS = 8;
	final static int TCPCURRESTAB = 9;
	final static int TCPINSEGS = 10;
	final static int TCPOUTSEGS = 11;
	final static int TCPRETRANSSEGS = 12;
	final static int TCPINERRS = 14;
	final static int TCPOUTRSTS = 15;

	private final static int[]tcpOidRep = {1,3,6,1,2,1,6};

	public static int[] getTcpOidRep(){
		return tcpOidRep;
	}

	// This is generated to preserve the old API
	public int[] getOidRep(){
		return getTcpOidRep();
	}
	public SubAgent agentName;

	// For Atomic SET handling
	private static final int REMOVE_ENTRY = -1;
	Hashtable atomicTable = null;

	protected int[] getSubidList(){
		int[] subidList = {1,2,3,4,5,6,7,8,9,10,11,12,14,15};
		return subidList;
	}

	TcpInstrument instrument = null;

	public void setTcpInstrument(TcpInstrument instrument){
		this.instrument = instrument;
	}
	public TcpRequestHandler(SubAgent agentRef){

		 agentName = agentRef;
	}

	private static Hashtable mibVarHash;

	public static Hashtable getMibVarHash(){

		if(mibVarHash == null){
			mibVarHash = new Hashtable();
			mibVarHash.put("TCPRTOALGORITHM",new Integer(1));
			mibVarHash.put("TCPRTOMIN",new Integer(2));
			mibVarHash.put("TCPRTOMAX",new Integer(3));
			mibVarHash.put("TCPMAXCONN",new Integer(4));
			mibVarHash.put("TCPACTIVEOPENS",new Integer(5));
			mibVarHash.put("TCPPASSIVEOPENS",new Integer(6));
			mibVarHash.put("TCPATTEMPTFAILS",new Integer(7));
			mibVarHash.put("TCPESTABRESETS",new Integer(8));
			mibVarHash.put("TCPCURRESTAB",new Integer(9));
			mibVarHash.put("TCPINSEGS",new Integer(10));
			mibVarHash.put("TCPOUTSEGS",new Integer(11));
			mibVarHash.put("TCPRETRANSSEGS",new Integer(12));
			mibVarHash.put("TCPINERRS",new Integer(14));
			mibVarHash.put("TCPOUTRSTS",new Integer(15));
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

			if(oid.length != tcpOidRep.length + 2){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,tcpOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoSuchInstance(pe.getVersion());
			}

			Object toReturn  = null;
			switch(node.getSubId()){
				case TCPRTOALGORITHM:	  
					toReturn = instrument.getTcpRtoAlgorithm();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var0 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var0);
					break;

				case TCPRTOMIN:	  
					toReturn = instrument.getTcpRtoMin();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var1 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var1);
					break;

				case TCPRTOMAX:	  
					toReturn = instrument.getTcpRtoMax();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var2);
					break;

				case TCPMAXCONN:	  
					toReturn = instrument.getTcpMaxConn();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var3);
					break;

				case TCPACTIVEOPENS:	  
					toReturn = instrument.getTcpActiveOpens();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var4 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var4);
					break;

				case TCPPASSIVEOPENS:	  
					toReturn = instrument.getTcpPassiveOpens();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var5 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var5);
					break;

				case TCPATTEMPTFAILS:	  
					toReturn = instrument.getTcpAttemptFails();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var6 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var6);
					break;

				case TCPESTABRESETS:	  
					toReturn = instrument.getTcpEstabResets();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var7 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var7);
					break;

				case TCPCURRESTAB:	  
					toReturn = instrument.getTcpCurrEstab();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpGauge var8 = new SnmpGauge(((Long )toReturn).longValue());
					varb.setVariable(var8);
					break;

				case TCPINSEGS:	  
					toReturn = instrument.getTcpInSegs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var9 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var9);
					break;

				case TCPOUTSEGS:	  
					toReturn = instrument.getTcpOutSegs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var10 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var10);
					break;

				case TCPRETRANSSEGS:	  
					toReturn = instrument.getTcpRetransSegs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var11 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var11);
					break;

				case TCPINERRS:	  
					toReturn = instrument.getTcpInErrs();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var13 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var13);
					break;

				case TCPOUTRSTS:	  
					toReturn = instrument.getTcpOutRsts();
					if(toReturn == null){
						AgentUtil.throwNoSuchInstance(pe.getVersion());
					}
					SnmpCounter var14 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var14);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(tcpOidRep, node.getSubId()));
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

			if(oid.length != tcpOidRep.length + 2){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			int[] inst = (int[] )AgentUtil.getInstance(oid,tcpOidRep.length);
			if(inst[1] != 0){
				AgentUtil.throwNoCreation(pe.getVersion());
			}

			// For adding trap varbinds ...
			Vector varbindVector = new Vector();

			SnmpVar var =  varb.getVariable();
			switch(node.getSubId()){
				case TCPRTOALGORITHM:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPRTOMIN:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPRTOMAX:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPMAXCONN:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPACTIVEOPENS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPPASSIVEOPENS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPATTEMPTFAILS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPESTABRESETS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPCURRESTAB:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPINSEGS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPOUTSEGS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPRETRANSSEGS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPINERRS:	  
					AgentUtil.throwNotWritable(pe.getVersion());
					break;

				case TCPOUTRSTS:	  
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
			if(oid.length >= tcpOidRep.length + 2 ){
				// Get the next Node in the Sub Tree
				AgentUtil.throwNoNextObject();
			}

			node = node.getNearestLeafCell(oid);


			switch(node.getSubId()){
				case TCPRTOALGORITHM:	  
					toReturn = instrument.getTcpRtoAlgorithm();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpInt var0 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var0);
					break;

				case TCPRTOMIN:	  
					toReturn = instrument.getTcpRtoMin();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpInt var1 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var1);
					break;

				case TCPRTOMAX:	  
					toReturn = instrument.getTcpRtoMax();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpInt var2 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var2);
					break;

				case TCPMAXCONN:	  
					toReturn = instrument.getTcpMaxConn();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpInt var3 = new SnmpInt(((Integer )toReturn).intValue());
					varb.setVariable(var3);
					break;

				case TCPACTIVEOPENS:	  
					toReturn = instrument.getTcpActiveOpens();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var4 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var4);
					break;

				case TCPPASSIVEOPENS:	  
					toReturn = instrument.getTcpPassiveOpens();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var5 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var5);
					break;

				case TCPATTEMPTFAILS:	  
					toReturn = instrument.getTcpAttemptFails();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var6 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var6);
					break;

				case TCPESTABRESETS:	  
					toReturn = instrument.getTcpEstabResets();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var7 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var7);
					break;

				case TCPCURRESTAB:	  
					toReturn = instrument.getTcpCurrEstab();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpGauge var8 = new SnmpGauge(((Long )toReturn).longValue());
					varb.setVariable(var8);
					break;

				case TCPINSEGS:	  
					toReturn = instrument.getTcpInSegs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var9 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var9);
					break;

				case TCPOUTSEGS:	  
					toReturn = instrument.getTcpOutSegs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var10 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var10);
					break;

				case TCPRETRANSSEGS:	  
					toReturn = instrument.getTcpRetransSegs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var11 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var11);
					break;

				case TCPINERRS:	  
					toReturn = instrument.getTcpInErrs();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var13 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var13);
					break;

				case TCPOUTRSTS:	  
					toReturn = instrument.getTcpOutRsts();
					if(toReturn == null){
						AgentUtil.throwNoNextObject();
					}
					SnmpCounter var14 = new SnmpCounter(((Long )toReturn).longValue());
					varb.setVariable(var14);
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
		varb.setObjectID(AgentUtil.getScalarSnmpOID(tcpOidRep, node.getSubId()));
	}

}
