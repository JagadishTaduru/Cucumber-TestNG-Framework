Feature: print the values of the static and dynamic tables

Scenario:
Given I am on the testautomationpractice page
When I selected price and get the respective bookName on a static table
Then I am printing the bookName

Scenario:
Given I am on the testautomationpractice page
When I am on the dynamic table and get the cpu usage of chrome browser
Then I am printing the cpu usage value
