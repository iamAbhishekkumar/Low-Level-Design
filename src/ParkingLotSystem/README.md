# Designing a Parking Lot System

## Problem :
We need to design a parking lot system. Imagine a large commercial parking lot that spans
multiple levels. Each level has several parking spots. Not every spot is the same — some are
for motorcycles, some for cars, some for trucks. Vehicles enter the lot, get assigned a spot,
and later exit. When a vehicle leaves, the spot should be freed up and available for others.

We’d like the system to track availability across the whole parking lot and provide real-time
information to drivers. Also, the parking lot may have multiple entry and exit points, so the system
should handle concurrent access from different gates.

That’s the high-level idea — how would you design such a system?

## Functional Requirements
- System should support:
  - multiple levels of parking
  - accommodate different type of vehicles, assuming motorcycle, car and truck
  - one spot - specific vehicle
  
  - on entry, system assigns a spot to vehicle according to type
  - on exit, assigned spot is released
  - can get available parking spots in realtime
  - can handle multiple entry and exit gates

## Core Entities
- Vehicle
- ParkingSpot
- ParkingTicket
- ParkingFloor


## Class and Relationship
**VehicleSize**
- SMALL
- MED
- LARGE

**Vehicle**
- licenseNo : int
- size : VehicleSize

**ParkingSpot**
- id : int
- spotSize : VehicleSize
- isAvailable : boolean
- parkedVehicle : Vehicle

**ParkingFloor**
- floorNum : int
- 


