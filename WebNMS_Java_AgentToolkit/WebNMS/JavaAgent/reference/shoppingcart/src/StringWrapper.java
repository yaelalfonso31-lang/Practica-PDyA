/* $Id: StringWrapper.java,v 1.2 2009/08/26 06:15:41 babji Exp $ */
package com.adventnet.agent.application.shoppingcart;

/**
 * This class object can be used as a key in Maps for retrieving
 * value from the Map in a case-insensitive manner.
 */
public final class StringWrapper {

    private int hash; // cached hash code
    public String string;

    /**
     * The constructor which accepts a String as the parameter.
     */
    public StringWrapper(String str) {
        string = str;
        hash = str.toLowerCase().hashCode();
    }

    /**
     * This method returns the cached hash code
     * for better performance.
     */
    public final int hashCode() {
        return hash;
    }

    /**
     * Indicates whether some other object is "equal to" this one.
     * The String wrapped in the two objects are checked for equality, ignoring case.
     * @param obj - the reference object with which to compare.
     * @return true if this object is the same as the obj argument; false otherwise.
     */
    public final boolean equals(Object o) {
        if(o instanceof StringWrapper) {
            StringWrapper s = (StringWrapper)o;
            return string.equalsIgnoreCase(s.string);
        } else {
            return false;
        }
    }
}
