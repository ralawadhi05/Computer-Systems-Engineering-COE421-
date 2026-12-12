# Lab 11 — Software Testing

This quality-assurance exercise analyzes triangle classification using equivalence partitioning, boundary value analysis, black-box testing, white-box coverage and the V-model.

## Test design

| Input class | Expected behavior |
| --- | --- |
| Three equal positive sides | Equilateral |
| Two equal sides satisfying triangle inequality | Isosceles |
| Three distinct valid sides | Scalene |
| Nonpositive sides | Invalid |
| Sum of two sides equal to or below third | Invalid |

```mermaid
flowchart TD
 A[Requirements] --> B[Equivalence classes]
 A --> C[Boundary analysis]
 B --> D[Test cases and expected results]
 C --> D
 D --> E[Unit testing]
 E --> F[Integration testing]
 F --> G[System testing]
 G --> H[Acceptance testing]
```

The report also discusses static reviews, robustness, usability, performance and the importance of explicit expected results.

[Back to portfolio](../README.md)
