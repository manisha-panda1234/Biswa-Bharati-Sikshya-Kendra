
package com.bbsk.biswabharatibackend.repository;

import com.bbsk.biswabharatibackend.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
