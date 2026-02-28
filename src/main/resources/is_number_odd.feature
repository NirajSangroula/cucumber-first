Feature: Is number correctly identified as odd or even
  Scenario: Check if a number is odd
    Given A number 5
    Then The result should be true

  Scenario: Check if a number is even
    Given A number 2
    Then The result should be false
