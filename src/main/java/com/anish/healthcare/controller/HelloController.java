package com.anish.healthcare.controller;
import com.anish.healthcare.entity.Doctor;
import com.anish.healthcare.service.DoctorService;
import com.anish.healthcare.entity.User;
import com.anish.healthcare.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.anish.healthcare.entity.Appointment;
import com.anish.healthcare.service.AppointmentService;

import java.util.List;

@RestController
public class HelloController {

    @Autowired
    private UserService userService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private DoctorService doctorService;


    @GetMapping("/hello")
    public String hello() {
        return "App is running 🚀";
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }
    @PostMapping("/doctors")
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        return doctorService.saveDoctor(doctor);
    }

    @PostMapping("/appointments")
    public Appointment bookAppointment(@RequestBody Appointment appointment) {
        return appointmentService.saveAppointment(appointment);
    }

    @GetMapping("/appointments")
    public List<Appointment> getAppointments() {
        return appointmentService.getAllAppointments();
    }
    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }
    @PutMapping("/appointments/{id}/cancel")
    public Appointment cancel(@PathVariable Long id) {
        return appointmentService.cancelAppointment(id);
    }
}