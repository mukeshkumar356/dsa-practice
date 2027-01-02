# DSA Practice

Data Structures & Algorithms problems, solved in Java, organized by topic. Each problem folder includes a working, tested solution plus a short write-up covering the approach and time/space complexity.

The goal is to keep this genuinely useful as a reference — not just for me, but for anyone else preparing for the same kind of problems.

## Problems Solved: 105

### Arrays & Hashing
- [Two Sum](arrays-hashing/two-sum) — hashmap, O(n)
- [Group Anagrams](arrays-hashing/group-anagrams) — letter-count key + hashmap, O(n*k) — Medium, solved 2026-10-11
- [Product of Array Except Self](arrays-hashing/product-of-array-except-self) — prefix/suffix products without division, O(n) time, O(1) extra space — Medium, solved 2026-10-25
- [Rotate Image](arrays-hashing/rotate-image) — transpose then reverse each row, in-place, O(n^2) time, O(1) space — Medium, solved 2026-11-10
- [Longest Consecutive Sequence](arrays-hashing/longest-consecutive-sequence) — hash set, count only from sequence starts, O(n) time, O(n) space — Medium, solved 2026-11-12
- [Best Time to Buy and Sell Stock](arrays-hashing/best-time-to-buy-and-sell-stock) — single pass tracking min price so far, O(n) time, O(1) space — Easy, solved 2026-11-26
- [Valid Sudoku](arrays-hashing/valid-sudoku) — one pass with row/column/box bitmasks, O(1) time and space for the fixed 9x9 board — Medium, solved 2026-12-09
- [Spiral Matrix](arrays-hashing/spiral-matrix) — four shrinking boundaries, walk each edge of the layer with guards for single row/column, O(m*n) time, O(1) extra space — Medium, solved 2026-12-23

### Strings
- [Longest Palindromic Substring](strings/longest-palindromic-substring) — expand around center, O(n^2) time, O(1) space — Medium, solved 2026-10-20
- [String to Integer (atoi)](strings/string-to-integer-atoi) — single-pass scan with pre-multiplication overflow check, O(n) time, O(1) space — Medium, solved 2026-11-04
- [Palindromic Substrings](strings/palindromic-substrings) — expand around each of the 2n-1 centers, count matches, O(n^2) time, O(1) space — Medium, solved 2026-11-30
- [Valid Palindrome](strings/valid-palindrome) — two pointers from both ends skipping non-alphanumerics, O(n) time, O(1) space — Easy, solved 2026-12-11
- [Reverse Words in a String](strings/reverse-words-in-a-string) — scan from the end skipping spaces, append each word to a StringBuilder, O(n) time, O(n) space — Medium, solved 2026-12-28

### Stacks
- [Valid Parentheses](stacks/valid-parentheses) — stack matching, O(n)
- [Daily Temperatures](stacks/daily-temperatures) — monotonic stack of indices, O(n) — Medium, solved 2026-10-12
- [Largest Rectangle in Histogram](stacks/largest-rectangle-in-histogram) — monotonic increasing stack with sentinel, O(n) — Hard, solved 2026-10-23
- [Evaluate Reverse Polish Notation](stacks/evaluate-reverse-polish-notation) — operand stack, pop right then left operand, O(n) time, O(n) space — Medium, solved 2026-11-15
- [Min Stack](stacks/min-stack) — main stack + running-minimum stack, O(1) per operation, O(n) space — Medium, solved 2026-11-24
- [Implement Queue using Stacks](stacks/implement-queue-using-stacks) — in/out stacks, transfer to out only when empty, amortized O(1) per op, O(n) space — Easy, solved 2026-12-25

### Linked List
- [Reverse Linked List](linked-list/reverse-linked-list) — iterative pointer reversal, O(n)
- [Linked List Cycle II](linked-list/linked-list-cycle-ii) — Floyd's tortoise & hare, O(n) time, O(1) space — Medium, solved 2026-10-12
- [Merge k Sorted Lists](linked-list/merge-k-sorted-lists) — min-heap of list heads, O(N log k) — Hard, solved 2026-10-24
- [Reorder List](linked-list/reorder-list) — find middle, reverse second half, interleave merge, O(n) time, O(1) space — Medium, solved 2026-11-05
- [Merge Two Sorted Lists](linked-list/merge-two-sorted-lists) — dummy head + tail pointer splicing nodes, O(m+n) time, O(1) space — Easy, solved 2026-11-18
- [Remove Nth Node From End of List](linked-list/remove-nth-node-from-end) — two pointers with dummy head, n+1 gap, single pass, O(L) time, O(1) space — Medium, solved 2026-12-01
- [Copy List with Random Pointer](linked-list/copy-list-with-random-pointer) — two-pass hash map from original node to clone, O(n) time, O(n) space — Medium, solved 2026-12-15
- [Add Two Numbers](linked-list/add-two-numbers) — walk both lists adding digits plus carry, dummy head + tail, loop until lists and carry are exhausted, O(max(m,n)) time, O(1) extra space — Medium, solved 2026-12-19

