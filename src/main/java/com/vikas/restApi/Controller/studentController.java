package com.vikas.restApi.Controller;

import com.vikas.restApi.Entity.studentEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("student")
public class studentController {
    public Map<Long, studentEntry> studentEntries = new HashMap<>();

    @GetMapping
    public List<studentEntry> getAll(){
        return new ArrayList<>(studentEntries.values());
    }

    @PostMapping
    public boolean createStudent(@RequestBody studentEntry entry){
        studentEntries.put(entry.getId(), entry);
        return true;
    }

    @GetMapping("id/{id}")
    public studentEntry getStudent(@PathVariable Long id){
       return studentEntries.get(id);
    }

    @PutMapping("id/{id}")
    public studentEntry updateStudent(@PathVariable Long id, @RequestBody studentEntry entry){
        studentEntries.replace(id,entry);
        return studentEntries.get(id);
    }

    @DeleteMapping("delete/{id}")
    public boolean deleteStudent(@PathVariable Long id){
        studentEntries.remove(id);
        return true;
    }
}
