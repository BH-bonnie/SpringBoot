package vn.hanh.springbootsproject;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.hanh.springbootsproject.config.StorageProperties;
import vn.hanh.springbootsproject.entity.UserInfo;
import vn.hanh.springbootsproject.service.IStorageService;

import java.util.Optional;

@SpringBootApplication
@EnableConfigurationProperties(StorageProperties.class)
public class SpringbootsprojectApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootsprojectApplication.class, args);
    }

    @Bean
    CommandLineRunner init(IStorageService storageService) {
        return (args) -> {
            storageService.init();
        };
    }

    @Repository
    public static interface UserInfoRepository extends JpaRepository<UserInfo,Integer>
    {
        Optional<UserInfo> findByName(String name);
    }
}
