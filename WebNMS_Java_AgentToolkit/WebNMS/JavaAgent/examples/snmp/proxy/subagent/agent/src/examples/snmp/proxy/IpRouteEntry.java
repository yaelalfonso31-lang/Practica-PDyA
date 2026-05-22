/* $Id: IpRouteEntry.java,v 1.3 2009/08/26 04:29:09 babji Exp $ */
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

// Agent Utility API Imports
import com.adventnet.utilities.common.AgentException;
import com.adventnet.utilities.common.CommonUtils;

// Java Imports
import java.util.StringTokenizer;


/**
 * Contains the data handling under
 * ipRouteEntry group
 */

public class IpRouteEntry extends BaseTableEntry{

	protected String ipRouteDest = "255.255.255.0";
	protected Integer ipRouteIfIndex = new Integer(1);
	protected Integer ipRouteMetric1 = new Integer(1);
	protected Integer ipRouteMetric2 = new Integer(1);
	protected Integer ipRouteMetric3 = new Integer(1);
	protected Integer ipRouteMetric4 = new Integer(1);
	protected String ipRouteNextHop = "255.255.255.0";
	protected Integer ipRouteType = new Integer(1);
	protected Integer ipRouteProto = new Integer(1);
	protected Integer ipRouteAge = new Integer(1);
	protected String ipRouteMask = "255.255.255.0";
	protected Integer ipRouteMetric5 = new Integer(1);
	protected String ipRouteInfo = ".1.3.6.1.2.1";

	/**
	 * Handles the SNMP Get Request for ipRouteDest
	 */
	public String getIpRouteDest()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteDest;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteDest
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpRouteDest(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		StringTokenizer tok = new StringTokenizer(value, ".", true);
		if(tok.countTokens() > ((4*2) -1)){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipRouteDest = value;
	}


	/**
	 * Handles the SNMP Get Request for ipRouteIfIndex
	 */
	public Integer getIpRouteIfIndex()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteIfIndex;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteIfIndex
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpRouteIfIndex(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipRouteIfIndex = value;
	}


	/**
	 * Handles the SNMP Get Request for ipRouteMetric1
	 */
	public Integer getIpRouteMetric1()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteMetric1;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteMetric1
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpRouteMetric1(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipRouteMetric1 = value;
	}


	/**
	 * Handles the SNMP Get Request for ipRouteMetric2
	 */
	public Integer getIpRouteMetric2()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteMetric2;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteMetric2
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpRouteMetric2(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipRouteMetric2 = value;
	}


	/**
	 * Handles the SNMP Get Request for ipRouteMetric3
	 */
	public Integer getIpRouteMetric3()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteMetric3;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteMetric3
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpRouteMetric3(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipRouteMetric3 = value;
	}


	/**
	 * Handles the SNMP Get Request for ipRouteMetric4
	 */
	public Integer getIpRouteMetric4()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteMetric4;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteMetric4
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpRouteMetric4(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipRouteMetric4 = value;
	}


	/**
	 * Handles the SNMP Get Request for ipRouteNextHop
	 */
	public String getIpRouteNextHop()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteNextHop;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteNextHop
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpRouteNextHop(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		StringTokenizer tok = new StringTokenizer(value, ".", true);
		if(tok.countTokens() > ((4*2) -1)){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipRouteNextHop = value;
	}


	/**
	 * Handles the SNMP Get Request for ipRouteType
	 */
	public Integer getIpRouteType()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteType;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteType
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpRouteType(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!((value.intValue() == 1)||(value.intValue() == 2)||(value.intValue() == 3)||(value.intValue() == 4))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipRouteType = value;
	}


	/**
	 * Handles the SNMP Get Request for ipRouteProto
	 */
	public Integer getIpRouteProto()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteProto;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteProto
	 * @param value - The Integer value to be set
	 */
	public synchronized void setIpRouteProto(Integer value){
		// Fill up with necessary processing

		ipRouteProto = value;
	}


	/**
	 * Handles the SNMP Get Request for ipRouteAge
	 */
	public Integer getIpRouteAge()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteAge;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteAge
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpRouteAge(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipRouteAge = value;
	}


	/**
	 * Handles the SNMP Get Request for ipRouteMask
	 */
	public String getIpRouteMask()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteMask;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteMask
	 * @param value - The String value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpRouteMask(String value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		StringTokenizer tok = new StringTokenizer(value, ".", true);
		if(tok.countTokens() > ((4*2) -1)){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipRouteMask = value;
	}


	/**
	 * Handles the SNMP Get Request for ipRouteMetric5
	 */
	public Integer getIpRouteMetric5()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteMetric5;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteMetric5
	 * @param value - The Integer value to be set
	 * @throws AgentException on error
	 */
	public synchronized void setIpRouteMetric5(Integer value)
				 throws AgentException{
		// Fill up with necessary processing

		if(value == null){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		if(!(((value.intValue()>=-2147483648)&&(value.intValue()<=2147483647)))){
			throw new AgentException("", CommonUtils.WRONGVALUE);
		}
		ipRouteMetric5 = value;
	}


	/**
	 * Handles the SNMP Get Request for ipRouteInfo
	 */
	public String getIpRouteInfo()
				throws AgentException{
		// Fill up with necessary processing

		return ipRouteInfo;
	}


	/**
	 * Handles the SNMP Set Request for ipRouteInfo
	 * @param value - The String value to be set
	 */
	public synchronized void setIpRouteInfo(String value){
		// Fill up with necessary processing

		ipRouteInfo = value;
	}


	/** This is A DummyMethod Generated,
	 *  If the Table does not have a RowStatus Column
	 */
	public void setrowStatus(Integer value){
	}

}
