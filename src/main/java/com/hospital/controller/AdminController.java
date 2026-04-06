package com.hospital.controller;

import com.hospital.model.Appointment;
import com.hospital.model.Department;
import com.hospital.model.DoctorSchedule;
import com.hospital.model.User;
import com.hospital.service.*;
import com.hospital.util.JsonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private DoctorScheduleService scheduleService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private UserService userService;

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<DoctorSchedule> pendingSchedules = scheduleService.getPendingApproval();
        List<Appointment> pendingAppointments = appointmentService.getPendingApproval();
        List<User> doctors = userService.findByRole("doctor");
        List<User> patients = userService.findByRole("patient");
        List<Department> departments = departmentService.findAll();

        model.addAttribute("pendingSchedules", pendingSchedules);
        model.addAttribute("pendingAppointments", pendingAppointments);
        model.addAttribute("doctorCount", doctors != null ? doctors.size() : 0);
        model.addAttribute("patientCount", patients != null ? patients.size() : 0);
        model.addAttribute("departments", departments);
        return "admin/dashboard";
    }

    @GetMapping("/scheduleApproval")
    public String scheduleApprovalPage(Model model) {
        List<DoctorSchedule> pendingSchedules = scheduleService.getPendingApproval();
        model.addAttribute("schedules", pendingSchedules);
        return "admin/scheduleApproval";
    }

    @PostMapping("/approveSchedule")
    @ResponseBody
    public JsonResult approveSchedule(@RequestParam Integer id,
                                      @RequestParam String status,
                                      @RequestParam(required = false) String remark) {
        try {
            boolean result = scheduleService.approveSchedule(id, status, remark);
            if (result) {
                return JsonResult.success(status.equals("approved") ? "排班已通过" : "排班已拒绝");
            } else {
                return JsonResult.error("操作失败");
            }
        } catch (Exception e) {
            return JsonResult.error("操作失败：" + e.getMessage());
        }
    }

    @GetMapping("/appointmentApproval")
    public String appointmentApprovalPage(Model model) {
        List<Appointment> pendingAppointments = appointmentService.getPendingApproval();
        model.addAttribute("appointments", pendingAppointments);
        return "admin/appointmentApproval";
    }

    @PostMapping("/approveAppointment")
    @ResponseBody
    public JsonResult approveAppointment(@RequestParam Integer id,
                                         @RequestParam String status,
                                         @RequestParam(required = false) String remark) {
        try {
            boolean result = appointmentService.approveAppointment(id, status, remark);
            if (result) {
                return JsonResult.success(status.equals("confirmed") ? "预约已确认" : "预约已拒绝");
            } else {
                return JsonResult.error("操作失败");
            }
        } catch (Exception e) {
            return JsonResult.error("操作失败：" + e.getMessage());
        }
    }

    @GetMapping("/statistics")
    public String statisticsPage(Model model) {
        return "admin/statistics";
    }

    @GetMapping("/getStatistics")
    @ResponseBody
    public JsonResult getStatistics() {
        try {
            Map<String, Object> stats = new HashMap<>();
            stats.put("scheduleStats", scheduleService.getStatistics());
            stats.put("appointmentStats", appointmentService.getStatistics());
            stats.put("doctorCount", userService.findByRole("doctor").size());
            stats.put("patientCount", userService.findByRole("patient").size());
            return JsonResult.success("获取成功", stats);
        } catch (Exception e) {
            return JsonResult.error("获取统计数据失败：" + e.getMessage());
        }
    }

    @GetMapping("/departments")
    @ResponseBody
    public JsonResult getDepartments() {
        try {
            List<Department> departments = departmentService.findAll();
            return JsonResult.success("获取成功", departments);
        } catch (Exception e) {
            return JsonResult.error("获取科室列表失败：" + e.getMessage());
        }
    }

    @GetMapping("/doctors")
    @ResponseBody
    public JsonResult getDoctors() {
        try {
            List<User> doctors = userService.findByRole("doctor");
            return JsonResult.success("获取成功", doctors);
        } catch (Exception e) {
            return JsonResult.error("获取医生列表失败：" + e.getMessage());
        }
    }

    @GetMapping("/patients")
    @ResponseBody
    public JsonResult getPatients() {
        try {
            List<User> patients = userService.findByRole("patient");
            return JsonResult.success("获取成功", patients);
        } catch (Exception e) {
            return JsonResult.error("获取患者列表失败：" + e.getMessage());
        }
    }
}