### Trees
- [Binary Tree Level Order Traversal](trees/binary-tree-level-order-traversal) — BFS, O(n)
- [Validate Binary Search Tree](trees/validate-binary-search-tree) — DFS with (lo, hi) bounds, O(n) — Medium, solved 2026-10-10
- [Binary Tree Maximum Path Sum](trees/binary-tree-maximum-path-sum) — post-order DFS with downward gains, O(n) — Hard, solved 2026-10-17
- [Lowest Common Ancestor of a Binary Tree](trees/lowest-common-ancestor) — post-order DFS, split point is the LCA, O(n) — Medium, solved 2026-11-01
- [Construct Binary Tree from Preorder and Inorder Traversal](trees/construct-binary-tree-preorder-inorder) — recursive split on inorder root index with value→index hash map, O(n) — Medium, solved 2026-11-11
- [Kth Smallest Element in a BST](trees/kth-smallest-element-in-bst) — iterative inorder traversal with a stack, stops after k pops, O(h + k) time, O(h) space — Medium, solved 2026-11-22
- [Serialize and Deserialize Binary Tree](trees/serialize-deserialize-binary-tree) — preorder DFS with `#` null markers, rebuild by consuming tokens in order, O(n) time, O(n) space — Hard, solved 2026-12-03
- [Binary Tree Right Side View](trees/binary-tree-right-side-view) — level-order BFS, take the last node of each level, O(n) time, O(w) space — Medium, solved 2026-12-05
- [Invert Binary Tree](trees/invert-binary-tree) — recursive DFS, invert both subtrees then swap them, O(n) time, O(h) space — Easy, solved 2026-12-18
- [Subtree of Another Tree](trees/subtree-of-another-tree) — DFS over root, run a same-tree comparison at each node, O(m*n) time, O(h) space — Easy, solved 2026-12-30
- [Count Good Nodes in Binary Tree](trees/count-good-nodes-in-binary-tree) — DFS carrying the max value on the path, node is good if val >= max, O(n) time, O(h) space — Medium, solved 2027-01-02

### Dynamic Programming
- [Longest Common Subsequence](dynamic-programming/longest-common-subsequence) — 2D DP table, O(m*n)
- [Coin Change](dynamic-programming/coin-change) — bottom-up DP (unbounded knapsack), O(amount * n) — Medium, solved 2026-10-09
- [Word Break](dynamic-programming/word-break) — prefix DP + hash set, O(n * L^2) — Medium, solved 2026-10-16
- [Edit Distance](dynamic-programming/edit-distance) — 2D DP with rolling rows, O(m*n) time, O(n) space — Hard, solved 2026-10-21
- [Longest Increasing Subsequence](dynamic-programming/longest-increasing-subsequence) — patience sorting with binary search on tails, O(n log n) — Medium, solved 2026-10-30
- [House Robber II](dynamic-programming/house-robber-ii) — circular array: two linear DP passes (skip first / skip last), O(n) time, O(1) space — Medium, solved 2026-11-03
- [Decode Ways](dynamic-programming/decode-ways) — prefix DP with rolling variables (1-digit / 2-digit codes), O(n) time, O(1) space — Medium, solved 2026-11-14
- [Maximum Subarray](dynamic-programming/maximum-subarray) — Kadane's algorithm: extend or restart running sum, O(n) time, O(1) space — Medium, solved 2026-11-21
- [Partition Equal Subset Sum](dynamic-programming/partition-equal-subset-sum) — 0/1 knapsack boolean DP over target = sum/2, O(n * sum) time, O(sum) space — Medium, solved 2026-11-27
- [Unique Paths](dynamic-programming/unique-paths) — 1D rolling-row DP, paths[j] += paths[j-1], O(m*n) time, O(n) space — Medium, solved 2026-12-04
- [House Robber](dynamic-programming/house-robber) — rolling DP, best[i] = max(skip, best[i-2] + nums[i]), O(n) time, O(1) space — Medium, solved 2026-12-27
- [Coin Change II](dynamic-programming/coin-change-ii) — 1D unbounded-knapsack counting DP, coins in the outer loop so combinations (not permutations) are counted, O(n * amount) time, O(amount) space — Medium, solved 2027-01-01

