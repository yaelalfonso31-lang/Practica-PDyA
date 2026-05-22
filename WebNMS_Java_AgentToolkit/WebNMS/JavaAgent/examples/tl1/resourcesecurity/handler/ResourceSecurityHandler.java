/* $Id: ResourceSecurityHandler.java,v 1.2 2009/08/26 04:29:20 babji Exp $ */
package com.myCompany.myPackage;

import java.util.*;
import com.adventnet.tl1.TL1Session;
import com.adventnet.tl1.message.*;
import com.adventnet.agent.tl1.*;
import com.adventnet.agent.tl1.security.*;

/**
* This class will be used by the user to check the necessary conditions
* to be satisfied for resource security.If resource security is
* selected then the method <b>checkPostForResourceSecurity</b> will be called.
* If other security views are selected along with user security the 
* corresponding set methods will be called having the corresponding
* informations. So these inforamtions can be obtained using getters.
* The user has to instrument the method checkPostForResourceSecurity as how
* the security restrictions are achieved for resource security.
*/

public class ResourceSecurityHandler{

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
	* This method will be called if the ResourceSecurity is enabled
	* The user has to make the instrumentation to meet the requirements.
	* If the user wishes to send any error message if he finds the security
	* restrictions are beeing violeted he can just throw an exception like 
	* this.<b>throw new TL1AgentException("Error occured",TL1Errors.ICNV)</b>
	* @param message - the Input Message 
	* @param sess - TL1Session 
	* @param resourceTable - Hashtable contains the Resource informations.
	* Here the key will be the resource name and the value will be 
	* TL1ResourceSecurity object. The Resource security related 
	* informations can be obtained from that.
	*/
	public boolean checkPostForResourceSecurity(TL1InputMessage mess,
			TL1Session sess,Hashtable resourceTable) throws TL1AgentException{
		TL1UserSecurity userSec = getTL1UserSecurity(); 
		Vector userPrivlileges = userSec.getUap();
		
		if(mess.getCommandCode().toString().equalsIgnoreCase("GET-MEM-FREE")){
			if(mess.getAccessId() == null)
				return false;
			if(mess.getAccessId().toString().equals("device1")){
				TL1ResourceSecurity resourceSec = (TL1ResourceSecurity)resourceTable.get("device1");
				if(resourceSec == null)
					return false;
				else{
					if(!checkForPrivileges(userPrivlileges,resourceSec.getRapList()))
						return false;
				}
			}
			else
				return false;
		}
		return true;
	}
	/**
	* This method is used for checking the availability of the rap
	* in the Vector of privileges(may be CHAP or UAP ro CAP)
	* If any privilege gets the match it returns true. 
	* Otherwise returns false.
	* @param privileges - It can be CHAP or CAP or UAP.
	* @param rap - The resource access privilege.
	*/
	private boolean checkForPrivileges(Vector privileges,Vector rap){
		int privSize = privileges.size();
		int rapSize  = rap.size();
		for(int i=0;i<rapSize;i++){
			for(int j=0;j<privSize;j++){
				if(rap.get(i).toString().equals(privileges.get(j)))
					return true;
			}
		}
		return false;
	}

}
