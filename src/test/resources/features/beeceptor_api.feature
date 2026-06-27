@api
Feature: Beeceptor echo API validation

  Scenario: GET sample request exposes request metadata
    When I send a GET request to the Beeceptor sample endpoint
    Then the GET response should include path, ip, and headers

  Scenario: POST sample request echoes order, customer, product, and payment details
    When I send the sample order payload to the Beeceptor sample endpoint
    Then the POST response should preserve the submitted customer information
    And the POST response should preserve the submitted product information
    And the POST response should preserve the submitted payment details
