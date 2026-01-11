package org.dsa.programs;

import java.util.*;

public class TreeBeauty {

    static final long MOD = 1_000_000_007L;

    static List<Integer>[] tree;
    static int[] value;
    static long answer = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] parent = new int[n + 1];
        value = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            parent[i] = sc.nextInt();
        }

        for (int i = 1; i <= n; i++) {
            value[i] = squareFree(value[i] = sc.nextInt());
        }

        // Build adjacency list
        tree = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            tree[i] = new ArrayList<>();
        }

        for (int i = 2; i <= n; i++) {
            tree[parent[i]].add(i);
        }
   
        System.out.println(tree);
        dfs(1);

        System.out.println(answer % MOD);
    }

    // DFS returns frequency map of square-free values
    static Map<Integer, Long> dfs(int u) {

        Map<Integer, Long> map = new HashMap<>();
        long beauty = 0;

        for (int v : tree[u]) {
            Map<Integer, Long> childMap = dfs(v);

            // small-to-large merge
            if (childMap.size() > map.size()) {
                Map<Integer, Long> temp = map;
                map = childMap;
                childMap = temp;
            }

            for (Map.Entry<Integer, Long> e : childMap.entrySet()) {
                int key = e.getKey();
                long cnt = e.getValue();

                long existing = map.getOrDefault(key, 0L);
                beauty = (beauty + existing * cnt) % MOD;
                map.put(key, existing + cnt);
            }
        }

        // include current node
        map.put(value[u], map.getOrDefault(value[u], 0L) + 1);

        answer = (answer + beauty) % MOD;
        return map;
    }

    // Convert number to square-free form
    static int squareFree(int x) {
        int res = 1;
        for (int i = 2; i * i <= x; i++) {
            int cnt = 0;
            while (x % i == 0) {
                x /= i;
                cnt++;
            }
            if (cnt % 2 == 1) {
                res *= i;
            }
        }
        if (x > 1) {
            res *= x;
        }
        return res;
    }
}
