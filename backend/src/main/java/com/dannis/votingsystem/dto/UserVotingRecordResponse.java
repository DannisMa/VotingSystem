package com.dannis.votingsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserVotingRecordResponse 
{
    private Long id;
    private String userName;
    private Long itemId;
    private String itemName;
}
