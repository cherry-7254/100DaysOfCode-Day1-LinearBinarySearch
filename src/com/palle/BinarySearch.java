package com.palle;

public class BinarySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int b[]= {2,3,7,9,11,15,17,19};
int key=17;
 int first=0;
 int last=b.length-1;
 while(first<=last) {
	 int mid=(first+last)/2;
	 if(b[mid]==key) {
		 System.out.println("element found at index" + mid);
		 return;//directly exit
	 }
	 else if(key<b[mid]) {///moves to left side
		last=mid-1;
		 
	 }
	 else {
		  first=mid+1; ///moves to right side
	 }
	 
 }
 System.out.println("element not found");
	}

}
