# TODO.md - Remove Authentication from ConceptSphere

## Plan Breakdown (Approved)

### 1. Create this TODO.md ✅
### 2. Delete Frontend Auth Files ✅
- conceptsphere-frontend/src/pages/Login.js ✅
- conceptsphere-frontend/src/pages/Register.js ✅

### 3. Delete Backend Auth Files ✅
- backend (1)/backend/src/main/java/com/conceptsphere/backend/controller/AuthController.java ✅
- backend (1)/backend/src/main/java/com/conceptsphere/backend/config/JwtUtil.java ✅
- backend (1)/backend/src/main/java/com/conceptsphere/backend/config/JwtAuthenticationFilter.java ✅
- backend (1)/backend/src/main/java/com/conceptsphere/backend/service/CustomUserDetailsService.java ✅
- backend (1)/backend/src/main/java/com/conceptsphere/backend/model/User.java ✅
- backend (1)/backend/src/main/java/com/conceptsphere/backend/repository/UserRepository.java ✅
- backend (1)/backend/src/main/java/com/conceptsphere/backend/dto/LoginRequest.java ✅
- backend (1)/backend/src/main/java/com/conceptsphere/backend/dto/RegisterRequest.java ✅
- backend (1)/backend/src/main/java/com/conceptsphere/backend/dto/GoogleAuthRequest.java ✅

### 4. Edit Core Files ✅
- Update backend SecurityConfig.java → permitAll() ✅ (removed entirely)
- Update frontend App.js → remove ProtectedRoute/login routes/token logic ✅
- Update frontend index.js → remove GoogleOAuthProvider ✅
- Update backend pom.xml → remove security/jjwt deps ✅
- Update backend application.properties → remove OAuth config ✅

### 5. Rebuild & Test
- Update frontend App.js → remove ProtectedRoute/login routes/token logic
- Update frontend index.js → remove GoogleOAuthProvider
- Update backend pom.xml → remove security/jjwt deps
- Update backend application.properties → remove OAuth config

### 5. Rebuild & Test
- Backend: mvn clean install
- Frontend: npm start
- Test direct access to /dashboard /hcf etc.
- Drop users table if desired

**Next step after approval: 2. Delete Frontend Auth Files**

