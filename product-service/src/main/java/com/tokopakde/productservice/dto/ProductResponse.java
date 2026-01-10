package com.tokopakde.productservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
public class ProductResponse {
    private final String id;
    private final String name;
    private final String description;
    private final BigDecimal price;
}
