# Problem: Ransom Note

## Description

This repository contains a solution to the classic coding challenge known as the **Ransom Note** problem. The core task is to determine if a specific message (the **ransom note**) can be constructed entirely by cutting out letters from a provided source document (the **magazine**).

## The Challenge

The problem is defined by the following constraints:

1.  **Source:** You are given two strings: `ransomNote` and `magazine`.
2.  **Letter Availability:** Every letter in the `magazine` can be used **only once**.
3.  **Case Sensitivity:** The operation is typically case-sensitive (e.g., 'A' is different from 'a').
4.  **Goal:** Return `true` if the `ransomNote` can be constructed from the letters in the `magazine`; otherwise, return `false`.

### Example

| Input `ransomNote` | Input `magazine` | Output | Explanation |
| :--- | :--- | :--- | :--- |
| `"a"` | `"b"` | `false` | The magazine does not contain the letter 'a'. |
| `"aa"` | `"ab"` | `false` | The magazine only has one 'a', but two are needed. |
| `"aa"` | `"aab"` | `true` | The magazine has enough 'a's (two) and one 'b'. |

## Technical Approach

My solution primarily utilizes a **frequency mapping** (or **hash map/dictionary**) approach.

1.  **Count Magazine Letters:** First, a map tracks the available count of every character in the `magazine`. This provides an inventory of usable letters.
2.  **Check Ransom Note:** Then, the code iterates through the `ransomNote`, decrementing the count for each required letter in the map.
3.  **Validation:** If at any point a required letter is **not found** in the map or its count drops **below zero**, it means the `magazine` doesn't have enough of that letter, and the function immediately returns `false`.
4.  **Success:** If the entire `ransomNote` can be processed without running out of letters, the function returns `true`.

This method ensures an efficient solution, typically running in **O(N + M) time complexity**, where N is the length of the `magazine` and M is the length of the `ransomNote`.