Feature: Google Search

  Narrative: As a user I want to search for information on Google So that I can find relevant results

  @test_5144
  Scenario: Basic search
    Given open browser
    When go to google
    And search for "facebook"
    Then close browser