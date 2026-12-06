package kr.tatine.manibogo_oms_v2.demo;

import kr.tatine.manibogo_oms_v2.juso.application.dto.out.JusoDelta;
import kr.tatine.manibogo_oms_v2.juso.application.port.out.JusoDeltaPort;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;
import java.util.List;

@Configuration
@Profile("demo")
public class DemoRuntimeConfiguration {

    @Bean
    public SecurityFilterChain demoSecurityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(request -> request
                .requestMatchers("/v2/**").hasAnyRole("ADMIN", "LOGISTICS")
                .anyRequest().permitAll())
            .formLogin(Customizer.withDefaults())
            .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    public UserDetailsService demoUserDetailsService() {
        return new InMemoryUserDetailsManager(User.withUsername("demo")
                .password("{noop}demo1234")
                .roles("ADMIN", "LOGISTICS")
                .build());
    }

    @Bean
    public PasswordEncoder demoPasswordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public JusoDeltaPort demoJusoDeltaPort() {
        return since -> new JusoDelta("0", "시연 환경에서는 외부 주소 데이터를 수집하지 않습니다.", List.of());
    }

    @Bean
    public ApplicationRunner demoSeedData(DataSource dataSource) {
        return args -> new ResourceDatabasePopulator(
                new ClassPathResource("demo-seed.sql")).execute(dataSource);
    }
}
