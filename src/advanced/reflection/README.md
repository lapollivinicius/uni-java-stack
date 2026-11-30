# Java Reflection API

## What is it?

Reflection is a Java API that allows a program to inspect and interact with classes, methods, constructors and fields at runtime.

It allows us to discover information about a class and even modify or invoke its members dynamically, without knowing everything about the class at compile time.

It is commonly used by frameworks such as Spring, Hibernate and Jackson.

## com.domain.app.Authenticator Classes

The Reflection API is mainly located in the `java.lang.reflect` package.

| Class         | Purpose                         |
|---------------|---------------------------------|
| `Class`       | Represents a class at runtime.  |
| `Field`       | Represents a class attribute.   |
| `Method`      | Represents a class method.      |
| `Constructor` | Represents a class constructor. |

## Getting Class Information

We can obtain a `Class` object in different ways:

```java
Class<?> clazz = Person.class;

// From an existing object
Class<?> clazz = person.getClass();

// Using the class name
Class<?> clazz = Class.forName("example.Person");
```

## Inspecting Fields

We can retrieve information about class attributes using `getDeclaredFields()`.

```java
Field[] fields = clazz.getDeclaredFields();

for (Field field : fields) {
    System.out.println(field.getName());
    System.out.println(field.getType());
}
```

- `getFields()` returns public fields, including inherited ones.
- `getDeclaredFields()` returns all fields declared in the class, including private fields.

## Inspecting Methods

We can retrieve methods using `getDeclaredMethods()`.

```java
Method[] methods = clazz.getDeclaredMethods();

for (Method method : methods) {
    System.out.println(method.getName());
    System.out.println(method.getReturnType());
}
```

We can also retrieve a specific method:

```java
Method method = clazz.getDeclaredMethod("getName");
```

## Invoking Methods

Reflection allows us to execute methods dynamically using `invoke()`.

```java
Method method = clazz.getDeclaredMethod("getName");

Object result = method.invoke(person);

System.out.println(result);
```

For private methods, we may need to enable access:

```java
method.setAccessible(true);
```

## Accessing Fields

We can also read or modify fields dynamically.

```java
Field field = clazz.getDeclaredField("name");

field.setAccessible(true);

// Read field
Object value = field.get(person);

// Modify field
field.set(person, "John");
```

## Working with Constructors

We can inspect and invoke constructors dynamically.

```java
Constructor<?> constructor =
    clazz.getDeclaredConstructor(String.class, int.class);

Object person = constructor.newInstance("John", 25);
```

## Common Uses

Reflection is frequently used in:

- **Frameworks:** discovering classes, methods and annotations automatically.
- **Dependency Injection:** frameworks such as Spring inspect classes and inject dependencies.
- **Serialization:** libraries such as Jackson inspect object properties and annotations.
- **ORM:** Hibernate uses reflection to map Java objects to database records.
- **Testing:** frameworks can inspect and execute methods dynamically.

## Important Considerations

- Reflection happens at runtime.
- It can access private members when permitted, but access restrictions still apply.
- It is generally slower than direct method calls.
- Excessive use can make code harder to maintain.
- Access to private members may be restricted by Java modules and security rules.

## Summary

Reflection allows Java programs to inspect and manipulate classes dynamically at runtime.

The main components are:

- `Class`: class information.
- `Field`: attributes.
- `Method`: methods.
- `Constructor`: constructors.

It is especially important for understanding how frameworks such as Spring, Hibernate and Jackson work internally.

You don't need to use Reflection frequently in everyday application development, 
but understanding it helps you understand how Java frameworks operate.