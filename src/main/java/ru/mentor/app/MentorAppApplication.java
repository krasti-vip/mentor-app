package ru.mentor.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import ru.rental.vault.core.model.VaultConfig;
import ru.rental.vault.kv.service.VaultKv;


@SpringBootApplication
public class MentorAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(MentorAppApplication.class, args);
	}

    private VaultConfig vaultConfig;

	@Bean
	public VaultKv createVaultClient() {
		return new VaultKv(vaultConfig);
	}
}
