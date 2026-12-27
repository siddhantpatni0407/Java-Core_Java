# Java-Core_Java

A hands-on Java repository containing core Java programs, data-structure and algorithm exercises, Java 8 Stream API
examples, Java 21 feature demonstrations, and coding questions commonly discussed in technical interviews.

## Table of Contents

- [Overview](#overview)
- [Technology Stack](#technology-stack)
- [Repository Structure](#repository-structure)
- [Codebase Mind Map](#codebase-mind-map)
- [Getting Started](#getting-started)
- [Core Java Programs](#core-java-programs)
- [Collections Framework](#collections-framework)
- [Data Structures and Algorithms](#data-structures-and-algorithms)
- [Java 8 Features](#java-8-features)
- [Java 17 Features](#java-17-features)
- [Java 21 Features](#java-21-features)
- [Interview Coding Questions](#interview-coding-questions)
- [LeetCode Problems](#leetcode-problems)
- [Database Operations and JDBC](#database-operations-and-jdbc)
- [Multithreading and Concurrency](#multithreading-and-concurrency)
- [Java Basic Concepts - Strings](#java-basic-concepts---strings)
- [Security and Cryptography](#security-and-cryptography)
- [Additional Reference Examples](#additional-reference-examples)
- [How to Contribute](#how-to-contribute)

---

## Overview

This repository is a practical learning and interview-preparation collection. Examples are organized by Java topic so
that individual concepts and coding exercises can be explored independently.

The codebase currently includes:

- Fundamental programming exercises covering numbers and strings.
- Array, List, Map, Set, and other collection-related examples.
- Java 8 features, including lambda expressions, functional interfaces, streams, collectors, Optional, and the modern
  Date/Time API.
- Java 21 feature examples, including virtual threads, sequenced collections, record patterns, and pattern-matching
  switch.
- Multithreading examples covering synchronization, locks, coordination utilities, executors, futures, fork/join, and virtual threads.
- Interview-style algorithmic problems involving arrays, strings, streams, collections, searching, sorting, and problem
  solving.
- Cryptography and hashing demonstrations.

## Repository Structure

```text
Java-Core_Java/
├── pom.xml
├── README.md
├── CODEBASE_MINDMAP.md
└── src/
    └── main/
        ├── java/
        │   ├── com/sid/
        │   │   ├── algorithm/security/
        │   │   ├── basic_programs/
        │   │   ├── collection_framework/
        │   │   ├── interview_questions/
        │   │   ├── multithreading/
        │   │   ├── java8/features/
        │   │   └── java21/features/
        │   └── org/references/java8/
        └── resources/
```

The tree above highlights the main learning areas; it is not an exhaustive listing of every source file.

## Codebase Mind Map

A repository-wide visual index of all **972 Java classes across 118 packages**, organized by their actual source folders.

See [CODEBASE_MINDMAP.md](CODEBASE_MINDMAP.md) for the full Mermaid mind map and package index.

---

## Getting Started

## Core Java Programs

**Package:** `com.sid.basic_programs`

Fundamental number, mathematical, and string exercises. Each program is a focused example with a runnable `main()`
method; reusable logic is exposed through static methods where appropriate.

### Existing programs

| Program | What it demonstrates |
|---|---|
| [Anagram.java](src/main/java/com/sid/basic_programs/Anagram.java) | Check whether two strings are anagrams |
| [ArmstrongNumber.java](src/main/java/com/sid/basic_programs/ArmstrongNumber.java) | Armstrong number validation |
| [EvenOddNumber.java](src/main/java/com/sid/basic_programs/EvenOddNumber.java) | Check even and odd numbers |
| [Factorial.java](src/main/java/com/sid/basic_programs/Factorial.java) | Factorial calculation |
| [Fibonacci.java](src/main/java/com/sid/basic_programs/Fibonacci.java) | Generate a Fibonacci sequence |
| [FibonacciSeries.java](src/main/java/com/sid/basic_programs/FibonacciSeries.java) | Fibonacci series exercise |
| [PrimeNumber.java](src/main/java/com/sid/basic_programs/PrimeNumber.java) | Prime number validation |
| [PrimeNumberInRange.java](src/main/java/com/sid/basic_programs/PrimeNumberInRange.java) | Find prime numbers in a range |
| [PrimeFactors.java](src/main/java/com/sid/basic_programs/PrimeFactors.java) | Find prime factors |
| [PalindromeNumber.java](src/main/java/com/sid/basic_programs/PalindromeNumber.java) | Numeric palindrome validation |
| [PalindromeString.java](src/main/java/com/sid/basic_programs/PalindromeString.java) | String palindrome validation |
| [LeapYear.java](src/main/java/com/sid/basic_programs/LeapYear.java) | Leap year validation |
| [LargestOfThree.java](src/main/java/com/sid/basic_programs/LargestOfThree.java) | Find the largest of three numbers |
| [SwapNumbersWithoutThirdVariable.java](src/main/java/com/sid/basic_programs/SwapNumbersWithoutThirdVariable.java) | Swap two values without a temporary variable |

### Added interview-focused programs

| Program | Problem / concept | Typical complexity |
|---|---|---:|
| [ReverseNumber.java](src/main/java/com/sid/basic_programs/ReverseNumber.java) | Reverse an integer; handles negative values and overflow | O(d) time, O(1) space |
| [SumOfDigits.java](src/main/java/com/sid/basic_programs/SumOfDigits.java) | Calculate the sum of an integer's digits | O(d) time, O(1) space |
| [CountDigits.java](src/main/java/com/sid/basic_programs/CountDigits.java) | Count digits, including zero and negative inputs | O(d) time, O(1) space |
| [GcdAndLcm.java](src/main/java/com/sid/basic_programs/GcdAndLcm.java) | Euclidean GCD and derived LCM | O(log min(a,b)) time |
| [PerfectNumber.java](src/main/java/com/sid/basic_programs/PerfectNumber.java) | Check whether a number equals the sum of its proper divisors | O(√n) time, O(1) space |
| [PowerOfNumber.java](src/main/java/com/sid/basic_programs/PowerOfNumber.java) | Exponentiation by squaring with overflow detection | O(log exponent) time |
| [ReverseString.java](src/main/java/com/sid/basic_programs/ReverseString.java) | Reverse a string using a two-pointer approach | O(n) time, O(n) output space |
| [CharacterFrequency.java](src/main/java/com/sid/basic_programs/CharacterFrequency.java) | Count character occurrences while preserving encounter order | O(n) expected time |
| [FirstNonRepeatingCharacter.java](src/main/java/com/sid/basic_programs/FirstNonRepeatingCharacter.java) | Find the first character that appears once | O(n) expected time |
| [CountVowelsAndConsonants.java](src/main/java/com/sid/basic_programs/CountVowelsAndConsonants.java) | Count English vowels and consonants in a string | O(n) time, O(1) space |
| [RemoveWhitespace.java](src/main/java/com/sid/basic_programs/RemoveWhitespace.java) | Remove whitespace from a string | O(n) time |
| [SecondLargestNumber.java](src/main/java/com/sid/basic_programs/SecondLargestNumber.java) | Find the second-largest distinct array value in one pass | O(n) time, O(1) space |

### Interview preparation notes

- **Number problems:** Practice digit extraction with `%` and `/`, overflow checks, prime checks, GCD/LCM, and divisor iteration.
- **String problems:** Practice two-pointer reversal, character-frequency maps, anagrams, and first non-repeating characters.
- **Complexity:** For every solution, be ready to explain the time and auxiliary-space complexity and relevant edge cases.
- **Input handling:** These examples use fixed sample values in `main()`; call the static methods with additional test cases when practicing.

Browse all examples in [basic_programs](src/main/java/com/sid/basic_programs/).

## Collections Framework

**Base package:** `com.sid.collection_framework`

This package contains focused examples of Java arrays and the Java Collections Framework. The examples cover collection
interfaces, common implementations, iteration, ordering, utility algorithms, and concurrent collections.

### Package overview

| Topic | Directory | Coverage |
|---|---|---|
| Arrays | [array](src/main/java/com/sid/collection_framework/array/) | Array traversal, sorting, searching, rotation, merging, duplicates, union/intersection, missing and Kth elements |
| Lists | [list](src/main/java/com/sid/collection_framework/list/) | ArrayList, LinkedList, Vector, CRUD operations, traversal, ListIterator, conversion and duplicate removal |
| Sets | [set](src/main/java/com/sid/collection_framework/set/) | HashSet, LinkedHashSet, TreeSet, uniqueness, sorted sets and range/navigation operations |
| Queues | [queue](src/main/java/com/sid/collection_framework/queue/) | FIFO queues, PriorityQueue, ArrayDeque and blocking queue implementations |
| Maps | [map](src/main/java/com/sid/collection_framework/map/) | HashMap, LinkedHashMap, TreeMap, Map methods, ConcurrentHashMap and a custom HashMap |
| Iteration | [iteration](src/main/java/com/sid/collection_framework/iteration/) | Iterator removal, fail-fast behavior and CopyOnWriteArrayList snapshot iteration |
| Utilities | [utility](src/main/java/com/sid/collection_framework/utility/) | Sorting, searching, frequency, min/max, reverse and unmodifiable collection views |

### Array examples

| Program | What it demonstrates |
|---|---|
| [ArrayOperations.java](src/main/java/com/sid/collection_framework/array/ArrayOperations.java) | Traversal and sum |
| [ArraySort.java](src/main/java/com/sid/collection_framework/array/ArraySort.java) | Array sorting |
| [ArraySum.java](src/main/java/com/sid/collection_framework/array/ArraySum.java) | Sum of array elements |
| [FindDuplicates.java](src/main/java/com/sid/collection_framework/array/FindDuplicates.java) | Find duplicate values |
| [IntersectionArrays.java](src/main/java/com/sid/collection_framework/array/IntersectionArrays.java) | Common elements in two arrays |
| [KthLargestElement.java](src/main/java/com/sid/collection_framework/array/KthLargestElement.java) | Kth largest element |
| [KthSmallestElement.java](src/main/java/com/sid/collection_framework/array/KthSmallestElement.java) | Kth smallest element |
| [LargestElement.java](src/main/java/com/sid/collection_framework/array/LargestElement.java) | Largest element |
| [MergeArrays.java](src/main/java/com/sid/collection_framework/array/MergeArrays.java) | Merge arrays |
| [MissingNumber.java](src/main/java/com/sid/collection_framework/array/MissingNumber.java) | Find a missing number |
| [RemoveDuplicates.java](src/main/java/com/sid/collection_framework/array/RemoveDuplicates.java) | Remove duplicates |
| [ReverseArray.java](src/main/java/com/sid/collection_framework/array/ReverseArray.java) | Reverse an array |
| [RotateArray.java](src/main/java/com/sid/collection_framework/array/RotateArray.java) | Rotate an array |
| [SearchElement.java](src/main/java/com/sid/collection_framework/array/SearchElement.java) | Search for an element |
| [SecondLargest.java](src/main/java/com/sid/collection_framework/array/SecondLargest.java) | Second-largest element |
| [UnionArrays.java](src/main/java/com/sid/collection_framework/array/UnionArrays.java) | Union of two arrays |

### List examples

| Program | What it demonstrates |
|---|---|
| [ArrayListDemo.java](src/main/java/com/sid/collection_framework/list/ArrayListDemo.java) | Adding elements and addAll |
| [ArrayToListExample.java](src/main/java/com/sid/collection_framework/list/ArrayToListExample.java) | Array-to-list conversion |
| [ListAccessExample.java](src/main/java/com/sid/collection_framework/list/ListAccessExample.java) | Access elements by index |
| [ListClearExample.java](src/main/java/com/sid/collection_framework/list/ListClearExample.java) | Clear list contents |
| [ListContainsExample.java](src/main/java/com/sid/collection_framework/list/ListContainsExample.java) | contains / membership check |
| [ListEmptyExample.java](src/main/java/com/sid/collection_framework/list/ListEmptyExample.java) | isEmpty check |
| [ListExample.java](src/main/java/com/sid/collection_framework/list/ListExample.java) | Basic List operations |
| [ListIterationExample.java](src/main/java/com/sid/collection_framework/list/ListIterationExample.java) | Iterate through a List |
| [ListModificationExample.java](src/main/java/com/sid/collection_framework/list/ListModificationExample.java) | Update list elements |
| [ListRemoveExample.java](src/main/java/com/sid/collection_framework/list/ListRemoveExample.java) | Remove elements |
| [ListSizeExample.java](src/main/java/com/sid/collection_framework/list/ListSizeExample.java) | List size |
| [RemoveDuplicateInArraylist.java](src/main/java/com/sid/collection_framework/list/RemoveDuplicateInArraylist.java) | Remove duplicate list values |
| [ListImplementationsExample.java](src/main/java/com/sid/collection_framework/list/ListImplementationsExample.java) | ArrayList vs LinkedList vs Vector |
| [ListIteratorExample.java](src/main/java/com/sid/collection_framework/list/ListIteratorExample.java) | Bidirectional traversal and iterator-safe edits |

### Set examples

| Program | What it demonstrates |
|---|---|
| [SetImplementationsExample.java](src/main/java/com/sid/collection_framework/set/SetImplementationsExample.java) | HashSet, LinkedHashSet and TreeSet |
| [SortedSetOperationsExample.java](src/main/java/com/sid/collection_framework/set/SortedSetOperationsExample.java) | NavigableSet lower/floor/ceiling/higher and range views |

### Queue examples

| Program | What it demonstrates |
|---|---|
| [QueueImplementationsExample.java](src/main/java/com/sid/collection_framework/queue/QueueImplementationsExample.java) | FIFO queue, PriorityQueue and ArrayDeque |
| [BlockingQueueExample.java](src/main/java/com/sid/collection_framework/queue/BlockingQueueExample.java) | ArrayBlockingQueue, LinkedBlockingQueue and PriorityBlockingQueue |

### Map examples

| Program | What it demonstrates |
|---|---|
| [MapDemo1.java](src/main/java/com/sid/collection_framework/map/MapDemo1.java) | Basic HashMap and entrySet |
| [MapDemo2.java](src/main/java/com/sid/collection_framework/map/MapDemo2.java) | Map usage example |
| [MapDemo3.java](src/main/java/com/sid/collection_framework/map/MapDemo3.java) | Map usage example |
| [MapDemo4.java](src/main/java/com/sid/collection_framework/map/MapDemo4.java) | Map usage example |
| [MapDemo5.java](src/main/java/com/sid/collection_framework/map/MapDemo5.java) | Map usage example |
| [MapDemo6.java](src/main/java/com/sid/collection_framework/map/MapDemo6.java) | Map usage example |
| [MapDemo7.java](src/main/java/com/sid/collection_framework/map/MapDemo7.java) | Map usage example |
| [MapImplementationsExample.java](src/main/java/com/sid/collection_framework/map/MapImplementationsExample.java) | HashMap vs LinkedHashMap vs TreeMap |
| [MapFunctionalOperationsExample.java](src/main/java/com/sid/collection_framework/map/MapFunctionalOperationsExample.java) | putIfAbsent, compute, merge, replaceAll and getOrDefault |
| [ConcurrentHashMapExample.java](src/main/java/com/sid/collection_framework/map/ConcurrentHashMapExample.java) | Concurrent map access and updates |
| [CustomHashMapMain.java](src/main/java/com/sid/collection_framework/map/CustomHashMapMain.java) | Basic custom HashMap with buckets and collision chaining |

### Iteration and Collections utilities

| Program | What it demonstrates |
|---|---|
| [IteratorModificationExample.java](src/main/java/com/sid/collection_framework/iteration/IteratorModificationExample.java) | Iterator.remove and CopyOnWriteArrayList snapshot iteration |
| [CollectionsUtilityExample.java](src/main/java/com/sid/collection_framework/utility/CollectionsUtilityExample.java) | Collections.sort, binarySearch, frequency, min/max, reverse and unmodifiableList |

### Important collection concepts

- **List:** Ordered and index-based; duplicates are allowed. ArrayList is typically the default choice for frequent reads.
- **Set:** Stores unique elements. HashSet has no iteration-order guarantee, LinkedHashSet preserves insertion order, and TreeSet sorts elements.
- **Queue:** Usually processes elements in FIFO order; PriorityQueue processes according to natural ordering or a Comparator.
- **Deque:** Supports insertion and removal at both ends. ArrayDeque can be used as either a queue or a stack.
- **Map:** Stores key-value pairs with unique keys. HashMap does not guarantee order, LinkedHashMap preserves encounter order, and TreeMap sorts keys.
- **Concurrent collections:** ConcurrentHashMap, CopyOnWriteArrayList and blocking queues provide concurrency-oriented behavior with different trade-offs.
- **Iterator:** Use Iterator.remove() for safe removal during traversal. Many standard collection iterators are fail-fast on structural modification outside the iterator.
- **Collections utility:** The java.util.Collections class provides reusable algorithms and wrappers; it is different from the java.util.Collection interface.

Run each standalone example from your IDE using its `main()` method. Prefer interface types such as `List`, `Set`, `Queue` and `Map` for variable declarations, choosing the implementation based on ordering, concurrency and performance requirements.

---


## Data Structures and Algorithms

**Base package:** `com.sid.data_structure`

The package is organized by data-structure and algorithm category. Each class is a standalone example with a
`main()` method, a short problem description, and time/space complexity notes.

### Sorting

**Package:** `com.sid.data_structure.sorting`

| Algorithm | Source | Average time complexity |
|---|---|---:|
| Bubble Sort | [BubbleSort.java](src/main/java/com/sid/data_structure/sorting/BubbleSort.java) | O(n²) |
| Selection Sort | [SelectionSort.java](src/main/java/com/sid/data_structure/sorting/SelectionSort.java) | O(n²) |
| Insertion Sort | [InsertionSort.java](src/main/java/com/sid/data_structure/sorting/InsertionSort.java) | O(n²) |
| Merge Sort | [MergeSort.java](src/main/java/com/sid/data_structure/sorting/MergeSort.java) | O(n log n) |
| Quick Sort | [QuickSort.java](src/main/java/com/sid/data_structure/sorting/QuickSort.java) | O(n log n) |
| Heap Sort | [HeapSort.java](src/main/java/com/sid/data_structure/sorting/HeapSort.java) | O(n log n) |
| Counting Sort | [CountingSort.java](src/main/java/com/sid/data_structure/sorting/CountingSort.java) | O(n + k) |
| Radix Sort | [RadixSort.java](src/main/java/com/sid/data_structure/sorting/RadixSort.java) | O(d(n + k)) |
| Shell Sort | [ShellSort.java](src/main/java/com/sid/data_structure/sorting/ShellSort.java) | Gap-sequence dependent |

### Searching

**Package:** `com.sid.data_structure.searching`

| Algorithm | Source | Time complexity |
|---|---|---:|
| Linear Search | [LinearSearch.java](src/main/java/com/sid/data_structure/searching/LinearSearch.java) | O(n) |
| Binary Search | [BinarySearch.java](src/main/java/com/sid/data_structure/searching/BinarySearch.java) | O(log n) |
| Jump Search | [JumpSearch.java](src/main/java/com/sid/data_structure/searching/JumpSearch.java) | O(√n) |
| Interpolation Search | [InterpolationSearch.java](src/main/java/com/sid/data_structure/searching/InterpolationSearch.java) | O(log log n) average; O(n) worst |
| Exponential Search | [ExponentialSearch.java](src/main/java/com/sid/data_structure/searching/ExponentialSearch.java) | O(log n) |

> Searching algorithms other than Linear Search generally require sorted input. Interpolation Search performs best on
> uniformly distributed sorted data.

### Core Data Structure Implementations

| Data structure / algorithm | Source | Key operations |
|---|---|---|
| Singly Linked List | [SinglyLinkedList.java](src/main/java/com/sid/data_structure/linkedlist/SinglyLinkedList.java) | Add at head/tail, delete, search, reverse |
| Array-backed Stack | [ArrayStack.java](src/main/java/com/sid/data_structure/stack/ArrayStack.java) | Push, pop, peek; automatically grows when full |
| Circular Queue | [CircularQueue.java](src/main/java/com/sid/data_structure/queue/CircularQueue.java) | Enqueue, dequeue, peek; reuses freed array slots |
| Priority Queue | [PriorityQueueExample.java](src/main/java/com/sid/data_structure/queue/PriorityQueueExample.java) | Min-heap, max-heap, custom comparator ordering |
| Deque (ArrayDeque) | [DequeExample.java](src/main/java/com/sid/data_structure/queue/DequeExample.java) | Add/remove at both ends; use as queue or stack |
| LinkedList-backed Queue | [LinkedListQueueExample.java](src/main/java/com/sid/data_structure/queue/LinkedListQueueExample.java) | FIFO queue using the Queue interface |
| ConcurrentLinkedQueue | [ConcurrentLinkedQueueExample.java](src/main/java/com/sid/data_structure/queue/ConcurrentLinkedQueueExample.java) | Thread-safe, non-blocking FIFO queue |
| ArrayBlockingQueue | [ArrayBlockingQueueExample.java](src/main/java/com/sid/data_structure/queue/ArrayBlockingQueueExample.java) | Bounded blocking queue for producer-consumer workflows |
| Binary Search Tree | [BinarySearchTree.java](src/main/java/com/sid/data_structure/tree/BinarySearchTree.java) | Insert, search, delete, inorder/preorder/postorder traversal |
| Graph Traversal | [GraphTraversal.java](src/main/java/com/sid/data_structure/graph/GraphTraversal.java) | Adjacency list, BFS, iterative DFS |

**Complexity highlights**

- Linked list: head insertion is O(1); search and deletion by value are O(n).
- Stack: push is O(1) amortized; pop and peek are O(1).
- Circular queue: enqueue, dequeue, and peek are O(1).
- Binary Search Tree: operations are O(log n) on average and O(n) in the worst case for a skewed tree.
- Graph traversal: BFS and DFS take O(V + E) with an adjacency-list representation.

Run each class independently from your IDE or invoke its `main()` method. The stack and basic queue implementations are integer-based learning examples; the linked list, tree, and graph use focused APIs to make the core operations clear.

Queue implementation notes:
- `PriorityQueue` retrieves the least (or comparator-highest) element first; its iterator is not sorted.
- `ArrayDeque` is a resizable double-ended queue and is usually preferred over the legacy `Stack` class for stack behavior.
- `ConcurrentLinkedQueue` is thread-safe and non-blocking, but unbounded.
- `ArrayBlockingQueue` is bounded and supports blocking producer-consumer coordination.

---

## Java 8 Features

**Base package:** `com.sid.java8.features`

Explore Java 8 language and library features through focused examples.

| Topic                 | Directory                                                                        | Coverage                                                        |
|-----------------------|----------------------------------------------------------------------------------|-----------------------------------------------------------------|
| Lambda expressions    | [lambda](src/main/java/com/sid/java8/features/lambda/)                           | Lambda syntax, sorting, functional-style implementation         |
| Functional interfaces | [functionalinterface](src/main/java/com/sid/java8/features/functionalinterface/) | Predicate, Function, Consumer, Supplier, BiFunction             |
| Method references     | [methodreference](src/main/java/com/sid/java8/features/methodreference/)         | Static, instance, and constructor references                    |
| Stream API            | [stream](src/main/java/com/sid/java8/features/stream/)                           | Intermediate and terminal operations                            |
| Stream basics         | [stream/basics](src/main/java/com/sid/java8/features/stream/basics/)             | Filtering, mapping, sorting, grouping, reducing, matching       |
| Optional              | [optional](src/main/java/com/sid/java8/features/optional/)                       | Safe null handling, map, flatMap, orElse, orElseThrow           |
| Collectors            | [collectors](src/main/java/com/sid/java8/features/collectors/)                   | Collecting and aggregating stream results                       |
| Parallel streams      | [parallelstreams](src/main/java/com/sid/java8/features/parallelstreams/)         | Parallel stream processing                                      |
| Date and Time API     | [datetime](src/main/java/com/sid/java8/features/datetime/)                       | LocalDate, LocalDateTime, Instant, Duration, Period, formatting |
| Default methods       | [defaultmethods](src/main/java/com/sid/java8/features/defaultmethods/)           | Interface default methods                                       |
| CompletableFuture     | [completablefuture](src/main/java/com/sid/java8/features/completablefuture/)     | Asynchronous task composition                                   |

Recommended examples:

- [FilterAndMap.java](src/main/java/com/sid/java8/features/stream/basics/FilterAndMap.java)
- [FlatMapExample.java](src/main/java/com/sid/java8/features/stream/basics/FlatMapExample.java)
- [GroupByExample.java](src/main/java/com/sid/java8/features/stream/basics/GroupByExample.java)
- [OptionalMapFlatMap.java](src/main/java/com/sid/java8/features/optional/OptionalMapFlatMap.java)
- [CompletableFutureExample.java](src/main/java/com/sid/java8/features/completablefuture/CompletableFutureExample.java)

## Java 17 Features

**Package:** `com.sid.java17.features`

Examples cover features finalized in Java 17 and selected standard-library improvements introduced in earlier releases
that are available on Java 17. Each class is independently runnable.

| Topic | Example | What it demonstrates |
|---|---|---|
| Language | [RecordsExample.java](src/main/java/com/sid/java17/features/language/RecordsExample.java) | Records, compact constructors and value semantics |
| Language | [SealedClassesExample.java](src/main/java/com/sid/java17/features/language/SealedClassesExample.java) | Sealed interfaces and permitted implementations |
| Language | [PatternMatchingInstanceofExample.java](src/main/java/com/sid/java17/features/language/PatternMatchingInstanceofExample.java) | Pattern matching for instanceof |
| Language | [SwitchExpressionsExample.java](src/main/java/com/sid/java17/features/language/SwitchExpressionsExample.java) | Switch expressions and arrow labels |
| Language | [TextBlocksExample.java](src/main/java/com/sid/java17/features/language/TextBlocksExample.java) | Multi-line text blocks |
| Language | [LocalVariableTypeInferenceExample.java](src/main/java/com/sid/java17/features/language/LocalVariableTypeInferenceExample.java) | Local variable type inference with var |
| Language | [PrivateInterfaceMethodsExample.java](src/main/java/com/sid/java17/features/language/PrivateInterfaceMethodsExample.java) | Private interface methods |
| Collections | [CollectionFactoryMethodsExample.java](src/main/java/com/sid/java17/features/collections/CollectionFactoryMethodsExample.java) | List.of and Set.of |
| Collections | [MapFactoryMethodsExample.java](src/main/java/com/sid/java17/features/collections/MapFactoryMethodsExample.java) | Map.of and Map.ofEntries |
| Collections | [CopyOfExample.java](src/main/java/com/sid/java17/features/collections/CopyOfExample.java) | Unmodifiable collection snapshots |
| Streams | [StreamToListExample.java](src/main/java/com/sid/java17/features/streams/StreamToListExample.java) | Stream.toList |
| Streams | [StreamMapMultiExample.java](src/main/java/com/sid/java17/features/streams/StreamMapMultiExample.java) | Stream.mapMulti |
| Streams | [StreamTakeWhileDropWhileExample.java](src/main/java/com/sid/java17/features/streams/StreamTakeWhileDropWhileExample.java) | takeWhile and dropWhile |
| Streams | [CollectorsEnhancementsExample.java](src/main/java/com/sid/java17/features/streams/CollectorsEnhancementsExample.java) | filtering, mapping and teeing collectors |
| Strings | [StringEnhancementsExample.java](src/main/java/com/sid/java17/features/strings/StringEnhancementsExample.java) | isBlank, strip, lines and repeat |
| Strings | [StringTransformExample.java](src/main/java/com/sid/java17/features/strings/StringTransformExample.java) | transform and indent |
| Optional | [OptionalEnhancementsExample.java](src/main/java/com/sid/java17/features/optional/OptionalEnhancementsExample.java) | isEmpty and ifPresentOrElse |
| I/O | [FilesReadWriteStringExample.java](src/main/java/com/sid/java17/features/io/FilesReadWriteStringExample.java) | Files.readString and writeString |
| I/O | [PathOfExample.java](src/main/java/com/sid/java17/features/io/PathOfExample.java) | Path.of |
| Utility | [HexFormatExample.java](src/main/java/com/sid/java17/features/util/HexFormatExample.java) | Hexadecimal conversion with HexFormat (Java 17) |
| Utility | [RandomGeneratorExample.java](src/main/java/com/sid/java17/features/util/RandomGeneratorExample.java) | RandomGenerator API |
| Process | [ProcessHandleExample.java](src/main/java/com/sid/java17/features/process/ProcessHandleExample.java) | Current process metadata |
| Concurrency | [CompletableFutureTimeoutExample.java](src/main/java/com/sid/java17/features/concurrency/CompletableFutureTimeoutExample.java) | CompletableFuture timeout and fallback |
| Concurrency | [CompletableFutureDelayedExecutorExample.java](src/main/java/com/sid/java17/features/concurrency/CompletableFutureDelayedExecutorExample.java) | Delayed asynchronous task execution |
| HTTP | [HttpClientBuilderExample.java](src/main/java/com/sid/java17/features/http/HttpClientBuilderExample.java) | Configuring the standard HttpClient |

### Important notes

- **Java 17 final features:** Records, sealed classes/interfaces, pattern matching for instanceof, and the standard HexFormat API.
- **Earlier additions available in Java 17:** Text blocks, switch expressions, var, collection factory methods, Stream.toList, mapMulti, String enhancements, Optional enhancements, Files.readString/writeString, and HttpClient.
- **Preview features:** Pattern matching for switch and other preview APIs are intentionally not used here; they are not final in Java 17.
- **JVM and runtime:** Strong encapsulation of JDK internals affects reflective access to non-public JDK implementation details.
- **Compatibility:** These examples use Java 17 language/API capabilities. The repository-wide Maven compiler target remains Java 21.

Run each class independently with JDK 17 or later.

---

## Java 21 Features

**Base package:** `com.sid.java21.features`

Examples are grouped by topic. Existing classes are retained and relocated into feature-oriented packages. APIs introduced
before Java 21 are identified separately so the examples do not imply that every API below originated in Java 21.
The repository-wide Maven compiler target remains Java 21.

### Finalized Java 21 features

| Feature | Example | Coverage |
|---|---|---|
| Virtual threads (JEP 444) | [VirtualThreadsExample.java](src/main/java/com/sid/java21/features/concurrency/VirtualThreadsExample.java) | Virtual-thread-per-task executor |
| Virtual threads | [VirtualThreadFibonacci.java](src/main/java/com/sid/java21/features/concurrency/VirtualThreadFibonacci.java) | Concurrent task execution and result collection |
| Thread API | [ThreadAPIExample.java](src/main/java/com/sid/java21/features/concurrency/ThreadAPIExample.java) | Virtual/platform thread builders and isVirtual |
| Executor lifecycle | [ExecutorServiceAutoCloseableExample.java](src/main/java/com/sid/java21/features/concurrency/ExecutorServiceAutoCloseableExample.java) | ExecutorService as AutoCloseable |
| Sequenced collections (JEP 431) | [SequencedCollectionExample.java](src/main/java/com/sid/java21/features/collections/SequencedCollectionExample.java) | SequencedSet endpoint methods and reverse view |
| Sequenced collections | [SequencedCollectionOperationsExample.java](src/main/java/com/sid/java21/features/collections/SequencedCollectionOperationsExample.java) | SequencedCollection endpoint operations |
| Sequenced collections | [SequencedMapExample.java](src/main/java/com/sid/java21/features/collections/SequencedMapExample.java) | SequencedMap endpoint entries and reversed view |
| Pattern matching for switch (JEP 441) | [PatternMatchingSwitchExample.java](src/main/java/com/sid/java21/features/language/PatternMatchingSwitchExample.java) | Type patterns in switch |
| Pattern matching for switch | [PatternMatchingSwitchGuardExample.java](src/main/java/com/sid/java21/features/language/PatternMatchingSwitchGuardExample.java) | Guarded patterns using when |
| Pattern matching for switch | [NullHandlingSwitch.java](src/main/java/com/sid/java21/features/language/NullHandlingSwitch.java) | Explicit null case |
| Record patterns (JEP 440) | [RecordPatternExample.java](src/main/java/com/sid/java21/features/records/RecordPatternExample.java) | Deconstruct records in instanceof |
| Key Encapsulation Mechanism (JEP 452) | [KeyEncapsulationMechanismExample.java](src/main/java/com/sid/java21/features/security/KeyEncapsulationMechanismExample.java) | KEM encapsulation and decapsulation |
| Generational ZGC (JEP 439) | [GenerationalZgcExample.java](src/main/java/com/sid/java21/features/runtime/GenerationalZgcExample.java) | Inspect collectors and JVM launch flags |

### Related JDK APIs available on Java 21

These examples remain useful on JDK 21, but the APIs themselves were introduced earlier.

| Example | API / concept |
|---|---|
| [CopyOfExample.java](src/main/java/com/sid/java21/features/collections/CopyOfExample.java) | Collection copyOf (Java 10) |
| [AdvancedDateTimeExample.java](src/main/java/com/sid/java21/features/api/AdvancedDateTimeExample.java) | java.time parsing and time zones |
| [HttpClientExample.java](src/main/java/com/sid/java21/features/api/HttpClientExample.java) | HTTP Client (Java 11) |
| [RandomGeneratorExample.java](src/main/java/com/sid/java21/features/api/RandomGeneratorExample.java) | RandomGenerator (Java 17) |
| [SecureRandomGeneratorExample.java](src/main/java/com/sid/java21/features/api/SecureRandomGeneratorExample.java) | SecureRandom for security-sensitive values |
| [StringEnhancementsExample.java](src/main/java/com/sid/java21/features/strings/StringEnhancementsExample.java) | translateEscapes and stripIndent |
| [StripIndentExample.java](src/main/java/com/sid/java21/features/strings/StripIndentExample.java) | Text blocks and stripIndent |
| [DefaultMethodExample.java](src/main/java/com/sid/java21/features/compatibility/DefaultMethodExample.java) | Interface default methods (Java 8) |
| [JSONToRecordExample.java](src/main/java/com/sid/java21/features/records/JSONToRecordExample.java) | Jackson mapping into nested records |

### Java 21 preview APIs and language previews

Preview examples are stored outside Maven's default source tree in `src/preview/java`. They require JDK 21 and both
compilation and execution with `--enable-preview --release 21`. Preview APIs are version-specific and can change or be
removed in later releases.

| Preview | Example | JEP / status in Java 21 |
|---|---|---|
| Structured Concurrency | [StructuredConcurrencyExample.java](src/preview/java/com/sid/java21/features/preview/StructuredConcurrencyExample.java) | JEP 453, first preview |
| Structured concurrent HTTP calls | [ConcurrentAPICallsExample.java](src/preview/java/com/sid/java21/features/preview/ConcurrentAPICallsExample.java) | Uses JEP 453 |
| Foreign Function & Memory API | [ForeignAPIExample.java](src/preview/java/com/sid/java21/features/preview/ForeignAPIExample.java) | JEP 442, third preview |
| Scoped Values | [ScopedValuesExample.java](src/preview/java/com/sid/java21/features/preview/ScopedValuesExample.java) | JEP 446, first preview |
| String Templates | [StringTemplatesExample.java](src/preview/java/com/sid/java21/features/preview/StringTemplatesExample.java) | JEP 430, first preview; later withdrawn |
| Unnamed Patterns and Variables | [UnnamedPatternsExample.java](src/preview/java/com/sid/java21/features/preview/UnnamedPatternsExample.java) | JEP 443, first preview |

Compile preview sources separately from the repository root:

```bash
javac --enable-preview --release 21 -d target/preview-classes src/preview/java/com/sid/java21/features/preview/*.java
java --enable-preview -cp target/preview-classes com.sid.java21.features.preview.StructuredConcurrencyExample
```

**Package layout:** `language`, `records`, `collections`, `concurrency`, `api`, `strings`, `security`,
`runtime`, `compatibility`; preview-only sources are under `src/preview/java`.

---

## Interview Coding Questions

**Package:** `com.sid.interview_questions`

This package contains standalone coding exercises covering common technical interview patterns.

### Strings

| Problem                                        | Source                                                                                                                                       |
|------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------|
| First non-repeating character                  | [FirstNonRepeatingCharacter.java](src/main/java/com/sid/interview_questions/FirstNonRepeatingCharacter.java)                                 |
| Longest substring without repeating characters | [LongestSubstringWithoutRepeatingCharacters.java](src/main/java/com/sid/interview_questions/LongestSubstringWithoutRepeatingCharacters.java) |
| Longest substring length and all longest substrings (sliding window) | [LongestSubstring.java](src/main/java/com/sid/interview_questions/LongestSubstring.java) |
| Character and word occurrences                 | [CharacterAndWordOccurrences.java](src/main/java/com/sid/interview_questions/CharacterAndWordOccurrences.java)                               |
| Repeated characters                            | [FindRepeatedCharacters.java](src/main/java/com/sid/interview_questions/FindRepeatedCharacters.java)                                         |
| Sort characters by frequency                   | [SortCharactersByFrequency.java](src/main/java/com/sid/interview_questions/SortCharactersByFrequency.java)                                   |
| Consecutive repeating characters               | [FindConsecutiveRepeatingCharacters.java](src/main/java/com/sid/interview_questions/FindConsecutiveRepeatingCharacters.java)                 |
| Minimum substrings with unique characters       | [MinimumUniqueCharacterSubstrings.java](src/main/java/com/sid/interview_questions/MinimumUniqueCharacterSubstrings.java)                     |
| Highest odd number substring                   | [HighestOddNumberSubstring.java](src/main/java/com/sid/interview_questions/HighestOddNumberSubstring.java)                                   |
| Group strings by length                        | [GroupStringsByLength.java](src/main/java/com/sid/interview_questions/GroupStringsByLength.java)                                             |

### Maps, Frequency Counting and Ranking

| Problem | Source |
|---|---|
| Find the Top K most frequently searched keywords; break ties alphabetically | [TopKFrequentSearchKeywords.java](src/main/java/com/sid/interview_questions/TopKFrequentSearchKeywords.java) |

### Arrays and Searching

| Problem | Source | Approaches |
|---|---|---|
| Find largest number in an integer array | [FindLargestNumberInArray.java](src/main/java/com/sid/interview_questions/FindLargestNumberInArray.java) | Single pass, sorting, streams |
| Find second-largest distinct number in an integer array | [FindSecondLargestNumberInArray.java](src/main/java/com/sid/interview_questions/FindSecondLargestNumberInArray.java) | Single pass, sorting, TreeSet |
| Find Nth-highest distinct number in an integer array | [FindNthHighestNumberInArray.java](src/main/java/com/sid/interview_questions/FindNthHighestNumberInArray.java) | Sorting, TreeSet, min-heap, streams |

**Array ranking notes:** These programs use one-based ranking and count distinct values. For example, the second-largest value ignores duplicate occurrences of the maximum. Invalid ranks, empty arrays, null arrays, and arrays without enough distinct values are handled explicitly.


| Problem                                                            | Source                                                                                                       |
|--------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------|
| Two Sum                                                            | [TwoSum.java](src/main/java/com/sid/interview_questions/TwoSum.java)                                         |
| Three Sum                                                          | [ThreeSum.java](src/main/java/com/sid/interview_questions/ThreeSum.java)                                     |
| Find common elements in arrays                                     | [FindCommonElementsInArrays.java](src/main/java/com/sid/interview_questions/FindCommonElementsInArrays.java) |
| Find the missing number in an array containing numbers from 0 to N | [MissingNumber.java](src/main/java/com/sid/interview_questions/MissingNumber.java)                           |
| Search in sorted 2D matrix                                         | [SearchInSorted2DMatrix.java](src/main/java/com/sid/interview_questions/SearchInSorted2DMatrix.java)         |
| Generate power set                                                 | [GeneratePowerSet.java](src/main/java/com/sid/interview_questions/GeneratePowerSet.java)                     |
| Daily temperatures                                                 | [DailyTemperatures.java](src/main/java/com/sid/interview_questions/DailyTemperatures.java)                   |
| Stable threshold split                                             | [StableThresholdSplit.java](src/main/java/com/sid/interview_questions/StableThresholdSplit.java)             |
| Sort an array in descending order using multiple approaches | [SortArrayDescending.java](src/main/java/com/sid/interview_questions/SortArrayDescending.java) |
| Sort an array in ascending order using multiple approaches | [SortArrayAscending.java](src/main/java/com/sid/interview_questions/SortArrayAscending.java) |
| Maximum stock profit                                               | [StockMaximumProfit.java](src/main/java/com/sid/interview_questions/StockMaximumProfit.java)                 |
| Balanced brackets                                                  | [BalancedBrackets.java](src/main/java/com/sid/interview_questions/BalancedBrackets.java)                     |

### Recursion and Dynamic Programming

| Problem | Source | Approaches |
|---|---|---|
| Climbing stairs (1 or 2 steps at a time) | [ClimbingStairs.java](src/main/java/com/sid/interview_questions/ClimbingStairs.java) | Backtracking to print all combinations; recursion, memoization, tabulation, and space-optimized dynamic programming to count ways |

For `n = 4`, the program prints five ordered combinations: `[1, 1, 1, 1]`, `[1, 1, 2]`, `[1, 2, 1]`, `[2, 1, 1]`, and `[2, 2]`. The counting approaches use the recurrence `ways(n) = ways(n - 1) + ways(n - 2)`, with `ways(0) = ways(1) = 1`. The count methods return a `long` and validate inputs up to 91 steps to avoid numeric overflow.

| Approach | Time | Auxiliary space |
|---|---:|---:|
| Backtracking (generate all combinations) | O(2^n) worst case, excluding output-copy costs | O(n) recursion/path |
| Plain recursion (count) | O(2^n) | O(n) |
| Memoization (count) | O(n) | O(n) |
| Tabulation (count) | O(n) | O(n) |
| Space-optimized DP (count) | O(n) | O(1) |
| Java Streams (count) | O(n) | O(1) auxiliary space (sequential stream) |

### Java 8 Streams and Collections

| Problem                                    | Source                                                                                                                                   |
|--------------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------|
| Filter valid integers from strings         | [FilterValidIntegers.java](src/main/java/com/sid/interview_questions/FilterValidIntegers.java)                                           |
| Flatten and sort a nested list             | [FlattenAndSortNestedListDescending.java](src/main/java/com/sid/interview_questions/FlattenAndSortNestedListDescending.java)             |
| Move zeros to the end                      | [MoveZerosToEnd.java](src/main/java/com/sid/interview_questions/MoveZerosToEnd.java)                                                     |
| Sum digits in an integer array             | [SumOfDigitsInIntegerArray.java](src/main/java/com/sid/interview_questions/SumOfDigitsInIntegerArray.java)                               |
| Product feature stream operations          | [ProductFeatureStreamOperations.java](src/main/java/com/sid/interview_questions/ProductFeatureStreamOperations.java)                     |
| Sort employees by name and DOB             | [SortEmployeesByNameAndDob.java](src/main/java/com/sid/interview_questions/SortEmployeesByNameAndDob.java)                               |
| Increase salary and filter employees       | [IncreaseSalaryAndFilterEmployees.java](src/main/java/com/sid/interview_questions/IncreaseSalaryAndFilterEmployees.java)                 |
| Top three paid employees per department    | [TopThreeHighestPaidEmployeesByDepartment.java](src/main/java/com/sid/interview_questions/TopThreeHighestPaidEmployeesByDepartment.java) |
| Highest and second-highest employee salary | [HighestAndSecondHighestEmployeeSalary.java](src/main/java/com/sid/interview_questions/HighestAndSecondHighestEmployeeSalary.java)       |
| Nth-highest employee salary                | [NthHighestEmployeeSalary.java](src/main/java/com/sid/interview_questions/NthHighestEmployeeSalary.java)                                 |
| Find duplicate numbers in a list using Java 8 Streams | [FindDuplicateNumbers.java](src/main/java/com/sid/interview_questions/FindDuplicateNumbers.java) |
| Calculate the sum of numbers using Java 8 Streams | [SumUsingStreams.java](src/main/java/com/sid/interview_questions/SumUsingStreams.java) |
| Calculate the average of numbers using Java 8 Streams | [AverageUsingStreams.java](src/main/java/com/sid/interview_questions/AverageUsingStreams.java) |
| Find minimum and maximum values using Streams | [MinMaxUsingStreams.java](src/main/java/com/sid/interview_questions/MinMaxUsingStreams.java) |
| Filter employees using multiple predicates | [FilterEmployeesUsingPredicate.java](src/main/java/com/sid/interview_questions/FilterEmployeesUsingPredicate.java) |
| Convert a list of strings to uppercase using Streams | [ConvertStringsToUpperCase.java](src/main/java/com/sid/interview_questions/ConvertStringsToUpperCase.java) |
| Sort employee objects using Comparator and Lambda | [SortEmployeesUsingComparator.java](src/main/java/com/sid/interview_questions/SortEmployeesUsingComparator.java) |
| Group employees by department using groupingBy() | [GroupEmployeesByDepartment.java](src/main/java/com/sid/interview_questions/GroupEmployeesByDepartment.java) |
| Check whether any element matches a condition using anyMatch() | [AnyMatchExample.java](src/main/java/com/sid/interview_questions/AnyMatchExample.java) |
| Concatenate strings using reduce() | [ConcatenateStringsUsingReduce.java](src/main/java/com/sid/interview_questions/ConcatenateStringsUsingReduce.java) |
| Remove duplicate elements using distinct() | [RemoveDuplicatesUsingStreams.java](src/main/java/com/sid/interview_questions/RemoveDuplicatesUsingStreams.java) |
| Find the median of an integer array | [FindMedian.java](src/main/java/com/sid/interview_questions/FindMedian.java) |
| Generate Cartesian product of two lists | [CartesianProduct.java](src/main/java/com/sid/interview_questions/CartesianProduct.java) |
| Calculate cumulative sum of an array | [CumulativeSum.java](src/main/java/com/sid/interview_questions/CumulativeSum.java) |

### String Manipulation

| Problem | Source | Approaches | Complexity |
|---|---|---|---|
| Reverse each word without changing word order | [ReverseEachWord.java](src/main/java/com/sid/interview_questions/ReverseEachWord.java) | StringBuilder, two pointers, Java 8 Streams, character-array scan, stack, recursion | O(n) for the first five approaches; recursion can take O(n²) due to string copying |

The program includes the problem definition, sample input/output, runnable `main()` method, and all six approaches in one class. The character-array approach preserves all whitespace characters; the other token-based approaches preserve repeated, leading, and trailing literal spaces.

### Cache Design

| Problem | Source | Approach | Complexity |
|---|---|---|---|
| Implement an LFU (Least Frequently Used) cache | [LFUCache.java](src/main/java/com/sid/interview_questions/LFUCache.java) | HashMap for values and frequencies, plus frequency buckets backed by LinkedHashSet | O(1) average for get() and put() |

The implementation evicts the least frequently used key. When multiple keys share the minimum frequency, it evicts the least recently used key among them (LRU tie-breaking). A new key starts at frequency 1; both get() and updating an existing key with put() increase its frequency. A cache with zero capacity stores no entries.

### Data Structures and Object-Oriented Exercises

| Problem                           | Source                                                                                                             |
|-----------------------------------|--------------------------------------------------------------------------------------------------------------------|
| Binary tree level-order traversal | [BinaryTreeLevelOrderTraversal.java](src/main/java/com/sid/interview_questions/BinaryTreeLevelOrderTraversal.java) |
| Cinema booking system             | [CinemaBookingSystem.java](src/main/java/com/sid/interview_questions/CinemaBookingSystem.java)                     |
| Top-performing students           | [TopPerformingStudents.java](src/main/java/com/sid/interview_questions/TopPerformingStudents.java)                 |
| Convert words to number           | [ConvertWordsToNumber.java](src/main/java/com/sid/interview_questions/ConvertWordsToNumber.java)                   |

For the complete list, browse [all interview question source files](src/main/java/com/sid/interview_questions/).

---

## HackerRank Solutions

**Package:** `com.sid.hackerrank`

This package contains algorithmic challenges and problem-solving exercises inspired by HackerRank. Existing solutions have also been reviewed and corrected for the issues noted below.

| Program | Problem / Description |
|---|---|
| [DNSCache.java](src/main/java/com/sid/hackerrank/DNSCache.java) | Simulate URL lookups using an LRU DNS cache and cumulative lookup time |
| [FizzBuzz.java](src/main/java/com/sid/hackerrank/FizzBuzz.java) | Print Fizz, Buzz, or FizzBuzz for a range of numbers |
| [SumOfKPrimeNumbers.java](src/main/java/com/sid/hackerrank/SumOfKPrimeNumbers.java) | Determine whether a number can be expressed as the sum of exactly K primes |
| [TotalExecutionTime.java](src/main/java/com/sid/hackerrank/TotalExecutionTime.java) | Calculate the sum of task durations, counting overlapping tasks separately |
| [ZigzagTraversal.java](src/main/java/com/sid/hackerrank/ZigzagTraversal.java) | Traverse a rectangular matrix diagonally in alternating zigzag directions |
| [LeftRotation.java](src/main/java/com/sid/hackerrank/LeftRotation.java) | Rotate an array left by D positions |
| [HourglassSum.java](src/main/java/com/sid/hackerrank/HourglassSum.java) | Find the maximum hourglass sum in a 6 × 6 matrix |
| [NewYearChaos.java](src/main/java/com/sid/hackerrank/NewYearChaos.java) | Count minimum bribes or detect a too-chaotic queue |
| [SparseArrays.java](src/main/java/com/sid/hackerrank/SparseArrays.java) | Count occurrences of query strings efficiently |
| [BalancedBrackets.java](src/main/java/com/sid/hackerrank/BalancedBrackets.java) | Validate balanced brackets using a stack |
| [SherlockAndAnagrams.java](src/main/java/com/sid/hackerrank/SherlockAndAnagrams.java) | Count pairs of anagrammatic substrings |
| [ValidAnagramCheck.java](src/main/java/com/sid/hackerrank/ValidAnagramCheck.java) | Check whether two lowercase strings contain the same characters with identical frequencies |
| [MinimumWindowSubstring.java](src/main/java/com/sid/hackerrank/MinimumWindowSubstring.java) | Find the shortest case-sensitive substring containing all characters of the target, including duplicates |
| [LongestSubstringWithKDistinctCharacters.java](src/main/java/com/sid/hackerrank/LongestSubstringWithKDistinctCharacters.java) | Find the length of the longest substring containing exactly K distinct characters using a sliding window |
| [SecondHighestNumber.java](src/main/java/com/sid/hackerrank/SecondHighestNumber.java) | Find the second-highest distinct integer for each test case; reads array values across multiple input lines |
| [MinimumSwaps2.java](src/main/java/com/sid/hackerrank/MinimumSwaps2.java) | Find minimum swaps to sort a permutation |
| [ArrayManipulation.java](src/main/java/com/sid/hackerrank/ArrayManipulation.java) | Apply range updates using a difference array and prefix sums |
| [FrequencyQueries.java](src/main/java/com/sid/hackerrank/FrequencyQueries.java) | Support insert, delete and frequency-existence queries efficiently |

### Review notes

- **DNSCache:** Fixed lookup and insertion to use the current URL, and implemented access-ordered LRU eviction. The result records cumulative time after each lookup.
- **SumOfKPrimeNumbers:** Replaced shortcuts that could return incorrect results with prime-sieve plus dynamic programming for exactly K primes.
- **TotalExecutionTime:** Simplified duration calculation. Overlapping tasks are counted independently, matching the original implementation's behavior.
- **ZigzagTraversal:** Removed fixed row/column constants and implemented alternating diagonal traversal for rectangular matrices.
- **FizzBuzz:** Retained the original `FizzBuzz_412` output for multiples of both 3 and 5.

Run each standalone example by executing its `main()` method from your IDE. The added examples include sample inputs and basic complexity notes.

---

## Algorithms

**Base package:** `com.sid.algorithm`

This package contains standalone implementations of commonly asked algorithmic patterns. Each example includes a runnable
`main()` method and reusable static methods.

| Pattern | Source | Problem | Complexity |
|---|---|---|---|
| Two Pointers | [TwoSumSortedArray.java](src/main/java/com/sid/algorithm/two_pointers/TwoSumSortedArray.java) | Find a pair with a target sum in a sorted array | O(n) time, O(1) space |
| Sliding Window | [MaximumSumSubarrayK.java](src/main/java/com/sid/algorithm/sliding_window/MaximumSumSubarrayK.java) | Maximum sum of a contiguous subarray of size k | O(n) time, O(1) space |
| Dynamic Programming | [LongestCommonSubsequence.java](src/main/java/com/sid/algorithm/dynamic_programming/LongestCommonSubsequence.java) | Longest common subsequence length | O(m*n) time and space |
| Dynamic Programming | [CoinChangeMinimumCoins.java](src/main/java/com/sid/algorithm/dynamic_programming/CoinChangeMinimumCoins.java) | Minimum coins required to make an amount | O(amount * coin types) time |
| Greedy | [ActivitySelection.java](src/main/java/com/sid/algorithm/greedy/ActivitySelection.java) | Select maximum non-overlapping activities | O(n log n) time |
| Backtracking | [NQueens.java](src/main/java/com/sid/algorithm/backtracking/NQueens.java) | Generate all valid N-Queens arrangements | Exponential time |
| Recursion | [GenerateSubsets.java](src/main/java/com/sid/algorithm/recursion/GenerateSubsets.java) | Generate the power set of an array | O(n * 2^n) time |
| Graph | [DijkstraShortestPath.java](src/main/java/com/sid/algorithm/graph/DijkstraShortestPath.java) | Single-source shortest paths for non-negative edge weights | O((V + E) log V) with a heap |

### Algorithm selection notes

- **Two pointers:** Useful for sorted arrays, pair searches, in-place partitioning, and palindrome-style scans.
- **Sliding window:** Useful for contiguous subarray or substring problems where a moving range can update its state incrementally.
- **Dynamic programming:** Breaks problems into overlapping subproblems and stores results to avoid repeated work.
- **Greedy:** Makes locally optimal choices; correctness depends on a suitable greedy-choice proof.
- **Backtracking:** Explores candidate solutions and abandons partial candidates that cannot lead to a valid solution.
- **Graph shortest paths:** Dijkstra requires non-negative edge weights. Use Bellman-Ford when negative edges must be supported (and detect negative cycles).

Existing cryptography demonstrations remain under [security/encryption_decryption](src/main/java/com/sid/algorithm/security/encryption_decryption/).

---

## LeetCode Problems

**Base package:** `com.sid.leetcode`

Solutions are grouped by the difficulty used on LeetCode. Class names follow the repository convention:
`ProblemName_LeetCodeNumber.java`. The tables below cover LeetCode problems **1 through 100**. Existing solutions are linked at their current paths; newly added solutions use the same package and naming convention.

### Easy

| LeetCode # | Problem | Source |
|---:|---|---|
| 1 | Two Sum | [TwoSum_1.java](src/main/java/com/sid/leetcode/easy/TwoSum_1.java) |
| 9 | Palindrome Number | [PalindromeNumber_9.java](src/main/java/com/sid/leetcode/easy/PalindromeNumber_9.java) |
| 13 | Roman to Integer | [RomanToInteger_13.java](src/main/java/com/sid/leetcode/easy/RomanToInteger_13.java) |
| 14 | Longest Common Prefix | [LongestCommonPrefix_14.java](src/main/java/com/sid/leetcode/easy/LongestCommonPrefix_14.java) |
| 20 | Valid Parentheses | [ValidParentheses_20.java](src/main/java/com/sid/leetcode/easy/ValidParentheses_20.java) |
| 21 | Merge Two Sorted Lists | [MergeTwoSortedLists_21.java](src/main/java/com/sid/leetcode/easy/MergeTwoSortedLists_21.java) |
| 26 | Remove Duplicates from Sorted Array | [RemoveDuplicatesFromSortedArray_26.java](src/main/java/com/sid/leetcode/easy/RemoveDuplicatesFromSortedArray_26.java) |
| 27 | Remove Element | [RemoveElement_27.java](src/main/java/com/sid/leetcode/easy/RemoveElement_27.java) |
| 28 | Find the Index of the First Occurrence in a String | [FindIndexOfFirstOccurrenceInString_28.java](src/main/java/com/sid/leetcode/easy/FindIndexOfFirstOccurrenceInString_28.java) |
| 35 | Search Insert Position | [SearchInsertPosition_35.java](src/main/java/com/sid/leetcode/easy/SearchInsertPosition_35.java) |
| 58 | Length of Last Word | [LengthOfLastWord_58.java](src/main/java/com/sid/leetcode/easy/LengthOfLastWord_58.java) |
| 66 | Plus One | [PlusOne_66.java](src/main/java/com/sid/leetcode/easy/PlusOne_66.java) |
| 67 | Add Binary | [AddBinary_67.java](src/main/java/com/sid/leetcode/easy/AddBinary_67.java) |
| 69 | Sqrt(x) | [SqrtX_69.java](src/main/java/com/sid/leetcode/easy/SqrtX_69.java) |
| 70 | Climbing Stairs | [ClimbingStairs_70.java](src/main/java/com/sid/leetcode/easy/ClimbingStairs_70.java) |
| 83 | Remove Duplicates from Sorted List | [RemoveDuplicatesFromSortedList_83.java](src/main/java/com/sid/leetcode/easy/RemoveDuplicatesFromSortedList_83.java) |
| 88 | Merge Sorted Array | [MergeSortedArray_88.java](src/main/java/com/sid/leetcode/easy/MergeSortedArray_88.java) |
| 94 | Binary Tree Inorder Traversal | [BinaryTreeInorderTraversal_94.java](src/main/java/com/sid/leetcode/easy/BinaryTreeInorderTraversal_94.java) |
| 100 | Same Tree | [SameTree_100.java](src/main/java/com/sid/leetcode/easy/SameTree_100.java) |

### Medium

| LeetCode # | Problem | Source |
|---:|---|---|
| 2 | Add Two Numbers | [AddTwoNumbers_2.java](src/main/java/com/sid/leetcode/medium/AddTwoNumbers_2.java) |
| 3 | Longest Substring Without Repeating Characters | [LongestSubstringWithoutRepeatingCharacters_3.java](src/main/java/com/sid/leetcode/medium/LongestSubstringWithoutRepeatingCharacters_3.java) |
| 5 | Longest Palindromic Substring | [LongestPalindromicSubstring_5.java](src/main/java/com/sid/leetcode/medium/LongestPalindromicSubstring_5.java) |
| 6 | Zigzag Conversion | [ZigzagConversion_6.java](src/main/java/com/sid/leetcode/medium/ZigzagConversion_6.java) |
| 7 | Reverse Integer | [ReverseInteger_7.java](src/main/java/com/sid/leetcode/medium/ReverseInteger_7.java) |
| 8 | String to Integer (atoi) | [StringToInteger_8.java](src/main/java/com/sid/leetcode/medium/StringToInteger_8.java) |
| 11 | Container With Most Water | [ContainerWithMostWater_11.java](src/main/java/com/sid/leetcode/medium/ContainerWithMostWater_11.java) |
| 12 | Integer to Roman | [IntegerToRoman_12.java](src/main/java/com/sid/leetcode/medium/IntegerToRoman_12.java) |
| 15 | 3Sum | [ThreeSum_15.java](src/main/java/com/sid/leetcode/medium/ThreeSum_15.java) |
| 16 | 3Sum Closest | [ThreeSumClosest_16.java](src/main/java/com/sid/leetcode/medium/ThreeSumClosest_16.java) |
| 17 | Letter Combinations of a Phone Number | [LetterCombinationsOfPhoneNumber_17.java](src/main/java/com/sid/leetcode/medium/LetterCombinationsOfPhoneNumber_17.java) |
| 18 | 4Sum | [FourSum_18.java](src/main/java/com/sid/leetcode/medium/FourSum_18.java) |
| 19 | Remove Nth Node From End of List | [RemoveNthNodeFromEndOfList_19.java](src/main/java/com/sid/leetcode/medium/RemoveNthNodeFromEndOfList_19.java) |
| 22 | Generate Parentheses | [GenerateParentheses_22.java](src/main/java/com/sid/leetcode/medium/GenerateParentheses_22.java) |
| 24 | Swap Nodes in Pairs | [SwapNodesInPairs_24.java](src/main/java/com/sid/leetcode/medium/SwapNodesInPairs_24.java) |
| 29 | Divide Two Integers | [DivideTwoIntegers_29.java](src/main/java/com/sid/leetcode/medium/DivideTwoIntegers_29.java) |
| 31 | Next Permutation | [NextPermutation_31.java](src/main/java/com/sid/leetcode/medium/NextPermutation_31.java) |
| 33 | Search in Rotated Sorted Array | [SearchInRotatedSortedArray_33.java](src/main/java/com/sid/leetcode/medium/SearchInRotatedSortedArray_33.java) |
| 34 | Find First and Last Position of Element in Sorted Array | [FindFirstAndLastPositionOfElementInSortedArray_34.java](src/main/java/com/sid/leetcode/medium/FindFirstAndLastPositionOfElementInSortedArray_34.java) |
| 36 | Valid Sudoku | [ValidSudoku_36.java](src/main/java/com/sid/leetcode/medium/ValidSudoku_36.java) |
| 38 | Count and Say | [CountAndSay_38.java](src/main/java/com/sid/leetcode/medium/CountAndSay_38.java) |
| 39 | Combination Sum | [CombinationSum_39.java](src/main/java/com/sid/leetcode/medium/CombinationSum_39.java) |
| 40 | Combination Sum II | [CombinationSumII_40.java](src/main/java/com/sid/leetcode/medium/CombinationSumII_40.java) |
| 43 | Multiply Strings | [MultiplyStrings_43.java](src/main/java/com/sid/leetcode/medium/MultiplyStrings_43.java) |
| 45 | Jump Game II | [JumpGameII_45.java](src/main/java/com/sid/leetcode/medium/JumpGameII_45.java) |
| 46 | Permutations | [Permutations_46.java](src/main/java/com/sid/leetcode/medium/Permutations_46.java) |
| 47 | Permutations II | [PermutationsII_47.java](src/main/java/com/sid/leetcode/medium/PermutationsII_47.java) |
| 48 | Rotate Image | [RotateImage_48.java](src/main/java/com/sid/leetcode/medium/RotateImage_48.java) |
| 49 | Group Anagrams | [GroupAnagrams_49.java](src/main/java/com/sid/leetcode/medium/GroupAnagrams_49.java) |
| 50 | Pow(x, n) | [PowXN_50.java](src/main/java/com/sid/leetcode/medium/PowXN_50.java) |
| 53 | Maximum Subarray | [MaximumSubarray_53.java](src/main/java/com/sid/leetcode/medium/MaximumSubarray_53.java) |
| 54 | Spiral Matrix | [SpiralMatrix_54.java](src/main/java/com/sid/leetcode/medium/SpiralMatrix_54.java) |
| 55 | Jump Game | [JumpGame_55.java](src/main/java/com/sid/leetcode/medium/JumpGame_55.java) |
| 56 | Merge Intervals | [MergeIntervals_56.java](src/main/java/com/sid/leetcode/medium/MergeIntervals_56.java) |
| 57 | Insert Interval | [InsertInterval_57.java](src/main/java/com/sid/leetcode/medium/InsertInterval_57.java) |
| 59 | Spiral Matrix II | [SpiralMatrixII_59.java](src/main/java/com/sid/leetcode/medium/SpiralMatrixII_59.java) |
| 61 | Rotate List | [RotateList_61.java](src/main/java/com/sid/leetcode/medium/RotateList_61.java) |
| 62 | Unique Paths | [UniquePaths_62.java](src/main/java/com/sid/leetcode/medium/UniquePaths_62.java) |
| 63 | Unique Paths II | [UniquePathsII_63.java](src/main/java/com/sid/leetcode/medium/UniquePathsII_63.java) |
| 64 | Minimum Path Sum | [MinimumPathSum_64.java](src/main/java/com/sid/leetcode/medium/MinimumPathSum_64.java) |
| 71 | Simplify Path | [SimplifyPath_71.java](src/main/java/com/sid/leetcode/medium/SimplifyPath_71.java) |
| 73 | Set Matrix Zeroes | [SetMatrixZeroes_73.java](src/main/java/com/sid/leetcode/medium/SetMatrixZeroes_73.java) |
| 74 | Search a 2D Matrix | [SearchA2DMatrix_74.java](src/main/java/com/sid/leetcode/medium/SearchA2DMatrix_74.java) |
| 75 | Sort Colors | [SortColors_75.java](src/main/java/com/sid/leetcode/medium/SortColors_75.java) |
| 77 | Combinations | [Combinations_77.java](src/main/java/com/sid/leetcode/medium/Combinations_77.java) |
| 78 | Subsets | [Subsets_78.java](src/main/java/com/sid/leetcode/medium/Subsets_78.java) |
| 79 | Word Search | [WordSearch_79.java](src/main/java/com/sid/leetcode/medium/WordSearch_79.java) |
| 80 | Remove Duplicates from Sorted Array II | [RemoveDuplicatesFromSortedArrayII_80.java](src/main/java/com/sid/leetcode/medium/RemoveDuplicatesFromSortedArrayII_80.java) |
| 81 | Search in Rotated Sorted Array II | [SearchInRotatedSortedArrayII_81.java](src/main/java/com/sid/leetcode/medium/SearchInRotatedSortedArrayII_81.java) |
| 82 | Remove Duplicates from Sorted List II | [RemoveDuplicatesFromSortedListII_82.java](src/main/java/com/sid/leetcode/medium/RemoveDuplicatesFromSortedListII_82.java) |
| 86 | Partition List | [PartitionList_86.java](src/main/java/com/sid/leetcode/medium/PartitionList_86.java) |
| 89 | Gray Code | [GrayCode_89.java](src/main/java/com/sid/leetcode/medium/GrayCode_89.java) |
| 90 | Subsets II | [SubsetsII_90.java](src/main/java/com/sid/leetcode/medium/SubsetsII_90.java) |
| 91 | Decode Ways | [DecodeWays_91.java](src/main/java/com/sid/leetcode/medium/DecodeWays_91.java) |
| 92 | Reverse Linked List II | [ReverseLinkedListII_92.java](src/main/java/com/sid/leetcode/medium/ReverseLinkedListII_92.java) |
| 93 | Restore IP Addresses | [RestoreIPAddresses_93.java](src/main/java/com/sid/leetcode/medium/RestoreIPAddresses_93.java) |
| 95 | Unique Binary Search Trees II | [UniqueBinarySearchTreesII_95.java](src/main/java/com/sid/leetcode/medium/UniqueBinarySearchTreesII_95.java) |
| 96 | Unique Binary Search Trees | [UniqueBinarySearchTrees_96.java](src/main/java/com/sid/leetcode/medium/UniqueBinarySearchTrees_96.java) |
| 98 | Validate Binary Search Tree | [ValidateBinarySearchTree_98.java](src/main/java/com/sid/leetcode/medium/ValidateBinarySearchTree_98.java) |
| 99 | Recover Binary Search Tree | [RecoverBinarySearchTree_99.java](src/main/java/com/sid/leetcode/medium/RecoverBinarySearchTree_99.java) |

### Hard

| LeetCode # | Problem | Source |
|---:|---|---|
| 4 | Median of Two Sorted Arrays | [MedianOfTwoSortedArrays_4.java](src/main/java/com/sid/leetcode/hard/MedianOfTwoSortedArrays_4.java) |
| 10 | Regular Expression Matching | [RegularExpressionMatching_10.java](src/main/java/com/sid/leetcode/hard/RegularExpressionMatching_10.java) |
| 23 | Merge k Sorted Lists | [MergeKSortedLists_23.java](src/main/java/com/sid/leetcode/hard/MergeKSortedLists_23.java) |
| 25 | Reverse Nodes in k-Group | [ReverseNodesInKGroup_25.java](src/main/java/com/sid/leetcode/hard/ReverseNodesInKGroup_25.java) |
| 30 | Substring with Concatenation of All Words | [SubstringWithConcatenationOfAllWords_30.java](src/main/java/com/sid/leetcode/hard/SubstringWithConcatenationOfAllWords_30.java) |
| 32 | Longest Valid Parentheses | [LongestValidParentheses_32.java](src/main/java/com/sid/leetcode/hard/LongestValidParentheses_32.java) |
| 37 | Sudoku Solver | [SudokuSolver_37.java](src/main/java/com/sid/leetcode/hard/SudokuSolver_37.java) |
| 41 | First Missing Positive | [FirstMissingPositive_41.java](src/main/java/com/sid/leetcode/hard/FirstMissingPositive_41.java) |
| 42 | Trapping Rain Water | [TrappingRainWater_42.java](src/main/java/com/sid/leetcode/hard/TrappingRainWater_42.java) |
| 44 | Wildcard Matching | [WildcardMatching_44.java](src/main/java/com/sid/leetcode/hard/WildcardMatching_44.java) |
| 51 | N-Queens | [NQueens_51.java](src/main/java/com/sid/leetcode/hard/NQueens_51.java) |
| 52 | N-Queens II | [NQueensII_52.java](src/main/java/com/sid/leetcode/hard/NQueensII_52.java) |
| 60 | Permutation Sequence | [PermutationSequence_60.java](src/main/java/com/sid/leetcode/hard/PermutationSequence_60.java) |
| 65 | Valid Number | [ValidNumber_65.java](src/main/java/com/sid/leetcode/hard/ValidNumber_65.java) |
| 68 | Text Justification | [TextJustification_68.java](src/main/java/com/sid/leetcode/hard/TextJustification_68.java) |
| 72 | Edit Distance | [EditDistance_72.java](src/main/java/com/sid/leetcode/hard/EditDistance_72.java) |
| 76 | Minimum Window Substring | [MinimumWindowSubstring_76.java](src/main/java/com/sid/leetcode/hard/MinimumWindowSubstring_76.java) |
| 84 | Largest Rectangle in Histogram | [LargestRectangleInHistogram_84.java](src/main/java/com/sid/leetcode/hard/LargestRectangleInHistogram_84.java) |
| 85 | Maximal Rectangle | [MaximalRectangle_85.java](src/main/java/com/sid/leetcode/hard/MaximalRectangle_85.java) |
| 87 | Scramble String | [ScrambleString_87.java](src/main/java/com/sid/leetcode/hard/ScrambleString_87.java) |
| 97 | Interleaving String | [InterleavingString_97.java](src/main/java/com/sid/leetcode/hard/InterleavingString_97.java) |

### Additional LeetCode solutions

These existing solutions are outside the 1–25 sequence and are retained in their current locations.

| Problem | Source |
|---|---|
| FizzBuzz (412) | [FizzBuzz_412.java](src/main/java/com/sid/leetcode/easy/FizzBuzz_412.java) |
| Single Number (136) | [SingleNumber_136.java](src/main/java/com/sid/leetcode/easy/SingleNumber_136.java) |
| Sliding Window Maximum (239) | [SlidingWindowMaximum_239.java](src/main/java/com/sid/leetcode/hard/SlidingWindowMaximum_239.java) |

Each solution includes a short explanation, relevant edge-case handling, and time/space complexity notes. Run an individual class from the IDE and test its public solution method with the LeetCode sample cases.

---

## Database Operations and JDBC

**Package:** `com.sid.database_operations`

JDBC examples for connecting to relational databases and performing common database tasks. Examples use try-with-resources
to close JDBC resources and parameterized statements for values supplied at runtime.

| Example | Concept |
|---|---|
| [DatabaseConnection.java](src/main/java/com/sid/database_operations/DatabaseConnection.java) | Shared MySQL connection configuration using environment variables |
| [MySQLConnection.java](src/main/java/com/sid/database_operations/MySQLConnection.java) | Connect to MySQL and read employee rows |
| [PostgreSQLConnection.java](src/main/java/com/sid/database_operations/PostgreSQLConnection.java) | Connect to PostgreSQL and read employee rows |
| [JdbcCrudOperations.java](src/main/java/com/sid/database_operations/JdbcCrudOperations.java) | Insert, select, update and delete employee records |
| [PreparedStatementExample.java](src/main/java/com/sid/database_operations/PreparedStatementExample.java) | Parameterized query and safe input binding |
| [BatchInsertExample.java](src/main/java/com/sid/database_operations/BatchInsertExample.java) | Insert multiple rows using addBatch/executeBatch |
| [TransactionManagementExample.java](src/main/java/com/sid/database_operations/TransactionManagementExample.java) | Commit and rollback an atomic account transfer |
| [JdbcPaginationExample.java](src/main/java/com/sid/database_operations/JdbcPaginationExample.java) | LIMIT/OFFSET pagination |
| [JdbcMetadataExample.java](src/main/java/com/sid/database_operations/JdbcMetadataExample.java) | Inspect database, driver and table-column metadata |
| [CallableStatementExample.java](src/main/java/com/sid/database_operations/CallableStatementExample.java) | Invoke a stored procedure with an OUT parameter |

### Database setup

- Add the JDBC driver for the database you use to `pom.xml` (MySQL Connector/J or PostgreSQL JDBC Driver).
- Create a database named `sid` and an `employee` table with `id`, `name`, `department`, and `salary` columns for employee examples.
- The transaction example additionally requires an `account` table with `account_id` and `balance` columns.
- The callable-statement example requires a stored procedure named `get_employee_salary` with an employee ID input and salary output. Stored-procedure syntax varies by database.
- Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` for the shared MySQL connection. PostgreSQLConnection uses `PG_DB_URL`, `PG_DB_USERNAME`, and `PG_DB_PASSWORD`.
- Never commit real database credentials. The defaults are local development placeholders.

### JDBC interview concepts

- **Statement vs PreparedStatement:** PreparedStatement binds values, improves repeated execution ergonomics and helps prevent SQL injection; use it for parameterized SQL.
- **executeQuery vs executeUpdate vs execute:** Use executeQuery for queries returning a ResultSet, executeUpdate for DML/DDL update counts, and execute when the result type may vary.
- **Transactions:** Disable auto-commit, perform related operations, commit on success and rollback on failure.
- **Batch processing:** addBatch/executeBatch reduces round trips for groups of similar statements.
- **Resource management:** Use try-with-resources for Connection, Statement, PreparedStatement, CallableStatement and ResultSet.
- **Pagination:** Always use a deterministic ORDER BY; LIMIT/OFFSET syntax is database-specific.

Run the standalone examples from your IDE after configuring the database and JDBC driver.

---

## Multithreading and Concurrency

**Package:** `com.sid.multithreading`  
**Java baseline:** Java 21

A progressive learning path from thread fundamentals through shared-state safety, locks, coordination, executors, futures, concurrent collections, fork/join, and virtual threads. Each class is a standalone runnable example.

### Package structure

```text
com.sid.multithreading
├── basics/                 Thread creation, lifecycle, interruption and monitor methods
├── synchronization/        synchronized, volatile, atomics, ThreadLocal and ordering
├── locks/                  Lock, Condition, read/write locks, StampedLock and deadlock
├── coordination/           BlockingQueue, latch, barrier, phaser and semaphore
├── executors/              ExecutorService, scheduling, bounded queues and rejection
├── futures/                Callable, Future and CompletableFuture composition
├── concurrentcollections/  Concurrent collections and atomic map operations
├── forkjoin/               RecursiveTask and work-stealing
└── virtualthreads/          Java 21 virtual-thread APIs
```

### 1. Thread fundamentals

Start here to understand how work is represented, started, observed and stopped. Calling `start()` schedules a new thread; calling `run()` directly is an ordinary method call.

| Example | Concept |
|---|---|
| [ThreadCreationExample.java](src/main/java/com/sid/multithreading/basics/ThreadCreationExample.java) | Creating a thread by extending `Thread` |
| [RunnableExample.java](src/main/java/com/sid/multithreading/basics/RunnableExample.java) | Separating task logic from the thread |
| [ThreadLifecycleExample.java](src/main/java/com/sid/multithreading/basics/ThreadLifecycleExample.java) | Thread states: NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING and TERMINATED |
| [DaemonThreadExample.java](src/main/java/com/sid/multithreading/basics/DaemonThreadExample.java) | Daemon and user threads |
| [InterruptionExample.java](src/main/java/com/sid/multithreading/basics/InterruptionExample.java) | Cooperative cancellation and interrupt status |
| [UncaughtExceptionHandlerExample.java](src/main/java/com/sid/multithreading/basics/UncaughtExceptionHandlerExample.java) | Handling exceptions escaping a thread |
| [WaitSleepMethodDemo.java](src/main/java/com/sid/multithreading/basics/WaitSleepMethodDemo.java) | Difference between `Object.wait()` and `Thread.sleep()` |

### 2. Shared state, visibility and synchronization

| Example | Concept |
|---|---|
| [SynchronizedCounterExample.java](src/main/java/com/sid/multithreading/synchronization/SynchronizedCounterExample.java) | Intrinsic monitor with synchronized methods |
| [SynchronizedBlockExample.java](src/main/java/com/sid/multithreading/synchronization/SynchronizedBlockExample.java) | Synchronizing only a critical section |
| [VolatileFlagExample.java](src/main/java/com/sid/multithreading/synchronization/VolatileFlagExample.java) | Visibility guarantees; volatile does not make compound operations atomic |
| [AtomicCounterExample.java](src/main/java/com/sid/multithreading/synchronization/AtomicCounterExample.java) | Atomic variables and compare-and-set operations |
| [ThreadLocalExample.java](src/main/java/com/sid/multithreading/synchronization/ThreadLocalExample.java) | Per-thread state and cleanup |
| [PrintEvenOddNumberUsingThread.java](src/main/java/com/sid/multithreading/synchronization/PrintEvenOddNumberUsingThread.java) | Ordered output using `wait()` and `notifyAll()` |

### 3. Explicit locks and deadlock

| Example | Concept |
|---|---|
| [ReentrantLockExample.java](src/main/java/com/sid/multithreading/locks/ReentrantLockExample.java) | Explicit locking and unlock in `finally` |
| [ConditionLockExample.java](src/main/java/com/sid/multithreading/locks/ConditionLockExample.java) | Condition-based waiting and signaling |
| [ReadWriteLockExample.java](src/main/java/com/sid/multithreading/locks/ReadWriteLockExample.java) | Concurrent readers and exclusive writers |
| [StampedLockExample.java](src/main/java/com/sid/multithreading/locks/StampedLockExample.java) | Optimistic reads and stamp validation |
| [DeadlockPreventionExample.java](src/main/java/com/sid/multithreading/locks/DeadlockPreventionExample.java) | Consistent lock acquisition order |

### 4. Thread coordination and producer-consumer

| Example | Concept |
|---|---|
| [BlockingQueueProducerConsumerExample.java](src/main/java/com/sid/multithreading/coordination/BlockingQueueProducerConsumerExample.java) | Bounded producer-consumer pipeline and poison-pill shutdown |
| [CountDownLatchExample.java](src/main/java/com/sid/multithreading/coordination/CountDownLatchExample.java) | Waiting for one-time completion of multiple workers |
| [CyclicBarrierExample.java](src/main/java/com/sid/multithreading/coordination/CyclicBarrierExample.java) | Reusable synchronization point for a fixed number of parties |
| [PhaserExample.java](src/main/java/com/sid/multithreading/coordination/PhaserExample.java) | Multi-phase coordination with dynamic registration |
| [SemaphoreExample.java](src/main/java/com/sid/multithreading/coordination/SemaphoreExample.java) | Limiting concurrent access with permits |

### 5. Executors and thread pools

Prefer task submission to creating a new platform thread for every unit of work. Pool sizing, queue capacity and rejection policy determine how an executor behaves under load.

| Example | Concept |
|---|---|
| [ThreadPoolExample.java](src/main/java/com/sid/multithreading/executors/ThreadPoolExample.java) | Fixed-size thread pool |
| [ThreadPoolExecutorExample.java](src/main/java/com/sid/multithreading/executors/ThreadPoolExecutorExample.java) | Fixed, cached, single-thread and scheduled executors; Runnable and Callable submission |
| [ScheduledExecutorExample.java](src/main/java/com/sid/multithreading/executors/ScheduledExecutorExample.java) | Delayed and periodic task execution |
| [ThreadPoolRejectionPolicyExample.java](src/main/java/com/sid/multithreading/executors/ThreadPoolRejectionPolicyExample.java) | Bounded work queue and CallerRunsPolicy backpressure |

### 6. Future and asynchronous composition

| Example | Concept |
|---|---|
| [CallableFutureExample.java](src/main/java/com/sid/multithreading/futures/CallableFutureExample.java) | Return values from Callable and retrieve them with Future |
| [FutureCancellationAndTimeoutExample.java](src/main/java/com/sid/multithreading/futures/FutureCancellationAndTimeoutExample.java) | Timed result retrieval and cooperative cancellation |
| [CompletableFutureExample.java](src/main/java/com/sid/multithreading/futures/CompletableFutureExample.java) | Asynchronous stages and exception recovery |
| [CompletableFutureCombineExample.java](src/main/java/com/sid/multithreading/futures/CompletableFutureCombineExample.java) | Combine independent tasks with thenCombine and allOf |
| [CompletableFutureCompositionExample.java](src/main/java/com/sid/multithreading/futures/CompletableFutureCompositionExample.java) | Dependent stages with thenCompose and independent result combination |

### 7. Concurrent collections

| Example | Concept |
|---|---|
| [ConcurrentMapExample.java](src/main/java/com/sid/multithreading/concurrentcollections/ConcurrentMapExample.java) | Thread-safe map updates with ConcurrentHashMap.merge |

### 8. Fork/Join framework

| Example | Concept |
|---|---|
| [ForkJoinPoolExample.java](src/main/java/com/sid/multithreading/forkjoin/ForkJoinPoolExample.java) | Divide-and-conquer tasks, RecursiveTask and work-stealing |

### 9. Java 21 virtual threads

| Example | Concept |
|---|---|
| [VirtualThreadsExample.java](src/main/java/com/sid/multithreading/virtualthreads/VirtualThreadsExample.java) | Creating and joining virtual threads |
| [VirtualThreadPerTaskExecutorExample.java](src/main/java/com/sid/multithreading/virtualthreads/VirtualThreadPerTaskExecutorExample.java) | Virtual-thread-per-task executor |

### Key concepts to revise

- **Concurrency vs. parallelism:** overlapping progress vs. simultaneous execution.
- **Race condition and critical section:** shared mutable state needs a synchronization strategy.
- **Java Memory Model and happens-before:** visibility and ordering guarantees from synchronization, volatile access, thread start/join, and concurrency utilities.
- **Atomicity vs. visibility:** volatile provides visibility/order guarantees but does not make `count++` atomic.
- **Intrinsic monitor vs. Lock:** `synchronized` uses an object's monitor; Lock APIs add timed, interruptible and condition-based coordination.
- **wait/notify:** call while owning the same monitor and always check the condition in a loop.
- **Executor lifecycle:** stop submissions with `shutdown()`, wait with `awaitTermination()`, and use `shutdownNow()` for interruption-based cancellation.
- **Backpressure:** bounded queues and explicit rejection policies keep overload visible and controlled.
- **Future vs. CompletableFuture:** Future represents a result to retrieve; CompletableFuture supports composable asynchronous stages.
- **Concurrent collections:** use atomic collection operations instead of unsafe read-modify-write sequences.
- **Fork/Join:** split CPU work into smaller tasks for divide-and-conquer workloads.
- **Virtual threads:** useful for high-concurrency blocking workloads; they do not accelerate CPU-bound computation and generally should not be pooled.

### Run an example

Run any class's `main()` method from the IDE, or compile with the repository's Java 21 Maven configuration:

```bash
mvn clean compile
```

Thread scheduling is nondeterministic. Output order can vary unless the example uses `join`, a lock, a barrier, a latch, a queue or another explicit coordination mechanism. These examples are educational; production systems also need workload-specific pool sizing, timeouts, cancellation, error handling and observability.

---

## Java Basic Concepts - Strings

**Package:** `com.sid.java_basic_concepts.string`

A progression from String fundamentals and JVM string-pool behavior to commonly asked string coding problems.
The examples use the Java String API and reusable methods where appropriate.

### String fundamentals

| Example | Concept |
|---|---|
| [StringExample1.java](src/main/java/com/sid/java_basic_concepts/string/StringExample1.java) | String literals, heap objects, intern() and reference comparison |
| [StringImmutabilityExample.java](src/main/java/com/sid/java_basic_concepts/string/StringImmutabilityExample.java) | String immutability |
| [StringComparisonExample.java](src/main/java/com/sid/java_basic_concepts/string/StringComparisonExample.java) | == vs equals(), equalsIgnoreCase() and compareTo() |
| [StringPoolExample.java](src/main/java/com/sid/java_basic_concepts/string/StringPoolExample.java) | JVM String Pool and intern() |
| [CustomStringPool.java](src/main/java/com/sid/java_basic_concepts/string/CustomStringPool.java) | Thread-safe application-level canonicalization map (not the JVM pool) |
| [StringBuilderVsStringBufferExample.java](src/main/java/com/sid/java_basic_concepts/string/StringBuilderVsStringBufferExample.java) | Mutable strings and thread-safety differences |
| [StringMethodsExample.java](src/main/java/com/sid/java_basic_concepts/string/StringMethodsExample.java) | Common String API methods |
| [StringJoinerExample.java](src/main/java/com/sid/java_basic_concepts/string/StringJoinerExample.java) | Delimited string construction |
| [UnicodeCodePointExample.java](src/main/java/com/sid/java_basic_concepts/string/UnicodeCodePointExample.java) | UTF-16 code units vs Unicode code points |

### String coding and interview problems

| Example | Problem |
|---|---|
| [ReverseStringExample.java](src/main/java/com/sid/java_basic_concepts/string/ReverseStringExample.java) | Reverse a string |
| [StringPalindromeExample.java](src/main/java/com/sid/java_basic_concepts/string/StringPalindromeExample.java) | Check palindrome ignoring punctuation and case |
| [AnagramStringsExample.java](src/main/java/com/sid/java_basic_concepts/string/AnagramStringsExample.java) | Check whether two strings are anagrams |
| [CharacterFrequencyExample.java](src/main/java/com/sid/java_basic_concepts/string/CharacterFrequencyExample.java) | Count frequency of each character |
| [FirstNonRepeatingCharacterExample.java](src/main/java/com/sid/java_basic_concepts/string/FirstNonRepeatingCharacterExample.java) | Find the first non-repeating character |
| [RemoveDuplicateCharactersExample.java](src/main/java/com/sid/java_basic_concepts/string/RemoveDuplicateCharactersExample.java) | Remove duplicate characters while preserving order |
| [LongestSubstringWithoutRepeatingCharacters.java](src/main/java/com/sid/java_basic_concepts/string/LongestSubstringWithoutRepeatingCharacters.java) | Sliding-window longest unique substring |
| [LongestPalindromicSubstringExample.java](src/main/java/com/sid/java_basic_concepts/string/LongestPalindromicSubstringExample.java) | Longest palindromic substring by center expansion |
| [StringRotationExample.java](src/main/java/com/sid/java_basic_concepts/string/StringRotationExample.java) | Check whether one string is a rotation of another |
| [StringCompressionExample.java](src/main/java/com/sid/java_basic_concepts/string/StringCompressionExample.java) | Run-length encode repeated characters |
| [WordFrequencyExample.java](src/main/java/com/sid/java_basic_concepts/string/WordFrequencyExample.java) | Count word occurrences |
| [StringRegexValidationExample.java](src/main/java/com/sid/java_basic_concepts/string/StringRegexValidationExample.java) | Validate email-like text and digit-only input |

### Important interview notes

- **String is immutable:** Any apparent modification creates or returns another String; the original object remains unchanged.
- **`==` vs `equals()`:** `==` compares references; `equals()` compares character content.
- **String Pool:** String literals are interned by the JVM. `intern()` returns the canonical pooled reference.
- **StringBuilder vs StringBuffer:** Both are mutable; StringBuilder is generally preferred for single-threaded building, while StringBuffer synchronizes its methods.
- **Character encoding:** Java String uses UTF-16. A `char` is a code unit and may not represent a complete Unicode code point; use code-point APIs for supplementary characters.
- **Algorithmic patterns:** Frequency maps for anagrams/counting, sliding windows for unique substrings, and center expansion for palindromic substrings.
- **Complexity:** Be ready to explain time and auxiliary-space costs, as well as null, empty-string, case-sensitivity and Unicode assumptions.

Run each class independently from your IDE. Some demonstrations intentionally use ASCII/English-character assumptions for concise interview solutions; production text processing should define its Unicode normalization and locale requirements.

---

## Security and Cryptography

**Package:** `com.sid.algorithm.security.encryption_decryption`

| Example                                                                                                     | Concept                                          |
|-------------------------------------------------------------------------------------------------------------|--------------------------------------------------|
| [AESExample.java](src/main/java/com/sid/algorithm/security/encryption_decryption/AESExample.java)           | AES encryption/decryption demonstration          |
| [RSAExample.java](src/main/java/com/sid/algorithm/security/encryption_decryption/RSAExample.java)           | RSA key-pair encryption/decryption demonstration |
| [BlowfishExample.java](src/main/java/com/sid/algorithm/security/encryption_decryption/BlowfishExample.java) | Blowfish cipher demonstration                    |
| [DESExample.java](src/main/java/com/sid/algorithm/security/encryption_decryption/DESExample.java)           | DES cipher demonstration                         |
| [SHA256Example.java](src/main/java/com/sid/algorithm/security/encryption_decryption/SHA256Example.java)     | SHA-256 digest generation                        |
| [MD5Example.java](src/main/java/com/sid/algorithm/security/encryption_decryption/MD5Example.java)           | MD5 digest demonstration                         |

These classes are learning examples, not production security guidance. DES, Blowfish, and MD5 are legacy algorithms and
should not be selected for new security-sensitive applications. Prefer modern, reviewed cryptographic designs and
authenticated encryption.

## Additional Reference Examples

The [org.references.java8](src/main/java/org/references/java8/) package contains additional reference implementations
and demonstrations for Java 8 topics, including functional interfaces, Optional, streams, map vs. flatMap, parallel
streams, and exception handling.

---