### Graphs
- [Number of Islands](graphs/number-of-islands) — DFS flood fill, O(rows*cols)
- [Course Schedule](graphs/course-schedule) — Kahn's topological sort (cycle detection), O(V+E)
- [Rotting Oranges](graphs/rotting-oranges) — multi-source BFS, O(rows*cols) — Medium, solved 2026-10-15
- [Network Delay Time](graphs/network-delay-time) — Dijkstra with a min-heap, O(E log V) — Medium, solved 2026-10-31
- [Clone Graph](graphs/clone-graph) — BFS with original→clone hash map, O(V+E) time, O(V) space — Medium, solved 2026-11-08
- [Pacific Atlantic Water Flow](graphs/pacific-atlantic-water-flow) — reverse DFS from each ocean's border, intersect results, O(m*n) time, O(m*n) space — Medium, solved 2026-11-16
- [Word Ladder](graphs/word-ladder) — BFS over one-letter-change neighbours with a hash set as visited, O(N * L^2 * 26) time, O(N * L) space — Hard, solved 2026-11-25
- [Course Schedule II](graphs/course-schedule-ii) — Kahn's topological sort, output pop order, empty array on cycle, O(V+E) time, O(V+E) space — Medium, solved 2026-12-12
- [Surrounded Regions](graphs/surrounded-regions) — DFS from border 'O's marking safe cells, then flip the rest, O(m*n) time, O(m*n) space — Medium, solved 2026-12-24

### Binary Search
- [Search in Rotated Sorted Array](binary-search/search-rotated-sorted-array) — modified binary search, O(log n)
- [Median of Two Sorted Arrays](binary-search/median-of-two-sorted-arrays) — binary search on partition of smaller array, O(log(min(m,n))) — Hard, solved 2026-10-22
- [Koko Eating Bananas](binary-search/koko-eating-bananas) — binary search on the answer (speed), O(n log max) time, O(1) space — Medium, solved 2026-11-13
- [Search a 2D Matrix](binary-search/search-a-2d-matrix) — binary search over the flattened m*n index space, O(log(m*n)) time, O(1) space — Medium, solved 2026-12-02
- [Find Minimum in Rotated Sorted Array](binary-search/find-minimum-in-rotated-sorted-array) — binary search comparing mid with right end, O(log n) time, O(1) space — Medium, solved 2026-12-07

### Sliding Window
- [Longest Substring Without Repeating Characters](sliding-window/longest-substring-without-repeating) — sliding window + hashmap, O(n)
- [Minimum Window Substring](sliding-window/minimum-window-substring) — sliding window with need-count array, O(|s|+|t|) — Hard, solved 2026-10-28
- [Longest Repeating Character Replacement](sliding-window/longest-repeating-character-replacement) — sliding window with max-frequency count, window never shrinks, O(n) time, O(1) space — Medium, solved 2026-11-19
- [Sliding Window Maximum](sliding-window/sliding-window-maximum) — monotonic decreasing deque of indices, front is the window max, O(n) time, O(k) space — Hard, solved 2026-12-26

### Greedy
- [Jump Game](greedy/jump-game) — greedy reachability, O(n)
- [Gas Station](greedy/gas-station) — greedy single pass with total/tank reset, O(n) time, O(1) space — Medium, solved 2026-10-26
- [Jump Game II](greedy/jump-game-ii) — greedy level-by-level (implicit BFS) tracking farthest reach, O(n) time, O(1) space — Medium, solved 2026-12-06

### Backtracking
- [Subsets](backtracking/subsets) — include/exclude backtracking, O(n * 2^n)
- [Permutations](backtracking/permutations) — backtracking with a used array, O(n * n!) — Medium, solved 2026-10-18
- [Word Search](backtracking/word-search) — DFS backtracking with in-place visited marking, O(m*n*3^L) — Medium, solved 2026-11-06
- [Combination Sum](backtracking/combination-sum) — sorted candidates, backtracking with reuse of the same index and early break, O(N^(T/M)) time, O(T/M) space — Medium, solved 2026-11-29
- [N-Queens](backtracking/n-queens) — row-by-row backtracking with column and diagonal boolean arrays, O(n!) time, O(n) space — Hard, solved 2026-12-16

### Heap
- [Kth Largest Element in an Array](heap/kth-largest-element) — min-heap capped at size k, O(n log k)
- [Top K Frequent Elements](heap/top-k-frequent-elements) — hashmap + bucket sort by frequency, O(n) — Medium, solved 2026-10-19
- [Find Median from Data Stream](heap/find-median-from-data-stream) — two heaps (max-heap lower half, min-heap upper half), O(log n) add, O(1) median — Hard, solved 2026-11-17
- [K Closest Points to Origin](heap/k-closest-points-to-origin) — max-heap capped at size k on squared distance, O(n log k) time, O(k) space — Medium, solved 2026-12-14
- [Last Stone Weight](heap/last-stone-weight) — max-heap, repeatedly smash the two heaviest and push back the difference, O(n log n) time, O(n) space — Easy, solved 2026-12-31

