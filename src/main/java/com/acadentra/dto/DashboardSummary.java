package com.acadentra.dto;

public class DashboardSummary {
    private long totalStudents;
    private long totalSubjects;
    private double averagePerformance;
    private String topStudentName;

    public DashboardSummary() {
    }

    public DashboardSummary(long totalStudents, long totalSubjects, double averagePerformance, String topStudentName) {
        this.totalStudents = totalStudents;
        this.totalSubjects = totalSubjects;
        this.averagePerformance = averagePerformance;
        this.topStudentName = topStudentName;
    }

    public long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public long getTotalSubjects() {
        return totalSubjects;
    }

    public void setTotalSubjects(long totalSubjects) {
        this.totalSubjects = totalSubjects;
    }

    public double getAveragePerformance() {
        return averagePerformance;
    }

    public void setAveragePerformance(double averagePerformance) {
        this.averagePerformance = averagePerformance;
    }

    public String getTopStudentName() {
        return topStudentName;
    }

    public void setTopStudentName(String topStudentName) {
        this.topStudentName = topStudentName;
    }
}
