package org.dsa.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervels {
	//sorted intervels
	//[[1,2], [2,3], [3,4]]
	//[[1,4], [2,5], [7,9]]
    //[[1,3],[2,4],[5,7],[6,8],[9,12],[10,11]]
	//[[1,10],[2,3],[4,8],[11,15]]
	
	//Not sorted intervels
    //[[6,8], [1,9], [2,4], [4,7]]
    //[[1,4],[2,3],[3,6],[5,10],[11,12],[10,11]]
	
	public static void main(String[] args) {
		int mat [][] = {{1,4},{2,3},{3,6},{5,10},{11,12},{10,11}};
		 for(int i=0;i<mat.length;i++) {
			 for(int j=i+1;j<mat.length;j++) {
				 if(mat[i][0]>mat[j][0]) {
					 int t[]=mat[i];
					 mat[i]=mat[j];
					 mat[j]=t;
				 }
			 }
		 }
		//Arrays.sort(mat,(a,b)-> a[0]-b[0]);
		System.out.println(Arrays.deepToString(mat));
		List<int[]> list = new ArrayList<int[]>();
		list.add(mat[0]);
		for(int i=1;i<mat.length;i++) {
			int t= list.get(list.size()-1)[1];
			if(t<mat[i][0]) {
				list.add(mat[i]);
			}
			else if(list.get(list.size()-1)[1]<mat[i][1]){
				list.get(list.size()-1)[1]=mat[i][1];
			}
		}
		for( int arr[] : list) {
			System.out.println(Arrays.toString(arr));
		}
	}
}
