/* $Id: SorterUtil.java,v 1.2 2009/08/26 04:29:17 babji Exp $ */
package examples.tables.userStorageModel.info;

import java.util.*;

public class SorterUtil {

	/**
	 * Sorting the UserInfo Vector.
	 * @param vector The UserInfo Vector with UserInfo objects.
	 */
	public static void sort(Vector vector) {
		int sizeOfToSort = vector.size();

		if (sizeOfToSort < 2)
			return;

		for (int gap =  sizeOfToSort/ 2; gap > 0; gap /= 2) {
			for (int i = gap; i < sizeOfToSort; ++i) {
				for (int j = i - gap; j >= 0; j -= gap){
					Object obj = vector.elementAt(j);
					int [] obj1  = null;
					int [] obj2  = null;

					obj1 = ((ServerInfo)obj).getInstanceIntArray();

					obj2 = ((ServerInfo)vector.elementAt(j + gap)).getInstanceIntArray();

					if (isLessThan(obj1,obj2))
						break;

					swap(vector, j, j + gap);
				}
			}
		}//end  for (int j = i - gap; j >= 0; j -= gap)
	}// end sort

	/**
	 * swap elements at i and j used by sort method.
	 * @param x The Vector
	 * @param i The index of first element to be swapped.
	 * @param j The index of element to be swapped.
	 */
	private static void swap(Vector x, int i, int j){
		Object tmp = x.elementAt(i);
		x.setElementAt(x.elementAt(j), i);
		x.setElementAt(tmp, j);
	}

	/**
	 * Check if the first object.
	 * @param obj1 The objects to be compared.
	 * @param obj1 The objects to be compared.
	 */
	private static boolean isLessThan(int[] obj1 , int[] obj2){
		int comp = compareTo(obj1,obj2);
		return ((comp < 0) ? true:false);
	}// isLessThan

	/**
	 * Compares two Integer arrays
	 * @param oid1 array of integer of oid
	 * @param oid2 array of integer of oid
	 * @return <li>-1 if first param is lesser than second <li>
	 * 0 if equal <li>
	 * 1 if first param is greater than the second param
	 */
	public static int compareTo(int[] oid1,int[] oid2){

		if (oid1 == null) {
			return -1;
		}
		if (oid2 == null) {
			return 1;
		}
		int minSize =  getMinSize(oid1,oid2);

		for (int i = 0;i <minSize;i++){
			if (oid1[i] > oid2[i]){
				return 1;
			}
			else if (oid1[i] < oid2[i]){
				return -1;
			}
		}

		if (oid1.length < oid2.length){
			return -1;
		} else if (oid1.length > oid2.length){
			return 1;
		} else
			return 0;
	}// end compareTo

	/**
	 * Get Minsize of the two arrays.
	 */
	private static int getMinSize (int[] oid1, int[] oid2){
		return ((oid1.length < oid2.length)?oid1.length:oid2.length) ;
	}

}
