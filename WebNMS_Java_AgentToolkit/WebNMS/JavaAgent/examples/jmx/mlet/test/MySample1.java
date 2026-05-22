/* $Id: MySample1.java,v 1.2 2009/08/26 04:29:03 babji Exp $ */
/* MySample1.java
 * Copyright (c) 2009  ZOHO Corp. All Rights Reserved.
 * Please read the associated COPYRIGHTS file for more details.
 *
 * ZOHO CORPORATION MAKES NO REPRESENTATIONS OR WARRANTIES  ABOUT THE
 * SUITABILITY OF THE SOFTWARE, EITHER EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE IMPLIED WARRANTIES OF MERCHANTABILITY, FITNESS
 * FOR A PARTICULAR PURPOSE, OR NON-INFRINGEMENT. ZOHO CORPORATION SHALL
 * NOT BE LIABLE FOR ANY DAMAGES SUFFERED BY LICENSEE AS A RESULT OF
 * USING, MODIFYING OR DISTRIBUTING THIS SOFTWARE  OR ITS DERIVATIVES.
 */

package myPackage;



public class MySample1 implements MySample1MBean{


protected String agentDescr = "agentDescr" ;
protected String agentSupportContact = "agentSupportContact" ;

public MySample1()
{		
}

public MySample1(String val1, String val2) 
{		
	agentDescr = val1;
	agentSupportContact = val2;
}		


  public String  getAgentDescr() 
  {
	return agentDescr;
  }


	public void setAgentDescr(String value)
	{
		agentDescr = value;
	}
 



  public String  getAgentSupportContact() 
  {

	return agentSupportContact;
  }



	public void setAgentSupportContact(String value)
	{
		agentSupportContact = value;
	}


}
