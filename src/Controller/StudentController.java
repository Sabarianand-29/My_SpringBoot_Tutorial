import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("api/v1/students")
public class StudentController {

    private final List<Student> students = new ArrayList<>();
    private final AtomicLong id = new AtomicLong(1);

    public StudentController(){
        students.add(new Student(id.getAndIncrement(), "Sabari", "anandsabari405@gmail.com", 21));
        students.add(new Student(id.getAndIncrement(), "Anand", "Sabarianand29@gmail.com", 21));
        students.add(new Student(id.getAndIncrement(), "Premkumar", "premoff07@gmail.com", 21));
    }

    @GetMapping("/a")
    public ResponseEntity<List<Student>> getAllStudents(){
        return ResponseEntity.ok(students);
    }
}
