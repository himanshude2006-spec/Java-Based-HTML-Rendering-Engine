# WebPageGen

## Overview

WebPageGen is a Java-based HTML generation system designed to construct complete webpages through reusable object-oriented components. The project converts Java objects into structured HTML while supporting page composition, element attributes, content organization, file generation, and page-level analysis.

The system uses a modular class structure to represent HTML elements such as headings, links, images, paragraphs, lists, and tables, making webpage generation easier to manage and extend.

## Features

- Generate complete HTML documents using Java objects
- Build reusable HTML components with object-oriented design
- Support headings, text, links, images, paragraphs, lists, and tables
- Create ordered and unordered list structures
- Generate dynamic tables with configurable rows and columns
- Add element IDs and custom HTML attributes
- Track table cell utilization
- Generate page-level statistics
- Compare webpages using custom comparison logic
- Export generated HTML directly to files
- Validate page generation behavior with automated tests

## Architecture

The project separates HTML elements, layout components, page generation, and utility functions into dedicated packages.

```text
src/
    app/
        Main.java

    model/
        elements/
            Element.java
            TagElement.java
            TextElement.java
            HeadingElement.java
            AnchorElement.java
            ImageElement.java

        layout/
            ParagraphElement.java
            ListElement.java
            TableElement.java

        page/
            WebPage.java

        Utilities.java

    tests/
        WebPageTests.java
```

## Main Technologies

- Java 17
- Object-Oriented Programming
- HTML
- Java Collections
- File I/O

## Design

WebPageGen uses interfaces, inheritance, polymorphism, and reusable Java classes to represent different webpage components.

Each element is responsible for generating its own HTML output, allowing larger page structures to be assembled from smaller components. This design keeps page generation organized while allowing new element types to be added without changing the overall structure of the system.

## Testing

Automated tests are included to verify HTML element generation, page composition, lists, tables, element IDs, page statistics, file output, and comparison behavior.

## Running

Set up the project in a Java environment, make sure the required dependencies are available, and run the application using the project entry point.

The included tests can be used to verify the main functionality.
