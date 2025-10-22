# Transport Booking System - Factory Method Pattern

## 📚 Overview

This project demonstrates the **Factory Method Design Pattern** through a Transport Booking System where users can book Car, Bus, or Bike rides. Each transport type has its own route calculation logic, but all follow the same booking workflow: **book → pay → confirm**.

## 🎯 Learning Objectives

- Understand the Factory Method design pattern
- Learn how to delegate object creation to subclasses
- See how to maintain a consistent workflow while varying products
- Practice the Open/Closed Principle (open for extension, closed for modification)

## 🏗️ Pattern Structure

### Components

1. **Product Interface**: `Transport`
   - Defines common behavior for all transport types

2. **Concrete Products**: `Car`, `Bus`, `Bike`
   - Implement transport-specific route calculations

3. **Creator (Abstract Factory)**: `BookingService`
   - Defines the booking workflow
   - Contains the Factory Method (`createTransport()`)

4. **Concrete Creators**: `CarBookingService`, `BusBookingService`, `BikeBookingService`
   - Implement the Factory Method to create specific transport types

5. **Client**: `Main`
   - CLI application that uses the booking services

## 📊 Class Diagram

```
                    <<interface>>
                     Transport
                         |
        +----------------+----------------+
        |                |                |
       Car              Bus              Bike
        
                  BookingService
                (Abstract Class)
           +createTransport() [abstract]
           +bookRide()
                         |
        +----------------+----------------+
        |                |                |
CarBookingService  BusBookingService  BikeBookingService
```

## 🚀 How to Run

### Compile

```bash
javac *.java
```

### Run

```bash
java Main
```

## 💻 Usage

The application provides a CLI menu with the following options:

1. **Book a Car** 🚗 - Book a car ride with highway route calculation
2. **Book a Bus** 🚌 - Book a bus ride with bus stop routing
3. **Book a Bike** 🚲 - Book a bike ride with bike-friendly routes
4. **Show All Options** 📋 - Demonstrate all transport types
5. **Exit** ❌ - Close the application

## 🔍 Example Output

```
🚗 CAR BOOKING
═══════════════════════════════════════
Calculating fastest car route via highways...
Payment successful 💳
Starting your car ride 🚗
Booking confirmed ✅
```

## 🧠 Why This Is a Factory Method Pattern

| Role | What It Does |
|------|--------------|
| **Superclass** (`BookingService`) | Defines the process (book → pay → confirm) |
| **Factory Method** (`createTransport`) | Lets subclasses decide what product to use |
| **Subclasses** | Choose specific transport type (Car, Bus, Bike) |
| **Client code** | Uses the same workflow without knowing details |

## ✅ Extensibility

You can easily add new transport types without modifying existing code:

```java
// 1. Create new product
class Train implements Transport {
    public void calculateRoute() {
        System.out.println("Calculating train route via rail network...");
    }
    
    public void startRide() {
        System.out.println("Starting your train ride 🚆");
    }
}

// 2. Create new factory
class TrainBookingService extends BookingService {
    Transport createTransport() {
        return new Train();
    }
}

// 3. Use it!
BookingService trainBooking = new TrainBookingService();
trainBooking.bookRide();
```

## 🎓 Key Takeaways

1. **Delegation**: Object creation is delegated to subclasses
2. **Consistency**: Common workflow remains the same across all products
3. **Flexibility**: Easy to add new product types
4. **Open/Closed Principle**: Open for extension, closed for modification
5. **Dependency Inversion**: High-level code depends on abstractions, not concrete classes

## 📝 Design Pattern Benefits

- ✅ Avoids tight coupling between creator and concrete products
- ✅ Single Responsibility Principle: creation logic is separate from business logic
- ✅ Easy to introduce new products without breaking existing code
- ✅ Code reusability through common workflow definition

## 🎯 Real-World Applications

- UI component factories (buttons, dialogs for different OS)
- Database connection factories (MySQL, PostgreSQL, MongoDB)
- Document generators (PDF, Word, Excel)
- Payment gateways (PayPal, Stripe, Credit Card)
- Logging frameworks (File, Console, Network loggers)

---

## 💰 Enhanced Features: Dynamic Pricing & Destination Selection

### Route Information
- **Starting Point**: Colombo (Fixed)
- **Available Destinations**: 15 locations along the Colombo-Dambulla route

### Destinations List
1. Kelaniya
2. Kiribathgoda
3. Kadawatha
4. Yakkala
5. Nittambuwa
6. Pasyala
7. Warakapola
8. Alawwa
9. Polgahawela
10. Kurunegala
11. Ibbagamuwa
12. Gokarella
13. Malsiripura
14. Galewela
15. Dambulla

