Feature: Flipkart product search

  Scenario: Search mobile phone and open first result
    Given I launch Flipkart
    When I search for product from excel "searchData.xlsx" sheet "Sheet1"
    Then I take screenshot of search results
    And I open the first product link