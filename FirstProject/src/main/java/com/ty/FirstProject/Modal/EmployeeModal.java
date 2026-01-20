package com.ty.FirstProject.Modal;

    public class EmployeeModal {
        private String name;
        private String email;
        private String password;
        private double salary;

        public EmployeeModal() {

        }

        public EmployeeModal(String name, String email, String password, double salary) {
            this.name = name;
            this.email = email;
            this.password = password;
            this.salary = salary;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public double getSalary() {
            return salary;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }
    }