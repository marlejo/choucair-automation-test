@Suite
@Login
Feature: TC1 - Verify login

  Background: Verify login using valid and invalid credentials

    Given user navigates to webpage

    @ValidCredentials
    Scenario: 1- Verify login using valid credentials
      When type valid credentials
      Then application should display product page

    @InvalidCredentials
    Scenario: 2- Verify login using invalid credentials
      When type invalid credentials
      Then application should display error message