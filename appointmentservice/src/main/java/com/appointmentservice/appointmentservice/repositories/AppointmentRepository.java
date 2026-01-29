package com.appointmentservice.appointmentservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.appointmentservice.appointmentservice.models.Appointment;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}
