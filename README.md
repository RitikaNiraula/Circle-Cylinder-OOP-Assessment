# Circle and Cylinder OOP Assessment

This project is a **Java Object-Oriented Programming (OOP)** assessment that demonstrates:

- Inheritance  
- Encapsulation  
- Constructor Overloading  
- Constructor Chaining  
- Method Overriding  

The project consists of two classes: **Circle** and **Cylinder**.

---

## Class: Circle

### Fields
- `radius` (private)
- `color` (private)

### Constructors
1. Default constructor  
   - radius = 1  
   - color = "Red"

2. Constructor with radius  
   - custom radius  
   - default color = "Red"

3. Constructor with radius and color  
   - custom radius  
   - custom color

### Methods
- **Getters and Setters**  
  Used to access private fields (encapsulation)

- **getArea()**  
  Returns the area of the circle  

- **toString() (Overridden)**  
Returns circle details (radius and color)

---

## Class: Cylinder (extends Circle)

### Field
- `height` (private)

### Constructors
1. Default constructor  
 - radius = 1  
 - color = "Red"  
 - height = 1

2. Constructor with radius and height  
 - custom radius  
 - custom height  
 - default color = "Red"

### Methods
- **Getters and Setters**  
Used to access private fields

- **getArea() (Overridden)**  
Returns total surface area of the cylinder  


- **getVolume()**  
Returns volume of the cylinder  


- **getBaseArea()**  
Returns area of the circular base

---

## Concepts Used
- Encapsulation
- Inheritance
- Constructor Overloading
- Constructor Chaining
- Method Overriding

---
