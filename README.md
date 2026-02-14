# PE SBA301 Summer 2025 - Blind Boxes Management System

## Project Overview
Full-stack application for managing blind box collectibles using Spring Boot REST API and ReactJS with TypeScript.

## Technology Stack
- **Backend**: Spring Boot 3.2.0, Java 21, MS SQL Server
- **Frontend**: React 19, TypeScript, Vite, React-Bootstrap
- **Authentication**: JWT (JSON Web Token)
- **Architecture**: 3-Layer (Controller → Service → Repository)

---

## Backend Development Guide

### Step 1: Create Spring Boot Project
1. Open IntelliJ IDEA
2. Create new project: `pe_sba301_sp25_trial_be_studentcode`
3. Select: Maven, Java 21, Spring Boot 3.2.0
4. Add dependencies in `pom.xml`

### Step 2: Configure Database Connection
1. Create/update `src/main/resources/application.properties`
2. Configure MS SQL Server connection string
3. Set Hibernate ddl-auto to `validate`
4. Configure JWT secret and expiration

### Step 3: Create Entity Layer
Create entities in `src/main/java/com/example/blindboxes/entity/`:
1. `SystemAccount.java` - User authentication entity
2. `BlindBoxCategory.java` - Category entity
3. `BlindBox.java` - Main blind box entity with ManyToOne relationship

### Step 4: Create Repository Layer
Create repositories in `src/main/java/com/example/blindboxes/repository/`:
1. `SystemAccountRepository.java` - extends JpaRepository
2. `BlindBoxCategoryRepository.java` - extends JpaRepository
3. `BlindBoxRepository.java` - extends JpaRepository with custom query

### Step 5: Create DTO Layer
Create DTOs in `src/main/java/com/example/blindboxes/dto/`:
1. `LoginRequest.java` - Login credentials
2. `LoginResponse.java` - JWT token response
3. `BlindBoxRequest.java` - Create blind box request with validation
4. `BlindBoxResponse.java` - Blind box response with category name

### Step 6: Create Mapper Layer
Create mapper in `src/main/java/com/example/blindboxes/mapper/`:
1. `BlindBoxMapper.java` - Convert between DTO and Entity

### Step 7: Create Security Layer
Create security classes in `src/main/java/com/example/blindboxes/security/`:
1. `JwtTokenProvider.java` - Generate and validate JWT tokens
2. `JwtAuthenticationFilter.java` - Filter to extract JWT from requests
3. `JwtAuthenticationEntryPoint.java` - Handle unauthorized access

### Step 8: Create Service Layer
Create services in `src/main/java/com/example/blindboxes/service/`:
1. `UserDetailsServiceImpl.java` - Load user for authentication
2. `AuthService.java` - Handle login logic
3. `BlindBoxService.java` - Business logic for CRUD operations

### Step 9: Create Configuration Layer
Create configs in `src/main/java/com/example/blindboxes/config/`:
1. `SecurityConfig.java` - Configure Spring Security with JWT
2. `CorsConfig.java` - Configure CORS for frontend
3. `DataInitializer.java` - CommandLineRunner to insert initial data (optional)

### Step 10: Create Exception Handler
Create exception handling in `src/main/java/com/example/blindboxes/exception/`:
1. `ResourceNotFoundException.java` - Custom exception
2. `GlobalExceptionHandler.java` - Handle all exceptions globally

### Step 11: Create Controller Layer
Create controllers in `src/main/java/com/example/blindboxes/controller/`:
1. `AuthController.java` - Login endpoint
2. `BlindBoxController.java` - CRUD endpoints with @PreAuthorize

### Step 12: Create Main Application
Update `src/main/java/com/example/blindboxes/BlindBoxesApplication.java`

### Step 13: Prepare Database
**Option 1 (Recommended for Exam):**
1. Open SQL Server Management Studio (SSMS)
2. Execute the provided SQL script to create database and insert data
3. Set `spring.jpa.hibernate.ddl-auto=validate` in application.properties

**Option 2 (Code-First):**
1. Set `spring.jpa.hibernate.ddl-auto=update`
2. Use CommandLineRunner to insert initial data
3. Check if data exists before inserting to avoid duplicates

### Step 14: Test Backend
1. Run Spring Boot application
2. Test endpoints using HTTP client or Postman
3. Verify JWT authentication and authorization

---

## Frontend Development Guide

### Step 1: Create React Project with Vite
```bash
# Create project with TypeScript template
npm create vite@latest pe_sba301_sum25_trial_fe_studentcode -- --template react-ts

# Navigate to project
cd pe_sba301_sum25_trial_fe_studentcode

# Install dependencies
npm install

# Install additional packages
npm install react-bootstrap bootstrap
npm install axios
npm install react-router-dom
```

### Step 2: Configure Project Files
1. Update `vite.config.ts` - Set port to 5173
2. Update `tsconfig.app.json` - Configure TypeScript settings
3. Create `.env` file - Add API base URL

### Step 3: Create Type Definitions
Create types in `src/types/`:
1. `auth.ts` - LoginRequest, LoginResponse, AuthContextType interfaces
2. `blindBox.ts` - BlindBox, BlindBoxRequest interfaces
3. `category.ts` - Category interface
4. `index.ts` - Barrel export for all types

### Step 4: Create Utility Functions
Create utilities in `src/utils/`:
1. `constants.ts` - API URL, roles, storage keys constants
2. `helpers.ts` - Format date/price, token management functions
3. `index.ts` - Barrel export

