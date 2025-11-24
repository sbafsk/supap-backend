# SUPAP Backend Project Priorities

> **AI Context**: This is the single source of truth for current priorities.
> For project status: see `progress.yaml`
> For project overview: see `../../overview.md`

**Last Updated**: 2025-11-24

## Current Sprint Focus

### High Priority 🔴
1. **Phase 1: Core Backend Setup**
   - Create Java package structure (uy.supap.*)
   - Implement User and Role entities with JPA annotations
   - Configure Spring Security with JWT authentication
   - Create Flyway migration scripts for initial schema
   - Build AuthController (login, register endpoints)
   - Implement UserService with CRUD operations
   - **Status**: Not started
   - **Target**: Week 2

2. **Database Configuration**
   - Setup local PostgreSQL database
   - Create initial Flyway migration (V1__initial_schema.sql)
   - Configure HikariCP connection pooling
   - Add seed data for roles (V2__seed_roles.sql)
   - **Status**: Pending
   - **Target**: Week 1

3. **Security Implementation**
   - JwtTokenProvider class for token generation/validation
   - JwtAuthenticationFilter for request authentication
   - SecurityConfig with endpoint permissions
   - Password encoding with BCrypt
   - Role-based authorization setup
   - **Status**: Pending
   - **Target**: Week 2

### Medium Priority 🟡
4. **Phase 2: Events Module**
   - Event entity with all fields (title, description, eventType, etc.)
   - EventSpeaker entity and relationship
   - EventRegistration entity with pricing logic
   - EventService with capacity tracking
   - EventController REST endpoints
   - Event registration email notifications
   - **Status**: Not started
   - **Target**: Week 3

5. **API Documentation**
   - Configure Springdoc OpenAPI annotations
   - Add @Operation and @ApiResponse to controllers
   - Create example DTOs for documentation
   - Generate comprehensive Swagger UI
   - **Status**: Pending
   - **Target**: Week 3

6. **Testing Infrastructure**
   - Setup JUnit 5 test structure
   - Create MockMvc integration tests
   - Add security tests for JWT authentication
   - Configure test database (H2)
   - Target 80%+ code coverage
   - **Status**: Pending
   - **Target**: Week 4

### Low Priority 🟢
7. **Phase 3: Content Management**
   - Service entity and CRUD operations
   - TeamMember and TeamCommission entities
   - Newsletter subscription functionality
   - Contact form endpoint
   - Milestone and Partnership entities
   - **Status**: Not started
   - **Target**: Week 4

8. **Advanced Features (Future)**
   - Email service integration (SendGrid/SES)
   - File upload service (AWS S3/Cloudinary)
   - Caching layer (Redis)
   - Rate limiting
   - Audit logging
   - **Status**: Planned
   - **Target**: Weeks 5+

9. **Deployment Configuration**
   - Create Dockerfile
   - Setup docker-compose for local dev
   - Configure Railway/DigitalOcean deployment
   - CI/CD pipeline (GitHub Actions)
   - Production monitoring setup
   - **Status**: Planned
   - **Target**: Week 5

## Implementation Roadmap

### Milestone 1: Phase 1 Complete - Core Backend ✅
- **Target**: Week 2
- **Status**: 5% complete
- **Deliverables**:
  - ✅ Project configuration completed
  - ⏳ User authentication working (JWT)
  - ⏳ Basic CRUD for users
  - ⏳ Database migrations setup
  - ⏳ Spring Security configured
  - ⏳ API documentation (Swagger)

### Milestone 2: Phase 2 Complete - Events Module
- **Target**: Week 3
- **Status**: Not started
- **Deliverables**:
  - Event management system
  - Event registration with pricing
  - Speaker management
  - Email notifications
  - Capacity tracking

### Milestone 3: Phase 3 Complete - Content Management
- **Target**: Week 4
- **Status**: Not started
- **Deliverables**:
  - Services catalog
  - Team management
  - Newsletter subscriptions
  - Contact form
  - Organization info endpoints

### Milestone 4: Production Ready - MVP
- **Target**: Week 5
- **Status**: Not started
- **Deliverables**:
  - All Phase 1-3 features complete
  - Comprehensive tests (80%+ coverage)
  - Production deployment
  - Monitoring configured
  - Documentation complete

### Future Milestone: Aula Virtual (LMS)
- **Target**: Months 2-3
- **Status**: Planned
- **Deliverables**:
  - Course management system
  - Student enrollment
  - Progress tracking
  - Assessments and assignments
  - Certificates
  - Payment integration

## Technical Decisions Made

