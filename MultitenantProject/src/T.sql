create database tenants;
use tenants;

create table tenants_table(
 tenant_id  BIGINT primary key, tenant_name VARCHAR(50), 
 status ENUM('Active', 'Inactive'), created_at Date 
 );

create table  users(
 user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
 tenant_id bigint,
 username VARCHAR(100),
 password_hash VARCHAR(100), 
 role_id bigint,
FOREIGN KEY (role_id) REFERENCES roles (role_id)
);

insert into users(tenant_id,username, password_hash, role_id)
 values(101,'priyanshi','SHR123',1);


create table roles(
 role_id bigint primary key,
 role_name VARCHAR(50)); 

INSERT INTO roles VALUES
(1,'SUPER_ADMIN'),
(2,'HR'),
(3,'MANAGER'),
(4,'EMPLOYEE'),
(5,'AUDITOR');
 
create table employees(
emp_id  BIGINT primary key auto_increment , 
 manager_id BIGINT, tenant_id BIGINT , 
emp_name varchar(50),
emp_code VARCHAR(50) , join_date DATE , exit_date DATE
);

CREATE TABLE attendance (
attendance_id BIGINT PRIMARY KEY auto_increment ,
 tenant_id bigint , emp_id bigint, work_date DATE,
 status ENUM('PRESENT', 'ABSENT') default 'ABSENT'
);

create table  leave_requests (
leave_id BIGINT PRIMARY KEY auto_increment , tenant_id bigint,emp_id BIGINT ,
emp_id varchar(50),
leave_type VARCHAR(50), from_date DATE ,
to_date DATE ,  status ENUM('PENDING', 'APPROVED', 'REJECTED') ,

    FOREIGN KEY (emp_id) REFERENCES employees(emp_id)
);

CREATE TABLE salary_structure (
structure_id BIGINT PRIMARY KEY auto_increment,tenant_id bigint,
 emp_id BIGINT , emp_name varchar(50),
effective_from DATE , basic DECIMAL(10,2) ,
 hra DECIMAL(10,2), allowance DECIMAL(10,2)
);

CREATE TABLE payroll_runs (
payroll_id BIGINT PRIMARY KEY AUTO_INCREMENT,
 tenant_id BIGINT , month char(7) ,
run_date DATETIME ,
 status ENUM('INITIATED', 'COMPLETED') default 'INITIATED',
 FOREIGN KEY (tenant_id) REFERENCES tenants_table(tenant_id)
 
);

CREATE TABLE payroll_details (
payroll_detail_id BIGINT PRIMARY KEY AUTO_INCREMENT,
 payroll_id BIGINT , tenant_id bigint,emp_id BIGINT, emp_name varchar(50),
 gross_pay DECIMAL(10,2),
 total_deductions DECIMAL(10,2),
 net_pay DECIMAL(10,2),
 
FOREIGN KEY (payroll_id) REFERENCES payroll_runs(payroll_id)
    
);

CREATE TABLE deductions (
    deduction_id BIGINT PRIMARY KEY auto_increment ,
    tenant_id bigint,
    emp_id BIGINT ,
    emp_name varchar(50),deduction_type VARCHAR(50),
    amount DECIMAL(10,2),

    FOREIGN KEY (emp_id) REFERENCES employees(emp_id)
);

CREATE TABLE managers (
    manager_id BIGINT primary key auto_increment ,
    tenant_id BIGINT,
    manager_name VARCHAR(50),
    manager_code VARCHAR(50),
     join_date DATE , exit_date DATE,
    active BOOLEAN DEFAULT TRUE
);

CREATE TABLE HR (
    HR_id BIGINT primary key auto_increment ,
    tenant_id BIGINT,
    HR_name VARCHAR(50),
    HR_code VARCHAR(50),
  join_date DATE , exit_date DATE
);

  CREATE TABLE auditors (
    auditor_id BIGINT primary key auto_increment ,
    tenant_id BIGINT,
    auditor_name VARCHAR(50),
    auditor_code VARCHAR(50),
     join_date DATE , exit_date DATE
    
);

CREATE TABLE audit_logs (
log_id BIGINT PRIMARY KEY auto_increment , tenant_id BIGINT ,
user_id BIGINT  , action int ,
action_time DATETIME
);

CREATE TABLE employee_registration (
    reg_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100),
    password varchar(50),
    tenant_id BIGINT,
    status ENUM('PENDING','APPROVED','REJECTED') DEFAULT 'PENDING'
);


show tables;


