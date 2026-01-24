package com.dannis.votingsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateItemRequest {
    private Long itemId;
    @NotBlank
    @Size(min = 1, max = 30)
    @Pattern(regexp = "^[a-zA-Z\\u4e00-\\u9fa50-9_]+$", message = "items can only contain letters, number and underscores")
    private String newName;
}
