package org.dsa.tries;

public class Tries {
	public void insert(TreeNode root, String word) {
		TreeNode curr = root;
		int l = word.length();
		for(int i=0;i<l;i++) {
			char ch = word.charAt(i);
			if(curr.node[ch-'a']==null) {
				curr.node[ch-'a']=new TreeNode(ch);
			}
			curr=curr.node[ch-'a'];
		}
		curr.isEnd=true;
	}
	public void printAllWords(TreeNode root ) {
        printAllWordsUtil(root, "");
    }
    public void printAllWordsUtil(TreeNode root, String prefix) {
        if (root.isEnd)
            System.out.println(prefix);
        for (int i = 0; i < 26; i++) {
            if (root.node[i] != null) {
                char ch = (char) (i + 'a');
                printAllWordsUtil(root.node[i], prefix + ch);
            }
        }
    }	
}