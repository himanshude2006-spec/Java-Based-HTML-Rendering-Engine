# WebPageGen

## Overview

WebPageGen is a small Java project for building HTML pages with Java objects. It supports text, headings, links, images, paragraphs, lists, tables, page statistics, and file output.

## Features

- Build common HTML elements with Java classes
- Generate complete HTML pages
- Add optional IDs and custom attributes
- Create ordered and unordered lists
- Create tables and track cell utilization
- Compare pages by title
- Write generated HTML to files
- Test page generation with JUnit

## Project Structure

```text
src/
    app/
        Main.java
    model/
        elements/
        layout/
        page/
        Utilities.java
    tests/
        WebPageTests.java
```

## Main Technologies

- Java
- HTML
- JUnit

## Running

Open the project in a Java IDE or compile the source files with Java 17 or newer. Run `app.Main` to generate a sample page. Run `WebPageTests` to check the main page generation features.
