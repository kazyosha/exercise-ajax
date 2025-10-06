package vn.codegym.demojpa.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.codegym.demojpa.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Page<Student> findAllByNameContainingOrEmailContaining(String name, String email, Pageable pageable);
}
