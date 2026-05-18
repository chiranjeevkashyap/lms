package com.chiranjeevkashyap.lms.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "leave_types")
public class LeaveType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Integer defaultDays;

    @OneToMany(mappedBy = "leaveType")
    private List<LeaveBalance> leaveBalances = new ArrayList<>();
}
