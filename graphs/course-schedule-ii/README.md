# Course Schedule II

**Topic:** Graphs (Topological Sort)
**Difficulty:** Medium

## Problem

There are `numCourses` courses labeled `0` to `numCourses - 1`. `prerequisites[i] = [a, b]` means you must take course `b` before course `a`. Return an ordering of courses that lets you finish all of them, or an empty array if that is impossible.

**Example**
```
Input: numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]
Output: [0,1,2,3]   (or [0,2,1,3])
```

## Approach

Kahn's algorithm (BFS topological sort):

1. Add an edge `b -> a` for every prerequisite and record each course's in-degree.
2. Queue every course with in-degree 0.
3. Pop a course, append it to the result, and decrement the in-degree of its dependents, enqueueing any that reach 0.
4. If all courses were output, the result is a valid order; otherwise a cycle exists and the answer is empty.

## Complexity

- **Time:** `O(V + E)`
- **Space:** `O(V + E)`
