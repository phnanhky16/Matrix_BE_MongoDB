package com.phnanhky.matrix.dto.appsetting;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppSettingRequest {
    private String settingName;
    private String settingValue;
    private String description;
}
