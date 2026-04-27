package com.student.wellness.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.List;

import com.student.wellness.model.User;
import com.student.wellness.repository.UserRepository;

@RestController
@CrossOrigin(origins = "*")
public class AnalysisController {

    @Autowired
    private UserRepository repo;

    // 🔍 ANALYZE + SAVE DATA
    @PostMapping("/analyze")
    public String analyze(@RequestBody Map<String, String> data) {

        // 🔹 DEBUG (VERY IMPORTANT)
        System.out.println("Incoming Data: " + data);

        // 🔹 INPUT
        int sleep = Integer.parseInt(data.get("sleepHours"));
        double cgpa = Double.parseDouble(data.get("cgpa"));
        String mood = data.get("stressLevel");

        // 🔹 EMOTION → STRESS
        int stress = 5; // default

        if (mood != null) {
            switch (mood) {
                case "Happy": stress = 2; break;
                case "Neutral": stress = 5; break;
                case "Sad": stress = 7; break;
                case "Stressed": stress = 9; break;
                case "Overwhelmed": stress = 10; break;
            }
        }

        // 🔹 RISK LOGIC
        String risk;

        if (sleep < 5 || stress > 7 || cgpa < 6) {
            risk = "High";
        } else if (sleep < 7 || stress > 5) {
            risk = "Moderate";
        } else {
            risk = "Low";
        }

        // 🔹 SAVE TO DATABASE
        User user = new User();

        // ⚠️ HANDLE NULL NAME
        String name = data.get("name");
        if (name == null || name.isEmpty()) {
            name = "Unknown";
        }

        user.setName(name);

        // 🔹 FORMAT RISK (clean)
        String formattedRisk = risk.substring(0, 1).toUpperCase() + risk.substring(1).toLowerCase();
        user.setRiskLevel(formattedRisk);

        repo.save(user);

        return risk;
    }

    

    // 🧹 DELETE USER
    @DeleteMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        repo.deleteById(id);
        return "Deleted Successfully";
    }
}