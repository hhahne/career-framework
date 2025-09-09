# Career Framework Application

A Spring Boot application with Neo4j backend for managing career development, competencies, skills, and learning paths.

## Prerequisites

- Java 17+
- Maven 3.6+
- Neo4j Database running on localhost:7687

## Setup

1. **Update Neo4j Configuration**
   Edit `src/main/resources/application.yml` and change the Neo4j password:
   ```yaml
   spring:
     neo4j:
       authentication:
         password: YOUR_NEO4J_PASSWORD
   ```

2. **Build and Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

3. **Test the API**
   The application will start on `http://localhost:8080`

## API Endpoints

### Employees
- `GET /api/employees` - Get all employees
- `POST /api/employees` - Create employee
- `GET /api/employees/{id}` - Get employee by ID
- `PUT /api/employees/{id}` - Update employee
- `DELETE /api/employees/{id}` - Delete employee
- `GET /api/employees/by-name/{name}` - Get employee by name
- `GET /api/employees/by-department/{dept}` - Get employees by department

### Occupations
- `GET /api/occupations` - Get all occupations
- `POST /api/occupations` - Create occupation
- `GET /api/occupations/{id}` - Get occupation by ID
- `PUT /api/occupations/{id}` - Update occupation
- `DELETE /api/occupations/{id}` - Delete occupation
- `GET /api/occupations/by-name/{name}` - Get occupation by name
- `GET /api/occupations/by-level/{level}` - Get occupations by level

### Competencies
- `GET /api/competencies` - Get all competencies
- `POST /api/competencies` - Create competency
- `GET /api/competencies/{id}` - Get competency by ID
- `PUT /api/competencies/{id}` - Update competency
- `DELETE /api/competencies/{id}` - Delete competency
- `GET /api/competencies/by-name/{name}` - Get competency by name
- `GET /api/competencies/by-category/{category}` - Get competencies by category

### Skills
- `GET /api/skills` - Get all skills
- `POST /api/skills` - Create skill
- `GET /api/skills/{id}` - Get skill by ID
- `PUT /api/skills/{id}` - Update skill
- `DELETE /api/skills/{id}` - Delete skill
- `GET /api/skills/by-name/{name}` - Get skill by name
- `GET /api/skills/by-category/{category}` - Get skills by category

### Learning Paths
- `GET /api/learning-paths` - Get all learning paths
- `POST /api/learning-paths` - Create learning path
- `GET /api/learning-paths/{id}` - Get learning path by ID
- `PUT /api/learning-paths/{id}` - Update learning path
- `DELETE /api/learning-paths/{id}` - Delete learning path
- `GET /api/learning-paths/active` - Get active learning paths
- `GET /api/learning-paths/by-title/{title}` - Get learning paths by title

### Analytics
- `GET /api/analytics/employees/{name}/missing-competencies` - Get missing competencies for employee
- `GET /api/analytics/occupations/{name}/competency-coverage` - Get competency coverage heat map for occupation

## Sample Data Creation

You can test with curl commands:

```bash
# Create a skill
curl -X POST http://localhost:8080/api/skills   -H "Content-Type: application/json"   -d '{"name": "Java Programming", "description": "Object-oriented programming with Java", "category": "Programming"}'

# Create a competency
curl -X POST http://localhost:8080/api/competencies   -H "Content-Type: application/json"   -d '{"name": "Software Development", "description": "Building software applications", "category": "Technical"}'

# Create an occupation
curl -X POST http://localhost:8080/api/occupations   -H "Content-Type: application/json"   -d '{"name": "Software Developer", "description": "Develops software applications", "level": "Mid"}'

# Create an employee
curl -X POST http://localhost:8080/api/employees   -H "Content-Type: application/json"   -d '{"name": "John Doe", "email": "john@example.com", "department": "Engineering"}'
```

## Next Steps

1. Test all endpoints with Postman or curl
2. Create sample data to see relationships
3. Add React frontend for dashboards
4. Implement relationship management endpoints
