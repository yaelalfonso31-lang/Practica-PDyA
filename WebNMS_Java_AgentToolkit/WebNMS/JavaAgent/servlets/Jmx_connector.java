/* $Id: Jmx_connector.java,v 1.1 2004/02/12 05:11:38 lokesh Exp $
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
import com.adventnet.adaptors.http.*;

/**
 * Sevlet class for the HTML adaptor of JMX agent. All the communication
 * of the JMX server to the browser through this servlet if the request
 * is for dynamic page request.
 */

public class Jmx_connector extends HttpServlet
{
	private HttpRequestHandlerImpl reqHandler = null;

	/**
	 * Method to initialize. This method is called once
	 * by the web-server.
	 */

	public void init(ServletConfig config) throws ServletException
	{
		super.init(config);
		reqHandler = new HttpRequestHandlerImpl();
	}

	public void service(HttpServletRequest req, HttpServletResponse res)
	{

		try{

            InputStream istream = req.getInputStream();

            ByteArrayOutputStream outStream = new ByteArrayOutputStream();
            int j;

            while((j = istream.read()) != -1)
		{
                outStream.write((byte)j);
		}
            byte[] valueRecv = outStream.toByteArray();

            byte[] toRet = null;

            	toRet = reqHandler.handle(valueRecv);
            	if (toRet == null)
            	{
      	          return;
                }

		OutputStream ostream = res.getOutputStream();
            ostream.write(toRet);
            ostream.flush();

                        //p.close();


		}
		 catch (Exception e){
		//e.printStackTrace();
        }


	}
}
