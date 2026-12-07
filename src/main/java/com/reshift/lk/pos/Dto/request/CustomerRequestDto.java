package com.reshift.lk.pos.Dto.request;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequestDto {

    private String name;
    private String email;
    private String phoneNumber;
    private String address;
    private  String isActive;

}
