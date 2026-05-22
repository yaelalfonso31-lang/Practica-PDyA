/* $Id: MySample2.java,v 1.2 2009/08/26 04:29:03 babji Exp $ */
/* MySample2.java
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


public class MySample2 implements MySample2MBean{


protected Integer adiskID = new Integer(1) ;
protected String adiskName = "adiskName" ;
//protected Integer adiskCapacity = new Integer(1) ;
//protected Integer adiskUsed = new Integer(1) ;
//protected Integer adiskFree = new Integer(1) ;


public MySample2()
{		
}

public MySample2(Integer value)
{	
	adiskID = value;
}


  public Integer  getAdiskID() 
  {

	return adiskID;
  }

	public void setAdiskID(Integer value) 
	{
		adiskID = value;
	}


  
  public String  getAdiskName() 
  {
	return adiskName;
  }


  public void setAdiskName(String value)
  {
	  adiskName = value;
  }

/*
  public Integer  getAdiskCapacity() 
  {
	return adiskCapacity;
  }

  public void setAdiskCapacity(Integer value)
  {
	  adiskCapacity = value;
  }


  public Integer  getAdiskUsed() 
  {
	return adiskUsed;
  }

  public void setAdiskUsed(Integer value)
  {
	  adiskUsed = value;
  }



  public Integer  getAdiskFree() 
  {
	return adiskFree;
  }

  public void setAdiskFree(Integer value)
  {
	  adiskFree = value;
  }*/

}
