# Assignment-4
https://github.com/ysalbador24/Assignment-4

## Enchanted Courier Guild

**Team:** Yesenia Salbador, Lauren Magana

A Java 17 Maven project, built with test-driven development. The Enchanted Courier Guild plans magical deliveries across realms. It picks a courier creature and a package seal for the destination realm, calculates the price with a pricing strategy, records the delivery in a shared log, and can send the customer a notification through a legacy owl-scroll system.

### Build and test

Import into Eclipse with **File → Import → Maven → Existing Maven Projects**, then run the project as a Maven build with goals `clean verify`. From a terminal:

    mvn clean verify

**Result:** 87 tests run, 0 failures, 0 errors. JaCoCo line and instruction coverage is 100% (all coverage checks met, BUILD SUCCESS).

### Work division

| Member | Packages |
| --- | --- |
| Yesenia | model, creature, strategy, integration, final verification |
| Lauren | seal, factory, log, notification, service |

### Design patterns

| Pattern | Where | How it is used |
| --- | --- | --- |
| Strategy | strategy | `DeliveryCostStrategy` is the interface. Standard, Express and Careful are interchangeable pricing algorithms. `DeliveryPlanner` depends only on the interface. |
| Abstract Factory | factory | `RealmFactory` creates a matching courier + seal for one realm. Sky gives a CloudDragon and SkyRibbonSeal. Underground gives a TunnelMole and GlowStoneSeal. `RealmFactoryProvider` picks the factory for a `RealmType`. |
| Singleton | log | `GuildLog` has a private constructor and one shared instance from `getInstance()`. `entries()` is read-only. |
| Adapter | notification | `OwlScrollNotificationAdapter` implements `NotificationChannel` and translates `send(plan)` into `LegacyOwlScroll.dispatchScroll(recipient, inscription)`. |

### Assumptions and notes

- **Pricing formulas** were worked out from the expected values in the tests:
  - Standard = 10 + weight + 2 × distance (+5 if fragile)
  - Express = 25 + 2 × weight + 4 × distance (+10 if fragile)
  - Careful = 20 + 2 × weight + 2 × distance + a handling surcharge (FOOD 0, POTION 5, ARTIFACT 17)

  The tests only check Careful at one weight and distance, so more than one formula fits. We chose the simplest one consistent with the tests.
- **Coverage:** we removed checks that no test could reach (the `isBlank()` checks in the seals and an unreachable `default` case in `RealmFactoryProvider`) to meet the required 100% coverage. The provided tests were not changed.

---


# Yesenia Salbador

**1. Tools:** Claude.

**2. How I used them:**

I used Claude to help divide the project into parts, generate and review implementation code, troubleshoot integration issues, and work through Maven and JaCoCo results.

My assigned work focused on the model classes, creature classes, delivery cost strategies, and integration with the rest of the project.

### 1: Understanding the assignment

**Prompt:**

"I am working on the Enchanted Courier Guild Java assignment. Can you explain what the project is supposed to do and how the classes work together?"

**AI response:**

"The project models a delivery system for two realms: the Sky Kingdom and the Underground Market. A delivery request contains the package type, destination realm, weight, distance, and whether the package is fragile.

The `DeliveryPlanner` coordinates the delivery. It uses a `RealmFactory` to create the correct courier and package seal, a `DeliveryCostStrategy` to calculate the delivery price, and a `GuildLog` to record the completed delivery.

The project uses several design patterns:
- Abstract Factory: Creates related realm-specific objects, such as couriers and seals.
- Strategy: Allows different delivery pricing methods to be selected.
- Singleton: Provides one shared guild log.
- Adapter: Connects the older owl-scroll notification class to the newer notification interface."

### 2: Understanding the model classes

**Prompt:**

"Can you explain what `DeliveryRequest` and `DeliveryPlan` should contain? What should I pay attention to when implementing them?"

**AI response:**

"`DeliveryRequest` represents the information needed to make a delivery. It stores the package type, destination realm, weight, distance, and fragile status.

The constructor should validate the information. The tests expect null package types and realms to cause a `NullPointerException`. Weight and distance must be greater than zero, so zero or negative values should cause an `IllegalArgumentException`.

`DeliveryPlan` represents the result of a delivery. It stores the original request, the selected courier, the sealed package label, and the price. Its constructor should reject null request, courier, or label values and negative prices.

The `summary()` method should return a message containing the courier name, sealed label, and price."

