# Spring Autowiring Examples

This project demonstrates different autowiring modes available in Spring Framework using XML configuration.

## Concepts Covered

* Inversion of Control (IoC)
* Dependency Injection (DI)
* Autowiring byName
* Autowiring byType
* Constructor Autowiring
* autowire-candidate attribute
* Interface-based dependency injection

## Project Structure

* Engine (Interface)
* PetrolEngine (Implementation)
* DieselEngine (Implementation)
* Car (Dependent Bean)

## Autowiring Modes

### byName

Spring injects dependencies by matching the bean id with the property name.

### byType

Spring injects dependencies based on the data type of the property.

### Constructor

Spring resolves and injects dependencies through constructor arguments.

## Learning Outcomes

* Understand how Spring IoC Container manages dependencies.
* Compare different autowiring strategies.
* Learn when autowire-candidate affects bean resolution.
* Understand loose coupling using interfaces.

## Technologies Used

* Java
* Spring Framework
* Maven
* IntelliJ IDEA

## Author

Motilal Gupta
