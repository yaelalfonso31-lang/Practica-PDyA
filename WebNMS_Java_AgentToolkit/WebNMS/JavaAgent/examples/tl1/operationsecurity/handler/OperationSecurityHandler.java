/* $Id: OperationSecurityHandler.java,v 1.2 2009/08/26 04:29:20 babji Exp $ */
package com.myCompany.myPackage;

import java.util.*;
import com.adventnet.tl1.TL1Session;
import com.adventnet.tl1.message.*;
import com.adventnet.agent.tl1.*;
import com.adventnet.agent.tl1.security.*;

/**
* This class will be used by the user to check the necessary conditions
* to be satisfied for Operation security.If Opeartion security is
* selected then the method <b>checkPostForOperationSecurity</b> will be called.
* If other security views are selected along with user security the 
* corresponding set methods will be called having the corresponding
* informations. So these inforamtions can be obtained using getters.
* The user has to instrument the method checkPostForOperationSecurity as how
* the security restrictions are achieved for operation security.
*/

public class OperationSecurityHandler{

	private TL1UserSecurity userSecurity = null;
	
	/**
	* The TL1UserSecurity object which contains all the user security
	* informations of the user is set at run time.
	*/
	public void setTL1UserSecurity(TL1UserSecurity userSecurity){
		this.userSecurity = userSecurity;
	}

	/**
	* returns the TL1UserSecurity object which contains all the user security
	* informations of the user logged in currently.
	*/
	public TL1UserSecurity getTL1UserSecurity(){
		return userSecurity;
	}

	/**
	* This method will be called if the OpeartionSecurity is enabled
	* The user has to make the instrumentation to meet the requirements.
	* If the user wishes to send any error message if he finds the security
	* restrictions are beeing violeted he can just throw an exception like 
	* this.<b>throw new TL1AgentException("Error occured",TL1Errors.ICNV)</b>
	* @param message - the Input Message
	* @param operationTable - Hashtable contains the operation informations.
	* Here the key will be the table name (i.e views).The value will be again a
	* Hashtable and the keys of that table will be aid (row identifier) and 
	* the values will be TL1OperationSecurity object. The operation security
	* related informations can be obtained from that.
	*/
	public boolean checkPostForOperationSecurity(TL1InputMessage message,
			TL1Session session ,Hashtable operationTable) throws TL1AgentException{
		/** Implementation **/
		TL1UserSecurity userSec = getTL1UserSecurity();
		Vector userPriv = userSec.getUap();
		Hashtable table = (Hashtable)operationTable.get("gne");
		if(message.getCommandCode().toString().equalsIgnoreCase("RTRV-GNETABLE")){
			String tid = null;
			TL1AccessIdentifier aid = message.getAccessId();
			Vector aidVector = aid.getParams();
			if( aidVector != null)
			{
				tid  = ((TL1Param)aidVector.elementAt(0)).getParamValueString();	
			}
			if(tid == null)
				throw new TL1AgentException("Aid is missing ",TL1Errors.IIAC);

			TL1OperationSecurity opSec = (TL1OperationSecurity)table.get(tid);
			if(opSec == null){
				return false;
			}
			Vector channels = opSec.getRciList();
			if(!isCIDInRciValid(channels,session.getSessionClassifier().toString())){
				return false;			
			}
			Hashtable fapTable = opSec.getFapList();
			Vector mpbElements = message.getMessagePayloadBlock();
			if(mpbElements.get(0) != null){
				Vector fieldPriv = (Vector)fapTable.get(mpbElements.get(0).toString());
				if(fieldPriv == null)
					throw new TL1AgentException("Error occured",TL1Errors.ANSO);
				if(!checkForPrivileges(userPriv,fieldPriv))
					throw new TL1AgentException("Error occured",TL1Errors.ENRI);
			}else
				throw new TL1AgentException("Error occured",TL1Errors.IPMS);
		}		


		return true;
	}
	
	/** 
	* Rci list can have either CId or UID. This method verifies the
	* the given uid with the rciList. Returns true if finds otherwise 
	* returns false.
	* @param rciList - The rciList ,the list of CID's or UID's.
	* @param uid - The UID to be checked.
	*/
	
	private boolean isUIDInRciValid(Vector rciList,String uid){
		int rciSize = rciList.size();
		for(int i=0;i<rciSize;i++){
			if(rciList.get(i).toString().equals(uid))
				return true;
		}		
		return false;
	}

	/** 
	* Rci list can have either CID or UID. This method verifies the
	* the given cid with the rciList. Returns true if finds otherwise 
	* returns false.
	* @param rciList - The rciList ,the list of CID's or UID's.
	* @param uid - The CID to be checked.
	*/

	private boolean isCIDInRciValid(Vector rciList,String cid){
		int rciSize = rciList.size();
		for(int i=0;i<rciSize;i++){
			if(rciList.get(i).toString().equalsIgnoreCase(cid))
				return true;
		}		
		return false;
	}
	

	/** 
	* This method is used for checking the availablity of the fap
	* in the vector of privileges (may be chap or uap or cap).
	* If all fields privileges gets the match it returns true.
	* Otherwise returns false.
	* @param privileges - It can be CHAP or CAP or UAP.
	* @param fap - The field access privilege.
	*/
	private boolean checkForPrivileges(Vector privileges, Vector fap){
		int privSize = privileges.size();
		int fapSize  = fap.size();
		for(int i=0;i<fapSize;i++){
			for(int j=0;j<privSize;j++){
				if(fap.get(i).toString().equals(privileges.get(j)))
					return true;
			}    
		}
		return false;
	}		
}
