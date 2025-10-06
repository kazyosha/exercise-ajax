package vn.codegym.demojpa.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.RepositoryDefinition;
import vn.codegym.demojpa.model.Teacher;

import java.util.List;

@RepositoryDefinition(domainClass = Teacher.class, idClass = Long.class)
public interface TeacherRepository {
    List<Teacher> findAll();

//    // JPQL => Java Persistence Query Language
    @Query("select t from Teacher t where t.fullName like ?1")
    Teacher findByName(String name);
//    @Query(value = "select * from teachers where name like ?1", nativeQuery = true)
//    Teacher findByName(String name);


}
