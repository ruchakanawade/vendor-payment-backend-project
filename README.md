# Vendor Payment Backend Project

## Setup Instructions

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL Server

### Installation Steps
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/ruchakanawade/vendor-payment-backend-project.git](https://github.com/ruchakanawade/vendor-payment-backend-project.git)
Navigate to the project directory:

Bash

cd vendor-payment-backend-project
Database Setup:

Create a MySQL database named vendor_db.

Update the database credentials in src/main/resources/application.properties OR create a .env file if environment variables are configured.

Running the Application
Run the following command in the root directory:

Bash

mvn spring-boot:run
The application will start on port 8080.

Database Schema
Tables
Vendor

id: Primary Key (Auto Increment)

name: Vendor Name

email: Vendor Email (Unique)

upi: UPI ID for payments

Transaction

id: Primary Key

vendor_id: Foreign Key linking to Vendor

amount: Payment amount

date: Timestamp of the transaction

status: Payment status (SUCCESS/PENDING)

Relationships
One-to-Many: A single Vendor can have multiple Transactions.

Implemented Features
Must-Have Features (Completed)
[x] Vendor Management: APIs to create and retrieve vendor details.

[x] Transaction Processing: Logic to record payments against specific vendors.

[x] Data Persistence: Integrated MySQL using Spring Data JPA.

[x] Validation: Basic validation for email and required fields.

Nice-to-Have Features
[x] Error handling for duplicate vendors.

[ ] Email notifications upon successful payment.

Key Design Decisions
Layered Architecture:

Used Controller-Service-Repository pattern. This ensures separation of concerns, making the code cleaner and easier to test.

Spring Data JPA:

Chose JPA/Hibernate to handle database operations automatically without writing raw SQL queries.

RESTful API Standards:

Followed standard HTTP methods (POST for creation, GET for retrieval) and status codes (201 Created, 200 OK, 404 Not Found).

API Endpoints
Vendor Endpoints
POST /vendors - Register a new vendor.

GET /vendors - Get a list of all vendors.

GET /vendors/{id} - Get details of a specific vendor.

Transaction Endpoints
POST /transactions - Create a new transaction (Make a payment).

GET /transactions - View all payment history.

GET /transactions/vendor/{vendorId} - View payments for a specific vendor.

Testing the API
To test the main scenarios, you can use Postman with the following JSON bodies:

1. Create Vendor (POST):

JSON

{
  "name": "Tech Solutions Ltd",
  "email": "contact@techsolutions.com",
  "upi": "tech@okicici"
}
2. Make Payment (POST):

JSON

{
  "vendorId": 1,
  "amount": 5000.00,
  "remarks": "Services rendered for Jan"
}
Time Breakdown
Database design & Schema: 2 hours

API development (Controllers & Services): 5 hours

Testing & debugging: 3 hours

Documentation & Deployment: 2 hours

Total: 12 hours
