@ui
Feature: Labcorp careers job posting validation

  Scenario: Candidate can search for an active job and validate job details before applying
    Given I open the Labcorp home page in Chrome
    When I navigate to Careers from the home page
    And I search Careers for the configured position
    And I open the configured job posting from the results
    Then the job posting displays the expected title, location, and job id
    And the job posting contains the expected assessment text
    When I click Apply Now from the job posting
    Then the apply page displays matching job details
    When I return to the Labcorp job search
    Then I am back on the Careers search page
