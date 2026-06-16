package com.example.project.controller;

.example.project.controller;

import com.example.project.model.AttendanceRecord;
import com.example.project.model.AttendanceSoapData;
import com.example.project.model.AttendanceReportLog;
import com.example.project.service.AttendanceService;
import com.example.project.service.EmailService;
import com.example.project.service.WeeklyAttendanceReportService;
import com.example.project.service.AttendanceReportLogService;
import com.example.project.soap.SoapClient;
import com.example.project.soap.SoapParser;
import jakarta.xml.soap.SOAPMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceControllerTest {

    @Mock
    private AttendanceService attendanceService;

    @Mock
    private SoapClient soapClient;

    @Mock
    private EmailService emailService;

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceReportLogService reportLogService;

    @InjectMocks
    private AttendanceController attendanceController;

    @BeforeEach
    public void setup() {
        when(soapClient.callSoap(any(), any())).thenReturn(SOAPMessageFactory.createMessage());
    }

    @Test
    public void testFetchAttendance() throws Exception {
        // Arrange
        List<AttendanceSoapData> rawData = new ArrayList<>();
        when(soapClient.callSoap(any(), any())).thenReturn(SOAPMessageFactory.createMessage());
        when(SoapParser.parse(any())).thenReturn(rawData);
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());

        // Act
        List<AttendanceRecord> records = attendanceController.fetchAttendance(null);

        // Assert
        assertEquals(0, records.size());
        verify(soapClient, times(1)).callSoap(any(), any());
        verify(attendanceService, times(1)).processSoapData(any());
    }

    @Test
    public void testFetchAttendanceWithDate() throws Exception {
        // Arrange
        List<AttendanceSoapData> rawData = new ArrayList<>();
        when(soapClient.callSoap(any(), any())).thenReturn(SOAPMessageFactory.createMessage());
        when(SoapParser.parse(any())).thenReturn(rawData);
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());

        // Act
        List<AttendanceRecord> records = attendanceController.fetchAttendance("2022-01-01");

        // Assert
        assertEquals(0, records.size());
        verify(soapClient, times(1)).callSoap(any(), any());
        verify(attendanceService, times(1)).processSoapData(any());
    }

    @Test
    public void testGetAttendance() {
        // Arrange
        when(soapClient.callSoap(any(), any())).thenReturn(SOAPMessageFactory.createMessage());
        when(SoapParser.parse(any())).thenReturn(new ArrayList<>());
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(LocalDate.now());

        // Act
        ResponseEntity<Map<String, Object>> response = attendanceController.getAttendance(null, "daily");

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0, ((Map<String, Object>) response.getBody()).get("summary"));
        assertEquals(0, ((List<AttendanceRecord>) ((Map<String, Object>) response.getBody()).get("records")).size());
    }

    @Test
    public void testGetAttendanceWeekly() {
        // Arrange
        when(soapClient.callSoap(any(), any())).thenReturn(SOAPMessageFactory.createMessage());
        when(SoapParser.parse(any())).thenReturn(new ArrayList<>());
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(LocalDate.now());
        when(soapClient.callSoap(any(), any())).thenReturn(SOAPMessageFactory.createMessage());
        when(SoapParser.parse(any())).thenReturn(new ArrayList<>());
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());

        // Act
        ResponseEntity<Map<String, Object>> response = attendanceController.getAttendance(null, "weekly");

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0, ((Map<String, Object>) response.getBody()).get("summary"));
        assertEquals(0, ((List<AttendanceRecord>) ((Map<String, Object>) response.getBody()).get("records")).size());
    }

    @Test
    public void testSendEmail() {
        // Arrange
        EmailRequest req = new EmailRequest();
        req.to = new ArrayList<>();
        req.to.add("test@example.com");

        // Act
        ResponseEntity<Map<String, Object>> response = attendanceController.sendEmail(req);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(false, ((Map<String, Object>) response.getBody()).get("success"));
        assertEquals("'to' recipient list is required", ((Map<String, Object>) response.getBody()).get("message"));
    }

    @Test
    public void testSendEmailWithValidRequest() {
        // Arrange
        EmailRequest req = new EmailRequest();
        req.to = new ArrayList<>();
        req.to.add("test@example.com");
        req.cc = new ArrayList<>();
        req.cc.add("test2@example.com");
        req.subject = "Test Subject";
        req.htmlBody = "Test Body";

        // Act
        ResponseEntity<Map<String, Object>> response = attendanceController.sendEmail(req);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, ((Map<String, Object>) response.getBody()).get("success"));
    }

    @Test
    public void testGetHistory() {
        // Arrange
        List<AttendanceReportLog> logs = new ArrayList<>();
        when(reportLogService.findAll()).thenReturn(logs);

        // Act
        ResponseEntity<List<HistoryEntry>> response = attendanceController.getHistory();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0, ((List<HistoryEntry>) response.getBody()).size());
    }
}