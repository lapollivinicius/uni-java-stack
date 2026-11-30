# I18N (Internationalization) in Java

**I18N (Internationalization)** is the process of preparing an application to support different languages, regions, and cultural conventions without changing the source code for each locale.

## 1. Locale

Represents regional preferences, such as language and country.

```java
Locale br = Locale.of("pt", "BR");
Locale us = Locale.of("en", "US");
Locale jp = Locale.of("ja", "JP");
```

## 2. ResourceBundle

Allows you to store translated strings in separate files for each language.

Structure:
```text
resources/
  messages.properties
  messages_pt_BR.properties
  messages_en_US.properties
```

Example `messages.properties`:
```properties
greeting=Hello!
```

Example `messages_pt_BR.properties`:
```properties
greeting=Olá!
```

Usage:
```java
Locale locale = Locale.of("pt", "BR");

ResourceBundle bundle =
    ResourceBundle.getBundle("messages", locale);

System.out.println(bundle.getString("greeting"));
```

Java automatically selects the appropriate file based on the Locale.

## 3. Regional Formatting

Java provides classes to format numbers, currencies, and dates according to regional conventions.

**NumberFormat:**
```java
NumberFormat numberFormat =
    NumberFormat.getInstance(locale);

NumberFormat currency =
    NumberFormat.getCurrencyInstance(locale);

System.out.println(currency.format(1500.50));
```

**DateTimeFormatter:**
```java
DateTimeFormatter formatter =
    DateTimeFormatter
        .ofLocalizedDate(FormatStyle.LONG)
        .withLocale(locale);

System.out.println(LocalDate.now().format(formatter));
```

## 4. Default Locale

You can retrieve the Locale configured in the environment:

```java
Locale locale = Locale.getDefault();
```

You can also define a default Locale:

```java
Locale.setDefault(Locale.US);
```

## Summary

| Class                 | Responsibility                     |
|-----------------------|------------------------------------|
| `Locale`              | Represents language and region     |
| `ResourceBundle`      | Loads translated strings           |
| `NumberFormat`        | Formats numbers and currencies     |
| `DateTimeFormatter`   | Formats dates                      |
| `Locale.getDefault()` | Gets the default regional settings |

**Important concepts:**
- I18N = Preparing an application for different locales.
- L10N (Localization) = Adapting an application to a specific locale.
- Avoid hardcoding user-facing strings in the source code.
- Store translations in `.properties` files.
- Use `Locale` to respect regional conventions.