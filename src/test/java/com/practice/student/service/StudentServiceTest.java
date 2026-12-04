package com.practice.student.service;

import com.practice.student.entity.Student;
import com.practice.student.exception.DuplicateEmailException;
import com.practice.student.exception.StudentNotFoundException;
import com.practice.student.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void shouldReturnAllStudents() {
        Student student = new Student(1L, "Asha", "Computer Science", "asha@example.com", 20);
        when(studentRepository.findAll()).thenReturn(List.of(student));

        assertEquals(1, studentService.getAllStudents().size());
        assertEquals("Asha", studentService.getAllStudents().getFirst().getName());
    }

    @Test
    void shouldCreateStudentWhenEmailIsAvailable() {
        Student student = new Student(null, "Asha", "Computer Science", "asha@example.com", 20);
        when(studentRepository.existsByEmail(student.getEmail())).thenReturn(false);
        when(studentRepository.save(student)).thenReturn(new Student(1L, "Asha", "Computer Science", "asha@example.com", 20));

        Student result = studentService.createStudent(student);

        assertEquals(1L, result.getId());
        verify(studentRepository).save(student);
    }

    @Test
    void shouldRejectDuplicateEmail() {
        Student student = new Student(null, "Asha", "Computer Science", "asha@example.com", 20);
        when(studentRepository.existsByEmail(student.getEmail())).thenReturn(true);

        assertThrows(DuplicateEmailException.class, () -> studentService.createStudent(student));
        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void shouldThrowWhenStudentDoesNotExist() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class, () -> studentService.getStudentById(99L));
    }

    @Test
    void shouldDeleteExistingStudent() {
        when(studentRepository.existsById(1L)).thenReturn(true);

        studentService.deleteStudent(1L);

        verify(studentRepository).deleteById(1L);
    }
}
