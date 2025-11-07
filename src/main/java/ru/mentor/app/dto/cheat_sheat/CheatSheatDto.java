package ru.mentor.app.dto.cheat_sheat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheatSheatDto {

    private Integer id;

    private String title;

    private String content;

    private Integer userId;
}
