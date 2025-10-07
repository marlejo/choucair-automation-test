@Suite @ShoppingCart
Feature: TC2 - Verify shopping cart

  Background: Verify 3 assertions on shopping cart

    Given user navigates to webpage
    When type valid credentials

    @ShoppingCartList
    Scenario: 1- List products selected on shopping cart page
      And add product to the shopping cart
      And click on shopping cart icon
      Then shopping cart page should displayed products selected

    @ShoppingCartEmpty
    Scenario: 2- if no product is added shopping cart should be empty
      And click on shopping cart icon
      Then application should display an empty shopping cart

    @ShoppingCartProcess
    Scenario: 3- successful message after checkout shopping cart
      And add product to the shopping cart
      And click on shopping cart icon
      And complete order requirtments
      Then application should display order completed
