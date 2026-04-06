package com.hospital.controller;

import com.hospital.model.Appointment;
import com.hospital.model.Department;
import com.hospital.model.DoctorSchedule;
import com.hospital.service.AppointmentService;
import com.hospital.service.DepartmentService;
import com.hospital.service.DoctorScheduleService;
import com.hospital.service.UserService;
import com.hospital.util.JsonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    private DoctorScheduleService scheduleService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private UserService userService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        com.hospital.model.User user = (com.hospital.model.User) session.getAttribute("currentUser");
        List<Appointment> appointments = appointmentService.getPatientAppointments(user.getId());
        model.addAttribute("appointments", appointments);
        return "patient/dashboard";
    }

    @GetMapping("/appointment")
    public String appointmentPage(Model model) {
        List<Department> departments = departmentService.findAll();
        model.addAttribute("departments", departments);
        return "patient/appointment";
    }

    @GetMapping("/getAvailableSchedules")
    @ResponseBody
    public JsonResult getAvailableSchedules(@RequestParam Integer deptId,
                                            @RequestParam String date) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("deptId", deptId);
            params.put("scheduleDate", date);
            params.put("status", "approved");
            List<DoctorSchedule> schedules = scheduleService.getAvailableSchedules(params);
            return JsonResult.success("获取成功", schedules);
        } catch (Exception e) {
            return JsonResult.error("获取排班信息失败：" + e.getMessage());
        }
    }

    @PostMapping("/bookAppointment")
    @ResponseBody
    public JsonResult bookAppointment(@RequestBody Appointment appointment, HttpSession session) {
        try {
            com.hospital.model.User user = (com.hospital.model.User) session.getAttribute("currentUser");
            appointment.setPatientId(user.getId());
            appointment.setStatus("pending");

            boolean result = appointmentService.bookAppointment(appointment);
            if (result) {
                return JsonResult.success("预约申请已提交，请等待审核");
            } else {
                return JsonResult.error("预约失败，号源已满");
            }
        } catch (Exception e) {
            return JsonResult.error("预约失败：" + e.getMessage());
        }
    }

    @GetMapping("/myAppointments")
    @ResponseBody
    public JsonResult getMyAppointments(HttpSession session) {
        try {
            com.hospital.model.User user = (com.hospital.model.User) session.getAttribute("currentUser");
            List<Appointment> appointments = appointmentService.getPatientAppointments(user.getId());
            return JsonResult.success("获取成功", appointments);
        } catch (Exception e) {
            return JsonResult.error("获取预约记录失败：" + e.getMessage());
        }
    }

    @PostMapping("/cancelAppointment")
    @ResponseBody
    public JsonResult cancelAppointment(@RequestParam Integer id) {
        try {
            boolean result = appointmentService.cancelAppointment(id);
            if (result) {
                return JsonResult.success("取消预约成功");
            } else {
                return JsonResult.error("取消预约失败");
            }
        } catch (Exception e) {
            return JsonResult.error("取消预约失败：" + e.getMessage());
        }
    }

}