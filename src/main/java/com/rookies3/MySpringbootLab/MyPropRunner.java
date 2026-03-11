package com.rookies3.MySpringbootLab;

import com.rookies3.MySpringbootLab.MyPropProperties;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyPropRunner implements ApplicationRunner{
    private static final Logger logger = LoggerFactory.getLogger(MyPropRunner.class);

    private final MyPropProperties myPropProperties;

    public MyPropRunner(MyPropProperties myPropProperties) {
        this.myPropProperties = myPropProperties;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception{
        logger.info("1-5)MyPropProperties 클래스 작성하기");
        logger.debug("username : " + myPropProperties.getUsername());
        logger.debug("port : " + myPropProperties.getPort());

    }
}
