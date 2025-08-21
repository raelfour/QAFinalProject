Feature: Demoblaze Login and E-commerce Testing
  As a customer
  I want to be able to login and purchase products on Demoblaze
  So that I can complete my shopping experience

  Background:
    Given I am on the demoblaze homepage

  @web @positive @smoke
  Scenario: Successful login with valid credentials
    When I click on the login link
    And I enter username "Normal_Username"
    And I enter password "P@ssw0rd"
    And I click on the login button
    Then I should be logged in successfully
    And I should see "Welcome Normal_Username" message

  @web @positive
  Scenario: User can view products on homepage
    Then I should see product categories
    And I should see products displayed

  @web @positive
  Scenario: User can navigate to different product categories
    When I click on "Phones" category
    Then I should see "phone" products displayed
    When I click on "Laptops" category
    Then I should see "laptop" products displayed
    When I click on "Monitors" category
    Then I should see "monitor" products displayed

  @web @positive
  Scenario: User can add product to cart after login
    When I click on the login link
    And I enter username "Normal_Username"
    And I enter password "P@ssw0rd"
    And I click on the login button
    And I should be logged in successfully
    And I click on "Phones" category
    And I click on the first product
    And I click on "Add to cart" button
    Then I should see "Product added" confirmation

  @web @positive
  Scenario: User can logout successfully after login
    When I click on the login link
    And I enter username "Normal_Username"
    And I enter password "P@ssw0rd"
    And I click on the login button
    And I should be logged in successfully
    And I click on logout
    Then I should be logged out successfully

  @web @negative
  Scenario: Login with invalid credentials should fail
    When I click on the login link
    And I enter username "invalid_userr"
    And I enter password "wrong_password"
    And I click on the login button
    Then I should see "User does not exist." error message

  @web @e2e @smoke
  Scenario: Complete end-to-end purchase flow
    When I click on the login link
    And I enter username "Normal_Username"
    And I enter password "P@ssw0rd"
    And I click on the login button
    And I should be logged in successfully
    And I click on "Phones" category
    And I click on the first product
    And I click on "Add to cart" button
    And I should see "Product added" confirmation
    And I navigate to cart
    And I should see the product in cart
    And I click on "Place Order" button
    And I fill the order form with following details:
      | field      | value              |
      | name       | Shof Ra           |
      | country    | Indonesia                |
      | city       | Jakarta           |
      | card       | 1234567890123456   |
      | month      | 12                 |
      | year       | 2025               |
    And I click on "Purchase" button
    Then I should see "Thank you for your purchase!" confirmation
    And I should see order details