/* $Id: Jmx_static.java,v 1.1 2004/02/12 05:11:38 lokesh Exp $
 * $(#)Jmx.java
 * Copyright (c) 1998 Adventnet, Inc. All Rights Reserved.
 * Please read the associated COPYRIGHTS file for more details.
 *
 * ADVENTNET, INC. MAKES NO REPRESENTATIONS OR WARRANTIES  ABOUT THE
 * SUITABILITY OF THE SOFTWARE, EITHER EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE IMPLIED WARRANTIES OF MERCHANTABILITY, FITNESS
 * FOR A PARTICULAR PURPOSE, OR NON-INFRINGEMENT.  ADVENTNET, INC. SHALL
 * NOT BE LIABLE FOR ANY DAMAGES SUFFERED BY LICENSEE AS A RESULT OF
 * USING, MODIFYING OR DISTRIBUTING THIS SOFTWARE  OR ITS DERIVATIVES.
 */                                                                       

import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.management.*;

import com.adventnet.adaptors.html.*;
import com.adventnet.html.staticssi.*;
/**
 * Sevlet class for the HTTP adaptor of JMX agent. All the communication
 * of the JMX server to the browser through this servlet.
 */
public class Jmx_static extends HttpServlet
{
	private StaticMain main;

	/**
	 * Method to initialize all necessary data structure. Here it will
	 * initialize all data structures related to HTML parser. This method
	 * is called once by the web-server.
	 */
	 public void init(ServletConfig config) throws ServletException
	 {
		 super.init(config);

	 }
    
	/**
	 * This method is invoked by the web-server when a message is 
	 * posted from the browser.
	 *
	 * @param sreq - the collection of data rcvd from the browser.
	 * @param sres - the collection of data send to the browser.
	 */
	public void doPost(HttpServletRequest sreq, HttpServletResponse sres) 
		throws ServletException, IOException  {
			main = new StaticMain();
			main.processPostRequest(sreq,sres);
	}
		
	/**
	  * This method is invoked by the web-server when a get is 
	  * called from the browser.
	  *
	  * @param sreq - the collection of data rcvd from the browser.
	  * @param sres - the collection of data send to the browser.
	  */
	public void doGet(HttpServletRequest sreq, HttpServletResponse sres) 
		throws ServletException, IOException { 
			main = new StaticMain();
			main.processGetRequest(sreq, sres);		
	}

	/**
	 * Function used to get the information of the Servlet.
	 *
	 * @return the servlet information.
	 */
	public String getServletInfo() 
	{
		return "Jmx Static Servlet";
	}

	/**
	 * It is used to log the information into a file.
	 */
	public void log(String s)
	{
	}
}
