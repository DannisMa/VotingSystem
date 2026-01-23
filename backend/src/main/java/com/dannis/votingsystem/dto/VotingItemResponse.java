package com.dannis.votingsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VotingItemResponse {
    private Long id;
    private String itemName;
    private Integer voteCount;
}
