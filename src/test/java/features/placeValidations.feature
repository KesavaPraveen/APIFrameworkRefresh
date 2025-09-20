Feature: Validating Add Place, Get Place and Delete Place API

  @AddPlace
  Scenario Outline: Verify Add Place and Get Place API
   Given the user sends Add Place Payload with "<accuracy>" "<name>" "<phoneNumber>" "<address>" "<language>"
   When the user calls the "AddPlaceAPI" with "Post" Http Request
   Then the API call should be successfull with status code 200
   And "status" in response body is "OK"
   And "scope" in response body is "APP"
   And verify place_id is created maps to "<name>" using "GetPlaceAPI"

   Examples:
     | accuracy | name  | phoneNumber | address | language |
     | 52       | Ganga | 1234567890  | India   | French   |
   #  | 45       | Bishraka    | 2345678901  | Narmatha Street | English  |
   #  | 92       | Bandaraka   | 0987654321  | Devatha Street | Telugu   |

  @DeletePlace
  Scenario: Verify Delete Place API
    Given the user sends Delete Place Payload
    When the user calls the "DeletePlaceAPI" with "Delete" Http Request
    Then the API call should be successfull with status code 200
    And "status" in response body is "OK"


