package ru.mentor.app.vault;

import jdk.jfr.Description;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.testcontainers.utility.DockerImageName;
import org.testcontainers.vault.VaultContainer;
import ru.rental.vault.core.model.*;
import ru.rental.vault.kv.service.VaultKv;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class VaultTest {

    private static final String PATH = "myapp/config/test";

    private VaultContainer<?> vaultContainer;

    private VaultConfig vaultConfig;

    @BeforeAll
    void setupVaultContainer() {
        vaultContainer = new VaultContainer<>(DockerImageName.parse("hashicorp/vault:1.16"))
                .withVaultToken("test-token")
                .withSecretInVault(
                        "secret/myapp/config/test",
                        "username=test_user",
                        "password=test_password123")
                .withSecretInVault(
                        "secret/app1/db/config",
                        "db_url=localhost",
                        "db_name=test")
                .withSecretInVault(
                        "secret/app1/auth/credentials",
                        "user=admin",
                        "password2=qwerty") //почему не перезаписывает значение
                .withSecretInVault(
                        "secret/app2/config",
                        "env=prod");

        vaultContainer.start();

        Url vaultUrl = new Url("http://" + vaultContainer.getHost() + ":" + vaultContainer.getMappedPort(8200));

        vaultConfig = new VaultConfig(
                new Token("test-token"),
                vaultUrl,
                new KvMount("v1/secret"),
                new PkiMount("v1/secret"),
                new TransitMount("v1/transit")
        );
    }

    @Test
    @DisplayName("Тест getKv()")
    @Description(value = "Тест проверяет возвращение секрета по пути и что данные совпадают, а так же проверка  запроса " +
            "на несуществующий путь (пустой)")
    void getTest() {
        VaultKv vault = new VaultKv(vaultConfig);
        var result = vault.getKv(PATH).orElseThrow();

        assertNotNull(result);
        assertEquals("test_password123", result.get("password"));
        assertEquals("test_user", result.get("username"));

        var kvNull = vault.getKv("myapp/config/test77");
        assertTrue(kvNull.isEmpty());
    }

    @Test
    @DisplayName("Тест postKv()")
    @Description(value = "Тест проверяет сохранение нового секрета, сначала удаляем существующий (если есть), затем" +
            "постим и проверяем есть ли он")
    void postTest() {
        VaultKv vault = new VaultKv(vaultConfig);
        Map<String, String> secretData = Map.of(
                "username", "test_user",
                "password", "test_password123"
        );

        vault.deleteKv(PATH);
        var kvNull = vault.getKv(PATH);
        assertTrue(kvNull.isEmpty());

        vault.postKv(PATH, secretData);
        var result = vault.getKv(PATH).orElseThrow();
        assertNotNull(result);
        assertEquals("test_user", result.get("username"));
    }

    @Test
    @DisplayName("Тест deleteKv()")
    @Description(value = "Тест проверяет удаление секрета, сначала осуществляет сохранение, потом проверку существование через" +
            "гет, затем удаление")
    void deleteTest() {
        VaultKv vault = new VaultKv(vaultConfig);
        vault.postKv("myapp/config/test", Map.of("секрет", "3445", "секрет2", "7889"));
        var kv = vault.getKv("myapp/config/test").orElseThrow();
        assertEquals("3445", kv.get("секрет"));
        ResponseEntity<String> result = vault.deleteKv("myapp/config/test");

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        var kvNull = vault.getKv("myapp/config/test");
        assertTrue(kvNull.isEmpty());
        vault.postKv("myapp/config/test", Map.of("секрет", "3445", "секрет2", "7889"));
    }

    @Test
    @DisplayName("Тест getAllPath()")
    @Description(value = "Тест рекурсивного получения всех путей, проверяем количество путей в бд и что они все совпадают")
    void getAllPathTest() {
        VaultKv vault = new VaultKv(vaultConfig);
        List<String> patchs = new ArrayList<>();
        List<String> allPaths = vault.getAllPath("", patchs);

        assertEquals(4, allPaths.size());
        assertTrue(allPaths.contains("myapp/config/test"));
        System.out.println(allPaths);
    }

    @Test
    @DisplayName("Тест getAllKeys()")
    @Description(value = "Тест получения всех ключей из Vault")
    void getAllKeysTest() {
        VaultKv vault = new VaultKv(vaultConfig);

        Map<String, String> allKeys = vault.getAllKeys();

        assertEquals(7, allKeys.size());

        assertEquals("test_user", allKeys.get("username"));
        assertEquals("test_password123", allKeys.get("password"));
        System.out.println(allKeys);
    }
}
