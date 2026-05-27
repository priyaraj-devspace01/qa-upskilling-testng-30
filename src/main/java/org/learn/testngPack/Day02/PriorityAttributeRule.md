# TestNG Priority Notes

## What is `priority` in TestNG?

In TestNG, the `priority` attribute controls the execution order of test methods.

Lower number executes first.

---

# Example

```java
@Test(priority = 1)
public void login() {

}

@Test(priority = 2)
public void dashboard() {

}
```

## Execution Order

```text
login() → dashboard()
```

because:

```text
1 executes before 2
```

---

# Rule 1: Lower Priority Executes First

| Priority | Execution Order |
|---|---|
| -1 | First |
| 0 | Second |
| 1 | Third |
| 2 | Fourth |

---

# Rule 2: If Priority is NOT Given

If no priority is specified:

```java
@Test
public void login() {

}
```

then TestNG internally assigns:

```text
priority = 0
```

---

# Example

```java
@Test
public void search() {
    System.out.println("Search");
}

@Test(priority = 1)
public void payment() {
    System.out.println("Payment");
}
```

## Execution

```text
search()
payment()
```

because:

```text
default priority = 0
```

and:

```text
0 executes before 1
```

---

# Rule 3: If Multiple Methods Have Same Priority

When priorities are same:

```java
@Test(priority = 1)
public void banana() {

}

@Test(priority = 1)
public void apple() {

}
```

then TestNG executes methods:

```text
Alphabetically by method name
```

---

# Output

```text
apple()
banana()
```

because:

```text
apple comes before banana alphabetically
```

---

# Rule 4: If NO Methods Have Priority

If all methods have no priority:

```java
@Test
public void zebra() {

}

@Test
public void apple() {

}

@Test
public void mango() {

}
```

then all methods internally become:

```text
priority = 0
```

Since priorities are same, TestNG uses:

```text
alphabetical order
```

---

# Output

```text
apple()
mango()
zebra()
```

---

# Complete Execution Rules of TestNG

## Step 1
TestNG first checks:

```text
priority number
```

Lower number executes first.

---

## Step 2
If priorities are same:

```text
alphabetical order of method names
```

is used.

---

# Important Note

Execution order without priority should NEVER be trusted for framework design because:
- JVM behavior may vary
- Reflection order may vary
- Parallel execution may affect order

Best practice:
```text
Always define priorities when execution sequence matters
```

---

# Simple Interview Answer

In TestNG, if priority is not specified, TestNG internally assigns priority `0`. If multiple test methods have the same priority, TestNG executes them alphabetically based on method names.