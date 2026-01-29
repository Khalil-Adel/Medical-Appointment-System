package com.appointmentservice.appointmentservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.appointmentservice.appointmentservice.models.Appointment;
import com.appointmentservice.appointmentservice.service.AppointmentService;
import com.appointmentservice.appointmentservice.VO.ResponseTemplateVO;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;


    @GetMapping("")
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }


    @GetMapping("/{id}")
   /* 
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
        Appointment appointment = appointmentService.getAppointmentById(id);
        return new ResponseEntity<>(appointment, HttpStatus.OK);
    }*/
 
    public ResponseEntity<ResponseTemplateVO> getAppointmentById(@PathVariable("id") Long appointmentId) {
        ResponseTemplateVO vo = this.appointmentService.getAppointmentWithPatientByAppoinmentId(appointmentId);
        return new ResponseEntity<>(vo, HttpStatus.OK);
    }

        @PostMapping("/add")
    public ResponseEntity<Appointment> addAppointment(@RequestBody Appointment appointment) {
        return new ResponseEntity<>(this.appointmentService.addAppointment(appointment), HttpStatus.CREATED);
    }

    

} 
