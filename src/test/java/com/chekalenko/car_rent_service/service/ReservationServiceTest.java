package com.chekalenko.car_rent_service.service;

import com.chekalenko.car_rent_service.enums.CarType;
import com.chekalenko.car_rent_service.model.request.ReservationRequest;
import com.chekalenko.car_rent_service.repository.ReservationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {

    @Mock
    private ReservationRepository repository;

    @InjectMocks
    private ReservationService service;

    @Test
    void reserve_ShouldDelegateToReserveAt() {
        ReservationRequest request = new ReservationRequest(CarType.SEDAN,
                LocalDateTime.of(2025, 10, 8, 12, 0), 3);

        when(repository.tryReserve(any(), any(), anyInt())).thenReturn(true);

        boolean result = service.reserve(request);

        assertTrue(result);

        verify(repository).tryReserve(eq(CarType.SEDAN), eq(LocalDate.of(2025, 10, 8)), eq(3));
    }

    @Test
    void reserveAt_ShouldCallRepositoryWithConvertedDate() {
        LocalDateTime start = LocalDateTime.of(2025, 10, 8, 10, 30);
        when(repository.tryReserve(any(), any(), anyInt())).thenReturn(true);

        boolean result = service.reserveAt(CarType.SUV, start, 5);

        assertTrue(result);

        verify(repository, times(1))
                .tryReserve(eq(CarType.SUV), eq(start.toLocalDate()), eq(5));
    }

    @Test
    void reserve_WithLocalDate_ShouldReturnRepositoryResult() {
        LocalDate date = LocalDate.of(2025, 10, 10);
        when(repository.tryReserve(CarType.SUV, date, 2)).thenReturn(false);

        boolean result = service.reserve(CarType.SUV, date, 2);

        assertFalse(result);

        verify(repository).tryReserve(CarType.SUV, date, 2);
    }

    @Test
    void availableOn_ShouldReturnRepositoryResult() {
        LocalDate date = LocalDate.of(2025, 10, 15);
        when(repository.availableOn(CarType.SUV, date)).thenReturn(7);

        int result = service.availableOn(CarType.SUV, date);

        assertEquals(7, result);

        verify(repository).availableOn(CarType.SUV, date);
    }

    @Test
    void reserve_ShouldPassCorrectArgumentsToRepository() {
        ReservationRequest request = new ReservationRequest(CarType.SEDAN,
                LocalDateTime.of(2025, 10, 8, 12, 0), 3);
        when(repository.tryReserve(any(), any(), anyInt())).thenReturn(true);

        ArgumentCaptor<CarType> carTypeCaptor = ArgumentCaptor.forClass(CarType.class);
        ArgumentCaptor<LocalDate> dateCaptor = ArgumentCaptor.forClass(LocalDate.class);
        ArgumentCaptor<Integer> daysCaptor = ArgumentCaptor.forClass(Integer.class);

        service.reserve(request);

        verify(repository).tryReserve(carTypeCaptor.capture(), dateCaptor.capture(), daysCaptor.capture());

        assertEquals(CarType.SEDAN, carTypeCaptor.getValue());
        assertEquals(LocalDate.of(2025, 10, 8), dateCaptor.getValue());
        assertEquals(3, daysCaptor.getValue());
    }
}
