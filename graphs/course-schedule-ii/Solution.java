import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * There are numCourses courses labeled 0..numCourses-1. prerequisites[i] =
 * [a, b] means course b must be taken before course a. Return an order in
 * which all courses can be taken, or an empty array if that is impossible
 * (the prerequisite graph has a cycle).
 *
 * Approach: Kahn's algorithm (BFS topological sort). Add an edge b -> a for
 * each prerequisite and count in-degrees. Start with all courses of
 * in-degree 0, and each time a course is popped, append it to the answer and
 * decrement the in-degree of its dependents, enqueueing those that reach 0.
 * The pop order is a valid course order. If fewer than numCourses courses
 * were popped, a cycle blocks the rest, so return an empty array.
 *
 * Time complexity:  O(V + E) - each course and prerequisite is processed once
 * Space complexity: O(V + E) - adjacency list, in-degree array, queue, result
 */
public class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        int[] inDegree = new int[numCourses];
        for (int[] p : prerequisites) {
            graph.get(p[1]).add(p[0]);
            inDegree[p[0]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }

        int[] order = new int[numCourses];
        int taken = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            order[taken++] = course;
            for (int next : graph.get(course)) {
                if (--inDegree[next] == 0) {
                    queue.add(next);
                }
            }
        }
        return taken == numCourses ? order : new int[0];
    }

    // Checks that order is a permutation of all courses respecting every prerequisite.
    static boolean valid(int n, int[][] prereqs, int[] order) {
        if (order.length != n) return false;
        int[] pos = new int[n];
        java.util.Arrays.fill(pos, -1);
        for (int i = 0; i < n; i++) {
            if (order[i] < 0 || order[i] >= n || pos[order[i]] != -1) return false;
            pos[order[i]] = i;
        }
        for (int[] p : prereqs) {
            if (pos[p[1]] > pos[p[0]]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][][] cases = {
            {{1, 0}},
            {{1, 0}, {2, 0}, {3, 1}, {3, 2}},   // diamond
            {},                                  // no prerequisites
            {{1, 0}, {0, 1}},                    // cycle
            {{1, 0}, {2, 1}, {3, 2}, {1, 3}}     // cycle 1->2->3->1
        };
        int[] ns = {2, 4, 1, 2, 4};
        boolean[] solvable = {true, true, true, false, false};
        for (int i = 0; i < cases.length; i++) {
            int[] r = s.findOrder(ns[i], cases[i]);
            boolean ok = solvable[i] ? valid(ns[i], cases[i], r) : r.length == 0;
            System.out.println(java.util.Arrays.toString(r) + " -> " + (ok ? "PASS" : "FAIL"));
        }
    }
}
