/**
 * $Id: TcpSessionTransportImpl.java,v 1.1 2003/10/22 17:07:22 lokesh Exp $
 */

/*
 * @(#)TcpSessionTransportImpl.java	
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

import java.net.Socket;
import java.util.*;
import java.io.OutputStream;
import java.io.DataInputStream;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import  com.adventnet.tl1.transport.*;

/**
 * Implementation of the TL1TransportProvider interface that provides the 
 * session communiation with TCP/IP as the lower layer transport. This class
 * implements all the IO operations (open, close, read, write) required by the
 * session communication.
 */

public class TcpSessionTransportImpl implements TL1TransportProvider {
    
    Socket socket = null;
    OutputStream out = null;
    DataInputStream in = null;	
    private String hostName = null;	

    /**
     * Constructor for this class that takes a TCP Socket instance as an
     * argument.
     *
     * @param sock Socket instance.
     * @exception Exception will be thrown in case of an error while
     *            creating I/O streams from the socket.
     */
    public TcpSessionTransportImpl(Socket sock) throws Exception {	
        socket = sock;
        hostName = sock.getInetAddress().getHostName();
        try {
            // Get the socket's input stream for reading
            in= new DataInputStream(new BufferedInputStream(socket.getInputStream()));
	    
            // Get the socket's output stream for writing
            out = socket.getOutputStream();
        }
        catch (IOException e) {
            throw e;
        }
    }
    
    /**
     * Opens the session over which the data is sent/received 
     *
     * @param params Hashtable containing keys and value pairs that are
     * used for opening the session.
     * @exception Exception in case of an error during opening the
     *            transport interface.
     */
    public void open(Hashtable params) throws IOException {
        params = null;	
    }
    
    /**
     * Send data to the server over the TCP server socket interface.
     *
     * @exception Exception in case of an error during send.
     */    
    public void write(TL1TransportPacket tPacket) throws IOException,Exception {
        try {
            if(out != null) {
                out.write(tPacket.getProtocolData());
            }			
        }catch(Exception e) {
            throw e;
        }	
    }
    
    /**
     * Receive data from the peer over the transport interface.
     *
     * @return Returns the number of bytes read as an int.
     */   
    public int read(TL1TransportPacket transportPacket) throws IOException,IOTimeoutException, ConnectException {
	int j = -1;

        try {
            j = in.read(transportPacket.getProtocolData());
        }
        catch(InterruptedIOException ie) {
            // To Handle Read timeout 
            throw new IOTimeoutException("Read Timed out");
        }
        catch(IOException ioe) {
            // Stream is closed.
            throw ioe;
        }
        catch(Exception e) {
            // Stream is closed (Connection is lost)
            throw new ConnectException("Connect Exception:" + e.getMessage());
        }
	
        if (j == -1){
            // Connection is lost.
            throw new ConnectException("Connect Exception: Stream Closed");
        }
	return j; 
    }
    
    
    /**
     * Closes the transport interface after communication is over.
     *
     * @exception TransportException in case of an error during closing.
     */
    public void close()	throws IOException {	
        // Close the sockets.
        if (socket != null)	{			
            try	{
                socket.close();			
            }catch(IOException ie) {
                //ie.printStackTrace();
                throw ie;
            }
            socket = null;		
        }				
    }
    
    public void processControlAction(Properties prop) throws Exception {}
    
}

