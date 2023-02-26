# Employee Dataset Stream Processing

A Java application demonstrating declarative data processing using the Java Stream API, lambda expressions, and functional interfaces.

## Overview

This project explores the modern functional programming paradigm introduced in Java 8. It processes an in-memory collection of employee records through functional pipelines to perform transformations, statistical evaluations, and filtered queries without traditional imperative for-loops.

## Features

- **Custom Functional Interface:** Implements \Function<Employee, String>\ with lambdas to construct formatted profile labels.
- **Transformation Pipeline:** Uses \stream().map()\ and \Collectors.toList()\ to project records into string collections.
- **Statistical Aggregations:** Evaluates company-wide average and maximum salaries using specialized primitive streams (\DoubleStream\).
- **Conditional Filtering:** Extracts subset demographics using predicate filtering (\ilter(emp -> emp.getAge() > 30)\).
- **Department Metrics:** Counts department-specific headcounts via terminal \count()\ operations.

## How to Run

1. Open your terminal in the project directory.
2. Compile the source file:
   \\\ash
   javac Main.java
   \\\
3. Run the application:
   \\\ash
   java Main
   \\\
