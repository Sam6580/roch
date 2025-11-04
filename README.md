# Mess Bill Analyzer

Java client–server Mess Bill Analyzer with Swing UI, JFreeChart charts, and MySQL via JDBC.

## Prerequisites
- Java 17+
- Maven 3.9+
- MySQL 8+

## Setup
1. Create database and table:
```sql
CREATE DATABASE IF NOT EXISTS messdb;
USE messdb;
CREATE TABLE IF NOT EXISTS mess_records (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(50),
    month VARCHAR(20),
    amount DOUBLE
);
```

2. Insert sample data:
```sql
INSERT INTO mess_records (student_name, month, amount) VALUES
('Sam', 'January', 2100),
('Sam', 'February', 1900),
('Sam', 'March', 2300);
```

3. Configure `src/main/resources/config.properties` with your DB credentials and server port.

## Build
```bash
mvn -q -DskipTests=true package
```

## Run
- Start the server:
```bash
mvn -q -DskipTests=true exec:java -Dexec.mainClass=server.MessServer
```
- Start the UI (in another terminal or IDE):
```bash
mvn -q -DskipTests=true exec:java -Dexec.mainClass=ui.MessBillUI
```

## Notes
- Uses a simple protocol: client sends a student name string; server returns `month:amount` CSV.
- Credentials are externalized in `config.properties`.

