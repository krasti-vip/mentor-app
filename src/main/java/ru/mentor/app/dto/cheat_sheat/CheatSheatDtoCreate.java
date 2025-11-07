package ru.mentor.app.dto.cheat_sheat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CheatSheatDtoCreate {

    private String title;

    private String content;

    private Integer userId;
}
