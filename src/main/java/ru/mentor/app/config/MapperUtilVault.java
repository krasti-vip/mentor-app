package ru.mentor.app.config;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mentor.app.dto.vault.VaultDto;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class MapperUtilVault {

    private final ObjectMapper objectMapper;

    public VaultDto toAppSecrets(Map<String, String> dataMap) {
        if (dataMap == null || dataMap.isEmpty()) {
            return VaultDto.builder().build(); // все поля null
        }

        return VaultDto.builder()
                .username(dataMap.getOrDefault("username", null))
                .password(dataMap.getOrDefault("password", null))
                .kvMount(dataMap.getOrDefault("kvMount", null))
                .pkiMount(dataMap.getOrDefault("pkiMount", null))
                .build();
    }

    public Map<String, String> toSecretData(VaultDto dto) {
        Map<String, String> result = new LinkedHashMap<>();
        if (dto.getUsername() != null) {
            result.put("username", dto.getUsername());
        }
        if (dto.getPassword() != null) {
            result.put("password", dto.getPassword());
        }
        if (dto.getKvMount() != null) {
            result.put("kvMount", dto.getKvMount());
        }
        if (dto.getPkiMount() != null) {
            result.put("pkiMount", dto.getPkiMount());
        }
        return result;
    }

    public VaultDto toAppSecretsJson(String vaultResponse) throws JsonProcessingException {
        JsonNode dataNode = objectMapper.readTree(vaultResponse)
                .path("data")
                .path("data");

        return mapFromJsonNode(dataNode);
    }

    private String getTextOrNull(JsonNode node, String fieldName) {
        return node.has(fieldName) ? node.get(fieldName).asText() : null;
    }

    private VaultDto mapFromJsonNode(JsonNode dataNode) {
        return VaultDto.builder()
                .username(getTextOrNull(dataNode, "username"))
                .password(getTextOrNull(dataNode, "password"))
                .kvMount(getTextOrNull(dataNode, "kvMount"))
                .pkiMount(getTextOrNull(dataNode, "pkiMount"))
                .build();
    }
}
