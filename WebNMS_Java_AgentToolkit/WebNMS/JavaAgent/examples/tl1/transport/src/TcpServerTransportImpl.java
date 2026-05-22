/**
 * $Id: TcpServerTransportImpl.java,v 1.1 2003/10/22 17:07:22 lokesh Exp $
 */

/*
 * @(#)TcpServerTransportImpl.java	
 *
 * Copyright (c) 1999-2002 AdventNet, Inc. All Rights Reserved.
 * Please read the included COPYRIGHTS file for more details.
 * 
 * ADVENTNET, INC. MAKES NO REPRESENTATIONS OR WARRANTIES 
 * ABOUT THE SUITABILITY OF THE SOFTWARE, EITHER EXPRESS OR IMPLIED, 
 * INCLUDING BUT NOT LIMITED TO THE IMPLIED WARRANTIES OF MERCHANTABILITY, 
 * FITNESS FOR A PARTICULAR PURPOSE, OR NON-INFRINGEMENT.  ADVENTNET,
 * INC. SHALL NOT BE LIABLE FOR ANY DAMAGES SUFFERED BY 
 * LICENSEE AS A RESULT OF USING, MODIFYING OR DISTRIBUTING THIS SOFTWARE 
 * OR ITS DERIVATIVES.
 */

package com.myCompany.myPackage;

import com.adventnet.tl1.TL1API;
import com.adventnet.tl1.TL1ServerSession;
import com.adventnet.tl1.TL1Session;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;
import java.util.Hashtable;
import  com.adventnet.tl1.transport.*;

/**
 * Server side implementation of the TransportProvider interface that 
 * provides TCP as the lower layer transport. 
 *
 * This class creates the ServerSocket that listens for incoming client
 * requests and creates a session for each client request.
 */

public class TcpServerTransportImpl implements TL1ServerTransportProvider {
    
    ServerSocket servSock = null;
    TL1ServerSession server = null;
    TL1API api = null;

    /** 
     * Default constructor that creates an instance of this class.
     *
     */
    public TcpServerTransportImpl()	{
	
    }
    
    /**
     * Initializes the TCP ServerSocket over which the data is sent/received.
     *
     * @param params Hashtable containing keys and value pairs that are
     * used for opening the ServerSocket.
     * (PORT - Key used for ServerSocket port number to be opened).
     * @exception Exception is thrown in case of an error during initializing 
     * the transport interface.
     */
    public void open(Hashtable params) throws Exception	{
        if (servSock == null)	{			
            try {
		if(params.containsKey("PORT")) {
                    int port = Integer.parseInt((String)params.get("PORT"));
                    servSock = new ServerSocket(port);
                }
            }
            catch(IOException ie) {
	        //ie.printStackTrace();
                throw ie;
            }					
        }
    }
    
    /**
     * This method is used for creating instances of
     * client session (TL1Session) with their corresponding
     * TL1TransportProvider framework and it updates it in
     * TL1ServerSession's addTL1Session(..) method.
     *
     * @param server TL1ServerSession instance for updating the client session.
     * @param api TL1API instance for registering the client session.
     * @exception Exception is thrown in case of an error during opening the
     * transport interface.
     */
    public void start(TL1ServerSession ser, TL1API tl1api) throws Exception {
	
        server = ser;
        api = tl1api;
	
        Thread clientThread = new Thread(new Runnable() {	
                public synchronized void run() {
                    while(true) {
                        Socket socket = null;		
                        try {
                            // Wait for connection requests from clients.
                            socket = servSock.accept(); 	
                        }
                        catch(IOException io) {
                            //io.printStackTrace();
                            return;
                        }		
                        catch(Exception ie) {			
                            //ie.printStackTrace();
                            //throw ie;
                            return;
                        }		
			
                        try {
                            TcpSessionTransportImpl  sessionObj = new TcpSessionTransportImpl (socket);
                            //return (sessionObj); 
                            TL1Session session = new TL1Session(api);
                            session.setTransportProvider(sessionObj);
			    
                            server.addTL1Session(session);
                        }catch(Exception e) {}
                    }
                }
            });
        clientThread.start();
    }
    
    /**
     * Closes the transport interface after communication is over.
     *
     * @exception Exception is thrown in case of an error during closing.
     */
    public void close()	throws Exception	{
	
        // Close the server sockets.
        if (servSock != null)	{
            try	{
                servSock.close();			
            }			
            catch(IOException ie)	{				
                ie.printStackTrace();
                throw ie;
            }
            servSock = null;
        }
    }	 
}
