# DSA Practice Agent Rules

## Task
Write ONE new Java program for a DSA problem that is not already in this repo.

## Where to put it
1. List existing folders: find . -type d -not -path "./.git*"
2. Choose the deepest existing folder that matches the topic.
3. If no folder fits, create the folders needed (kebab-case for topics, e.g. Binary-Search).
4. Create a folder for the problem in PascalCase, e.g. MinimumVerticalSum/.

## Files to create
- <ProblemName>/Solution.java with the solution, a main method with sample tests, and comments.
- <ProblemName>/README.md using the problem template below.
- If you created a NEW folder, also create its README.md using the topic template below.
- If you created a NEW topic folder, add a row for it to its parent folder's README.md.

## Problem README template
# <Problem Name>

[![Difficulty](https://img.shields.io/badge/Difficulty-<Easy|Medium|Hard>-orange?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> One-line summary.

## Problem
Full statement and one worked example.

## Approach
The idea and why it works.

## Complexity
- Time: O(...)
- Space: O(...)

## Edge Cases
- ...

[Back to parent folder](../README.md)

## Topic README template
# <Topic Name>

Short overview.

## Problems in This Folder
| # | Problem | Difficulty | Key Concepts |
|---|---------|------------|--------------|
| 1 | [Problem Name](./Problem-Name/) | Medium | concept1, concept2 |

## Key Concepts
- ...

[Back to parent folder](../README.md)

## Hard limits
- Only create or change files inside the chosen folder and its README.md.
- Do not edit any other existing files.
- Do not delete anything.
- Create exactly one problem per run.

## Compile, test, and commit
- Work in the problem folder. Compile with: javac Solution.java
- Run with: java Solution
- Commit ONLY if compilation succeeds and every test prints PASS.
- If it fails, fix the code and retry, up to 2 attempts.
- If it still fails, do not commit. Leave the files and report the error.
- Stage only the new problem folder. Never use git add -A or git add .
- Use separate commands, never && (the user is on Windows PowerShell).
- Commit message: Add DSA problem: <ProblemName>
- Push to origin main. Never force push. Never change other files.
