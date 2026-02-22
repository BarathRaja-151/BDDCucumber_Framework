Feature: passing the datas at step level

  Scenario: user passing the data in single column without header
    Given user passing the datas at step level
      | Barath |
      | raja   |
      | Karthi |
      | Raja   |

  Scenario: user passing the multiple datas in a column without header
    Given user passing the multiple datas at step level
      | Raja     | 1234567 |
      | Barath   |   34569 |
      | Karthick |   09876 |
      | Vishnu   |  958504 |

  Scenario: user passing the datas in a single value with header
    Given user passing the data in single value with header
      | Name | Barath |
      | Age  |     20 |
      | City | Pondy  |
