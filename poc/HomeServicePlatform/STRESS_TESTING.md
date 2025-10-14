# Stress Testing Guide for Home Service Platform

This guide explains how to run stress tests on the Home Service Platform using Gatling.

## Overview

The stress testing suite includes four comprehensive test simulations:

1. **BookingStressTest** - Tests booking service CRUD operations under load
2. **PaymentStressTest** - Tests payment processing with various providers
3. **EndToEndStressTest** - Simulates realistic user journeys (browse → book → pay → rate)
4. **SpikeTest** - Tests system resilience during sudden traffic bursts

## Prerequisites

Before running stress tests, ensure you have:

- Java 17 or higher installed
- Maven 3.6 or higher installed
- The Spring Boot application ready to run
- At least 4GB of free RAM (for running both app and stress tests)

## Running Stress Tests

### Step 1: Start the Application

Start the Spring Boot application on port 8080:

```bash
cd poc/HomeServicePlatform
mvn spring-boot:run
```

Wait until you see "Started HomeServicePlatformApplication" in the logs.

### Step 2: Run a Specific Stress Test

Open a **new terminal** and run one of the following commands:

**Booking Stress Test:**
```bash
cd poc/HomeServicePlatform
mvn gatling:test -Dgatling.simulationClass=com.group24.stress.BookingStressTest
```

**Payment Stress Test:**
```bash
mvn gatling:test -Dgatling.simulationClass=com.group24.stress.PaymentStressTest
```

**End-to-End Stress Test:**
```bash
mvn gatling:test -Dgatling.simulationClass=com.group24.stress.EndToEndStressTest
```

**Spike Test:**
```bash
mvn gatling:test -Dgatling.simulationClass=com.group24.stress.SpikeTest
```

### Step 3: View Results

After the test completes, Gatling will generate an HTML report. The console output will show a path like:

```
Reports generated in 0s.
Please open the following file: /path/to/target/gatling/bookingstresstest-{timestamp}/index.html
```

Open the `index.html` file in your browser to view:
- Response time charts
- Requests per second
- Success/failure rates
- Percentile distributions (p50, p95, p99)

## Test Scenarios Explained

### 1. BookingStressTest

**Duration:** ~2.5 minutes
**Peak Users:** ~350 concurrent users

Tests the following operations:
- `POST /booking` - Create booking (50 users ramping to 20 req/s)
- `GET /booking/{id}` - Get booking by ID (100 users ramping to 40 req/s)
- `GET /booking/user/{userId}` - Get user bookings (75 users ramping to 30 req/s)
- `GET /booking/provider/{providerId}` - Get provider bookings (75 users ramping to 30 req/s)
- `PUT /booking/{id}` - Update booking (30 users ramping to 10 req/s)
- `DELETE /booking/{id}` - Cancel booking (20 users ramping to 5 req/s)

**Success Criteria:**
- Max response time < 5000ms
- Mean response time < 2000ms
- Success rate > 95%

### 2. PaymentStressTest

**Duration:** ~2 minutes
**Peak Users:** ~450 concurrent users

Tests payment processing with:
- Stripe payments (50-150 users)
- PayPal payments (50-150 users)
- Payment status checks (100-250 users)
- High-value payments (20-25 users)
- Rapid payment bursts (50-150 users in short window)

**Success Criteria:**
- Max response time < 6000ms
- Mean response time < 2500ms
- p95 response time < 4000ms
- Success rate > 98%
- Failed requests < 10

### 3. EndToEndStressTest

**Duration:** ~4 minutes
**Peak Users:** ~170 concurrent users

Simulates three realistic user behaviors:

**Complete Journey (30-80 users):**
1. Search for providers
2. View provider details
3. Create booking
4. Process payment
5. Submit rating
6. View own bookings

**Browse Only (100-130 users):**
- Search providers
- View details (no booking)

**Booking Only (40-55 users):**
- Direct booking creation

**Success Criteria:**
- Max response time < 8000ms
- Mean response time < 3000ms
- p95 response time < 5000ms
- Success rate > 90%
- Failed requests < 50

### 4. SpikeTest

**Duration:** 2 minutes
**Peak Users:** ~1400 concurrent users (during spike)

Tests system resilience during sudden traffic surges:

**Phase 1 (0-30s):** Normal load - 10 req/s baseline
**Phase 2 (30-40s):** SPIKE - 500 users in 10 seconds (50x increase!)
**Phase 3 (40-70s):** Sustained high load - 50 req/s
**Phase 4 (70-100s):** Gradual recovery

Concurrent spikes include:
- Read-heavy spike (300-700 users)
- Write-heavy spike (100-300 users)
- Mixed operations (200-500 users)

