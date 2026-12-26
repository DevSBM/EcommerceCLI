
# Application Architecture

## 1. Overview

EcommerceCLI is a command-line based e-commerce
application that allows users to manage products,
browse products, manage shopping carts, and place orders.

## 2. Architecture Style

The application follows a layered architecture.

The main layers are:

- Presentation Layer
- Service Layer
- Repository Layer
- Model Layer

## 3. Package Responsibilities

### Model
Contains application entities such as Product,
Customer, Cart, CartItem, and Order.

### Repository
Responsible for data access and persistence.

### Service
Contains business logic, validation, and
coordination between repositories.

### Screen
Handles user interaction, input collection,
and displaying information in the CLI.

## 4. Component Interaction

Screen -> Service -> Repository

The screen layer communicates with the service layer.
The service layer executes business operations and
uses repositories for data access.

The model layer represents the application's data.

## 5. Error Handling

- Invalid user input is handled at the presentation layer.
- Business rule violations are handled by the service layer.
- Data access failures are handled by the repository layer.
