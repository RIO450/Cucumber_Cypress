Feature: Flipkart Login

  Scenario: Request OTP with invalid attempts
    Given I am on Flipkart login page
    When I enter phone number "9999999999"
    And I request OTP
    Then I should see warning message "Maximum attempts reached. Retry in 24 hours."
