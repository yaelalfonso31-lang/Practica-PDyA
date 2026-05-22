/* $Id: ProcessThread.java,v 1.2 2009/08/26 04:29:19 babji Exp $ */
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


// Package Name (Dont Delete this comment)
package WindowsMib;

import com.adventnet.utils.agent.*;

public class ProcessThread extends Thread {

	ProcessTableRequestHandler processReqHandler = null ;
	AgentTableModel tModel = null ;

    public ProcessThread(String str, ProcessTableRequestHandler dtR) {
		super(str);
		this.processReqHandler = dtR ;
    }

	public void run() {
		while (true)  {
			tModel = new AgentTableModel();
			this.tModel = processReqHandler.getProcessInHash(this.tModel);
			processReqHandler.setAgentTableModel(this.tModel);
			try {
				sleep((int)(4000));
			} catch (InterruptedException e) {}
		}
    } // end of run method.

}


