package com.system.Model.Entityes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Password {
//    the passwordId is optional just for better error handling (selection)
    private Integer passwordId;

    private Integer userId;

    private String password;


}
