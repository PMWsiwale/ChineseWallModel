# Chinese Wall Model Implementation

A Java Swing application that demonstrates the **Chinese Wall Security Model**, a commercial security model designed to prevent conflicts of interest in organizations that handle sensitive data for competing clients.

## Overview

The Chinese Wall Model is a security model that ensures users cannot access information from competing companies once they have accessed information from one company. This implementation simulates a supply company scenario where:

- **Trade Kings Supply Company** serves two competing retailers: **Shoprite** and **Pick and Pay**
- Users with different roles (CEO, Middle Manager, Lower Manager) can only access information specific to their company
- Access control prevents users from viewing competitors' sensitive data

## Features

- **Role-Based Access Control**: Three user roles with different permissions
  - **CEO**: Can access strategic plans
  - **Middle Manager**: Can access agreement policies
  - **Lower Manager**: Can access product information

- **Company Isolation**: Users are bound to their specific company (Shoprite or Pick and Pay)
- **GUI Interface**: Java Swing-based user interface with login and data access panels
- **Access Validation**: Real-time verification of user credentials and permissions

## Project Structure

```
src/
├── Main.java                 # Entry point with welcome message
├── MainProgram.java          # Main GUI application with CardLayout
├── Login.java                # User authentication classes (CEO, MiddleManager, LowerManager)
├── LoginGui.java             # Login GUI panel
├── CompanyGUI.java           # Main company interface with access control
├── TextCompGUI.java          # Text display component for accessed data
├── SupplyingCompany.java     # Data access layer with SQL-like queries
├── WindowNavigate.java       # Navigation between GUI panels
├── Example.java              # Example implementation
└── JTableExample.java        # Table display example
```

## How It Works

1. **Login Phase**: Users select their role (CEO, Middle Manager, or Lower Manager) and company (Shoprite or Pick and Pay)
2. **Access Control**: The system verifies credentials using the `Verify()` method in each role class
3. **Data Access**: Based on role and company, users can click buttons to access:
   - Strategic Plans (CEO only)
   - Agreement Policies (Middle Manager only)
   - Products Supplied (Lower Manager only)
4. **Chinese Wall Enforcement**: Once a user accesses data from one company, they cannot access competing company's data

## Security Model

The Chinese Wall Model implementation ensures:

- **Conflict of Interest Prevention**: Users cannot access information from competing companies
- **Dynamic Access Control**: Permissions are checked at runtime for each data access request
- **Role-Based Restrictions**: Different roles have different levels of data access
- **Company Affinity**: Users are associated with a specific company for the session

## Requirements

- Java Development Kit (JDK) 8 or higher
- IntelliJ IDEA (recommended) or any Java IDE

## Running the Application

1. Open the project in IntelliJ IDEA
2. Navigate to `src/MainProgram.java`
3. Run the `main` method
4. Use the login interface to select your role and company
5. Access data based on your permissions

## Author

**Philimon Siwale**  
Student ID: SIN_22103889  
Course: IS390 - Security Models Assignment

## License

This project is an academic assignment for educational purposes.
