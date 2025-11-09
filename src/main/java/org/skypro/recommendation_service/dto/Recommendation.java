package org.skypro.recommendation_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonPropertyOrder({"name", "productId", "text"})
public class Recommendation {

    @JsonProperty("id")
    private String productId;

    private String name;

    private String text;

}