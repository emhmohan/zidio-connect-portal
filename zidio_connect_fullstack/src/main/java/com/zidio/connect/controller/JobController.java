
package com.zidio.connect.controller;

import com.zidio.connect.model.Job;
import com.zidio.connect.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin
public class JobController {
    @Autowired
    private JobRepository jobRepo;

    @GetMapping
    public List<Job> all(){ return jobRepo.findAll(); }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Job job){
        job.setPostedAt(java.time.LocalDateTime.now());
        jobRepo.save(job);
        return ResponseEntity.ok(job);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id){
        return jobRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