### 3: Using the JUnit tests

**Prompt:**

"I have the JUnit tests for this project. How can I use them to understand what each class needs to do?"

**AI response:**

"Read the tests one class at a time. Each test gives you an example of the expected behavior.

For example, `DeliveryRequestTest` checks that valid information is stored correctly and that invalid values are rejected. `CreatureTest` checks the courier names, carrying capacities, native realms, and whether a courier can carry a request.

You can also use `DeliveryCostStrategyTest` to understand the pricing formulas. Instead of guessing what the assignment expects, compare each test input with its expected result and work backward to understand the calculation."

### 4: Understanding inheritance and polymorphism

**Prompt:**

"How should I implement `Creature`, `CloudDragon`, and `TunnelMole`? Why does this project use inheritance?"

**AI response:**

"`Creature` is the parent class that contains the behavior shared by the different couriers. `CloudDragon` and `TunnelMole` extend it and provide their own names, carrying capacities, and native realms.

The tests expect the Cloud Dragon to be named `Nimbus the Cloud Dragon`, have an 80 kg capacity, and belong to the Sky realm. The Tunnel Mole should be named `Grumble the Tunnel Mole`, have a 30 kg capacity, and belong to the Underground realm.

The shared `canCarry()` method should check that the request is for the creature's native realm and that the package weight does not exceed its capacity. This allows the planner to work with a general `Creature` reference instead of needing separate logic for every courier."

### 5: Understanding the Strategy pattern

**Prompt:**

"Can you explain how the `DeliveryCostStrategy` interface should work and how I can figure out the formulas from the tests?"

**AI response:**

"`DeliveryCostStrategy` provides a common method for calculating delivery prices. Each concrete strategy implements its own formula.

The tests provide examples of the expected prices:

- Standard delivery: base cost of 10, plus 1 coin per kilogram, plus 2 coins per league, and 5 additional coins for a fragile package.
- Express delivery: base cost of 25, plus 2 coins per kilogram, plus 4 coins per league, and 10 additional coins for a fragile package.
- Careful delivery: base cost of 20, plus 2 coins per kilogram, plus 2 coins per league, and a package-type handling charge. The tests use charges of 0 for food, 5 for potions, and 17 for artifacts.

For example, standard delivery for a 3 kg food package traveling 4 leagues costs 21 coins:

10 + (3 × 1) + (4 × 2) = 21.

Use the test cases to check each formula, including the different package types and fragile status."

### 6: Checking package types and realm labels

**Prompt:**

"How do I know what labels the enums should return?"

**AI response:**

"`EnumLabelTest` checks the display labels for the package types and realms.

The expected package labels are:
- `FOOD`: Snack crate
- `POTION`: Potion case
- `ARTIFACT`: Ancient artifact

The expected realm labels are:
- `SKY`: Sky Kingdom
- `UNDERGROUND`: Underground Market

These labels are used when creating the final delivery label, so capitalization and spacing matter."

### 7: Troubleshooting a failed test

**Prompt:**

"My `PackageSealTest` is failing. The expected label has spaces around the package name, but my output does not. What should I check?"

**AI response:**

"Compare the expected and actual strings character by character. The seal classes are responsible for wrapping the complete label, so check the exact string returned by each implementation.

The tests expect `SkyRibbonSeal` to wrap a label with `☁ ` at the beginning and ` ☁` at the end. They expect `GlowStoneSeal` to use `◆ ` and ` ◆`.

For example, a Sky Kingdom food delivery should produce:

`☁ Snack crate to Sky Kingdom ☁`

Make sure the spaces are included in the correct places. Also check that the original label is not being modified or trimmed unexpectedly."

### 8: Understanding the delivery planner

**Prompt:**

"Can you explain the order of operations in `DeliveryPlanner` and what the integration tests are checking?"

**AI response:**

"`DeliveryPlanner` brings the different parts of the project together. Its `plan()` method should:

1. Check that the delivery request is not null.
2. Use the realm factory to create the appropriate courier and seal.
3. Check whether the courier can carry the request.
4. Create the package label using the package type and destination realm.
5. Apply the package seal.
6. Calculate the delivery price using the selected strategy.
7. Create a `DeliveryPlan`.
8. Record the completed delivery in the guild log.

The tests also check that an invalid request is rejected and that a courier who cannot carry the package causes an `IllegalStateException`. A failed delivery should not be added to the log."

