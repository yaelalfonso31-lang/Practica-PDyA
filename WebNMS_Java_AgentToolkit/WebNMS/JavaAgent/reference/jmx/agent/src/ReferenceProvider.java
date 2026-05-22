/* $Id: ReferenceProvider.java,v 1.2 2009/08/26 06:15:40 babji Exp $ */
// Code generated from AgentToolkit 5.0
// Any changes made will be lost if regenerated
// Please use User tags to add custom code

package refimpl.shoppingcart.jmx;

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
