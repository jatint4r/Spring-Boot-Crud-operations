package in.jatint4r.springbootcrudoperations.repository;

import in.jatint4r.springbootcrudoperations.dto.StudentResponseDto;
import in.jatint4r.springbootcrudoperations.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// if we not extends the JpaRepo class we need to use
//@Repository
//public class StudentRepository{
//    @PersistenceContext
//    private EntityManager entityManager;
//
//    public void save(Student student){
//       entityManager.persist(student);
//    }
//
//    public Student findById(Long id){
//      return entityManager.find(Student.class,id);
//    }
//
//    public void removeStudent(Student student){
//       entityManager.remove(student);
//    }
//}

public interface StudentRepository extends JpaRepository<Student,Long> {
   Optional<Student> findByIdAndDeletedIsFalse(Long id);
   List<Student> findByAndDeletedIsFalse();
   Boolean existsByEmail(String emailId);

}
