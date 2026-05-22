/* $Id: ShoppingItem.java,v 1.2 2009/08/26 06:15:41 babji Exp $ */
package com.adventnet.agent.application.shoppingcart;

/**
 * This class holds information of an Item purchased by the customer.
 * The information about the pet purchased such as the name, unit cost,
 * quantity and list price are stored in this class.
 */
public class ShoppingItem {

    private String petName = null;
    private Integer unitCost = null;
    private Integer quantity = null;
    private Integer listPrice = null;

	public ShoppingItem() {
	}

    /**
     * Initializes the ShoppingItem with the parameters.
     * @param petName The name of the pet - Eg) Dog
     * @param quantity The quantity purchased.
     */
    public ShoppingItem(String petName, Integer quantity) {
        this.petName = petName;
        this.unitCost = Store.getUnitPrice(petName);
        this.quantity = quantity;
        if(unitCost != null &&
           quantity != null) {
            this.listPrice = new Integer(unitCost.intValue() * quantity.intValue());
        }
    }

    /**
     * Getter for the Pet Name. Eg) Parrot.
     * @return The name of the Pet as a String
     */
    public String getPetName() {
         return this.petName;
    }

    /**
     * Getter for the Unit Cost of this pet.
     * @return The Unit Cost in dollars
     */
    public Integer getUnitCost() {
         return this.unitCost;
    }

    /**
     * Getter for the quantity of this pet purchased.
     * @return Quantity as an Integer
     */
    public Integer getQuantity() {
        return this.quantity;
    }

    /**
     * Setter for the quantity of this pet purchased.
     * @param Quantity as an Integer
     */
    public void setQuantity(Integer qnty) {
         this.quantity = qnty;
         if(unitCost != null &&
            quantity != null) {
             this.listPrice = new Integer(unitCost.intValue() * quantity.intValue());
         }
    }

    /**
     * Getter for the List Price of this item. This is the product
     * of Unit Cost and the quantity purchased.
     * @return ListPrice in dollars.
     */
    public Integer getListPrice() {
         return this.listPrice;
    }

    /**
     * Compares this object with the Object o specified.
     * @return true if the pet names are same; false otherwise.
     *         The petname uniquely identifies the purchases.
     */
    public boolean equals(Object o) {
        if(o instanceof ShoppingItem) {
            ShoppingItem i = (ShoppingItem)o;
            return petName.equalsIgnoreCase(i.getPetName());
        } else {
            return false;
        }
    }

}
