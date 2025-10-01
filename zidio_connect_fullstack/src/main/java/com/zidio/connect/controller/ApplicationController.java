
package com.zidio.connect.controller;

import com.zidio.connect.model.Application;
import com.zidio.connect.model.Job;
import com.zidio.connect.model.User;
import com.zidio.connect.repository.ApplicationRepository;
import com.zidio.connect.repository.JobRepository;
import com.zidio.connect.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin
public class ApplicationController {
    @Autowired private ApplicationRepository appRepo;
    @Autowired private JobRepository jobRepo;
    @Autowired private UserRepository userRepo;

    @PostMapping("/apply")
    public ResponseEntity<?> apply(@RequestParam Long jobId, @RequestParam Long userId, @RequestParam("resume") MultipartFile resume) throws IOException {
        Optional<Job> oj = jobRepo.findById(jobId);
        Optional<User> uu = userRepo.findById(userId);
        if(oj.isEmpty() || uu.isEmpty()) return ResponseEntity.badRequest().body("invalid job or user");
        // save file
        String uploadsDir = new File(".").getAbsoluteFile().toPath().resolve("uploads").toAbsolutePath().toString();
        File dir = new File(uploadsDir); dir.mkdirs();
        String filename = System.currentTimeMillis() + "_" + resume.getOriginalFilename();
        File out = new File(dir, filename);
        resume.transferTo(out);
        Application a = new Application(oj.get(), uu.get(), out.getAbsolutePath());
        appRepo.save(a);
        return ResponseEntity.ok(Map.of("message","applied"));
    }
}
