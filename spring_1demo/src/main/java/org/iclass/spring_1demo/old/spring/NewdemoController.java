package org.iclass.spring_1demo.old.spring;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class NewdemoController {

   private NewDemoService service;
    
     public NewdemoController() {
        log.info("newDemoDao 생성자-");

    }


}
