This is homework for Software system testing: White-box testing Techniques or E2E Testing.

This repository covers following :
1. Case: White-box Testing:

Task no1: Create controller methods where the user can leave a text comment. The comment is saved if the text is between 3 and 300 characters. The user is allowed to specify a security rating score from 1 to 10 points. The text field prohibits the following characters: ", ',;. (), %

Task no2: Generate with LLM unit tests, covering this code with 100% statement/branches and decisions unit tests. Check your unit tests with mutations 

Task no3: try several mutators and check generated test robustness


How to launch:

1. in terminal type mvn clean test.
2. Test will be executed against package org.example.original  where controller is written without mutators
   [INFO]  T E S T S
   [INFO] -------------------------------------------------------
   [INFO] Running unitTests
   [INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.169 s -- in unitTests


3. Change import in unit test. Go to src.test.java.unitTest and change import from import org.example.original.inputController;  to import firstMutation.inputController;
4. in termninal type mvn clean test
5. Test will be executed against mutated application where were changed operators to opposite ones.

[INFO] Running unitTests
[ERROR] Tests run: 13, Failures: 6, Errors: 1, Skipped: 0, Time elapsed: 0.145 s <<< FAILURE! -- in unitTests
[ERROR] unitTests.ratingMinBoundary -- Time elapsed: 0.086 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <200 OK> but was: <400 BAD_REQUEST>

[ERROR] unitTests.nullText -- Time elapsed: 0.010 s <<< ERROR!
java.lang.NullPointerException: Cannot invoke "String.length()" because "text" is null

[ERROR] unitTests.validCharacters -- Time elapsed: 0.002 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <200 OK> but was: <400 BAD_REQUEST>

[ERROR] unitTests.ratingMaxBoundary -- Time elapsed: 0.002 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <200 OK> but was: <400 BAD_REQUEST>

[ERROR] unitTests.exactlyMaxLength -- Time elapsed: 0.001 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <200 OK> but was: <400 BAD_REQUEST>

[ERROR] unitTests.validComment -- Time elapsed: 0.001 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <200 OK> but was: <400 BAD_REQUEST>

[ERROR] unitTests.exactlyMinLength -- Time elapsed: 0.002 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <200 OK> but was: <400 BAD_REQUEST>



6. Change import in unit test. Go to src.test.java.unitTest and change import from import firstMutation.inputController;r;  to import secondMutation.inputController;
7. Test will be executed against mutated application where were changed return type and matching criteria. 

[ERROR] Failures:
[ERROR]   unitTests.exactlyMaxLength:52 expected: <200 OK> but was: <400 BAD_REQUEST>
[ERROR]   unitTests.exactlyMinLength:44 expected: <200 OK> but was: <400 BAD_REQUEST>
[ERROR]   unitTests.ratingMaxBoundary:80 expected: <200 OK> but was: <400 BAD_REQUEST>
[ERROR]   unitTests.ratingMinBoundary:73 expected: <200 OK> but was: <400 BAD_REQUEST>
[ERROR]   unitTests.validCharacters:100 expected: <200 OK> but was: <400 BAD_REQUEST>
[ERROR]   unitTests.validComment:15 expected: <200 OK> but was: <400 BAD_REQUEST>
[ERROR] Errors:
[ERROR]   unitTests.nullText:21 » NullPointer Cannot invoke "String.length()" because "text" is null
[INFO]
[ERROR] Tests run: 13, Failures: 6, Errors: 1, Skipped: 0
[INFO]
