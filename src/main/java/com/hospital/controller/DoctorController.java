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
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/doctor")
public class DoctorController {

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
        List<Appointment> appointments = appointmentService.getDoctorAppointments(user.getId());
        List<DoctorSchedule> schedules = scheduleService.getDoctorSchedules(user.getId());
        model.addAttribute("appointments", appointments);
        model.addAttribute("schedules", schedules);
        return "doctor/dashboard";
    }

    @GetMapping("/scheduleApply")
    public String scheduleApplyPage(Model model) {
        List<Department> departments = departmentService.findAll();
        model.addAttribute("departments", departments);
        return "doctor/scheduleApply";
    }

    @PostMapping("/applySchedule")
    @ResponseBody
    public JsonResult applySchedule(@RequestParam Integer deptId,
                                    @RequestParam String date,
                                    @RequestParam String timeSlot,
                                    @RequestParam Integer maxPatients,
                                    @RequestParam String reason,
                                    HttpSession session) {
        try {
            com.hospital.model.User user = (com.hospital.model.User) session.getAttribute("currentUser");

            DoctorSchedule schedule = new DoctorSchedule();
            schedule.setDoctorId(user.getId());
            schedule.setDeptId(deptId);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            schedule.setScheduleDate(sdf.parse(date));
            schedule.setTimeSlot(timeSlot);
            schedule.setMaxPatients(maxPatients);
            schedule.setApplyReason(reason);
            schedule.setStatus("pending");
            schedule.setCurrentPatients(0);

            boolean result = scheduleService.applySchedule(schedule);
            if (result) {
                return JsonResult.success("排班申请已提交，请等待管理员审核");
            } else {
                return JsonResult.error("排班申请提交失败");
            }
        } catch (Exception e) {
            return JsonResult.error("申请失败：" + e.getMessage());
        }
    }

    @GetMapping("/mySchedule")
    @ResponseBody
    public JsonResult getMySchedule(HttpSession session) {
        try {
            com.hospital.model.User user = (com.hospital.model.User) session.getAttribute("currentUser");
            List<DoctorSchedule> schedules = scheduleService.getDoctorSchedules(user.getId());
            return JsonResult.success("获取成功", schedules);
        } catch (Exception e) {
            return JsonResult.error("获取排班信息失败：" + e.getMessage());
        }
    }

    @GetMapping("/myAppointments")
    @ResponseBody
    public JsonResult getMyAppointments(HttpSession session) {
        try {
            com.hospital.model.User user = (com.hospital.model.User) session.getAttribute("currentUser");
            List<Appointment> appointments = appointmentService.getDoctorAppointments(user.getId());
            return JsonResult.success("获取成功", appointments);
        } catch (Exception e) {
            return JsonResult.error("获取预约记录失败：" + e.getMessage());
        }
    }

    @PostMapping("/updateScheduleStatus")
    @ResponseBody
    public JsonResult updateScheduleStatus(@RequestParam Integer id,
                                           @RequestParam String status,
                                           HttpSession session) {
        try {
            // 医生可以取消自己的排班（仅限待审核状态的）
            DoctorSchedule schedule = scheduleService.findById(id);
            if (schedule != null && "pending".equals(schedule.getStatus())) {
                boolean result = scheduleService.approveSchedule(id, "cancelled", "医生主动取消");
                if (result) {
                    return JsonResult.success("取消成功");
                }
            }
            return JsonResult.error("操作失败，只有待审核的排班可以取消");
        } catch (Exception e) {
            return JsonResult.error("操作失败：" + e.getMessage());
        }
    }
}