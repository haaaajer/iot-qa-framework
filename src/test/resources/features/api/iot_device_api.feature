# ──────────────────────────────────────────────────────────────
# Feature: IoT Device Management API
# API: ReqRes (simulating IoT device/user endpoints)
# ──────────────────────────────────────────────────────────────

Feature: IoT Device Management API

  Background:
    Given the IoT API is available

  @api @smoke
  Scenario: Retrieve list of IoT devices
    When I send a GET request to "/users?page=1"
    Then the response status code should be 200
    And the response should contain a list of devices
    And each device should have an "id", "email" and "first_name"

  @api @smoke
  Scenario: Retrieve a single IoT device by ID
    When I send a GET request to "/users/2"
    Then the response status code should be 200
    And the response body should contain "janet.weaver@reqres.in"

  @api @regression
  Scenario: Register a new IoT device
    When I send a POST request to "/users" with body:
      """
      {
        "name": "IoT-Sensor-001",
        "location": "Warehouse-A",
        "type": "temperature"
      }
      """
    Then the response status code should be 201
    And the response should contain field "id"
    And the response should contain field "createdAt"

  @api @regression
  Scenario: Update an IoT device
    When I send a PUT request to "/users/2" with body:
      """
      {
        "name": "IoT-Sensor-001-UPDATED",
        "status": "active"
      }
      """
    Then the response status code should be 200
    And the response should contain field "updatedAt"

  @api @regression
  Scenario: Delete an IoT device
    When I send a DELETE request to "/users/2"
    Then the response status code should be 204

  @api @negative
  Scenario: Retrieve a non-existent IoT device
    When I send a GET request to "/users/9999"
    Then the response status code should be 404
