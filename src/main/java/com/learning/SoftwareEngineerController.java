package com.learning;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("software-enginner/v1")
public class SoftwareEngineerController {

//    private final SoftwareEngineerService softwareEngineerService;
//    private final SoftwareEngineerRepository softwareEngineerRepository;
//
//    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService, SoftwareEngineerRepository softwareEngineerRepository) {
//        this.softwareEngineerService = softwareEngineerService;
//        this.softwareEngineerRepository = softwareEngineerRepository;
//    }
//
//    @GetMapping("/list")
//    public List<SoftwareEngineer> getEnginners(){
//        return softwareEngineerService.getALLSoftwareEngineers();
//    }
//
//    @PostMapping
//    public void addNewSoftwareEngineer(@RequestBody  SoftwareEngineer se){
//                softwareEngineerService.insertSE(se);
//    }
//
//    @GetMapping("{id}")
//    public SoftwareEngineer getEngineerByID( @PathVariable Integer id){
//        return softwareEngineerService.getSEByID(id);
//    }
//
//    @GetMapping("/id")
//    public int ID(SoftwareEngineer a){
//        return 1;
//    }
}
