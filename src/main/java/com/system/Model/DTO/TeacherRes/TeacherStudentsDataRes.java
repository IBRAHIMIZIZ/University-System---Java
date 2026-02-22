package com.system.Model.DTO.TeacherRes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherStudentsDataRes {
    private ArrayList<StudentRes> teacherStudentsDataRes;
// this one is a record for responses
//    it is prefered to be with all files belongs to it

}
