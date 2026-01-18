package com.example.learn_response_entity.demo.controller;

import com.example.learn_response_entity.demo.entity.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cont")
public class UserController {
@GetMapping("/learn-response-entity")
//public ResponseEntity<String> learnaboutRE(){
//    //return ResponseEntity.ok("Learnnnn"); //this is a static method so it is called with the classname only
//    return new ResponseEntity<>("Learning Response Entity", HttpStatus.CREATED);//this takes the body and also specifies the http status code
//}
public ResponseEntity<Void> learnaboutRE(){//this method does not return anything, but its HTTP status will be 204 no content
    System.out.println("Testing a void API");
    return ResponseEntity.noContent().build();
}

@PostMapping("/learn-RE")
    public ResponseEntity<String> learnRe(@RequestBody Employee e1){
    //if we want to post data in database, but make sure name is there otherwise give a warning we do this
    if(e1.getName()==null){
        return ResponseEntity.badRequest().body("cannot be null");
    }
    return new ResponseEntity<>("e1 is created successfully", HttpStatus.CREATED);
}
@GetMapping("/learn")
    public ResponseEntity<String> learn(){
    return ResponseEntity
            .accepted()
            .header("Custom-header", "Eshika")//we can add headers like this
            .body("Learning about response entity");
}
}
