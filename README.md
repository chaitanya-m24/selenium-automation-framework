# Selenium Automation Framework

This is a sample QA Automation framework built using Java, Selenium WebDriver, TestNG, and Maven.

## Project Overview
The framework automates key end-to-end scenarios for the SauceDemo application, including:

- Valid Login
- Invalid Login
- Add Product to Cart
- Remove Product from Cart
- Complete Checkout

## Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)

## Framework Features
- Page Object Model design
- Separate test classes by functionality
- Configurable test data using `config.properties`
- Screenshot capture on test failure
- Test execution through `testng.xml`

## Project Structure
```text
src/test/java
  base
  pages
  tests
    LoginTest.java
    CartTest.java
    CheckoutTest.java
  utils

src/test/resources
  config.properties

testng.xml
pom.xml