### Two Pointers
- [Container With Most Water](two-pointers/container-with-most-water) — two pointers from both ends, O(n)
- [Trapping Rain Water](two-pointers/trapping-rain-water) — two pointers with running left/right max, O(n) time, O(1) space — Hard, solved 2026-10-13
- [3Sum](two-pointers/3sum) — sort + fix first element, two pointers on the rest with duplicate skipping, O(n^2) time, O(1) extra space — Medium, solved 2026-11-23
- [Two Sum II - Input Array Is Sorted](two-pointers/two-sum-ii) — two pointers from both ends moving toward the target sum, O(n) time, O(1) space — Medium, solved 2026-12-22

### Intervals
- [Merge Intervals](intervals/merge-intervals) — sort + linear merge, O(n log n)
- [Insert Interval](intervals/insert-interval) — single pass: copy before, merge overlaps, copy after, O(n) — Medium, solved 2026-11-09
- [Non-overlapping Intervals](intervals/non-overlapping-intervals) — greedy: sort by end time, drop any interval starting before the last kept end, O(n log n) time, O(1) extra space — Medium, solved 2026-12-08
- [Meeting Rooms II](intervals/meeting-rooms-ii) — sort starts and ends separately, two-pointer sweep counting concurrent meetings, O(n log n) time, O(n) space — Medium, solved 2026-12-20

### Bit Manipulation
- [Single Number](bit-manipulation/single-number) — XOR trick, O(n)
- [Counting Bits](bit-manipulation/counting-bits) — DP on bits, ans[i] = ans[i>>1] + (i&1), O(n) — Easy, solved 2026-10-27
- [Missing Number](bit-manipulation/missing-number) — XOR all indices and values so present numbers cancel, O(n) time, O(1) space — Easy, solved 2026-11-28
- [Reverse Bits](bit-manipulation/reverse-bits) — shift result left and append lowest bit of n 32 times, unsigned right shift on n, O(1) time, O(1) space — Easy, solved 2026-12-17
- [Number of 1 Bits](bit-manipulation/number-of-1-bits) — Brian Kernighan's trick, n & (n-1) clears lowest set bit, loop once per set bit, O(k) time (k ≤ 32), O(1) space — Easy, solved 2026-12-29

### Recursion
- [Climbing Stairs](recursion/climbing-stairs) — Fibonacci recurrence with memoization, O(n)
- [Pow(x, n)](recursion/pow-x-n) — recursive exponentiation by squaring, long exponent to handle Integer.MIN_VALUE, O(log n) time, O(log n) space — Medium, solved 2026-12-10

### Union-Find
- [Number of Provinces](union-find/number-of-provinces) — disjoint set union, O(n^2 * alpha(n))
- [Redundant Connection](union-find/redundant-connection) — union-find, first edge closing a cycle, O(n * alpha(n)) — Medium, solved 2026-11-02

### Tries
- [Implement Trie (Prefix Tree)](tries/implement-trie) — 26-ary tree with an isEnd flag, O(L) per op
- [Design Add and Search Words Data Structure](tries/design-add-and-search-words) — trie + DFS branching on '.' wildcard, O(L) add, O(26^w * L) worst-case search — Medium, solved 2026-11-20

### Prefix Sum
- [Subarray Sum Equals K](prefix-sum/subarray-sum-equals-k) — prefix sum + hashmap, O(n)
- [Contiguous Array](prefix-sum/contiguous-array) — map 0 to -1, prefix sum + hashmap of first-seen index, O(n) time, O(n) space — Medium, solved 2026-12-21
### Sorting
- [Sort Colors](sorting/sort-colors) — Dutch National Flag three-way partition, O(n) time, O(1) space — Medium, solved 2026-11-07
- [Sort an Array](sorting/sort-an-array) — top-down merge sort with a shared buffer, stable, O(n log n) time, O(n) space — Medium, solved 2026-12-13

### Design
- [LRU Cache](design/lru-cache) — hash map + doubly linked list with sentinels, O(1) per op — Medium, solved 2026-10-29

## How each problem is organized

```
topic-name/
  problem-name/
    Solution.java   <- the actual solution, with a runnable main() for quick verification
    README.md       <- problem statement, approach explanation, complexity analysis
```

More problems get added over time, across more topics (math, design, etc.) as I keep practicing.
