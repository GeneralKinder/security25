package edu.pzks.security25.config;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwarelmpl implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of(System.getProperty("user.name"));
    }
}
