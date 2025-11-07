package ru.mentor.app.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Description;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import ru.mentor.app.ConfigTest;
import ru.mentor.app.dto.vault.VaultDto;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

@SpringBootTest
@Import(ConfigTest.class)
class VaultSecretServiceTest {

    @Autowired
    private VaultSecretService vaultClient;

    @Autowired
    private VaultSecretService vaultService;

    @Test
    @DisplayName("Тест getAllPath()")
    void getAllPathTest() {
        ArrayList<String> keys = new ArrayList<>();
        vaultClient.getAllPaths("", keys);
        System.out.println(keys);
    }

    @Test
    @Description(value = "Интеграционный тест проверяет сохранение или изменение данных, а так же удаление после успешного сохранения")
    @DisplayName("Тест postAppSecrets() и deleteSecret()")
    void postAndDeleteAppSecretsTest() {
        String secretPath = "myapp/config/test2";
        VaultDto dto = VaultDto.builder()
                .username("test_user2")
                .password("test_pass2")
                .kvMount("test_Kv2")
                .pkiMount("test_Kv2")
                .build();

        vaultService.postAppSecrets(secretPath, dto);
        String data = vaultService.getAppSecrets(secretPath).toString();
        ResponseEntity<String> response = ResponseEntity.ok(data);

        assertEquals(HttpStatus.OK, response.getStatusCode());

        VaultDto retrievedData = vaultService.getAppSecrets(secretPath);

        assertEquals(dto.getUsername(), retrievedData.getUsername());
        assertEquals(dto.getPassword(), retrievedData.getPassword());
        assertEquals(dto.getKvMount(), retrievedData.getKvMount());
        assertEquals(dto.getPkiMount(), retrievedData.getPkiMount());

        vaultService.deleteSecret(secretPath);

        assertThrows(IllegalArgumentException.class, () -> {
            vaultService.getAppSecrets(secretPath);
        });
    }
}