**Success Criteria (relaxed for extreme conditions):**
- Max response time < 15000ms
- p95 response time < 8000ms
- Success rate > 75% (some failures expected during spike)
- Failed requests < 500

## Understanding Results

### Key Metrics

**Response Time Percentiles:**
- **p50 (median):** 50% of requests faster than this
- **p95:** 95% of requests faster than this (important SLA metric)
- **p99:** 99% of requests faster than this

**Throughput:**
- Requests per second the system can handle

**Error Rate:**
- Percentage of failed requests (4xx, 5xx errors)

### Good vs. Bad Results

**Good Results:**
- All assertions pass ✅
- Response times are consistent (low variance)
- No connection timeouts
- Success rate > 95%

**Concerning Results:**
- Assertions fail ⚠️
- Response times increase exponentially under load
- High error rates (> 5%)
- Connection timeouts or refused connections

## Troubleshooting

### Application Crashes During Test

**Symptom:** Connection refused errors, application stops responding

**Solutions:**
1. Increase JVM heap size:
   ```bash
   mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xmx2g -Xms1g"
   ```

2. Reduce concurrent users in test files (edit `.scala` files)

3. Check database connection pool settings in `application.properties`

### High Response Times

**Symptom:** Response times > 5 seconds, p95 > 10 seconds

**Solutions:**
1. Check database performance (add indexes)
2. Enable database query logging: `spring.jpa.show-sql=true`
3. Monitor CPU/memory usage during test
4. Review slow queries and optimize

### High Error Rates

**Symptom:** Success rate < 90%, many 500 errors

**Solutions:**
1. Check application logs for exceptions
2. Verify database schema is up-to-date (`spring.jpa.hibernate.ddl-auto=update`)
3. Ensure H2 database has enough memory
4. Check for resource leaks (unclosed connections)

### Out of Memory Errors

**Symptom:** `java.lang.OutOfMemoryError`

**Solutions:**
1. Increase application heap:
   ```bash
   export MAVEN_OPTS="-Xmx2g"
   mvn spring-boot:run
   ```

2. Reduce test duration or user count
3. Add JVM flags: `-XX:+UseG1GC -XX:MaxGCPauseMillis=200`

## Performance Tuning Tips

### Database Optimization
- Use connection pooling (already configured in Spring Boot)
- Add database indexes on frequently queried columns
- Consider using H2 file-based storage for persistence during tests

### Application Optimization
- Enable caching for frequently accessed data
- Optimize database queries (avoid N+1 queries)
- Use asynchronous processing where appropriate
- Monitor and optimize slow endpoints

### Test Configuration
- Start with lower user counts and gradually increase
- Adjust ramp-up periods to match your expected traffic pattern
- Run tests multiple times to get consistent baselines

## CI/CD Integration

To run stress tests in GitLab CI, add this to `.gitlab-ci.yml`:

```yaml
stress-test:
  stage: test
  when: manual
  script:
    - cd poc/HomeServicePlatform
    - mvn spring-boot:run &
    - APP_PID=$!
    - sleep 30  # Wait for app to start
    - mvn gatling:test -Dgatling.simulationClass=com.group24.stress.BookingStressTest
    - kill $APP_PID
  artifacts:
    paths:
      - poc/HomeServicePlatform/target/gatling/
    expire_in: 1 week
```

## Best Practices

1. **Baseline First:** Run tests on a clean system to establish baseline performance
2. **Gradual Increase:** Don't jump straight to max load - gradually increase users
3. **Monitor Resources:** Watch CPU, memory, and database metrics during tests
4. **Consistent Environment:** Run tests in the same environment for comparability
5. **Regular Testing:** Run stress tests before major releases
6. **Document Findings:** Keep track of performance improvements/regressions

## Interpreting Success

A stress test is successful when:
- ✅ All Gatling assertions pass
- ✅ Application remains stable (no crashes)
- ✅ Response times stay within acceptable limits
- ✅ Error rate stays below 5%
- ✅ System recovers gracefully from spike traffic
- ✅ Database connections don't exhaust the pool

## Next Steps

After running stress tests:
1. Review the HTML reports for bottlenecks
2. Identify slow endpoints and optimize them
3. Adjust application resources (heap, threads, connections)
4. Re-run tests to verify improvements
5. Set performance baselines for future releases

## Support

For issues or questions about stress testing:
- Check application logs: `poc/HomeServicePlatform/logs/`
- Review Gatling reports in `target/gatling/`
- Consult Spring Boot performance tuning docs
- Check database query performance

---

**Note:** These stress tests use synthetic data and may not perfectly represent real-world usage patterns. Adjust user behavior and load patterns based on your actual production traffic.
