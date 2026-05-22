/* $Id: ReferenceProvider.java,v 1.2 2009/08/26 06:15:41 babji Exp $ */
//This file is used to provide the application reference to the agent

package refimpl.shoppingcart.snmp ; 

import com.adventnet.agent.application.shoppingcart.*;

public class ReferenceProvider {

	private static ShoppingCartApplication shoppingCart = null;

	public static com.adventnet.agent.application.shoppingcart.ShoppingCart getShoppingCart() {
		return shoppingCart.getShoppingCartReference();
	}

	public static void setShoppingCart(ShoppingCartApplication sca)
	{
		shoppingCart = sca;
	}

}
