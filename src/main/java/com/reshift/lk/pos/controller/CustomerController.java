package com.reshift.lk.pos.controller;

import com.reshift.lk.pos.Dto.request.CustomerRequestDto;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

//    @PostMapping  //url path : http://localhost:8080/api/v1/customer
//    public String create(){
//        return "CreateCustomer()";
//    }

    /*creating a customer
    need from user
    name
    email
    phoneNumber
    address
    isactive
     */
    @PostMapping("/create") //url path : http://localhost:8080/api/v1/customer/create
    public String Create(@RequestBody CustomerRequestDto customerRequestDto){
        return "Customer Created";
    }


    @PutMapping  //url path : http://localhost:8080/api/v1/customer
    public String update(){
        return "updateCustomer()";
    }

    /*we can not use the same mapping in one url path
    if we have same mapping more the 01 then we have to define the different url paths for each to access */

    @GetMapping("/find-all-customer") //url path : http://localhost:8080/api/v1/customer/find-all-customer
    public String findAll(){
        return "FindAllCustomer()";
    }

    @GetMapping("/find-by-id") //url path : http://localhost:8080/api/v1/customer/find-by-id
    public String findById(){
        return "FindCustomerById()";
    }

    @DeleteMapping  //url path : http://localhost:8080/api/v1/customer
    public String delete(){
        return "DeleteCustomer()";
    }

//    @GetMapping("/test") //http://localhost:8080/test/
//    public String GreetingMsg() {
//        System.out.println("Hello World");
//        return "hello spring boot";
//    }
//
//    @GetMapping("/") //http://localhost:8080/
//    public String TestMsg() {
//        return "this is a test msg";
//    }
}
