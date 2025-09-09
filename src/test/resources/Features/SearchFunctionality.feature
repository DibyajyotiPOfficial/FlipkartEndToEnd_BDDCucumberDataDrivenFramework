Feature: Validate the flipkart application

  Background: 
    Given Launch the flipkart application
    When Close the pop-up
    Then It should navigate to the home screen

  @TC001 @Regression
  Scenario: To validate search functionality
    Given user enters text in the search field
    When user clicks the search button
    Then it should navigate to the search result page and display relevant details
    Then Extract the results and print in console
    Then Print the third result and print it in the console.
    And Select maximum and minimum amount
    And Select the brand
    And Select the RAM
    And Select the battery capacity
    Then It should display the relevant result

  @TC002 @Regression
  Scenario: To validate the fashion functionality
    Given User to move to the fashion link
    When Cursor moves to the kids link
    And move to girls dress and click it.
    And click the price high to low link
    Then Dislay the relevant details and get the title

  @TC003
  Scenario Outline: To validate search functionality with different value
    Given Enter the "<searchtext>" in the search field
    When click the search button
    Then it should navigate to the specified page and display the results.

    Examples: 
      | searchtext       |
      | Mobile           |
      | TV               |
      | Speaker          |
      | Shirt Formal Men |

  @TC004
  Scenario: To validate upto add to cart functionality.
    Given user can move to the login link
    When User click on the flipkart plus zone
    And mouse hover to the Home & Furniture Link
    And Going to click the wall lamp
    And scroll down to the page and click one particular result
    And enter delivery pincode and click the check link
    Then pincode should be checked and displayed and verify the titles.

  @TC005
  Scenario: To get the tiitle and price from the search results
    Given enter the search text in the search page
    When click on search icon from normal search
    Then It should display the search result and get the titile and the price.

  @TC006
  Scenario: Test the search functionality bvy retrieving data from excel
    Given Enter search text in the search field
    When click on search icon from excel data
    Then Relevant results should be displayed