### Pricing Structure

Each transport type has a unique pricing model based on distance level:

#### 🚗 Car Pricing
- **Base Rate**: Rs. 100.00
- **Rate per Distance Level**: Rs. 50.00
- **Formula**: `Fare = 100 + (Distance Level × 50)`
- **Example**: Colombo → Kurunegala (Level 10) = Rs. 600.00

#### 🚌 Bus Pricing (Most Economical)
- **Base Rate**: Rs. 50.00
- **Rate per Distance Level**: Rs. 25.00
- **Formula**: `Fare = 50 + (Distance Level × 25)`
- **Example**: Colombo → Kurunegala (Level 10) = Rs. 300.00

#### 🚲 Bike Pricing
- **Base Rate**: Rs. 75.00
- **Rate per Distance Level**: Rs. 35.00
- **Formula**: `Fare = 75 + (Distance Level × 35)`
- **Example**: Colombo → Kurunegala (Level 10) = Rs. 425.00

### Price Comparison Table

| Destination | Distance Level | Car (Rs.) | Bus (Rs.) | Bike (Rs.) |
|-------------|----------------|-----------|-----------|------------|
| Kelaniya    | 1              | 150.00    | 75.00     | 110.00     |
| Kadawatha   | 3              | 250.00    | 125.00    | 180.00     |
| Nittambuwa  | 5              | 350.00    | 175.00    | 250.00     |
| Warakapola  | 7              | 450.00    | 225.00    | 320.00     |
| Polgahawela | 9              | 550.00    | 275.00    | 390.00     |
| Kurunegala  | 10             | 600.00    | 300.00    | 425.00     |
| Gokarella   | 12             | 700.00    | 350.00    | 495.00     |
| Galewela    | 14             | 800.00    | 400.00    | 565.00     |
| Dambulla    | 15             | 850.00    | 425.00    | 600.00     |

### Interactive Booking Flow

1. **Select Transport Type**: Choose between Car, Bus, or Bike
2. **View Destinations**: See all 15 available destinations from Colombo
3. **Select Destination**: Enter destination number (1-15)
4. **Route Calculation**: System calculates optimal route
5. **Fare Display**: See detailed fare breakdown including:
   - Transport type
   - Distance level
   - Total fare amount
6. **Payment Processing**: Confirm payment
7. **Booking Confirmation**: Receive confirmation and start ride

### New Interface Methods

The enhanced `Transport` interface now includes:

```java
public interface Transport {
    void calculateRoute();
    void startRide();
    double calculateFare(int destinationIndex);  // NEW: Calculate fare based on destination
    String getTransportType();                   // NEW: Get transport type name
}
```

### Pattern Implementation Benefits

- ✅ **Encapsulation**: Each transport type encapsulates its own pricing logic
- ✅ **Single Responsibility**: Fare calculation is specific to each product
- ✅ **Open/Closed Principle**: Add new transport types without modifying existing code
- ✅ **Polymorphism**: Different fare calculations through same interface
- ✅ **Real-world Simulation**: Realistic pricing based on distance

### Demo Mode Enhancement

The demo mode now automatically demonstrates all three transport types for a sample route (Colombo → Kurunegala):
- No user input required
- Shows fare comparison between all transport types
- Perfect for presentations and pattern demonstrations

### Output Example

```
[CAR] CAR BOOKING
=========================================

Starting Point: Colombo

Select your destination:
-----------------------------------------
 1. Kelaniya
 2. Kiribathgoda
 ...
10. Kurunegala
-----------------------------------------
Enter destination number (1-15): 10

-----------------------------------------
Route: Colombo -> Kurunegala
Calculating fastest car route via highways...

Fare Calculation:
  Transport Type: Car
  Distance Level: 10
  Total Fare: Rs. 600.00
-----------------------------------------
Payment successful [PAYMENT OK] - Rs. 600.00 paid
Starting your car ride [CAR]
Booking confirmed [CONFIRMED]
```

### Files Modified for Enhanced Features

1. **Transport.java** - Added `calculateFare()` and `getTransportType()` methods
2. **Car.java** - Implemented pricing logic with base rate and per-level rate
3. **Bus.java** - Implemented economical pricing structure
4. **Bike.java** - Implemented mid-range pricing structure
5. **BookingService.java** - Added destination selection and fare display
6. **Main.java** - Updated demo mode to showcase pricing
7. **PRICING_GUIDE.md** - Comprehensive pricing documentation

For detailed pricing information, see [PRICING_GUIDE.md](PRICING_GUIDE.md).
