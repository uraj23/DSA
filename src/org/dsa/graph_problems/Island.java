package org.dsa.graph_problems;

//No of Islands 
// 1-> land
// 0-> water
//count all Islands only four directions
public class Island {
	public static void main(String[] args) {
		int [][] mat = {{1,1,0,0,1},
				        {0,1,0,1,0},
				        {1,0,0,1,1},
				        {1,1,0,0,0},
				        {1,0,1,1,1}};
		int n=mat.length,m=mat[0].length;
		int dx[]= {-1,1,0,0};
		int dy[]= {0,0,-1,1};
		int count=0;
	        for(int i=0;i<n;i++) {
	        	for(int j=0;j<m;j++) {
	        		if(mat[i][j]!=0) {
	        			count++;
	        			dfs(mat,i,j,dx,dy);
	        		}
	        	}
	        }	
	        System.out.println("count of IsLand is : "+count);
	
	}

	public static void dfs(int[][] mat, int i, int j, int[] dx, int[] dy) {
		
         mat[i][j]=0;
         for(int d=0;d<4;d++) {
        	 int x=i+dx[d];
        	 int y = j+dy[d];
        	 if(x>=0 && y>=0 && x<mat.length && y<mat[0].length && mat[x][y]!=0) {
        		 dfs(mat, x, y, dx, dy);
        	 }
         }
	}

}
