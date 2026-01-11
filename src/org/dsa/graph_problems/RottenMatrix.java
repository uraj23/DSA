package org.dsa.graph_problems;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

class Pair{
	int i;
	int j;
	public Pair(int i, int j) {
		this.i = i;
		this.j = j;
	}
	@Override
	public String toString() {
		return "["+ i +", "+ j +"]";
	}
	
	
}
public class RottenMatrix {
	public static void main(String[] args) {
		int [][] mat = {{1,1,0,0,1},
		                {0,1,1,1,1},
		                {0,2,0,1,1},
		                {1,1,1,0,0},
		                {1,0,1,1,1}};

		Queue<Pair> q = new LinkedList<Pair>();
		int n = mat.length, m = mat[0].length;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (mat[i][j] == 2) {
					q.add(new Pair(i, j));
				}
			}
		}
		q.add(null);
		int [] dx = {-1,1,0,0};
		int [] dy = {0,0,-1,1};
		while(q.size()>1) {
			Pair p = q.poll();
			if(p==null) {
				q.add(null);
				continue;
			}
			for(int i=0;i<4;i++) {
				int x = p.i+dx[i];
				int y = p.j+dy[i];
				if(x>=0 && y>=0 && x<n && y<m && mat[x][y]==1) {
					q.add(new Pair(x,y));
					mat[x][y]=2;
				}
	
			}
		}

		for(int [] t : mat) {
			System.out.println(Arrays.toString(t));
		}
	}

}
