package org.iclass.spring_1demo.old.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class NewDemoService {


    @Autowired
    private NewDemoDao service;

     public NewDemoService() {
        log.info("newDemoDao 생성자-");
        // log.info("newDemoDao 생성자-service : {}", this.service.getClass().toString());
        //예외 :tihs.service is null => 생성자가 실행후 필드 주입

    }
}
