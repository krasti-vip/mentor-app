package ru.mentor.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.mentor.app.config.MapperUtilVault;
import ru.mentor.app.dto.vault.VaultDto;
import ru.rental.vault.kv.service.VaultKv;


import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class VaultSecretService {

    private final VaultKv vaultClient;

    private final MapperUtilVault vaultResponseMapper;

    @Value("${vault.token}")
    private String vaultToken;

    @Value("${vault.url}")
    private String vaultUrl;

    public VaultDto getAppSecrets(String secretPath) {
        try {
            Map<String, String> response = vaultClient.getKv(secretPath).orElseThrow();
            return vaultResponseMapper.toAppSecrets(response);
        } catch (Exception e) {
            throw new IllegalArgumentException("Не удалось извлечь секреты из хранилища", e);
        }
    }

    public void postAppSecrets(String secretPath, VaultDto vaultDto) {
        try {
            Map<String, String> secretData = vaultResponseMapper.toSecretData(vaultDto);
            vaultClient.postKv(secretPath, secretData);
        } catch (Exception e) {
            throw new IllegalArgumentException("Не удалось сохранить секреты в хранилище", e);
        }
    }

    public ResponseEntity<String> deleteSecret(String secretPath) {
        return vaultClient.deleteKv(secretPath);
    }

    public List<String> getAllPaths(String secretPath, List<String> patchs) {

        return vaultClient.getAllPath(secretPath, patchs);
    }

}

