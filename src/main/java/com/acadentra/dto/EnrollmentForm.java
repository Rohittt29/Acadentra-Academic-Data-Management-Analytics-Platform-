package com.acadentra.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class EnrollmentForm {
    @NotNull(message = "Subject must be selected")
    private Long subjectId;

    @Min(value = 0, message = "Marks cannot be negative")
    private Integer marksObtained;

    @Min(value = 1, message = "Total marks must be greater than 0")
    private Integer totalMarks;

    public Long getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }

    public Integer getMarksObtained() {
        return marksObtained;
    }

    public void setMarksObtained(Integer marksObtained) {
        this.marksObtained = marksObtained;
    }

    public Integer getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(Integer totalMarks) {
        this.totalMarks = totalMarks;
    }
}
