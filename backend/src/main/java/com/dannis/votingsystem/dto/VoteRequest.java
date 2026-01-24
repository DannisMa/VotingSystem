package com.dannis.votingsystem.dto;

import lombok.Data;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Data
public class VoteRequest {
    @NotBlank
    @Size(min = 3, max = 30)
    @Pattern(regexp = "^[a-zA-Z\\u4e00-\\u9fa5]+$", message = "Username can only contain letters")
    private String userName;
    private List<Long> itemIds;
}