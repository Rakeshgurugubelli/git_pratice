# Employee Management API

A small Java 17 + Spring Boot REST API for practising Git and Linux/EC2 deployment.

## Requirements

- Java 17
- Maven 3.8+
- Ubuntu EC2 instance (or another Linux VM)

## Run locally

```bash
java -version
mvn -version
mvn clean package
java -jar target/employee-management-1.0.0.jar
```

The API listens on port `8080`.

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/employees` | List employees |
| GET | `/api/employees/{id}` | Get one employee |
| POST | `/api/employees` | Create employee |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| GET | `/actuator/health` | Health check |

### Create an employee

```bash
curl -i -X POST http://localhost:8080/api/employees \
  -H 'Content-Type: application/json' \
  -d '{"name":"Rakesh","email":"rakesh@example.com","department":"DevOps"}'
```

### List employees

```bash
curl http://localhost:8080/api/employees
```

### Get employee 1

```bash
curl http://localhost:8080/api/employees/1
```

### Update employee 1

```bash
curl -i -X PUT http://localhost:8080/api/employees/1 \
  -H 'Content-Type: application/json' \
  -d '{"name":"Rakesh Kumar","email":"rakesh@example.com","department":"Cloud DevOps"}'
```

### Delete employee 1

```bash
curl -i -X DELETE http://localhost:8080/api/employees/1
```

### Health check

```bash
curl http://localhost:8080/actuator/health
```

## Deploy to Ubuntu EC2

### 1. Install Java and Maven

```bash
sudo apt-get update
sudo apt-get install -y openjdk-17-jdk maven
java -version
mvn -version
```

### 2. Get the source code on the EC2 instance

If you have pushed this project to your own Git repository:

```bash
git clone YOUR_REPOSITORY_URL
cd employee-management-java
```

Alternatively, transfer the project folder to EC2 using `scp`.

### 3. Build the executable JAR

```bash
mvn clean package
ls -lh target/
```

### 4. Start the application

```bash
java -jar target/employee-management-1.0.0.jar
```


Keep this terminal open for the first test. In another SSH session:

```bash
curl http://localhost:8080/actuator/health
```

Expected response:

```json
{"status":"UP"}
```

keep application running in background

```bash
nohup java -jar target/employee-management-1.0.0.jar > /var/log/applog/app.log 2>&1 &
```

```bash
nohup	Keeps application running after terminal disconnect
java -jar	Runs Java application
> app.log	Saves output in log file
2>&1	Saves errors in same log
&	Runs in background
Check whether Java is running
ps aux | grep java
```

### 5. Access it from your browser

In the EC2 security group, add an inbound TCP rule for port `8080`, restricted to **your own public IP** for practice. Then visit:

```text
http://YOUR_EC2_PUBLIC_IP:8080/actuator/health
```

Do not expose the H2 console or database to the public internet. For a production deployment, put Nginx or an Application Load Balancer in front, use HTTPS, configure a non-root service user, secrets, backups, and monitoring.

## Run in the background (practice only)

```bash
nohup java -jar target/employee-management-1.0.0.jar > app.log 2>&1 &
echo $!
```

Check the process and logs:

```bash
ps -ef | grep '[j]ava'
tail -f app.log
```

Stop it using the PID returned by `echo $!`:

```bash
kill <PID>
```

For a durable deployment, create a `systemd` service rather than relying on `nohup`.

## Notes

- H2 is configured as a file-based database under `./data/`, so records persist across application restarts as long as the `data` directory is retained.
- This is a learning project, not a production-hardened employee system.
