/* $Id: V3InitialiserImpl.java,v 1.3 2009/11/23 10:07:41 tjyothi Exp $ */
package examples.snmp.snmpv3 ;
import java.lang.*;
import java.io.*;
import java.util.*;
import java.net.*;

import com.adventnet.utils.*;
import com.adventnet.utils.agent.*;
import com.adventnet.snmp.snmp2.*;
import com.adventnet.snmp.snmp2.security.community.*;
import com.adventnet.snmp.snmp2.usm.*;
import com.adventnet.snmp.snmp2.vacm.*;
import com.adventnet.snmp.snmp2.agent.usm.*;
import com.adventnet.snmp.snmp2.agent.vacm.*;
import com.adventnet.snmp.snmp2.agent.*;


/**
 *  This class implements the V3Initialiser interface which will be called by the
 *  SnmpAgent at the startup to populate the different V3Tables instead of
 *  reading from the serialized file.
 *  It should be registered with the agent through
 *  addV3Initialiser() method in the SnmpAgent.
 */
public class V3InitialiserImpl implements V3Initialiser{

	//////////////////////////////////INSTANCE VARIABLES///////////////////////
	SnmpAPI api = null;
	SnmpAgent agentName = null;
	SampleV3Entries sampleEntries = null;

    String [] familyNames = {"noAuthView","authView","privView"};
	String [] groupNames = {"noAuthGrp","authGrp","privGrp"};

    /////////////////////////////////CONSTRUCTORS/////////////////////////////
	public V3InitialiserImpl(SnmpAgent agentName){

		this.api = agentName.getSnmpAPI();
		this.agentName = agentName;
        sampleEntries = new SampleV3Entries();
	}

    /////////////////////IMPLEMENTAION OF V3INITIALISER INTERFACE/////////////
	public void initialiseUsmUserTable(USMUserTable USMTable){
        this.initUSMEntries(USMTable);
        //System.out.println("Going to print after initialising the USM entries");

        Enumeration en = USMTable.getEnumeration();
        while(en.hasMoreElements()){
            USMUserEntry entry = (USMUserEntry)(en.nextElement());
            //System.out.println("Name is"+new String(entry.getSecurityName()));
            //System.out.println("User Name is "+new String(entry.getUserName()));

        }
	}

    // There will be some variables that are hardcoded here ..
	int authProtocol = USMUserEntry.MD5_AUTH;
	int privProtocol = USMUserEntry.CBC_DES;

	String authPassword = "authUser";
	String privPassword = "privUser";

    String engineId = null;

	private void initUSMEntries(USMUserTable USMTable){

        //Get the EngineId from the API.
        agentName.getSnmpAPI().setSnmpEngineID(new String("localhost#port").getBytes());
        byte[] engineId = agentName.getSnmpAPI().getSnmpEngineID();

	    System.out.println("Initialising the USM Entries");
		//Adding the noAuthUser entry.
		USMUserEntry noAuthUser =  new USMUserEntry(new String("noAuthUser").getBytes(),
													engineId);
		noAuthUser.setSecurityLevel(Snmp3Message.NO_AUTH_NO_PRIV);
		USMTable.addEntry(noAuthUser);
		//Adding the authUser entry.
		// Create a new USMUserEntry for the userName and engineID pair.
        USMUserEntry authUser = new USMUserEntry(new String("authUser").getBytes(),
											engineId);

        authUser.setAuthProtocol(authProtocol);
        authUser.setAuthPassword(authPassword.getBytes());
		// Convert the auth password to key.
		byte[] authKey = USMUtils.password_to_key(authProtocol,
										authPassword.getBytes(),
										authPassword.getBytes().length,
										engineId);
		authUser.setAuthKey(authKey);
        authUser.setSecurityLevel(Snmp3Message.AUTH_NO_PRIV);

        USMTable.addEntry(authUser);
		// create a SnmpEngineEntry for the localhost,port pair
		SnmpEngineEntry e = new SnmpEngineEntry(agentName.getLocalAddress(),agentName.getPort());
		e.setEngineID(engineId);
        //System.out.println("The Engine Id is "+new String(engineId));
		// Add the SnmpEngineEntry reference to USMUserEntry.
		authUser.setEngineEntry(e);

		//Adding the privUSer entry.
		USMUserEntry privUser = new USMUserEntry(new String("privUser").getBytes(),
												 engineId);
		privUser.setAuthProtocol(authProtocol);
		privUser.setAuthPassword(authPassword.getBytes());
		privUser.setPrivProtocol(privProtocol);
		privUser.setPrivPassword(privPassword.getBytes());

		//set the already calculated authKey itself.
		privUser.setAuthKey(authKey);
		//calculate the privKey .
		byte[] privKey = USMUtils.password_to_key(authProtocol,
											privPassword.getBytes(),
											privPassword.getBytes().length,
											engineId);
		privUser.setPrivKey(privKey);

		privUser.setSecurityLevel(Snmp3Message.AUTH_PRIV);

		//set the engine entry.
		privUser.setEngineEntry(e);
		USMTable.addEntry(privUser);

		System.out.println("All the users have been initialised");

	}

	public void initialiseVacmContextTable(VacmContextTable contextTable){
        for(int i=0;i<3;i++){
			contextTable.addEntry(sampleEntries.getVacmContextEntries()[i]);
		}
	}

	public void initialiseVacmGroupTable(VacmGroupTable groupTable){
		for(int i=0;i<sampleEntries.getVacmGroupEntries().length;i++){
			groupTable.addEntry(sampleEntries.getVacmGroupEntries()[i]);
		}
	}

	public void initialiseVacmAccessTable(VacmGroupAccessTable groupAccessTable ){
        for(int i=0;i<3;i++){
            groupAccessTable.addEntry(sampleEntries.getVacmAccessEntries()[i],groupNames[i].getBytes());
        }
        groupAccessTable.addEntry(sampleEntries.getVacmAccessEntries()[3],groupNames[0].getBytes());
        groupAccessTable.addEntry(sampleEntries.getVacmAccessEntries()[4],groupNames[0].getBytes());
	}

	public void initialiseVacmViewTreeTable(VacmViewTreeTable viewTable){
        for(int i=0;i<3;i++){
            viewTable.addEntry(sampleEntries.getVacmFamilyEntries()[i],familyNames[i].getBytes(),
			 				    viewTable.getSpinLock());
        }
	}

    public void initialiseCommunityTable(SnmpCommunityTable communityTable){
    }

    public void initialiseTargetAddrTable(SnmpTargetAddrTable targetAddrTable){
    }

    public void initialiseTargetAddrExtTable(SnmpTargetAddrExtTable targetAddrExtTable){
    }

    public void initialiseTargetParamsTable(SnmpTargetParamsTable targetAddrParamsTable){
    }

    public void initialiseNotifyTable(SnmpNotifyTable notifyTable){
    }

    public void initialiseNotifyFilterTable(SnmpNotifyFilterTable notifyFilterTable){
    }

    public void initialiseNotifyFilterProfileTable(SnmpNotifyFilterProfileTable notifyFilterProfileTable){
    }
}
