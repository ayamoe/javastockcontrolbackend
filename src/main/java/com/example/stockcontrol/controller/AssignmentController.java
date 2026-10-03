package com.example.stockcontrol.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockcontrol.dto.RequestAssignment;
import com.example.stockcontrol.entity.Assignment;
import com.example.stockcontrol.service.AssignmentService;
@RestController 

public class AssignmentController {
            private final AssignmentService assignmentService;
            public AssignmentController(AssignmentService assignmentService){
                this.assignmentService=assignmentService;
            }
      
        @PostMapping ("/api/products/assignment")
        public Assignment setAssignment(@RequestBody RequestAssignment requestAssignment){
            return setAssignment(requestAssignment);
        }
    
}
