# Generics and Iterators

## Overview
This project explores two important Java concepts: **generics** and **iterators**.

Generics allow a single class implementation to work with multiple data types while maintaining compile-time type safety. Iterators allow clients to traverse a data structure without exposing its internal representation.

Together, these features make data structures more reusable, flexible, and easier to use.

## Generics
A **generic class** uses a type parameter as a placeholder for a concrete type.

For example, instead of writing separate stack implementations for strings, integers, or custom objects, a single generic stack can be written:

```java
Stack<Item>
```

Clients specify the type when creating an object:

```java
Stack<String> stack = new Stack<>();
```

This provides **compile-time type checking**, preventing invalid types from being inserted.

### Type Safety
Example:

```java
Stack<Apple> stack = new Stack<>();
stack.push(new Apple());
stack.push(new Orange());   // compile-time error
```

The compiler catches the type mismatch before execution.

### Primitive Types and Wrappers
Generic types only work with **reference types**, not primitive types.

Primitive types use wrapper classes:

| Primitive | Wrapper |
|-----------|---------|
| `int` | `Integer` |
| `double` | `Double` |
| `boolean` | `Boolean` |
| `char` | `Character` |

Java automatically converts between them using:

- **Autoboxing**: primitive → wrapper  
- **Unboxing**: wrapper → primitive  

Example:

```java
Stack<Integer> stack = new Stack<>();
stack.push(17);      // autoboxing
int x = stack.pop(); // unboxing
```

### Generic Arrays
Java does not allow direct creation of generic arrays:

```java
Item[] a = new Item[1];   // compile-time error
```

Instead, arrays must be created using a cast:

```java
Item[] a = (Item[]) new Object[1];
```

This produces an unavoidable unchecked cast warning.

## Iterators
An **iterator** allows clients to access items sequentially without knowing how the data structure stores them internally.

Example using a foreach loop:

```java
for (String s : stack)
    StdOut.println(s);
```

Equivalent explicit iterator usage:

```java
Iterator<String> i = stack.iterator();
while (i.hasNext()) {
    String s = i.next();
    StdOut.println(s);
}
```

## Iterable vs Iterator

### Iterable
A data structure implements `Iterable<Item>` to indicate that it supports iteration.

Required method:

```java
Iterator<Item> iterator();
```

### Iterator
An iterator object performs the actual traversal.

Required methods:

```java
boolean hasNext();
Item next();
```

- `hasNext()` checks whether more items remain  
- `next()` returns the next item  

## Implementation
To make a data structure iterable:

1. Add `implements Iterable<Item>` to the class declaration  
2. Implement the `iterator()` method  
3. Create a nested iterator class implementing `Iterator<Item>`  

Typical structure:

```java
public class Stack<Item> implements Iterable<Item> {
    public Iterator<Item> iterator() {
        return new ArrayIterator();
    }

    private class ArrayIterator implements Iterator<Item> {
        ...
    }
}
```

Each call to `iterator()` returns a new independent iterator.

## Concepts Used
- Generic programming  
- Type safety  
- Autoboxing and unboxing  
- Nested classes  
- Iterator design pattern  
- Encapsulation  

## Purpose
This assignment demonstrates how Java generics and iterators improve data structure design by enabling reusable, type-safe collections with clean traversal interfaces.