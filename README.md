# BridgeLabz Java 8 Stream API - UC Implementation

This repository demonstrates the comprehensive implementation of Java 8 Stream API features, following the BridgeLabz curriculum. It utilizes a custom `Employee` domain model to showcase various stream operations including filtering, mapping, collecting, and reducing, structured into specific Use Cases (UCs).

## Use Case Briefs

### UC 2.1: implementation of forEach
- Creates a stream from the employee list and iterates through each element.
- Prints the employee details to the console using a method reference.

### UC 2.2: implementation of map
- Transforms the stream of `Employee` objects into a stream of their names (Strings).
- Demonstrates how to extract specific fields for processing without modifying the original objects.

### UC 2.3: implementation of collect
- Collects the results of stream operations back into a standard `List` data structure.
- Shows how to materialize the intermediate stream results for further use.

### UC 2.4: implementation of filter
- Applies a predicate to filter employees with a salary greater than 300,000.
- Demonstrates how to select a subset of elements that match specific business rules.

### UC 2.5: implementation of findFirst
- Retrieves the very first employee that matches specific filtering criteria.
- Illustrates short-circuiting operations efficiently to find a single result.

### UC 2.6: implementation of min and max
- Uses custom comparators to find the employee with the minimum and maximum salary.
- Demonstrates reduction operations to identify extreme values within a dataset.

### UC 2.7: implementation of sum and average
- Maps the stream to primitive doubles to calculate the total and average salary.
- Shows specialized stream handling for numeric computations and summary statistics.

### UC 2.8: implementation of allMatch and anyMatch
- Checks if all employees are above 30 and if any employee is above 60.
- Demonstrates boolean logic matching across the entire stream for validation purposes.

### UC 2.9: implementation of sorted
- Sorts the stream of employees based on their age in ascending order.
- Shows how to order stream elements using `Comparator.comparingInt`.
