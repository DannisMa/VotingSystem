package com.dannis.votingsystem.dto;

import lombok.Data;
import java.util.List;

@Data
public class VoteRequest {
    private String userName;
    private List<Long> itemIds;
}