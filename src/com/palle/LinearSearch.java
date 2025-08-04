package com.palle;

public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]a= {4,6,1,8,9,5,12,0};
		int key=12;
		;
		
		for(int i=0;i<a.length;i++) {
			if(key==a[i]) {
				System.out.println("element is found"  + i);
				return;
			}
				
			}
		System.out.println("element is not found");
		}

	}


