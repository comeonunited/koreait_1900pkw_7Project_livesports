package com.kiwoong.sports.config;

import java.io.IOException;

import javax.sql.DataSource;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
@MapperScan("com.kiwoong.sports.mapper")
public class MyBatisConfig {
    
    private final ApplicationContext applicationContext;
    
    // 직접 DataSource 빈을 생성하지 않고, 자동 구성된 DataSource를 주입받습니다
    @Autowired
    private DataSource dataSource;
    
    @Bean
    public SqlSessionFactory sqlSessionFactory() throws IOException {
        SqlSessionFactoryBean sfb = new SqlSessionFactoryBean();
        sfb.setDataSource(dataSource); // 자동 구성된 DataSource 사용
        
        // XML 매퍼 파일 경로 설정
        Resource[] res = applicationContext.getResources("classpath*:/mapper/*.xml");
        sfb.setMapperLocations(res);
        
        try {
            SqlSessionFactory factory = sfb.getObject();
            factory.getConfiguration().setMapUnderscoreToCamelCase(true);
            return factory;
        }
        catch(Exception e) { 
            e.printStackTrace(); 
        }
        
        return null;
    }
}