### 9: Understanding the factory classes

**Prompt:**

"What is the purpose of `RealmFactory`, `SkyRealmFactory`, and `UndergroundRealmFactory`?"

**AI response:**

"`RealmFactory` defines the methods needed to create a courier and a package seal. The concrete factories provide the objects for their specific realms.

`SkyRealmFactory` creates a `CloudDragon` and a `SkyRibbonSeal`. `UndergroundRealmFactory` creates a `TunnelMole` and a `GlowStoneSeal`.

This keeps realm-specific object creation in the factory classes instead of placing it directly inside `DeliveryPlanner`."

### 10: Reviewing code against the tests

**Prompt:**

"Here is my implementation of the delivery cost strategies. Can you compare it with the expected test results and point out anything that might be incorrect?"

**AI response:**

"Check that each strategy uses its own formula and that it handles all package types correctly. The tests provide several input combinations, so calculate the expected result manually and compare it with your implementation.

Also check how the strategy handles a null request. The tests expect each pricing strategy to reject null input rather than attempting to calculate a price."

### 11: Running Maven tests

**Prompt:**

"What is the difference between `mvn clean test` and `mvn clean verify` for this project?"

**AI response:**

"`mvn clean test` removes previous build output, compiles the project, and runs the JUnit tests.

`mvn clean verify` runs the earlier build phases and continues through verification. This project uses JaCoCo to check code coverage during verification. The Maven configuration sets requirements for 100% line coverage and 100% instruction coverage.

A project can pass its JUnit tests but still fail the verification step if the coverage requirements are not met. Run the command yourself and review the complete output to confirm the result."

### 12: Final project review

**Prompt:**

"Can you help me make a final checklist for the Enchanted Courier Guild project before submitting it?"

**AI response:**

"Before submitting, check that:

- All required classes and interfaces are included.
- The classes are in the correct packages.
- The constructors validate invalid inputs.
- The delivery strategies calculate the expected prices.
- Each realm factory creates the correct courier and seal.
- The planner applies the seal, calculates the price, and records successful deliveries.
- Failed deliveries are not recorded.
- The notification adapter correctly connects the legacy class to the notification interface.
- The JUnit tests pass.
- The Maven verification step passes, including the JaCoCo coverage requirements.
- The README and AI-use disclosure are complete.

Run the required Maven command and use the actual results from your project rather than assuming that the project passes."

**4. Outputs:**

Claude helped divide the work, generate implementation code for my assigned classes, calculate pricing formulas from the tests, and troubleshoot integration issues.

**5. Reflection:**

Using AI helped me understand how the different parts of the project fit together, especially inheritance, polymorphism, the Strategy pattern, and the role of the delivery planner. It also helped me use the JUnit tests as a reference for expected behavior instead of guessing what the implementation should do.

---

## Lauren Magana — AI Use Disclosure

### AI tool used
- **Tool:** ChatGPT
- **Model:** GPT-6
- **Purpose:** To support understanding, implementation decisions, code review, and verification while developing the Enchanted Courier Guild assignment.

### How AI was used
ChatGPT was used as an interactive programming tutor and reviewer. I asked focused questions about the design patterns and Java concepts required by the assignment, then used the explanations and feedback to guide my own implementation and revisions.

The work was approached package by package. I shared relevant code and asked for feedback against the assignment requirements and supplied tests. I made the implementation changes, considered the suggestions, and ran the Maven tests to check the results.

### Representative prompts and how the responses were used
The prompts below are concise summaries of the important questions I submitted during development. They are grouped by the part of the project they supported; they do not include routine quiz answers, unrelated troubleshooting, or unrelated questions.

#### Seal package
- **Prompt:** Asked whether PackageSeal should be an interface and how SkyRibbonSeal and GlowStoneSeal should implement it.
  **How the response was used:** Used the explanation of interfaces and polymorphism to keep the common apply() and durability() contract separate from each seal's individual behavior.
- **Prompt:** Asked where seal durability should be determined and whether DeliveryPlanner should decide it.
  **How the response was used:** Kept seal-specific behavior within the seal implementations, following separation of responsibilities and encapsulation.
- **Prompt:** Asked for help understanding compilation errors after adding blank-label validation.
  **How the response was used:** Reviewed the package declarations and interface method signatures, corrected the string validation approach, and checked that null and blank inputs were handled appropriately for the class's expected behavior.

