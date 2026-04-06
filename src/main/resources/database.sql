DROP DATABASE IF EXISTS hospital_db;
CREATE DATABASE hospital_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hospital_db;

-- 用户表
CREATE TABLE `user` (
                        `id` INT PRIMARY KEY AUTO_INCREMENT,
                        `username` VARCHAR(50) NOT NULL UNIQUE,
                        `password` VARCHAR(100) NOT NULL,
                        `real_name` VARCHAR(50) NOT NULL,
                        `role` VARCHAR(20) NOT NULL,
                        `phone` VARCHAR(20),
                        `email` VARCHAR(100),
                        `status` INT DEFAULT 1,
                        `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 科室表
CREATE TABLE `department` (
                              `id` INT PRIMARY KEY AUTO_INCREMENT,
                              `dept_name` VARCHAR(100) NOT NULL,
                              `description` TEXT,
                              `status` INT DEFAULT 1
);

-- 医生排班表
CREATE TABLE `doctor_schedule` (
                                   `id` INT PRIMARY KEY AUTO_INCREMENT,
                                   `doctor_id` INT NOT NULL,
                                   `dept_id` INT NOT NULL,
                                   `schedule_date` DATE NOT NULL,
                                   `time_slot` VARCHAR(20) NOT NULL,
                                   `max_patients` INT DEFAULT 20,
                                   `current_patients` INT DEFAULT 0,
                                   `status` VARCHAR(20) DEFAULT 'pending',
                                   `apply_reason` TEXT,
                                   `approve_remark` TEXT,
                                   `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
                                   FOREIGN KEY (`doctor_id`) REFERENCES `user`(`id`),
                                   FOREIGN KEY (`dept_id`) REFERENCES `department`(`id`)
);

-- 预约表
CREATE TABLE `appointment` (
                               `id` INT PRIMARY KEY AUTO_INCREMENT,
                               `patient_id` INT NOT NULL,
                               `schedule_id` INT NOT NULL,
                               `status` VARCHAR(20) DEFAULT 'pending',
                               `symptom` TEXT,
                               `remark` TEXT,
                               `approve_remark` TEXT,
                               `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
                               FOREIGN KEY (`patient_id`) REFERENCES `user`(`id`),
                               FOREIGN KEY (`schedule_id`) REFERENCES `doctor_schedule`(`id`)
);

-- 初始化科室数据
INSERT INTO `department` (`dept_name`, `description`) VALUES
                                                          ('内科', '治疗内科疾病'),
                                                          ('外科', '手术治疗'),
                                                          ('儿科', '儿童疾病治疗'),
                                                          ('妇产科', '妇科和产科'),
                                                          ('眼科', '眼科疾病');

-- 初始化用户（密码都是123456的MD5）
INSERT INTO `user` (`username`, `password`, `real_name`, `role`, `phone`) VALUES
                                                                              ('admin', 'e10adc3949ba59abbe56e057f20f883e', '系统管理员', 'admin', '13800000000'),
                                                                              ('doctor1', 'e10adc3949ba59abbe56e057f20f883e', '张建国', 'doctor', '13900000001'),
                                                                              ('doctor2', 'e10adc3949ba59abbe56e057f20f883e', '李芳', 'doctor', '13900000002'),
                                                                              ('patient1', 'e10adc3949ba59abbe56e057f20f883e', '王小明', 'patient', '13800000001'),
                                                                              ('patient2', 'e10adc3949ba59abbe56e057f20f883e', '陈丽华', 'patient', '13800000002');