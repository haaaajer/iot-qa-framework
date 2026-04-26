# ──────────────────────────────────────────────────────────────
# Feature: IoT Dashboard UI
# Using SauceDemo as a stand-in for an IoT management dashboard
# ──────────────────────────────────────────────────────────────

Feature: IoT Dashboard UI

  Background:
    Given the user navigates to the IoT dashboard login page

  @ui @smoke
  Scenario: Successful login to IoT dashboard
    When the user enters valid credentials
    Then the user should be redirected to the dashboard
    And the page title should contain "Products"

  @ui @smoke
  Scenario: Failed login with invalid credentials
    When the user enters username "invalid_user" and password "wrong_pass"
    Then an error message should be displayed
    And the error should contain "Username and password do not match"

  @ui @regression
  Scenario: View IoT device inventory
    When the user enters valid credentials
    Then the user should be redirected to the dashboard
    And the device list should contain at least 1 item

  @ui @regression
  Scenario: Sort IoT devices by name
    When the user enters valid credentials
    And the user sorts devices by "Name (A to Z)"
    Then the devices should be displayed in alphabetical order

  @ui @regression
  Scenario: Logout from IoT dashboard
    When the user enters valid credentials
    And the user opens the menu and clicks logout
    Then the user should be redirected to the login page
