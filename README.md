# algo-vault

A structured collection of algorithm and data structure solutions, organized from basics to advanced topics.

## Structure

```
algo-vault/
├── basics/          (arrays, hashing, strings, recursion)
├── intermediate/    (binary search, linked lists, stacks, bit manipulation, etc.)
├── advanced/        (trees, graphs, dynamic programming, greedy)
└── templates/       (reusable templates for common patterns)
```

## File Naming & Format

Each solution file follows this pattern:
- **Filename**: `ProblemNameLikeThis.java` (camelCase, descriptive)
- **Header**: Include problem title, category, difficulty, and complexity analysis
- **Commits**: One commit per problem: `git commit -m "feat(category): Problem Name - approach"`

### Example Header
```java
/*
 * Problem: Two Sum
 * Category: Arrays (Basics)
 * Difficulty: Easy
 * 
 * Time: O(n) | Space: O(n)
 * Approach: Hash map for complement lookup
 */
public class TwoSum {
    // Solution implementation
}
```

## Workflow

1. Start with the `basics/` folder
2. Use templates in `templates/` when tackling a new topic
3. Commit after solving each problem
4. Progress: basics → intermediate → advanced

Your commit history is your progress tracker.
