package com.example.project.model;

.example.project.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendanceRecordTest {

    @Mock
    private AttendanceRecord attendanceRecord;

    @BeforeEach
    void setup() {
        attendanceRecord = new AttendanceRecord();
    }

    @Test
    void testGetUserId() {
        // Given
        String userId = "testUser";

        // When
        attendanceRecord.setUserId(userId);

        // Then
        assertThat(attendanceRecord.getUserId()).isEqualTo(userId);
    }

    @Test
    void testSetUserId() {
        // Given
        String userId = "testUser";

        // When
        attendanceRecord.setUserId(userId);

        // Then
        assertThat(attendanceRecord.getUserId()).isEqualTo(userId);
    }

    @Test
    void testGetUserName() {
        // Given
        String userName = "testUser";

        // When
        attendanceRecord.setUserName(userName);

        // Then
        assertThat(attendanceRecord.getUserName()).isEqualTo(userName);
    }

    @Test
    void testSetUserName() {
        // Given
        String userName = "testUser";

        // When
        attendanceRecord.setUserName(userName);

        // Then
        assertThat(attendanceRecord.getUserName()).isEqualTo(userName);
    }

    @Test
    void testGetDate() {
        // Given
        LocalDate date = LocalDate.now();

        // When
        attendanceRecord.setDate(date);

        // Then
        assertThat(attendanceRecord.getDate()).isEqualTo(date);
    }

    @Test
    void testSetDate() {
        // Given
        LocalDate date = LocalDate.now();

        // When
        attendanceRecord.setDate(date);

        // Then
        assertThat(attendanceRecord.getDate()).isEqualTo(date);
    }

    @Test
    void testGetInTime() {
        // Given
        LocalDateTime inTime = LocalDateTime.now();

        // When
        attendanceRecord.setInTime(inTime);

        // Then
        assertThat(attendanceRecord.getInTime()).isEqualTo(inTime);
    }

    @Test
    void testSetInTime() {
        // Given
        LocalDateTime inTime = LocalDateTime.now();

        // When
        attendanceRecord.setInTime(inTime);

        // Then
        assertThat(attendanceRecord.getInTime()).isEqualTo(inTime);
    }

    @Test
    void testGetOutTime() {
        // Given
        LocalDateTime outTime = LocalDateTime.now();

        // When
        attendanceRecord.setOutTime(outTime);

        // Then
        assertThat(attendanceRecord.getOutTime()).isEqualTo(outTime);
    }

    @Test
    void testSetOutTime() {
        // Given
        LocalDateTime outTime = LocalDateTime.now();

        // When
        attendanceRecord.setOutTime(outTime);

        // Then
        assertThat(attendanceRecord.getOutTime()).isEqualTo(outTime);
    }

    @Test
    void testGetDuration() {
        // Given
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(1).plusMinutes(30);

        // When
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);

        // Then
        assertThat(attendanceRecord.getDuration()).isEqualTo("1h 30m");
    }

    @Test
    void testUpdateDuration() {
        // Given
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(1).plusMinutes(30);

        // When
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);

        // Then
        assertThat(attendanceRecord.getDuration()).isEqualTo("1h 30m");
    }

    @Test
    void testUpdateDurationNullInTime() {
        // Given
        LocalDateTime outTime = LocalDateTime.now();

        // When
        attendanceRecord.setOutTime(outTime);

        // Then
        assertThat(attendanceRecord.getDuration()).isNull();
    }

    @Test
    void testUpdateDurationNullOutTime() {
        // Given
        LocalDateTime inTime = LocalDateTime.now();

        // When
        attendanceRecord.setInTime(inTime);

        // Then
        assertThat(attendanceRecord.getDuration()).isNull();
    }

    @Test
    void testUpdateDurationBothNull() {
        // Given

        // When

        // Then
        assertThat(attendanceRecord.getDuration()).isNull();
    }

    @Test
    void testUpdateDurationInvalidDuration() {
        // Given
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(24).plusMinutes(30);

        // When
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);

        // Then
        assertThat(attendanceRecord.getDuration()).isNull();
    }
}