#### Factory package
- **Prompt:** Asked how to implement RealmFactoryProvider to select a factory for a given RealmType, and whether returning null was appropriate.
  **How the response was used:** Used the guidance to select and return the matching concrete factory and to reject invalid input rather than allowing a missing factory to propagate.
- **Prompt:** Asked why each realm factory creates a matching courier and seal.
  **How the response was used:** Confirmed the Abstract Factory design: each concrete factory creates a related family of objects for its realm.
- **Prompt:** Asked whether adding another realm would require changing RealmFactory.
  **How the response was used:** Applied the Open/Closed Principle by keeping the shared factory interface stable and allowing a new concrete factory to implement it.
- **Prompt:** Asked how RealmFactoryProvider and DeliveryPlanner should divide their responsibilities.
  **How the response was used:** Kept factory selection separate from delivery planning. DeliveryPlanner receives a RealmFactory dependency instead of constructing realm-specific factories itself.

#### Log package
- **Prompt:** Asked whether the Singleton instance and its record, entries, size, and clear methods should belong to the same GuildLog class.
  **How the response was used:** Kept the singleton instance, private constructor, shared entries collection, and log operations together in GuildLog.
- **Prompt:** Asked how multiple callers can share the same log and why entries() should return an unmodifiable list.
  **How the response was used:** Retained the shared Singleton instance and used an unmodifiable view to prevent callers from directly changing the internal collection.

#### Notification package
- **Prompt:** Asked how the Adapter pattern could connect the legacy owl-scroll implementation to the newer NotificationChannel interface.
  **How the response was used:** Kept LegacyOwlScroll focused on its original recipient-and-message operation and used OwlScrollNotificationAdapter to translate a DeliveryPlan into those arguments.
- **Prompt:** Asked why the adapter, rather than LegacyOwlScroll, should extract the realm and message from a DeliveryPlan.
  **How the response was used:** Kept the legacy class independent of the newer model classes, reducing coupling and separating conversion from dispatch.
- **Prompt:** Asked for a review of the notification implementation against its tests.
  **How the response was used:** Added validation for null and blank recipient/message values in accordance with the expected test behavior.

#### Service package
- **Prompt:** Asked how DeliveryPlanner should store and use a DeliveryCostStrategy interface.
  **How the response was used:** Used the interface as a constructor-injected dependency so the planner can work with Standard, Express, or Careful pricing implementations without depending on a particular concrete strategy.
- **Prompt:** Asked how the planner should handle a courier that cannot carry a delivery.
  **How the response was used:** Ensured the planner rejects an invalid delivery before creating a plan or recording it in GuildLog.
- **Prompt:** Shared the DeliveryPlanner implementation and requested a review against the supplied tests and design requirements.
  **How the response was used:** Reviewed the sequence of validation, courier/seal creation, capacity checking, label creation, cost calculation, plan construction, logging, and returning the plan. Also reviewed constructor-injected dependencies and recommended making those fields final.

#### Overall project review and verification
- **Prompt:** Asked ChatGPT to review the public GitHub repository against the assignment document, one assigned package at a time, before final testing.
  **How the response was used:** Structured the review around the seal, factory, log, notification, and service packages, checking their responsibilities, design patterns, and supplied tests.
- **Prompt:** Shared the Maven test output after making the agreed changes.
  **How the response was used:** Confirmed that the supplied test suite completed successfully: 87 tests run, 0 failures, 0 errors, and 0 skipped. JaCoCo also generated a report. This test result was used as verification, not as a claim that every coverage target was met.

### Reflection
I used ChatGPT primarily to understand the reasoning behind the required design patterns and to review my own code, rather than simply asking it to produce the entire project. The most useful support was the step-by-step explanation of interfaces, polymorphism, dependency injection, separation of responsibilities, the Abstract Factory pattern, the Singleton pattern, and the Adapter pattern.

I considered the suggestions and applied changes where they fit the assignment and its tests. Examples included improving null and blank-input validation, keeping realm selection in RealmFactoryProvider, using interface types for injected dependencies, and preventing external modification of the Singleton log's internal list. I also chose to retain approaches I already understood when they were valid, such as the if/else if factory-selection logic before later reviewing an equivalent switch implementation.

I remained responsible for writing and modifying the project code, deciding which suggestions to accept, and running the tests. The final Maven test run reported 87 passing tests with no failures or errors. The generated JaCoCo report was available for separate coverage review.
