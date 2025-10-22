# Transport Booking System - Pricing Guide

## Starting Point
**Colombo** (Fixed starting location for all rides)

---

## Destinations & Distance Levels

| No. | Destination    | Distance Level |
|-----|----------------|----------------|
| 1   | Kelaniya       | 1              |
| 2   | Kiribathgoda   | 2              |
| 3   | Kadawatha      | 3              |
| 4   | Yakkala        | 4              |
| 5   | Nittambuwa     | 5              |
| 6   | Pasyala        | 6              |
| 7   | Warakapola     | 7              |
| 8   | Alawwa         | 8              |
| 9   | Polgahawela    | 9              |
| 10  | Kurunegala     | 10             |
| 11  | Ibbagamuwa     | 11             |
| 12  | Gokarella      | 12             |
| 13  | Malsiripura    | 13             |
| 14  | Galewela       | 14             |
| 15  | Dambulla       | 15             |

---

## Pricing Structure by Transport Type

### 🚗 Car
- **Base Rate:** Rs. 100.00
- **Rate per Distance Level:** Rs. 50.00
- **Formula:** `Fare = 100 + (Distance Level × 50)`

| Destination    | Distance Level | Fare (Rs.) |
|----------------|----------------|------------|
| Kelaniya       | 1              | 150.00     |
| Kiribathgoda   | 2              | 200.00     |
| Kadawatha      | 3              | 250.00     |
| Yakkala        | 4              | 300.00     |
| Nittambuwa     | 5              | 350.00     |
| Pasyala        | 6              | 400.00     |
| Warakapola     | 7              | 450.00     |
| Alawwa         | 8              | 500.00     |
| Polgahawela    | 9              | 550.00     |
| Kurunegala     | 10             | 600.00     |
| Ibbagamuwa     | 11             | 650.00     |
| Gokarella      | 12             | 700.00     |
| Malsiripura    | 13             | 750.00     |
| Galewela       | 14             | 800.00     |
| Dambulla       | 15             | 850.00     |

---

### 🚌 Bus
- **Base Rate:** Rs. 50.00
- **Rate per Distance Level:** Rs. 25.00
- **Formula:** `Fare = 50 + (Distance Level × 25)`

| Destination    | Distance Level | Fare (Rs.) |
|----------------|----------------|------------|
| Kelaniya       | 1              | 75.00      |
| Kiribathgoda   | 2              | 100.00     |
| Kadawatha      | 3              | 125.00     |
| Yakkala        | 4              | 150.00     |
| Nittambuwa     | 5              | 175.00     |
| Pasyala        | 6              | 200.00     |
| Warakapola     | 7              | 225.00     |
| Alawwa         | 8              | 250.00     |
| Polgahawela    | 9              | 275.00     |
| Kurunegala     | 10             | 300.00     |
| Ibbagamuwa     | 11             | 325.00     |
| Gokarella      | 12             | 350.00     |
| Malsiripura    | 13             | 375.00     |
| Galewela       | 14             | 400.00     |
| Dambulla       | 15             | 425.00     |

---

### 🚲 Bike
- **Base Rate:** Rs. 75.00
- **Rate per Distance Level:** Rs. 35.00
- **Formula:** `Fare = 75 + (Distance Level × 35)`

| Destination    | Distance Level | Fare (Rs.) |
|----------------|----------------|------------|
| Kelaniya       | 1              | 110.00     |
| Kiribathgoda   | 2              | 145.00     |
| Kadawatha      | 3              | 180.00     |
| Yakkala        | 4              | 215.00     |
| Nittambuwa     | 5              | 250.00     |
| Pasyala        | 6              | 285.00     |
| Warakapola     | 7              | 320.00     |
| Alawwa         | 8              | 355.00     |
| Polgahawela    | 9              | 390.00     |
| Kurunegala     | 10             | 425.00     |
| Ibbagamuwa     | 11             | 460.00     |
| Gokarella      | 12             | 495.00     |
| Malsiripura    | 13             | 530.00     |
| Galewela       | 14             | 565.00     |
| Dambulla       | 15             | 600.00     |

---

## Price Comparison (Colombo to Kurunegala Example)

| Transport Type | Base Rate | Distance Level | Rate/Level | Total Fare |
|----------------|-----------|----------------|------------|------------|
| 🚗 Car         | Rs. 100   | 10             | Rs. 50     | **Rs. 600.00** |
| 🚌 Bus         | Rs. 50    | 10             | Rs. 25     | **Rs. 300.00** |
| 🚲 Bike        | Rs. 75    | 10             | Rs. 35     | **Rs. 425.00** |

**Bus is the most economical option! 💰**

---

## Key Features

✅ **Dynamic Pricing** - Fare increases based on distance level
✅ **Multiple Transport Options** - Choose between Car, Bus, or Bike
✅ **15 Destinations** - From Kelaniya to Dambulla
✅ **Transparent Billing** - See fare breakdown before payment
✅ **Factory Method Pattern** - Demonstrates object-oriented design

---

## Design Pattern Benefits

- **Scalability:** Easy to add new transport types (e.g., Train, Van)
- **Flexibility:** Each transport type has its own pricing logic
- **Maintainability:** Pricing rules are encapsulated in each class
- **Extensibility:** New destinations can be added without changing existing code
