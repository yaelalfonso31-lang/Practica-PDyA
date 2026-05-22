/* $Id: SampleV3Entries.java,v 1.3 2009/11/23 09:58:13 tjyothi Exp $ */
package examples.snmp.snmpv3 ;

import com.adventnet.snmp.snmp2.*;
import com.adventnet.snmp.snmp2.usm.*;
import com.adventnet.snmp.snmp2.vacm.*;
import java.util.*;
import java.io.*;
import java.net.InetAddress;

//This class stores all the table entries required for VACM Configuration.
//This is just an reference implementation for populating the V3Tables instead of reading
//from the serialize files.
//Needs to be put as an example for the Users who do not want a file System Support.

class SampleV3Entries { 
	int [] subTree = {1,3,6};
    int [] authSubTree = {1,3,6,1,2,1,1};

	byte [] mask = {(byte)80};
    byte [] authMask = {(byte) 0xFD};
    byte [] myMask = {(byte)0xFF};
	
	com.adventnet.snmp.snmp2.vacm.VacmContextEntry[] contextEntries = new VacmContextEntry[3];
	com.adventnet.snmp.snmp2.vacm.VacmGroupEntry[] groupEntries = new VacmGroupEntry[5];
	com.adventnet.snmp.snmp2.vacm.VacmAccessEntry[] groupAccessEntries = new VacmAccessEntry[5];
	com.adventnet.snmp.snmp2.vacm.VacmFamilyEntry[] viewFamilyEntries = new VacmFamilyEntry[3];
	
	public SampleV3Entries(){

        //There will be three context names, noAuth,auth,priv.
		
		contextEntries[0] = new VacmContextEntry(new String("noAuth").getBytes());
		contextEntries[1] = new VacmContextEntry(new String("auth").getBytes());
		contextEntries[2] = new VacmContextEntry(new String("priv").getBytes());
		
        //There will be five group entries. one of the entries will have a securityModel
        //of 1 one will have the security model of 2. These entries will be used when
        //Community Authentication for V1 /V2 request has to be done.
        //When a V1 request comes, the entry with the securityModel 1 will be considered.

		groupEntries[0] = new VacmGroupEntry(3,new String("noAuthUser").getBytes());
		groupEntries[0].setVacmGroupName(new String("noAuthGrp").getBytes());
		groupEntries[1] = new VacmGroupEntry(3,new String("authUser").getBytes());
		groupEntries[1].setVacmGroupName(new String("authGrp").getBytes());
		groupEntries[2] = new VacmGroupEntry(3,new String("privUser").getBytes());
		groupEntries[2].setVacmGroupName(new String("privGrp").getBytes());
		groupEntries[3] = new VacmGroupEntry(1,new String("noAuthUser").getBytes());
		groupEntries[3].setVacmGroupName(new String("noAuthGrp").getBytes());
        groupEntries[4] = new VacmGroupEntry(2,new String("noAuthUser").getBytes());
		groupEntries[4].setVacmGroupName(new String("noAuthGrp").getBytes());

        //This again complements the GroupTable Entries. two entires for hanlding the
        //CommunityAuthentication is present with securityModel 1 and securityModel 2.
		groupAccessEntries[0] = new VacmAccessEntry(3,new String("noAuth").getBytes(),Snmp3Message.NO_AUTH_NO_PRIV);
		groupAccessEntries[0].setContextMatch(VacmAccessEntry.EXACT_MATCH);
		groupAccessEntries[0].setReadView(new String("noAuthView").getBytes());
		groupAccessEntries[0].setWriteView(new String("noAuthView").getBytes());
		groupAccessEntries[0].setNotifyView(new String("noAuthView").getBytes());
		
		groupAccessEntries[1] = new VacmAccessEntry(3,new String("auth").getBytes(),Snmp3Message.AUTH_NO_PRIV);
		groupAccessEntries[1].setContextMatch(VacmAccessEntry.EXACT_MATCH);
		groupAccessEntries[1].setReadView(new String("authView").getBytes());
		groupAccessEntries[1].setWriteView(new String("authView").getBytes());
		groupAccessEntries[1].setNotifyView(new String("authView").getBytes());

		groupAccessEntries[2] = new VacmAccessEntry(3,new String("priv").getBytes(),Snmp3Message.AUTH_PRIV);
		groupAccessEntries[2].setContextMatch(VacmAccessEntry.EXACT_MATCH);
		groupAccessEntries[2].setReadView(new String("privView").getBytes());
		groupAccessEntries[2].setWriteView(new String("privView").getBytes());
		groupAccessEntries[2].setNotifyView(new String("privView").getBytes());		

        groupAccessEntries[3] = new VacmAccessEntry(1,new String("noAuth").getBytes(),Snmp3Message.NO_AUTH_NO_PRIV);
		groupAccessEntries[3].setContextMatch(VacmAccessEntry.EXACT_MATCH);
		groupAccessEntries[3].setReadView(new String("noAuthView").getBytes());
		groupAccessEntries[3].setWriteView(new String("noAuthView").getBytes());
		groupAccessEntries[3].setNotifyView(new String("noAuthView").getBytes());

        groupAccessEntries[4] = new VacmAccessEntry(2,new String("noAuth").getBytes(),Snmp3Message.NO_AUTH_NO_PRIV);
		groupAccessEntries[4].setContextMatch(VacmAccessEntry.EXACT_MATCH);
		groupAccessEntries[4].setReadView(new String("noAuthView").getBytes());
		groupAccessEntries[4].setWriteView(new String("noAuthView").getBytes());
		groupAccessEntries[4].setNotifyView(new String("noAuthView").getBytes());

	    //Defining the values for the various views provided .
		viewFamilyEntries[0] = new VacmFamilyEntry(new String("noAuthView").getBytes(),subTree);
		viewFamilyEntries[0].setFamilyMask(mask);
		viewFamilyEntries[0].setFamilyStatus(SnmpAPI.ACTIVE);		
		viewFamilyEntries[0].setFamilyType(VacmFamilyEntry.INCLUDED);
		
		viewFamilyEntries[1] = new VacmFamilyEntry(new String("authView").getBytes(),subTree);
		viewFamilyEntries[1].setFamilyMask(mask);
		viewFamilyEntries[1].setFamilyStatus(SnmpAPI.ACTIVE);
		viewFamilyEntries[1].setFamilyType(VacmFamilyEntry.INCLUDED);

		viewFamilyEntries[2] = new VacmFamilyEntry(new String("privView").getBytes(),subTree);
		viewFamilyEntries[2].setFamilyMask(mask);
		viewFamilyEntries[2].setFamilyStatus(SnmpAPI.ACTIVE);
		viewFamilyEntries[2].setFamilyType(VacmFamilyEntry.INCLUDED);
	}
	
	//The following methods will be used by the SampleV3 class to get the configuration entries.---Balaji.
	public com.adventnet.snmp.snmp2.vacm.VacmContextEntry[] getVacmContextEntries(){
		return contextEntries;
	}
	public com.adventnet.snmp.snmp2.vacm.VacmGroupEntry[] getVacmGroupEntries(){
		return groupEntries;
	}
	public com.adventnet.snmp.snmp2.vacm.VacmAccessEntry[] getVacmAccessEntries(){
		return groupAccessEntries;
	}
	public com.adventnet.snmp.snmp2.vacm.VacmFamilyEntry[] getVacmFamilyEntries(){
		return viewFamilyEntries;
	}
}
