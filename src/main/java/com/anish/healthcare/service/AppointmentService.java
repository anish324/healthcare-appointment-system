package com.anish.healthcare.service;

import com.anish.healthcare.entity.Appointment;
import com.anish.healthcare.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class AppointmentService {
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
    @Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment saveAppointment(Appointment appointment) {

        boolean exists = appointmentRepository
                .existsByDoctorIdAndAppointmentTime(
                        appointment.getDoctor().getId(),
                        appointment.getAppointmentTime()
                );

        if (exists) {
            throw new RuntimeException("Slot already booked!");
        }

        appointment.setStatus("BOOKED");
        return appointmentRepository.save(appointment);
    }
    public Appointment cancelAppointment(Long id) {
        Appointment appointment = appointmentRepository
                .findById(id)
                .orElseThrow();

        appointment.setStatus("CANCELLED");
        return appointmentRepository.save(appointment);
    }
}