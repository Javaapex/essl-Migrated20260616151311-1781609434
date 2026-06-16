**Test Plan for Migrated Java Project**

**Unit Test Inventory**

1. `AttendanceController`:
	* `buildSummary` method: assert correct string formatting for count and source.
	* `sendAttendanceEmailHtml` method: assert correct email content and status code (200 OK).
2. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert correct email content and status code (200 OK).
3. `AttendanceService`:
	* `getAttendanceRecords` method: assert correct attendance records retrieval.
4. `WeeklyAttendanceReportService`:
	* `generateWeeklyReport` method: assert correct report generation.
5. `SoapClient`:
	* `sendSoapRequest` method: assert correct SOAP request sending.
6. `SoapParser`:
	* `parseSoapResponse` method: assert correct SOAP response parsing.

**Automated Test Plan**

1. Integration tests:
	* Test API endpoints for attendance records, weekly reports, and email sending.
	* Verify correct data exchange between services.
2. Regression suite:
	* Test attendance records CRUD operations.
	* Test weekly report generation and email sending.
	* Test SOAP client and parser functionality.

**Manual Test Cases**

1. User flow: Attendance record creation and retrieval
	* Steps:
		1. Create a new attendance record.
		2. Retrieve the created attendance record.
	* Expected result: Attendance record is successfully created and retrieved.
2. User flow: Weekly attendance report generation and email sending
	* Steps:
		1. Generate a weekly attendance report.
		2. Send the report via email.
	* Expected result: Report is successfully generated and sent via email.
3. User flow: SOAP client and parser functionality
	* Steps:
		1. Send a SOAP request using the client.
		2. Parse the SOAP response using the parser.
	* Expected result: SOAP request is successfully sent and response is correctly parsed.

**Version-Migration Focus**

1. Dependency version changes:
	* Test compatibility with updated dependencies (e.g., Spring Boot, Java).
2. Runtime version changes:
	* Test compatibility with updated runtime environments (e.g., Java 11, 17).
3. Service interface changes:
	* Test compatibility with updated service interfaces (e.g., attendance service, email service).
4. Database schema changes:
	* Test compatibility with updated database schema (e.g., attendance records table).
5. Security changes:
	* Test compatibility with updated security measures (e.g., authentication, authorization).