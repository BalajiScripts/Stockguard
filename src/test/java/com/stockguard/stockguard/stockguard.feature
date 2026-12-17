Feature: StockGuard Order and Inventory API Automation Tests

  Background:
    * url 'http://localhost:8080'

  Scenario: 1. Positive - Get all products and verify stock field exists
    Given path '/api/products'
    When method get
    Then status 200
    And match response == '#[]'
    And match response[0].id == '#number'
    And match response[0].stockQuantity == '#number'

  Scenario: 2. Negative - Get non-existent product returns 404
    Given path '/api/products/99999'
    When method get
    Then status 404
    And match response.error == 'Not Found'
    And match response.message contains 'Product not found'

  Scenario: 3. Boundary - Create product with negative price fails validation (400)
    Given path '/api/products'
    And request { name: 'Bad Product', description: 'Invalid price test', price: -10.0, stockQuantity: 5 }
    When method post
    Then status 400
    And match response.error == 'Validation Failed'

  Scenario: 4. Boundary - Place order with quantity 0 fails validation (400)
    Given path '/api/orders'
    And request { customerId: 1, productId: 1, quantity: 0 }
    When method post
    Then status 400
    And match response.error == 'Validation Failed'

  Scenario: 5. Negative - Place order exceeding available stock returns 400
    Given path '/api/orders'
    And request { customerId: 1, productId: 1, quantity: 9999 }
    When method post
    Then status 400
    And match response.message contains 'Insufficient stock'

  Scenario: 6. Negative - Place order with invalid customer ID returns 404
    Given path '/api/orders'
    And request { customerId: 99999, productId: 1, quantity: 1 }
    When method post
    Then status 404
    And match response.message contains 'Customer not found'

  Scenario: 7. Integration - Place valid order, verify stock reduced, cancel order, verify stock restored
    # Step A: Check initial stock for product 1
    Given path '/api/products/1'
    When method get
    Then status 200
    * def initialStock = response.stockQuantity

    # Step B: Place an order for quantity 2
    Given path '/api/orders'
    And request { customerId: 1, productId: 1, quantity: 2 }
    When method post
    Then status 201
    And match response.status == 'PLACED'
    * def orderId = response.id

    # Step C: Verify stock reduced by 2
    Given path '/api/products/1'
    When method get
    Then status 200
    And match response.stockQuantity == initialStock - 2

    # Step D: Cancel the order
    Given path '/api/orders', orderId, 'cancel'
    When method put
    Then status 200
    And match response.status == 'CANCELLED'

    # Step E: Verify stock is restored back to initialStock
    Given path '/api/products/1'
    When method get
    Then status 200
    And match response.stockQuantity == initialStock

    # Step F: Negative - Cancelling an already cancelled order must fail (400)
    Given path '/api/orders', orderId, 'cancel'
    When method put
    Then status 400
    And match response.message contains 'already cancelled'