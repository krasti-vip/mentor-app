package ru.mentor.app;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import ru.rental.vault.core.model.*;
import ru.rental.vault.kv.service.VaultKv;

@TestConfiguration
public class ConfigTest {

    @Value("${vault.token}")
    private Token vaultToken;

    @Value("${vault.url}")
    private Url vaultUrl;

    @Bean
    public VaultKv vaultClient() {
        VaultConfig config = new VaultConfig(
                vaultToken,
                vaultUrl,
                new KvMount("v1/secret"),
                new PkiMount("v1/secret"),
                new TransitMount("v1/transit"));

        return new VaultKv(config);
    }
}
