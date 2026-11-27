package com.danil.labs.service;

import com.danil.labs.entity.DepartmentEntity;
import com.danil.labs.exception.DepartmentNotFoundException;
import com.danil.labs.repository.DepartmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceImplTest  {
    @Mock
    private DepartmentRepository repository;
    private DepartmentService service;

    @BeforeEach
    void setUp() {
        service = new DepartmentServiceImpl(repository);
    }

    @Test
    void findByIdReturnsDepartmentWhenFound() {
        DepartmentEntity department = new DepartmentEntity(1, "Отдел разработки", true);
        when(repository.findById(1)).thenReturn(department);
        DepartmentEntity result = service.findById(1);
        assertSame(department, result);
        verify(repository).findById(1);
    }

    @Test
    void findByIdThrowsExceptionWhenNotFound() {
        when(repository.findById(1)).thenReturn(null);
        assertThrows(DepartmentNotFoundException.class, () -> service.findById(1));
        verify(repository).findById(1);
    }

    @Test
    void findByNameReturnsDepartmentWhenFound() {
        DepartmentEntity department = new DepartmentEntity(1, "Отдел разработки", true);
        when(repository.findByName("Отдел разработки")).thenReturn(department);
        DepartmentEntity result = service.findByName("Отдел разработки");
        assertSame(department, result);
        verify(repository).findByName("Отдел разработки");
    }

    @Test
    void findByNameThrowsExceptionWhenNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> service.findByName(""));
        verifyNoInteractions(repository);
    }

    @Test
    void findByNameThrowsExceptionWhenNameIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> service.findByName("  "));
        verifyNoInteractions(repository);
    }

    @Test
    void findByNameThrowsExceptionWhenNameIsNull() {
        assertThrows(IllegalArgumentException.class, () -> service.findByName(null));
        verifyNoInteractions(repository);
    }

    @Test
    void findByNameThrowsExceptionWhenDepartmentNotFound() {
        when(repository.findByName("Несуществующий")).thenReturn(null);
        assertThrows(DepartmentNotFoundException.class, () -> service.findByName("Несуществующий"));
        verify(repository).findByName("Несуществующий");
    }

    @Test
    void FindAllReturnsDepartments() {
        List<DepartmentEntity> departments = List.of(
                        new DepartmentEntity(1, "Отдел разработки", true),
                        new DepartmentEntity(2, "Отдел сопровождения", false)
        );
        when(repository.findAll()).thenReturn(departments);
        List<DepartmentEntity> result = service.findAll();
        assertSame(departments, result);
        verify(repository).findAll();
    }

    @Test
    void FindAllReturnsEmptyList() {
        when(repository.findAll()).thenReturn(List.of());
        List<DepartmentEntity> result = service.findAll();
        assertTrue(result.isEmpty());
        verify(repository).findAll();
    }

    @Test
    void saveReturnsIdWhenDataIsValid() {
        when(repository.save(any(DepartmentEntity.class))).thenReturn(1);
        int id = service.save("Отдел разработки", true);
        assertEquals(1, id);
        verify(repository).save(argThat(entity ->
                entity.getId() == null
                && "Отдел разработки".equals(entity.getName())
                && Boolean.TRUE.equals(entity.isBudget())
        ));
    }

    @Test
    void saveThrowsExceptionWhenNameIsNull() {
        assertThrows(IllegalArgumentException.class, () -> service.save(null, true));
        verifyNoInteractions(repository);
    }

    @Test
    void saveThrowsExceptionWhenNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> service.save("", true));
        verifyNoInteractions(repository);
    }

    @Test
    void saveThrowsExceptionWhenNameIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> service.save("   ", true));
        verifyNoInteractions(repository);
    }

    @Test
    void saveThrowsWhenNameIsTooLong() {
        String name = "a".repeat(226);
        assertThrows(IllegalArgumentException.class, () -> service.save(name, true));
        verifyNoInteractions(repository);
    }

    @Test
    void saveThrowsExceptionWhenBudgetIsNull() {
        assertThrows(IllegalArgumentException.class, () -> service.save("name", null));
        verifyNoInteractions(repository);
    }

    @Test
    void saveAcceptsMaximumNameLengthAndFalseBudget() {
        String name = "a".repeat(225);
        when(repository.save(any(DepartmentEntity.class))).thenReturn(2);
        int id = service.save(name, false);
        assertEquals(2, id);
        verify(repository).save(argThat(entity ->
                entity.getId() == null
                && name.equals(entity.getName())
                && Boolean.FALSE.equals(entity.isBudget())
        ));
    }

    @Test
    void updatePassesNewValuesWhenDepartmentExists() {
        DepartmentEntity existing = new DepartmentEntity(1, "Старый отдел", true);
        DepartmentEntity updated = new DepartmentEntity(1, "Новое название", false);
        when(repository.findById(1)).thenReturn(existing);
        when(repository.update(updated)).thenReturn(true);
        service.update(updated);
        var order = inOrder(repository);
        order.verify(repository).findById(1);
        order.verify(repository).update(same(updated));
        order.verifyNoMoreInteractions();
    }

    @Test
    void updateAcceptsMaximumNameLengthAndTrueBudget() {
        DepartmentEntity existing = new DepartmentEntity(1, "Отдел", false);
        DepartmentEntity updated = new DepartmentEntity(1, "a".repeat(225), true);
        when(repository.findById(1)).thenReturn(existing);
        when(repository.update(updated)).thenReturn(true);
        assertDoesNotThrow(() -> service.update(updated));
        verify(repository).findById(1);
        verify(repository).update(same(updated));
    }

    @Test
    void updateThrowsExceptionWhenDepartmentNotFound() {
        DepartmentEntity updated = new DepartmentEntity(1, "Отдел", true);
        when(repository.findById(1)).thenReturn(null);
        assertThrows(DepartmentNotFoundException.class, () -> service.update(updated));
        verify(repository).findById(1);
        verify(repository, never()).update(any(DepartmentEntity.class));
    }

    @Test
    void updateThrowsExceptionWhenEntityIsNull() {
        assertThrows(IllegalArgumentException.class, () -> service.update(null));
        verifyNoInteractions(repository);
    }

    @Test
    void updateThrowsExceptionWhenIdIsNull() {
        DepartmentEntity updated = new DepartmentEntity(null, "Отдел", true);
        assertThrows(IllegalArgumentException.class, () -> service.update(updated));
        verifyNoInteractions(repository);
    }

    @Test
    void updateThrowsExceptionWhenNameIsNull() {
        DepartmentEntity updated = new DepartmentEntity(1, null, true);
        assertThrows(IllegalArgumentException.class, () -> service.update(updated));
        verifyNoInteractions(repository);
    }

    @Test
    void updateThrowsExceptionWhenNameIsEmpty() {
        DepartmentEntity updated = new DepartmentEntity(1, "", true);
        assertThrows(IllegalArgumentException.class, () -> service.update(updated));
        verifyNoInteractions(repository);
    }

    @Test
    void updateThrowsExceptionWhenNameIsBlank() {
        DepartmentEntity updated = new DepartmentEntity(1, "   ", true);
        assertThrows(IllegalArgumentException.class, () -> service.update(updated));
        verifyNoInteractions(repository);
    }

    @Test
    void updateThrowsExceptionWhenNameIsTooLong() {
        DepartmentEntity updated = new DepartmentEntity(1, "a".repeat(226), true);
        assertThrows(IllegalArgumentException.class, () -> service.update(updated));
        verifyNoInteractions(repository);
    }

    @Test
    void updateThrowsExceptionWhenBudgetIsNull() {
        DepartmentEntity updated = new DepartmentEntity(1, "Отдел", null);
        assertThrows(IllegalArgumentException.class, () -> service.update(updated));
        verifyNoInteractions(repository);
    }

    @Test
    void deleteByIdCallsRepository() {
        service.deleteById(1);
        verify(repository).deleteById(1);
    }

}
