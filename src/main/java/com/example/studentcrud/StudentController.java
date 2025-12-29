
package com.example.studentcrud;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentRepository repo;

    // CREATE
    @PostMapping
    public Student addVehicle(@RequestBody Student vehicle) {
        return repo.save(vehicle);
    }

    // READ
    @GetMapping
    public List<Student> getVehicles() {
        return repo.findAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Student updateVehicle(@PathVariable int id, @RequestBody Student vehicle) {
        vehicle.setId(id);
        return repo.save(vehicle);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteVehicle(@PathVariable int id) {
        repo.deleteById(id);
    }
}

