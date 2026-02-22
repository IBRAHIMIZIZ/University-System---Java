package com.system.Model.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddStToCourse {
    private Integer St_id;
    private Integer courseId;
    private String courseName;

}
