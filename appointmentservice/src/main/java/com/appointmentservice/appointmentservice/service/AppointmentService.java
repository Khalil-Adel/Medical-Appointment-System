package com.appointmentservice.appointmentservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.appointmentservice.appointmentservice.VO.Patient;
import com.appointmentservice.appointmentservice.VO.ResponseTemplateVO;
import com.appointmentservice.appointmentservice.models.Appointment;
import com.appointmentservice.appointmentservice.repositories.AppointmentRepository;


@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private RestTemplate restTemplate ;

    public List<Appointment> getAllAppointments() {
        return this.appointmentRepository.findAll();
    }

    public Appointment getAppointmentById(Long id) {
        return this.appointmentRepository.findById(id).get();
    }

    public Appointment addAppointment(Appointment appointment) {
        return this.appointmentRepository.save(appointment);
    }

    public ResponseTemplateVO getAppointmentWithPatientByAppoinmentId(Long appoinmentId) {
        Appointment appointment = this.getAppointmentById(appoinmentId);

        Patient patient =this.restTemplate.getForObject("http://patient-service/patients/" + appointment.getPatientId()
        ,Patient.class); 

        ResponseTemplateVO vo = new ResponseTemplateVO();
        vo.setAppointment(appointment);
        vo.setPatient(patient);

        return vo;
    
    
    
    }






}
