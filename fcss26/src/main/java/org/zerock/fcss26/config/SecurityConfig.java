package org.zerock.fcss26.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.oauth2.client.CommonOAuth2Provider;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.InMemoryClientRegistrationRepository;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    public ClientRegistrationRepository clientRegistrationRepository() {
        ClientRegistration c = CommonOAuth2Provider.GITHUB.getBuilder("github")
                .clientId("Ov23lip7YZzUeoA3J3Qe")
                .clientSecret("bd10ed1b1eddea3dc29e2a982abdb464d7c17a70")
                .build();
        return new InMemoryClientRegistrationRepository(c);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.oauth2Login(c->c.clientRegistrationRepository(clientRegistrationRepository()));
        httpSecurity.authorizeHttpRequests(a -> a.anyRequest().authenticated());
        return httpSecurity.build();
    }
}