### Architecture ✅
- **Pattern**: Layered Architecture (Controller/Service/Repository/Model)
- **Package Structure**: uy.supap.* (organization-specific)
- **API Versioning**: URL-based (/api/v1)
- **Authentication**: JWT (stateless)
- **Authorization**: Role-based (6 roles defined)

### Technology Stack ✅
- **Java Version**: 21 LTS
- **Spring Boot**: 3.2.0
- **Database**: PostgreSQL 15+ (production), H2 (development)
- **ORM**: Spring Data JPA + Hibernate
- **Migrations**: Flyway
- **API Docs**: Springdoc OpenAPI (Swagger)
- **Testing**: JUnit 5 + Mockito + Spring Boot Test

### Security ✅
- **Authentication**: JWT with 1-hour expiration
- **Password**: BCrypt with strength 12
- **CORS**: Configured for frontend domains
- **Roles**: USER, MEMBER, STUDENT, INSTRUCTOR, ADMIN, SUPER_ADMIN

### Database Schema ✅
- **Core Tables**: users, roles, events, services, team, newsletter, contact
- **Future Tables**: courses, enrollments, assignments, payments, certificates

## Questions to Resolve

### Resolved ✅
1. **Database Choice**: PostgreSQL (production) + H2 (development) ✅
2. **Authentication Strategy**: JWT only (no OAuth2 for now) ✅
3. **API Versioning**: URL-based /api/v1 ✅
4. **Testing Coverage**: 80% minimum ✅
5. **Package Structure**: uy.supap.* ✅

### Pending ⏳
1. **Email Service Provider**
   - SendGrid vs AWS SES?
   - Priority: Phase 2 (event notifications)

2. **File Storage Solution**
   - AWS S3 vs Cloudinary vs local storage?
   - Priority: Phase 4 (course materials)

3. **Payment Gateway**
   - MercadoPago (Uruguay) vs Stripe?
   - Priority: Phase 6

4. **Deployment Platform**
   - Railway vs DigitalOcean vs AWS?
   - Priority: Week 5 (production deployment)

## Current Blockers

**None** - Configuration phase complete, ready for implementation

## Risk Assessment

### Low Risk 🟢
- Technology stack is mature and proven
- Spring Boot has excellent documentation
- Clear architecture guide available (BACKEND_ARCHITECTURE_GUIDE.md)
- Configuration files all updated and tested

### Medium Risk 🟡
- Team familiarity with Spring Boot ecosystem
- Database schema complexity (20+ tables planned)
- Future LMS features may require architecture adjustments
- Payment integration with local providers (MercadoPago)

### High Risk 🔴
- None identified at this stage

## Dependencies

### External Services (Future)
- Email service (Phase 2) - SendGrid/SES
- File storage (Phase 4) - S3/Cloudinary
- Payment gateway (Phase 6) - MercadoPago/Stripe

### Infrastructure
- PostgreSQL database (can start with H2)
- Deployment platform (Week 5)
- SSL certificates (production)

## Success Criteria

### Phase 1 Success ✅
- [ ] User registration and login working
- [ ] JWT tokens generated and validated
- [ ] Role-based access control enforced
- [ ] Database migrations applied successfully
- [ ] Swagger UI accessible and complete
- [ ] Basic tests passing (>80% coverage)

### MVP Success (Phases 1-3) ✅
- [ ] All core features implemented
- [ ] Events management fully functional
- [ ] Content management operational
- [ ] Production deployment successful
- [ ] API documentation complete
- [ ] Performance benchmarks met

## Weekly Goals

### This Week (2025-11-24 to 2025-11-30)
- [ ] Complete Phase 0 documentation updates
- [ ] Create Java package structure
- [ ] Implement User and Role entities
- [ ] Setup Flyway migrations
- [ ] Begin JWT authentication implementation

### Next Week (2025-12-01 to 2025-12-07)
- [ ] Complete Spring Security configuration
- [ ] Finish AuthController implementation
- [ ] Create UserService and UserRepository
- [ ] Add comprehensive unit tests
- [ ] Configure Swagger UI

## Next Review Date

**Scheduled**: After Phase 1 completion (Week 2)
**Focus**:
- Review JWT implementation
- Evaluate database performance
- Assess test coverage
- Plan Phase 2 (Events Module)
- Update priorities for Phase 2

---

**Last Updated**: 2025-11-24
**Current Phase**: Phase 0 → Phase 1 transition
**Overall Progress**: 15%
**Next Milestone**: Phase 1 Complete (Week 2)

**Legend**:
- ✅ Completed
- 🔄 In Progress
- ⏳ Pending
