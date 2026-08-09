**🚀 How to Run the Project**
1. Prerequisites

Make sure the following are installed:

Java 17 or above
IntelliJ IDEA
MySQL
Maven
Postman
2. Clone the Repository
git clone YOUR_GITHUB_REPOSITORY_URL
3. Open the Project

Open the downloaded project in IntelliJ IDEA.

**4. Configure MySQL**

Create a MySQL database for the project.

Update the database configuration in:

src/main/resources/application.properties

Example:

spring.datasource.url=jdbc:mysql://localhost:3306/gymdb
spring.datasource.username=root
spring.datasource.password**=YOUR_PASSWORD
**
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

Replace YOUR_PASSWORD with your MySQL password.

**5. Run the Application**

Run the main Spring Boot application from IntelliJ IDEA.

The backend will start at:

http://localhost:8080
