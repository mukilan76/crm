package com.crm.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FilterVo {
    private String filterColumn;
    private String filterColumnValue;
    private String dataType;
    private String operator;
}