### Step 5: Create API Service Layer
Create services in `src/services/`:
1. `api.ts` - Axios instance with interceptors
2. `authService.ts` - Login API call with error handling
3. `blindBoxService.ts` - CRUD API calls
4. `index.ts` - Barrel export

### Step 6: Create Context
Create context in `src/contexts/`:
1. `AuthContext.tsx` - Authentication state management
2. `index.ts` - Barrel export

### Step 7: Create Login Components
Create login components in `src/components/Login/`:
1. `LoginDialog.tsx` - Login modal with React 19 useActionState
2. `index.ts` - Barrel export

### Step 8: Create Navbar Components
Create navbar in `src/components/Navbar/`:
1. `NavigationBar.tsx` - Navigation with dropdown and login button
2. `index.ts` - Barrel export

### Step 9: Create Blind Box Components
Create components in `src/components/BlindBoxes/`:
1. `DeleteConfirmation.tsx` - Confirmation modal
2. `BlindBoxItem.tsx` - Display single blind box card
3. `BlindBoxForm.tsx` - Create form with React 19 useActionState
4. `BlindBoxList.tsx` - List all blind boxes with CRUD
5. `index.ts` - Barrel export

### Step 10: Create Layout Components
Create layout in `src/components/Layout/`:
1. `MainLayout.tsx` - Navbar + Outlet wrapper
2. `index.ts` - Barrel export

### Step 11: Create Component Index
Create `src/components/index.ts` - Barrel export all components

### Step 12: Create Pages
Create pages in `src/pages/`:
1. `Home.tsx` - Home page
2. `BlindBoxManagement.tsx` - Blind box management page
3. `index.ts` - Barrel export

### Step 13: Setup Main App
1. Update `src/App.tsx` - Configure routes with React Router
2. Update `src/App.css` - Add basic styles
3. Update `src/index.css` - Add global styles
4. Update `src/main.tsx` - Render app with StrictMode

### Step 14: Update HTML
Update `public/index.html` - Set page title

### Step 15: Run Frontend
```bash
# Start development server
npm run dev
```

### Step 16: Test Frontend
1. Open browser at http://localhost:5173
2. Test login with admin credentials
3. Test CRUD operations
4. Verify authorization (non-admin cannot create/delete)

---

## Testing Credentials

### Admin Account
- Email: `admin@blindboxes.vn`
- Password: `@2`
- Role: Administrator (1)

### Member Account
- Email: `john@blindboxes.vn`
- Password: `@2`
- Role: Member (4)

### Inactive Account (Should Fail)
- Email: `vanavan@blindboxes.vn`
- Password: `@2`
- IsActive: false

---

## Project Structure

### Backend
```
pe_sba301_sp25_trial_be_studentcode/
├── src/main/java/com/example/blindboxes/
│   ├── config/          # Security, CORS, Data Initializer
│   ├── controller/      # REST endpoints
│   ├── dto/            # Request/Response objects
│   ├── entity/         # JPA entities
│   ├── exception/      # Exception handlers
│   ├── mapper/         # DTO ↔ Entity mappers
│   ├── repository/     # Database repositories
│   ├── security/       # JWT implementation
│   └── service/        # Business logic
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

### Frontend
```
pe_sba301_sum25_trial_fe_studentcode/
├── src/
│   ├── components/     # React components
│   ├── contexts/       # React contexts
│   ├── pages/          # Page components
│   ├── services/       # API services
│   ├── types/          # TypeScript interfaces
│   ├── utils/          # Helper functions
│   ├── App.tsx         # Main app with routes
│   └── main.tsx        # Entry point
├── public/
├── .env
├── package.json
└── vite.config.ts
```

---

## Important Notes

### For Exam Success
1. **Follow 3-Layer Architecture** - Never connect to database directly from controller
2. **Use Configuration Files** - No hardcoded connection strings
3. **No Syntax Errors** - Code must compile without errors
4. **Proper Validation** - Implement all required validations
5. **JWT in Token** - Ensure role is embedded in JWT token
6. **Test Thoroughly** - Verify all CRUD operations and authorization

### Time Management (85 minutes)
- Backend Setup: 15 minutes
- Backend Implementation: 30 minutes
- Frontend Setup: 10 minutes
- Frontend Implementation: 25 minutes
- Testing: 5 minutes

### Common Pitfalls to Avoid
- Forgetting to add role claim in JWT token
- Not validating user IsActive status
- Hardcoding database connection
- Missing @PreAuthorize annotations
- Not handling errors properly in frontend

---

## Quick Start Commands

### Backend
```bash
# Run Spring Boot application
mvn spring-boot:run

# Or run from IntelliJ
Right-click on BlindBoxesApplication.java → Run
```

### Frontend
```bash
# Install dependencies
npm install

# Start development server
npm run dev

# Build for production
npm run build
```

---

## API Endpoints

### Authentication
- `POST /api/auth/login` - Login (No auth required)

### Blind Boxes
- `GET /api/blindboxes/list` - List all (No auth required)
- `POST /api/blindboxes` - Create (Admin only)
- `DELETE /api/blindboxes/{id}` - Delete (Admin only)

---

## Scoring Breakdown

### Task 1 (3 points)
- Database migration: 2 points
- JWT authentication: 1 point

### Task 2 (3 points)
- List all items: 1 point
- Delete with admin check: 0.5 points
- Create with validation: 1.5 points

### Task 3 (4 points)
- Navbar with login: 1.5 points
- Management page with CRUD: 2.5 points

**Total: 10 points**

---

## Support
For questions during the exam, raise your hand and ask the proctor.

Good luck! 🍀