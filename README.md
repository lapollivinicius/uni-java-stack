# Uni Java Stack | Study Repository

Welcome to my ultimate Java study repository! ☕

This space is dedicated to my journey of learning **everything** related to Java, the Spring ecosystem, and software development. From the basic fundamentals of the language to advanced concepts and frameworks, this repo serves as my personal knowledge base, containing exercises, projects, and detailed notes.

## Study Sources

The knowledge gathered here comes from some of the best resources used:

- [**Loiane Training**](https://loiane.training/) - Comprehensive and well-structured courses for Java developers.
- [**Dev.java**](https://dev.java/) - The official Java portal for documentation, tutorials, and best practices.
- **Spring Courses on Udemy** - Deep diving into the Spring ecosystem and enterprise application development.

---

## My Notes about Java and Java Stack

### Errors 

- Sintax
- Run Time
- Semantic

### Variables

Name RULES AND CONVENTION
    
- Starts with a-z A-Z _ &
- Can Contain a-z A-Z _ & 0-9
- Case Sensitive (Ab != aB)
- camelCase

### Primitive Types

```
TYPES
└── BOOLEAN (FALSE AND TRUE)
└── NUMBERS
    └── FLOAT POINT
    |   └── FLOAT (1.2323) (32bits)
    |   └── DOUBLE (1.239...) (32bits)
    |  
    └── INTEGER (1,2,3...)
        └── byte (8bits | -128 - 127)
        └── short (16bits | -32k - 32k)
        └── int (32bits | -2M - 2M)
        └── long (64bits | -9Qt - 9Qt)
        └── char (1bit)
``` 

### Char Scapes

| SEQ     | DESCRIPTION    |
|---------|----------------|
| \t      | tab            |
| \b      | backspace      |
| \n      | new line       |
| \r      | car return     |
| \f      | next page      |
| \'      | single         |
| \"      | double         |
| \\      | inverted slash |
| \ddd    | octal constant |
| \uxxxx  | hex constant   |

### Operators

ASSIGNMENT OPERATORS

- = assignment a value
- += add and assign
- -= sub and assign
- *= mul and assign
- /= div and assign
- ++ increment
- -- decrement

ARITHMETIC

- add (+)
- sub (-)
- times (*)
- div (/)
- mod (%)
- inc (++)
- dev (--)

NOTE: Java takes the type into account in some operations — be careful

RELATIONAL

- equal (==)
- diff (!=)
- great than (>)
- less than (<)
- great or equal (>=)
- less or equal (<=)

LOGICAL

- AND (&)
- OR (|)
- XOR (^) -> TRUE WHEN VALUES ARE DIFF
- OR circuit (||) -> FINISH COMPARATION IF GOT RESULT
- AND circuit (&&) -> FINISH COMPARATION IF GOT RESULT
- NOT (!)

PRECEDENCE

1. ()
2. ++, --, +, -, !
3. *, /, %
4. +, -
5. (>, <, >=, <= instanceof)
6. ==, !=
7. &, ^, |
8. &&, ||
9. ? :
10. =, +=, -=

### Packages and imports

java is organized by files this way it order packages

A package in java is named with domain + project (a path), exemple:

```
com.domain.project.class -> files.java 
```

and this create:

```
src
└── com
    └── domain
        └── project
            └── class.java
```


### POO

Acess Mod

| Modificador                            | Mesma classe | Mesmo package | Subclasse | Outro package |
|----------------------------------------|--------------|---------------|-----------|---------------|
| `private`                              | V            | X             | X         | X             |
| *(sem modificador)* (package-private)  | V            | V             | X*        | X             |
| `protected`                            | V            | V             | V         | X             |
| `public`                               | V            | V             | V         | V             |


Caracteristics

- extendeds
- polymorfism
- inherit
- abstract class
- overload
- build func

interfaces

- objects and methods (typing)

### MODULES (JAVA 9+)

The **Java Platform Module System (JPMS)** was introduced in Java 9 to organize applications 
into independent modules, making dependencies explicit and improving encapsulation, 
maintainability, and security.

A module is a collection of related packages that declares which other modules it 
depends on and which packages it exposes.

**Module Descriptor (`module-info.java`)**

Every named module has a `module-info.java` file at its root, defining its configuration.

```java
module com.example.app {
    requires java.sql;
    exports com.example.app.api;
    opens com.domain.app.Authenticator;
}
```

**com.domain.app.Authenticator Directives:**

| Directive           | Purpose                                           |
|---------------------|---------------------------------------------------|
| `requires`          | Declares a dependency on another module.          |
| `exports`           | Makes a package accessible to other modules.      |
| `opens`             | Allows reflective access to a package at runtime. |
| `uses`              | Declares a dependency on a service interface.     |
| `provides ... with` | Registers an implementation of a service.         |

**Important Concepts:**
- `java.base` is the fundamental module and is automatically available to all modules.
- Modules provide stronger encapsulation than packages: only exported packages are accessible to other modules through normal Java access.
- `exports` controls regular access, while `opens` controls reflective access.
- The module system supports reliable configuration by explicitly declaring dependencies.
- Modules can depend on other modules, forming a dependency graph.

**Example Project Structure:**

```text
src/
└── com.example.app/
    ├── module-info.java
    └── com/
        └── example/
            └── app/
                ├── com.domain.app.Authenticator.java
                └── api/
                    └── UserService.java
```

**Compiling and Running:**

```bash
javac -d out --module-source-path src \
    -m com.example.app

java --module-path out \
    -m com.example.app/com.example.com.domain.app.com.domain.app.Authenticator
```

**Remember:** Packages organize classes; modules organize packages and explicitly control dependencies and accessibility.

`jdeps` — Java Dependency Analysis Tool
jdeps is a command-line tool included in the JDK that analyzes Java class and module dependencies.

finance.Main purposes:
- Identify dependencies between classes, packages, and modules.
- Detect dependencies on internal JDK APIs.
- Analyze module dependencies when migrating to Java Platform Module System (JPMS).
- Help identify missing or unnecessary module dependencies.

Common commands
```bash
# Analyze a JAR
jdeps myapp.jar

# Show package-level dependencies
jdeps -verbose:package myapp.jar

# Show module dependencies
jdeps --readAll-deps myapp.jar

# Show transitive module dependencies
jdeps --readAll-reduced-deps myapp.jar

# Analyze a specific module
jdeps --module-path mods --module mymodule

# Generate module-info.java
jdeps --generate-module-info out myapp.jar
```

Important options
Option	Description
-verbose:class	Shows class-level dependencies
-verbose:package	Shows package-level dependencies
--list-deps	Lists module dependencies
--list-reduced-deps	Lists reduced module dependencies
--module-path	Specifies the module path
--generate-module-info	Generates a module descriptor

Remember: jdeps is an analysis tool, not a dependency manager. It helps understand and organize dependencies, especially when working with JPMS (module-info.java).

jlink — Java Linker Tool
jlink is a command-line tool included in the JDK that creates custom Java runtime images containing only the modules required by an application.

finance.Main purposes:
- Create a lightweight custom Java runtime.
- Include only the required JDK modules.
- Reduce application distribution size.
- Package an application with its own runtime, without requiring a separate Java installation.

Common commands
```bash
# Create a custom runtime image
jlink --module-path $JAVA_HOME/jmods:mods \
--add-modules com.example.app \
--output custom-runtime

# Include additional modules
jlink --module-path $JAVA_HOME/jmods:mods \
--add-modules com.example.app,java.sql \
--output custom-runtime

# Strip debug information and man pages
jlink --module-path $JAVA_HOME/jmods:mods \
--add-modules com.example.app \
--strip-debug \
--no-man-pages \
--output custom-runtime
```

Important options

Option	Description
`--module-path`	Specifies where to find modules
`--add-modules`	Defines the root modules to include
`--output`	Specifies the output directory
`--strip-debug`	Removes debug information
`--no-man-pages`	Excludes man pages
`--no-header-files`	Excludes C header files
`--compress`	Compresses resources


Remember: jlink creates a custom runtime image, not just a JAR. It is especially useful for modular applications using JPMS (module-info.java).

Quick comparison:
- jdeps → Analyzes dependencies.
- jlink → Builds a custom runtime using modules.
