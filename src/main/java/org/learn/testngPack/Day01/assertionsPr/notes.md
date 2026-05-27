# TestNG Assertions Notes

## What are Assertions in TestNG?

Assertions in TestNG are used to validate whether the actual result matches the expected result.

If validation fails:
- TestNG throws `AssertionError`
- The test case is marked as **FAILED**

---

# Common Assertion Methods

| Assertion Method | Purpose |
|---|---|
| `assertEquals()` | Checks whether two values are equal |
| `assertTrue()` | Checks whether condition is true |
| `assertFalse()` | Checks whether condition is false |
| `assertNotNull()` | Checks object is not null |
| `assertNull()` | Checks object is null |
| `Assert.fail()` | Explicitly fail the test |

---

# 1. assertEquals()

Checks whether actual and expected values are equal.

## Syntax

```java
Assert.assertEquals(actual, expected);
```

## Example

```java
String actualTitle = "Home";

Assert.assertEquals(actualTitle, "Dashboard");
```

## Result

```text
FAILED
expected [Dashboard] but found [Home]
```

---

# 2. assertTrue()

Checks whether condition is true.

## Syntax

```java
Assert.assertTrue(condition);
```

## Example

```java
Assert.assertTrue(element.isDisplayed());
```

Fails when:

```text
condition == false
```

---

# 3. assertFalse()

Checks whether condition is false.

## Syntax

```java
Assert.assertFalse(condition);
```

## Example

```java
Assert.assertFalse(list.isEmpty());
```

Fails when:

```text
condition == true
```

---

# 4. assertNotNull()

Checks object is not null.

## Syntax

```java
Assert.assertNotNull(object);
```

## Example

```java
Assert.assertNotNull(driver);
```

Fails when:

```text
driver == null
```

---

# 5. Assert.fail()

`Assert.fail()` is used to explicitly fail a test case.

Useful when:
- Exception occurs
- Mandatory condition is not met
- Execution reaches unexpected block

---

## Syntax

```java
Assert.fail();
```

OR

```java
Assert.fail("Custom failure message");
```

---

# Example of Assert.fail()

```java
import org.testng.Assert;
import org.testng.annotations.Test;

public class FailDemo {

    @Test
    public void paymentTest() {

        boolean paymentSuccess = false;

        if (!paymentSuccess) {
            Assert.fail("Payment failed due to server issue");
        }

        System.out.println("Payment completed");
    }
}
```

---

# Output

```text
FAILED: paymentTest
java.lang.AssertionError:
Payment failed due to server issue
```

---

# Important Point

After hard assertion failure:

```text
Remaining code execution stops immediately
```

## Example

```java
Assert.assertEquals(10, 20);

System.out.println("Hello");
```

## Result

```text
"Hello" will not execute
```

because assertion already failed.

---

# Simple Interview Definition

Assertions in TestNG are validation methods used to verify expected and actual results during test execution. If validation fails, TestNG throws `AssertionError` and marks the test case as failed.



# Difference Between `Assert.assertNotNull()` and `Assert.assertNull()` in TestNG

Both methods are used to validate whether an object contains a value or not.

---

# 1. `Assert.assertNotNull()`

Checks whether the object/value is **NOT NULL**.

## Syntax

```java
Assert.assertNotNull(object);
```

## Pass Condition

```text
object != null
```

## Fail Condition

```text
object == null
```

---

## Example

```java
String username = "Priyaraj";

Assert.assertNotNull(username);
```

### Result

```text
PASSED
```

because:

```text
username contains a value
```

---

## Failure Example

```java
String username = null;

Assert.assertNotNull(username);
```

### Result

```text
FAILED
java.lang.AssertionError
```

because:

```text
username == null
```

---

# 2. `Assert.assertNull()`

Checks whether the object/value is **NULL**.

## Syntax

```java
Assert.assertNull(object);
```

## Pass Condition

```text
object == null
```

## Fail Condition

```text
object != null
```

---

## Example

```java
String errorMessage = null;

Assert.assertNull(errorMessage);
```

### Result

```text
PASSED
```

because:

```text
errorMessage is null
```

---

## Failure Example

```java
String errorMessage = "Invalid Password";

Assert.assertNull(errorMessage);
```

### Result

```text
FAILED
java.lang.AssertionError
```

because:

```text
errorMessage contains a value
```

---

# Main Difference

| Method | Checks |
|---|---|
| `assertNotNull()` | Object must contain value |
| `assertNull()` | Object must not contain value |

---

# Real-Time Usage

## `assertNotNull()`
Used when:
- WebElement should exist
- Driver should initialize
- API response should come
- Database value should exist

Example:

```java
Assert.assertNotNull(driver);
```

---

## `assertNull()`
Used when:
- Error should not exist
- Value should be cleared
- Optional data should be empty

Example:

```java
Assert.assertNull(errorMessage);
```

---

# Simple Interview Answer

`assertNotNull()` verifies that an object contains a value, while `assertNull()` verifies that the object is empty or null.